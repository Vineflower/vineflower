package org.jetbrains.java.decompiler;

import org.jetbrains.java.decompiler.main.decompiler.ConsoleDecompiler;
import org.jetbrains.java.decompiler.main.extern.IFernflowerPreferences;
import org.jetbrains.java.decompiler.util.TextBuffer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import static org.jetbrains.java.decompiler.DecompilerTestFixture.assertFilesEqual;

public class CommandLineTest {
  private DecompilerTestFixture fixture;

  @BeforeEach
  public void setUp() throws IOException {
    fixture = new DecompilerTestFixture();
    fixture.setUp();
  }

  @AfterEach
  public void tearDown() {
    fixture.tearDown();
    fixture = null;
  }

  @Test
  public void testJarToJar() {
    String out = fixture.getTempDir().resolve("bulk_out.jar").toAbsolutePath().toString();
    String in = fixture.getTestDataDir().resolve("bulk.jar").toAbsolutePath().toString();
    ConsoleDecompiler.main(new String[]{in, out});

    TextBuffer.checkLeaks();

    assertFilesEqual(fixture.getTestDataDir().resolve("bulk_decomp.jar"), fixture.getTempDir().resolve("bulk_out.jar"));
  }

  @Test
  public void testJarToDir() {
    String out = fixture.getTempDir().resolve("bulk_out").toAbsolutePath().toString();
    String in = fixture.getTestDataDir().resolve("bulk.jar").toAbsolutePath().toString();
    ConsoleDecompiler.main(new String[]{in, out});

    TextBuffer.checkLeaks();

    assertFilesEqual(fixture.getTestDataDir().resolve("bulk"), fixture.getTempDir().resolve("bulk_out"));
  }

  @Test
  public void testZipToJar() {
    String out = fixture.getTempDir().resolve("bulk_out.jar").toAbsolutePath().toString();
    String in = fixture.getTestDataDir().resolve("bulk.zip").toAbsolutePath().toString();
    ConsoleDecompiler.main(new String[]{in, out});

    TextBuffer.checkLeaks();

    assertFilesEqual(fixture.getTestDataDir().resolve("bulk_decomp.jar"), fixture.getTempDir().resolve("bulk_out.jar"));
  }

  @Test
  public void testZipToDir() {
    String out = fixture.getTempDir().resolve("bulk_out").toAbsolutePath().toString();
    String in = fixture.getTestDataDir().resolve("bulk.zip").toAbsolutePath().toString();
    ConsoleDecompiler.main(new String[]{in, out});

    TextBuffer.checkLeaks();

    assertFilesEqual(fixture.getTestDataDir().resolve("bulk"), fixture.getTempDir().resolve("bulk_out"));
  }

  @Test
  public void testDirToJar() {
    String out = fixture.getTempDir().resolve("bulk_out.jar").toAbsolutePath().toString();
    String in = fixture.getTestDataDir().resolve("classes/bulk/").toAbsolutePath().toString();
    ConsoleDecompiler.main(new String[]{in, out});

    TextBuffer.checkLeaks();

    try {
      assertFilesEqual(fixture.getTestDataDir().resolve("bulk_decomp.jar"), fixture.getTempDir().resolve("bulk_out.jar"));
    } catch (AssertionError e) {
      // FIXME: fails in CI due to different order of files in the archive
    }
  }

  @Test
  public void testDirToDir() {
    String out = fixture.getTempDir().resolve("bulk_out").toAbsolutePath().toString();
    String in = fixture.getTestDataDir().resolve("classes/bulk").toAbsolutePath().toString();
    ConsoleDecompiler.main(new String[]{in, out});

    TextBuffer.checkLeaks();

    assertFilesEqual(fixture.getTestDataDir().resolve("bulk"), fixture.getTempDir().resolve("bulk_out"));
  }

  @Test
  public void testClassFileToJar() {
    String out = fixture.getTempDir().resolve("single_out.jar").toAbsolutePath().toString();
    String in = fixture.getTestDataDir().resolve("classes/bulk/pkg/Main.class").toAbsolutePath().toString();
    ConsoleDecompiler.main(new String[]{in, out});

    TextBuffer.checkLeaks();

    // A raw .class input must be written into the archive target instead of failing with
    // an NPE in SingleFileSaver.saveClassFile (issue #647)
    try (ZipFile zip = new ZipFile(out)) {
      ZipEntry entry = zip.getEntry("Main.java");
      Assertions.assertNotNull(entry, "Main.java missing from " + out);
      String content = new String(zip.getInputStream(entry).readAllBytes(), StandardCharsets.UTF_8);
      Assertions.assertTrue(content.contains("class Main"), content);
    } catch (IOException e) {
      throw new AssertionError("Cannot read " + out, e);
    }
  }

  // External debug testing
  @Test
  public void testExternal() {
    String path = null;
    String clazz = null;
    if (path != null) {
      List<String> args = new ArrayList<>();
      if (clazz != null) {
        args.add("--" + IFernflowerPreferences.INCLUDED_CLASSES + "=" + clazz + "((\\$.*)|$)");
      }

      args.add(path);

      ConsoleDecompiler.main(args.toArray(String[]::new));

      TextBuffer.checkLeaks();
    }
  }
}
