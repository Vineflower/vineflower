package org.jetbrains.java.decompiler.main.plugins;

import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.io.InputStream;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Loads classes out of the given filesystem.
 */
class InJarClassLoader extends ClassLoader {

  private final FileSystem fs;

  public InJarClassLoader(FileSystem fs, ClassLoader parent) {
    super(parent);
    this.fs = fs;
  }

  @Override
  protected Class<?> findClass(String name) throws ClassNotFoundException {

    try {
      String[] path = name.split("\\.");
      path[path.length - 1] += ".class";

      String[] cleaned = new String[path.length - 1];
      System.arraycopy(path, 1, cleaned, 0, path.length - 1);

      byte[] bytes = Files.readAllBytes(fs.getPath(path[0], cleaned));

      return defineClass(name, bytes, 0, bytes.length);
    } catch (Exception e) {
      throw new ClassNotFoundException(name, e);
    }
  }

  @Override
  public @Nullable InputStream getResourceAsStream(String name) {
    try {
      return Files.newInputStream(fs.getPath(name));
    } catch (IOException e) {
      return super.getResourceAsStream(name);
    }
  }

  @Override
  public @Nullable URL getResource(String name) {
    try {
      Path path = fs.getPath(name);
      if (Files.exists(path)) {
        return path.toUri().toURL();
      }
      return super.getResource(name);
    } catch (MalformedURLException e) {
      return super.getResource(name);
    }
  }
}
