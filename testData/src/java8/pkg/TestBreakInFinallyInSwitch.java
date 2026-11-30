package pkg;


// Found by fuzzing.
public class TestBreakInFinallyInSwitch {
  public void testTryWithResources() {
    switch (0) {
      case 1:
        try {
          System.out.println("Hi");
        } finally {
          if (this == null) {
            break;
          }
        }
      case 2:
        return;
    }
  }
}
