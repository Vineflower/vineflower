package pkg;

public class TestSelfAssignment {
  static int staticField;
  int field;

  public void testStaticField() {
    staticField = staticField;
    ++staticField;
  }

  public void testField() {
    field = field;
    ++field;
  }

  public void testParameter(Number n) {
    n = (short) 0;
    accept(n = n);
    accept(n);
  }

  private void accept(Number n) {
  }
}
