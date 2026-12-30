package pkg;

import java.util.function.LongSupplier;

public class TestLambdaRenamedCapture {
  public void testScopedBlock(int k) {
    {
      int n = k;
      System.out.println(n);
    }
    long n = 42;
    LongSupplier s = () -> n;
    System.out.println(s.getAsLong());
  }

  // The variables of the for each aren't resugared and take the names of the variables after it
  public void testForEach(int k) {
    for (int[] x : new int[k][]) {
      break;
    }
    String a = "a";
    String b = "b";
    long n = 42;
    LongSupplier s = () -> n;
    System.out.println(s.getAsLong() + a + b);
  }
}
