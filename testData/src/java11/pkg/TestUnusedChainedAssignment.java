package pkg;

import java.util.function.IntSupplier;

public class TestUnusedChainedAssignment {
  public void testConcat(String s) {
    String t = s += 0;
  }

  public void testLambda() {
    IntSupplier a, b;
    a = b = () -> 0;
  }
}
