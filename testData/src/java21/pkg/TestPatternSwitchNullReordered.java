package pkg;

// Found by fuzzing.
public class TestPatternSwitchNullReordered {
  public void test() {
    switch (0) {
      case 1:
        switch (new Object()) {
          case Integer i:
            break;
          case null:
            for (int x = 0; x < 10; x++);
          default:
        }
    }
  }
}
