package pkg;

import java.util.Scanner;

// Found by fuzzing.
public class TestTryInFinally {
  // minimized
  public void testTryCatchFinally() {
    try {
      System.out.println("Hello");
    } finally {
      try {
        throw new RuntimeException();
      } catch (RuntimeException e) {
        // doesn't need to be empty to crash
      } finally {
        // doesn't need to be empty to crash
      }
      System.out.println("Bye");
    }
  }

  public void testTryCatchFinallyNoEmpty() {
    try {
      System.out.println("Hello");
    } finally {
      try {
        throw new RuntimeException();
      } catch (RuntimeException e) {
        System.out.println("catch");
      } finally {
        System.out.println("fin");
      }
      System.out.println("Bye");
    }
  }
}
