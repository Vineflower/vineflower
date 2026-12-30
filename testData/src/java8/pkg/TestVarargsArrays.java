package pkg;

public class TestVarargsArrays {
  public void testEmptyArray(int n) {
    longs(new long[1]);
    longs(new long[n]);
  }

  public void testNarrowing() {
    bytes((byte) 0);
    bytes(new byte[]{1, 2});
  }

  public void testSingleArray() {
    arrays(new Object[3]);
  }

  public void testOverloadWithoutVarargs() {
    fixedOrVarargs(1, new int[][]{});
  }

  public void testOverloadObject() {
    objectOrVarargs(1, new Short[]{0});
  }

  private void longs(long... a) {
  }

  private void bytes(byte... a) {
  }

  private void arrays(Object[]... a) {
  }

  private void fixedOrVarargs(int a) {
  }

  private void fixedOrVarargs(int a, int[]... b) {
  }

  private void objectOrVarargs(int a, Object b) {
  }

  private void objectOrVarargs(int a, Short... b) {
  }
}
