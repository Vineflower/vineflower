package pkg;

import java.util.function.IntSupplier;

public class TestMethodReferenceReceiver {
  public void testConcat(String s, String t) {
    IntSupplier l = (s + t)::length;
  }

  public void testTernary(String s, String t, boolean b) {
    IntSupplier l = (b ? s : t)::length;
  }
}
