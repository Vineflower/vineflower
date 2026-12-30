package pkg;

public class TestPatternInstanceofInitializerBeforeLoop {
  public void test() {
    Object o = null;
    for (
      float f = o instanceof Long l ? 0F : 0F;
      f <= 10F;
      f += 2F
    ) {
      System.out.println();
    }
  }
}
