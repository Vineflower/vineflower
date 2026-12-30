package pkg;

public class TestSwitchNullEmptyMultiLabel {
  enum E { A, B, C }

  public void test(E e) {
    switch (e) {
      case null:
        System.out.println("null");
        break;
      case A:
        System.out.println("a");
        break;
      case B, C:
        break;
    }
  }
}
