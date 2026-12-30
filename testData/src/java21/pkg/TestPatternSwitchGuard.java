package pkg;

public class TestPatternSwitchGuard {
  public void testStatement(Object o) {
    switch (o) {
      case Float f when f > 0 -> System.out.println(f);
      default -> {
      }
    }
  }

  public void testAlwaysFalse(Object o, boolean b) {
    switch (o) {
      case Float f when b ? false : false:
      default:
    }
  }
}
