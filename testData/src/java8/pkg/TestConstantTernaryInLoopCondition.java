package pkg;

import java.util.Random;

public class TestConstantTernaryInLoopCondition {
  public void testOrCondition(Random rnd) {
    while ((0.0 <= 60.04 || 0 < rnd.nextInt() ? 0L : 983L) == -2) {
    }
  }

  public void testConstantCondition(Random rnd) {
    while (!((true ? 0 : rnd.nextInt()) < 10879)) {
    }
  }
}
