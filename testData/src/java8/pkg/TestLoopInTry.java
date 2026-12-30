package pkg;

import java.util.Iterator;
import java.util.Random;

public class TestLoopInTry {
  public void testDoWhile(Iterator<String> it) {
    try {
      do {
        System.out.println(it.next());
      } while (it.hasNext());
    } catch (IllegalStateException e) {
      System.out.println("catch");
    }
  }

  public void testWhileInEndlessLoop(Random rnd) {
    while (true) {
      try {
        while (rnd.nextBoolean()) {
        }
      } catch (Exception e) {
        System.out.println("catch");
      }
      System.out.println("loop");
    }
  }
}
