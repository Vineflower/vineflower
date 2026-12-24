package pkg;

import java.util.Scanner;

// Found by fuzzing.
public class TestCodeMovedOutOfScope {
  public void testForEachInTryWithResources() {
    char c = 'a';
    String[] arr = new String[2];
    try (Scanner scanner = new Scanner("abc")) {
      for (String inner : arr) {
        switch ("0") {
          case "a":
            break;
          default:
            c++;
          case "b":
            System.out.println(inner);
            return;
        }
      }
      synchronized (this) {
      }
    } catch (Exception e) {
    }
  }

  public void testCatchParameter() {
    switch ("") {
      case "a":
        throw new ArithmeticException();
      case "b":
        try (Scanner scanner = new Scanner("abc")) {
        } catch (Exception e) {
          switch (10000) {
            case 67:
              System.out.println(e);
            case 37:
              switch ("") {
                case "c":
                  System.out.println(e);
              }
            case 485:
              return;
          }
        }
      case "d":
        System.out.println(0.0);
    }
  }
}
