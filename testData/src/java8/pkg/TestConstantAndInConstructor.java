package pkg;

public class TestConstantAndInConstructor {
  public TestConstantAndInConstructor(boolean b) {
  }

  public static void test(boolean x) {
    System.out.println(new TestConstantAndInConstructor(x && false));
  }
}
