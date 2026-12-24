package pkg;

// Found by fuzzing.
public class TestWideTernaryPreIncrement {
  public void test() {
    long a = 1L;
    long b = (++a >= 0L ? a : 0L) >>> 0;
  }
}
