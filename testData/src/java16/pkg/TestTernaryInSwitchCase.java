package pkg;

public class TestTernaryInSwitchCase {
  public void testBoolean(int i, boolean a, boolean b, boolean c) {
    switch (i) {
      case 2:
        if (a && b ? c : i > 5) {
          return;
        }
      case 1:
    }
    System.out.println("after");
  }

  public void testPattern(int i, Object o, boolean a, boolean b) {
    switch (i) {
      case 2:
        if (o instanceof Long l && a ? b : i > 5) {
          return;
        }
      case 1:
    }
    System.out.println("after");
  }
}
