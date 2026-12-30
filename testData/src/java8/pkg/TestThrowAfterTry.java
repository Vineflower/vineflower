package pkg;

public class TestThrowAfterTry {
  public void testTryCatchFinally() {
    try {
      System.out.println("try");
    } catch (RuntimeException e) {
      System.out.println("catch");
      return;
    } finally {
      System.out.println("finally");
    }
    throw new IllegalStateException();
  }

  public void testBreakInTry() {
    for (int i = 0; ; i--) {
      try {
        System.out.println("try");
        break;
      } catch (RuntimeException e) {
      }
    }
    throw new IllegalStateException();
  }
}
