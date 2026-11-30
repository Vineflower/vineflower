package pkg;

// Found by fuzzing.
public class TestLoopInFinally {
  public void testFor(int x) {
    try {
      System.out.println();
    } finally {
      while (x != 20) {
        System.out.println(x > 0 ? "high": "low");
      }
    }
    long l = 0L;
  }
}
