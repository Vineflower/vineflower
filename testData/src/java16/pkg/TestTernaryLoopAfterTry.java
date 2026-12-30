package pkg;

import java.util.Scanner;

public class TestTernaryLoopAfterTry {
  public Object test(Object o, boolean b) {
    try (Scanner scanner = new Scanner("abc")) {
      return o;
    } catch (RuntimeException e) {
    } finally {
      synchronized (this) {
      }
    }
    while (!(o == null ? false : b)) {
      continue;
    }
    throw new IllegalArgumentException();
  }
}
