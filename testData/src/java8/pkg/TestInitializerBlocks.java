package pkg;

public class TestInitializerBlocks {
  static int field;

  static class StaticSwitch {
    static {
      switch (field) {
        case 1:
          break;
        case 2:
          throw new UnsupportedOperationException();
      }
    }
  }

  static class StaticThrow {
    static {
      if (true) throw new ClassCastException();
    }
  }

  public void testAnonymousSwitch(int i) {
    new Object() {
      {
        switch (i) {
          case 0:
            System.out.println("zero");
            break;
          case 1:
            throw new UnsupportedOperationException();
        }
      }
    };
  }

  public void testAnonymousThrow() {
    new Object() {
      {
        if (true) throw new ClassCastException();
      }
    };
  }
}
