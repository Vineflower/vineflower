package pkg;

public class TestEnumArgumentFromOtherEnum {
  enum First {
    A(3);

    final int value;

    First(int value) {
      this.value = value;
    }
  }

  enum Second {
    A(First.A.value),
    B(2);

    final int value;

    Second(int value) {
      this.value = value;
    }
  }
}
