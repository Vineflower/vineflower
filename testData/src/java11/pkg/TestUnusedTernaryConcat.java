package pkg;

import java.util.Random;

// Found by fuzzing.
public class TestUnusedTernaryConcat {
  public void testConcat(Random rnd) {
    String s = rnd.nextLong() > 0L ? "" : "" + rnd.nextLong();
  }
}
