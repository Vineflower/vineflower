package pkg;

import java.util.function.BooleanSupplier;

public class TestFailedMethodInAnonymousClass {
  public Runnable test(BooleanSupplier b, Integer a) {
    return new Runnable() {
      @Override
      public void run() {
        // Has to fail to decompile, same assert as TestAsserts.test8
        assert ((b.getAsBoolean() ? false : b.getAsBoolean()) ? a == 0 : b.getAsBoolean()) ? b.getAsBoolean() : a != null;
      }
    };
  }

  public void testOther() {
    System.out.println("other");
  }
}
