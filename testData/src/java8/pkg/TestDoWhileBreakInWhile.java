package pkg;

public class TestDoWhileBreakInWhile {
  public void test(boolean a, boolean b, boolean c) {
    while (a) {
      do {
        System.out.println("before");
        if (b) {
          break;
        }
        System.out.println("after");
      } while (c);
    }
  }
}
