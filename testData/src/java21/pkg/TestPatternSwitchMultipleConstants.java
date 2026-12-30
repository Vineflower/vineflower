package pkg;

public class TestPatternSwitchMultipleConstants {
  sealed interface I {}
  enum E implements I { A, B }
  record R() implements I {}

  public int test(I i) {
    switch (i) {
      case E.A, E.B:
        return 1;
      case R r:
        return 2;
    }
  }
}
