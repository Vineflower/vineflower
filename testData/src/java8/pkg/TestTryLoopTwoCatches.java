package pkg;

public class TestTryLoopTwoCatches {
  public void test() {
    System.out.println("before");
    while (true) {
      try {
        System.out.println("try");
        return;
      } catch (IllegalStateException e) {
      } catch (RuntimeException e) {
      }
    }
  }
}
