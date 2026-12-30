package pkg;

import java.util.function.IntSupplier;

public class TestCaptureInLoop {
  public void testLambda(IntSupplier supplier) {
    int result;
    while (true) {
      int v = supplier.getAsInt();
      Runnable r = () -> System.out.println(v);
      r.run();
      if (v == 2) {
        result = v;
        break;
      }
    }
    System.out.println(result);
  }

  public int testAnonymousClass(IntSupplier supplier) {
    while (true) {
      int v = supplier.getAsInt();
      IntSupplier s = new IntSupplier() {
        @Override
        public int getAsInt() {
          return v;
        }
      };
      if (s.getAsInt() < 3) {
        continue;
      }
      return v;
    }
  }
}
