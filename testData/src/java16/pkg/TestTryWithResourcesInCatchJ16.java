package pkg;

import java.util.Scanner;

public class TestTryWithResourcesInCatchJ16 {
  public void test(Runnable r) {
    try {
      r.run();
    } catch (Throwable t) {
      try (Scanner s = new Scanner("x")) {
        System.out.println(s.next());
      }

      System.out.println(t);
    }
  }

  public void testConditional(Runnable r, Scanner scanner) {
    try {
      r.run();
    } catch (Throwable t) {
      if (scanner != null) {
        try (scanner) {
          System.out.println(scanner.next());
        }
      }

      System.out.println(t);
    }
  }
}
