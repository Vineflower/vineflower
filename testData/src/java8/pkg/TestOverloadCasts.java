package pkg;

import java.util.List;

public class TestOverloadCasts {
  public void testBoxedOrLong() {
    boxedOrLong(Integer.valueOf(0));
  }

  public void testIntegerOrNumber() {
    integerOrNumber((Number) 5);
  }

  public void testListRemove(List<Integer> list, boolean b) {
    list.remove(b ? Integer.valueOf(1) : list.get(0));
  }

  public void testWidening(int i) {
    System.out.println((float) (byte) i);
  }

  public void testUnboxedTernary(boolean b) {
    System.out.println((char) (b ? id('x') : 'a'));
  }

  public void testTypeArgument() {
    arrayOrObject(TestOverloadCasts.<Object>id(null));
  }

  private void boxedOrLong(long a) {
  }

  private void boxedOrLong(Integer a) {
  }

  private void integerOrNumber(Integer a) {
  }

  private void integerOrNumber(Number a) {
  }

  private void arrayOrObject(char[] a) {
  }

  private void arrayOrObject(Object a) {
  }

  private static <T> T id(T t) {
    return t;
  }
}
