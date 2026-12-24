package pkg;

import java.util.Scanner;

// Found by fuzzing.
public class TestSwitchStatementAsExpression {
  public void testCompoundAssignment() {
    int x = 1;
    synchronized (this) {
      switch (0) {
        case 1:
          break;
        case 2:
          x *= 3;
      }
      x -= 1;
    }
    System.out.println("Bye");
  }

  public void testDecrement() {
    int x = 0;
    synchronized (this) {
      switch (10000) {
        default:
          String s = "";
        case 2:
          x--;
      }
    }
    System.out.println("Bye");
  }

  public void testInCatch() {
    int i = 0;
    try {
      System.out.println("Hi");
    } catch (Exception e) {
      switch (0) {
        case 1:
          i += 0;
        case -42:
      }
      System.out.println(e);
    }
  }

  public void testPatternSwitch() {
    float f;
    switch (new Object()) {
      case Character c:
        break;
      default:
        f = 35.88F;
    }
  }
}
