package pkg;

import java.util.Scanner;

public class TestFinallyJumps {
  public void testReturnThroughSynchronized(Object o) {
    synchronized (this) {
      synchronized (o) {
        try {
          System.out.println("try");
        } finally {
          return;
        }
      }
    }
  }

  public void testConditionalBreak(boolean b) {
    label: {
      try (Scanner scanner = new Scanner("abc")) {
        try {
          System.out.println("try");
        } finally {
          if (b) {
            break label;
          }
        }
      }
      System.out.println("after");
    }
    System.out.println("end");
  }

  public void testReturnInSwitch(int i, boolean b) {
    switch (i) {
      default:
        try (Scanner scanner = new Scanner("abc")) {
          if (b) {
            return;
          }
        } finally {
          System.out.println("finally");
        }
        System.out.println("after");
      case 3:
        System.out.println("three");
      case 4:
    }
  }
}
