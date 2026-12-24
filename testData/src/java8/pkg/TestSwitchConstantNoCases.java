package pkg;

// Found by fuzzing
public class TestSwitchConstantNoCases {
  public void test() {
    switch (0) {
      default:
    }
  }
}
