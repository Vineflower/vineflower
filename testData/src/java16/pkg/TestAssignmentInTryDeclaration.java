package pkg;

import java.lang.annotation.ElementType;
import java.util.Arrays;
import java.util.Scanner;

// Found by fuzzing.
public class TestAssignmentInTryDeclaration {
  // minimized
  public void testTryFinally() {
    {
      String varCollision = "hi";
    }
    float f = 0F;
    try {
      f %= 1F;
    } finally {
      System.out.println("Bye");
    }
    System.out.println(f);
  }

  // minimized
  public void testTryWithResources() {
    int x = 0;
    System.out.println("hi");
    try (Scanner scanner = new Scanner("abc")) {
      x = 1;
    }
    System.out.println(x);
  }
}
