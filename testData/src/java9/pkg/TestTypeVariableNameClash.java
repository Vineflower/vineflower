package pkg;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class TestTypeVariableNameClash {
  public <T> void testMethod(T t, Predicate<String> p) {
    List<String> l = new ArrayList<>(List.of("x"));
    l.add(p.test(l.get(0)) ? "a" : "b");
  }

  static class Pair<T> {
    Pair(T a, T b) {
    }

    static void testStatic() {
      Pair<Pair<Integer>> p = new Pair<Pair<Integer>>(new Pair<>(1, 2), new Pair<>(3, 4));
      throw new IllegalStateException();
    }
  }
}
