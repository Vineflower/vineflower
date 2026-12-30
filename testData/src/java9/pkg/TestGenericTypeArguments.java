package pkg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TestGenericTypeArguments {
  public void testForEachNewList() {
    for (Integer i : new ArrayList<Integer>()) {
      System.out.println(i);
    }
  }

  public void testForEachListOf() {
    for (List<Number> l : List.<List<Number>>of(List.of(1))) {
      System.out.println(l);
    }
  }

  public void testNewListInVarargs() {
    List<List<Integer>> l = new ArrayList<>(Arrays.asList(new ArrayList<>()));
    System.out.println(l);
  }

  public void testMixedNumbers() {
    // Without the block, the variable is in the LVT and the type arguments are correct
    {
      List<List<Number>> l = List.of(List.of(1.5F, 2.0), new ArrayList<>());
    }
  }

  public <T> void testTypeVariableFirst(T t) {
    List<Object> l = new ArrayList<>(List.of(t, 0.0));
    System.out.println(l);
  }

  public void testNestedShort() {
    Number n = id(id((short) 0));
    System.out.println(n);
  }

  private static <T> T id(T t) {
    return t;
  }
}
