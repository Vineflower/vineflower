package pkg;

import java.lang.annotation.ElementType;
import java.util.Scanner;

// Locals of different types that javac puts in the same slot. Found by fuzzing.
public class TestSlotSharedVariables {
  public void testNullIntCollision() {
    {
      int x = 0;
    }
    {
      Object c = null;
    }
  }

  public void testForEachIndex() {
    while (true) {
      Object[] a = new Object[0];
      Object b = new Object(), c = null;
      break;
    }
    for (String s : new String[0]) {
      break;
    }
  }

  public void testSiblingBlocksInSwitch() {
    short s = 0;
    switch (s) {
      case 31914:
        {
          String[][][][][][] a = null;
          String[][] b = new String[3][];
        }
        Object[][][] c = new Object[2][][];
        Object[][] d = new Object[1][];
    }
  }

  public void testSiblingBlocks() {
    {
      ElementType type = ElementType.TYPE;
      boolean b = false;
    }
    Object o = 0.0;
  }

  public void testForVariableAndObject() {
    for (double d = 41.04; d <= 0.0; d /= 40.57) {
    }
    Object o = "";
  }

  public void testForVariableAndObjectCompared() {
    for (int i = 0; ; i++) {
      break;
    }
    Object o = new Object();
    o = new Object();
    System.out.println(o != null ? 0F : 0F);
  }

  public void testTryWithResources() {
    {
      Object o = null;
      String s = "";
    }
    switch (ElementType.TYPE) {
      default:
        try (Scanner scanner = new Scanner("abc")) {
        }
    }
  }

  public void testUnusedCharStore() {
    char c = 0;
    c = 0;
  }
}
