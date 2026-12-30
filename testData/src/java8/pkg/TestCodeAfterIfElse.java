package pkg;

public class TestCodeAfterIfElse {
  public void test(boolean x, boolean y) {
    if (x) {
      if (y) {
        try {
          System.out.println("try");
        } catch (Exception e) {
          throw new ArithmeticException();
        }
      } else {
        System.out.println("else");
      }
    }
    System.out.println("after");
  }
}
