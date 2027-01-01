// Copyright 2000-2021 JetBrains s.r.o. Use of this source code is governed by the Apache 2.0 license that can be found in the LICENSE file.
package org.jetbrains.java.decompiler.struct;

import org.jetbrains.annotations.Nullable;
import org.jetbrains.java.decompiler.main.ClassWriter;
import org.jetbrains.java.decompiler.main.DecompilerContext;
import org.jetbrains.java.decompiler.main.decompiler.CancelationManager;
import org.jetbrains.java.decompiler.main.extern.IContextSource;
import org.jetbrains.java.decompiler.main.extern.IFernflowerLogger;
import org.jetbrains.java.decompiler.main.extern.IFernflowerPreferences;
import org.jetbrains.java.decompiler.main.extern.IResultSaver;
import org.jetbrains.java.decompiler.modules.decompiler.SwitchHelper;
import org.jetbrains.java.decompiler.util.DataInputFullStream;
import org.jetbrains.java.decompiler.util.TextBuffer;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ContextUnit {
  private static AtomicInteger THREAD_ID = new AtomicInteger(0);
  private final IContextSource source;
  private final boolean own;
  private final boolean root;

  private final IResultSaver resultSaver;
  private final IDecompiledData decompiledData;

  private volatile boolean entriesInitialized;
  private List<String> classEntries = List.of(); // class file or jar/zip entry
  private List<String> dirEntries = List.of();
  private List<IContextSource.Entry> otherEntries = List.of();
  private List<IContextSource> childContexts = List.of();

  public ContextUnit(IContextSource source, boolean own, boolean root, IResultSaver resultSaver, IDecompiledData decompiledData) {
    this.source = source;
    this.own = own;
    this.root = root;
    this.resultSaver = resultSaver;
    this.decompiledData = decompiledData;
  }

  private void initEntries() {
    if (this.isLazy()) {
      return;
    }

    if (!this.entriesInitialized) {
      synchronized (this) {
        if (!this.entriesInitialized) {
          final IContextSource.Entries entries = this.source.getEntries();
          // TODO: more proper handling of multirelease jars, rather than just stripping them
          this.classEntries = entries.classes().stream()
            .filter(ent -> ent.multirelease() == IContextSource.Entry.BASE_VERSION)
            .map(IContextSource.Entry::basePath)
            .toList();
          this.dirEntries = entries.directories();
          boolean includeExtras = !DecompilerContext.getOption(IFernflowerPreferences.SKIP_EXTRA_FILES);
          this.otherEntries = new ArrayList<>();
          for (final IContextSource.Entry entry : entries.others()) {
            if ("fernflower_abstract_parameter_names.txt".equals(entry.basePath())) {
              try (final InputStream is = this.source.getInputStream(entry)) {
                final byte[] data = is.readAllBytes();
                DecompilerContext.getStructContext().loadAbstractMetadata(new String(data, StandardCharsets.UTF_8));
              } catch (final IOException ex) {
                DecompilerContext.getLogger().writeMessage("Failed to load abstract parameter names file", IFernflowerLogger.Severity.ERROR, ex);
              }
            } else if (includeExtras) {
              this.otherEntries.add(entry);
            }
          }
          this.childContexts = entries.childContexts();
          this.entriesInitialized = true;
        }
      }
    }
  }

  public List<String> getClassNames() {
    this.initEntries();
    return this.classEntries;
  }

  public boolean hasClass(final String className) throws IOException {
    return this.source.hasClass(className);
  }

  public byte @Nullable [] getClassBytes(String className) throws IOException {
    return this.source.getClassBytes(className);
  }

  public @Nullable StructClass tryLoadClass(String className) throws IOException {
    byte[] data = getClassBytes(className);
    if (data == null) {
      return null;
    }

    return StructClass.create(new DataInputFullStream(data), isOwn());
  }

  public List<String> getDirectoryNames() {
    this.initEntries();
    return this.dirEntries;
  }

  public List<IContextSource.Entry> getOtherEntries() {
    this.initEntries();
    return this.otherEntries;
  }

  public List<IContextSource> getChildContexts() {
    this.initEntries();
    return this.childContexts;
  }

  public String getName() {
    return this.source.getName();
  }

  public void clear() throws IOException {
    synchronized (this) {
      this.entriesInitialized = false;
      this.classEntries = List.of();
      this.dirEntries = List.of();
      this.otherEntries = List.of();
    }
  }

  public void save(final Function<String, StructClass> loader) throws IOException {
    if (!this.isOwn()) {
      throw new IllegalStateException("Trying to save non-own unit?");
    }

    this.initEntries();
    final IContextSource.IOutputSink sink = this.source.createOutputSink(this.resultSaver);
    if (sink == null) {
      throw new IllegalStateException("Context source " + this.source + " cannot be saved, but had a save requested.");
    }

    sink.begin();

    final DecompilerContext rootContext = DecompilerContext.getCurrentContext();

    Set<String> otherNames = otherEntries.stream().map(IContextSource.Entry::path).collect(Collectors.toSet());

    // directory entries
    for (String dirEntry : dirEntries) {
      boolean write = true;
      if (!rootContext.classProcessor.isWhitelisted(dirEntry)) {
        // not allowed? check if an other entry starts with this path
        write = otherNames.stream().anyMatch(s -> s.startsWith(dirEntry));
      }

      if (write) {
        sink.acceptDirectory(dirEntry);
      }
    }

    // non-class entries
    for (String otherEntry : otherNames) {
      sink.acceptOther(otherEntry);
    }

    //Whooo threads!
    int threads = Integer.parseInt((String) DecompilerContext.getProperty(IFernflowerPreferences.THREADS));
    if (threads <= 0) {
      threads = Runtime.getRuntime().availableProcessors();
    }
    ForkJoinPool pool = new ForkJoinPool(threads, namingScheme(), null, true);
    final List<ClassContext> toDump = new ArrayList<>(classEntries.size());
    Set<String> seen = new LinkedHashSet<>();

    // collect classes
    for (int i = 0; i < classEntries.size(); i++) {
      StructClass cl = loader.apply(classEntries.get(i));
      String entryName = decompiledData.getClassEntryName(cl, classEntries.get(i));
      if (entryName != null) {
        if (seen.add(cl.qualifiedName)) {
          toDump.add(new ClassContext(cl, entryName));
        } else {
          DecompilerContext.getLogger().writeMessage("Skipping writing already existing class: " + cl.qualifiedName, IFernflowerLogger.Severity.ERROR);
        }
      }
    }

    List<ClassContext> switchClasses = new ArrayList<>();
    List<ClassContext> shared = new ArrayList<>();
    List<ClassContext> main = new ArrayList<>();
    for (final ClassContext classCtx : toDump) {
      if (rootContext.classProcessor.isNeededByOtherFiles(classCtx.cl)) {
        (SwitchHelper.hasEnumArrays(classCtx.cl) ? switchClasses : shared).add(classCtx);
        //Classes which are kept during the whole compile, as they might be needed as context for other classes
        classCtx.task = CompletableFuture.runAsync(() -> process(rootContext, classCtx), pool);
      } else {
   	    main.add(classCtx);
      }
    }

    //Main decompile, with classes turned straight into text
    CompletableFuture<Void> sharedReady = CompletableFuture.allOf(allOf(shared), allOf(switchClasses));
    for (final ClassContext classCtx : main) {
      classCtx.task = sharedReady.thenRunAsync(() -> {
        process(rootContext, classCtx);
        emit(classCtx);
      }, pool);
    }

    //Turn the shared classes into text too
    CompletableFuture<Void> mainComplete = CompletableFuture.allOf(sharedReady, allOf(main));
    for (final ClassContext classCtx : shared) {
      classCtx.task = mainComplete.thenRunAsync(() -> emit(classCtx), pool);
    }

    //Turn the switch array holders into text last, in case any of the shared classes need them
    CompletableFuture<Void> sharedComplete = CompletableFuture.allOf(mainComplete, allOf(shared));
    for (final ClassContext classCtx : switchClasses) {
      classCtx.task = sharedComplete.thenRunAsync(() -> emit(classCtx), pool);
    }

    // write to file
    for (final ClassContext cls : toDump) {
      waitFor(cls.task);

      if (cls.classContent != null) {
        sink.acceptClass(cls.cl.qualifiedName, cls.entryName, cls.classContent, cls.mapping);
      }

      cls.classContent = null;
      cls.mapping = null;
    }

    pool.shutdown();
    THREAD_ID.set(0);

    sink.close();
  }

  private void process(DecompilerContext rootContext, ClassContext classCtx) {
    setContext(rootContext);
    classCtx.ctx = DecompilerContext.getCurrentContext();
    try {
      decompiledData.processClass(classCtx.cl);
    } catch (final Throwable thr) {
      DecompilerContext.getLogger().writeMessage("Class " + classCtx.cl.qualifiedName + " couldn't be fully decompiled.", thr);
      classCtx.onError(thr);
    } finally {
      DecompilerContext.setCurrentContext(null);
    }
  }

  private void emit(ClassContext classCtx) {
    DecompilerContext.setCurrentContext(classCtx.ctx);
    try {
      if (classCtx.pendingError != null) {
        TextBuffer buf = new TextBuffer();
        ClassWriter.writeException(buf, classCtx.pendingError);
        classCtx.classContent = buf.convertToStringAndAllowDataDiscard();
      } else {
        classCtx.classContent = decompiledData.getClassContent(classCtx.cl);
        if (DecompilerContext.getOption(IFernflowerPreferences.BYTECODE_SOURCE_MAPPING)) {
          classCtx.mapping = DecompilerContext.getBytecodeSourceMapper().getOriginalLinesMapping();
        }
      }
    } finally {
      DecompilerContext.setCurrentContext(null);
      classCtx.ctx = null;
    }
  }

  private static ForkJoinPool.ForkJoinWorkerThreadFactory namingScheme() {
    return pool -> {
      ForkJoinWorkerThread thread = new ForkJoinWorkerThread(pool) {};
      thread.setName("Vineflower-DecompilerThread-" + THREAD_ID.getAndIncrement());

      return thread;
    };
  }

  public void setContext(DecompilerContext rootContext) {
    DecompilerContext current = DecompilerContext.getCurrentContext();
    if (current == null) {
      current = new DecompilerContext(
        new HashMap<>(rootContext.properties),
        rootContext.logger,
        rootContext.structContext,
        rootContext.classProcessor,
        rootContext.poolInterceptor
      );
      current.renamerFactory = rootContext.renamerFactory;
      DecompilerContext.setCurrentContext(current);
    }
  }

  private static CompletableFuture<Void> allOf(List<ClassContext> classes) {
    return CompletableFuture.allOf(classes.stream().map(classCtx -> classCtx.task).toArray(CompletableFuture[]::new));
  }

  private static void waitFor(Future<?> future) {
    try {
      future.get();
    } catch (ExecutionException e) {
      if (e.getCause() instanceof CancelationManager.CanceledException) {
        throw (CancelationManager.CanceledException) e.getCause();
      } else {
        throw new RuntimeException(e);
      }
    } catch (InterruptedException e) {
      throw new RuntimeException(e);
    }
  }

  public boolean isOwn() {
    return own;
  }

  public boolean isRoot() {
    return this.root;
  }

  public boolean isLazy() {
    return !this.own && this.source.isLazy();
  }

  void close() throws Exception {
    if (this.source instanceof AutoCloseable) {
      ((AutoCloseable) this.source).close();
    }
    this.clear();
  }

  static final class ClassContext {
    private final StructClass cl;
    DecompilerContext ctx;
    private final String entryName;
    CompletableFuture<Void> task;
    String classContent;
    int /* @Nullable */[] mapping;
    private Throwable pendingError;

    ClassContext(final StructClass cl, final String entryName) {
      this.cl = cl;
      this.entryName = entryName;
    }

    void onError(final Throwable thr) {
      if (this.pendingError == null) {
        this.pendingError = thr;
        return;
      }

      this.pendingError.addSuppressed(thr);
    }
  }

  public InputStream getStream(IContextSource.Entry entry) throws IOException {
    return source.getInputStream(entry);
  }
}
