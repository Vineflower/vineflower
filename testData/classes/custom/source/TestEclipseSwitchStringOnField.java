package pkg;

// Compiled with ecj 3.46.100
public class TestEclipseSwitchStringOnField {
  final Inner inner = new Inner();

  public int test() {
    switch (inner.s) {
      case "hello":
        return 1;
      case "hi":
        return 2;
      default:
        return 3;
    }
  }

  static class Inner {
    String s;
  }
}
