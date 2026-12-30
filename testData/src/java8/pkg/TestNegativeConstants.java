package pkg;

public class TestNegativeConstants {
  public void testNegatedAssignment() {
    int v;
    int x = -(v = -5);
    System.out.println(x + v);
  }

  public void testBoxingCast() {
    accept(-42.8, (Object) null);
  }

  private void accept(Double a, String b) {
  }

  private <T> void accept(T a, Object b) {
  }
}
