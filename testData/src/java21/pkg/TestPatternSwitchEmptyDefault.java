package pkg;

// Found by fuzzing.
public class TestPatternSwitchEmptyDefault {
  public void test() {
    switch (new Object()) {
      default:
    }
  }
}
