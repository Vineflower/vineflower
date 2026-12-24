package pkg;

import java.util.Random;
import java.util.Scanner;

// Found by fuzzing.
public class TestTryWithResourcesReturnFinallyDecrement {
  public void test(Random rnd) {
    long a = 5110615906826326974L, b = 0L;
    try (Scanner scanner = new Scanner("abc")) {
      if (rnd.nextBoolean()) {
        return;
      }
    } finally {
      --b;
    }
    a = 837L;
    synchronized (this) {
    }
    boolean[] arr = new boolean[2];
  }

  // minimized
  public void testNoVars(Random rnd) {
    try (Scanner scanner = new Scanner("abc")) {
      if (rnd.nextBoolean()) {
        return;
      }
    } finally {
      System.out.println("Hello");
    }
    System.out.println("Hi");
    synchronized (this) {
    }
  }
}
