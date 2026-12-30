package pkg;

public class TestSynchronizedLoopBreakInCatch {
  public void test(Runnable r, boolean b) {
    while (true) {
      synchronized (this) {
        try {
          r.run();
        } catch (RuntimeException e) {
          if (b) {
            break;
          }
        }
      }
    }
    System.out.println("after");
  }
}
