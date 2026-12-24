package pkg;

// Found by fuzzing.
public class TestCodeAfterSwitchInDefault {
  public void testIntSwitch() {
    String s;
    switch (0) {
      case 1:
        synchronized (this) {
        }
        s = "";
    }
    s = "";
    synchronized (this) {
    }
  }

  public void testPatternSwitch() {
    int x;
    switch (new Object()) {
      case Double d:
        x = 0;
        switch (15) {
          default:
        }
      default:
    }
    try {
      System.out.println("Bye");
    } catch (Exception e) {
    }
    x = 0;
  }
}
