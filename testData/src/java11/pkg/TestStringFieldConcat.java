package pkg;

public class TestStringFieldConcat {
  static String staticField;
  String field;

  public void testStaticField(Float f) {
    System.out.println(staticField + f++);
  }

  public void testField(Float f) {
    System.out.println(field + f++);
  }
}
