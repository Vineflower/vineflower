package pkg;

import java.util.function.Supplier;

public class TestBoxedParentheses {
  Integer field;

  public void testConcat(String s, int x) {
    System.out.println(s + Integer.valueOf(x + 3));
  }

  public void testDecrement() {
    if (--field > 3) {
      System.out.println(field);
    }
  }

  public void testMethodReference(Integer x) {
    Supplier<String> s = ((Integer) (x + 1))::toString;
  }
}
