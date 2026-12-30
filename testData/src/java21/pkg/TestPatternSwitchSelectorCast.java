package pkg;

public class TestPatternSwitchSelectorCast {
  sealed interface I {}
  enum E1 implements I { A, B }
  enum E2 implements I { A }
  record R1(int i) implements I {}
  record R2(int i) implements I {}

  public void testEnum(E1 e) {
    switch ((I) e) {
      case E2.A:
        System.out.println("E2");
        break;
      default:
        System.out.println("other");
    }
  }

  public void testRecord() {
    switch ((I) new R1(1)) {
      case R2 r:
        System.out.println("R2" + r);
        break;
      case I i:
        System.out.println(i);
    }
  }

  public void testPrimitive(int x) {
    switch ((Object) x) {
      case Integer i when i > 3:
        System.out.println("big");
        break;
      case String s:
        System.out.println(s);
        break;
      default:
        System.out.println("other");
    }
  }
}
