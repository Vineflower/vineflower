package pkg;

import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class TestAssertLambda {
  void testAssertInLambda() {
    Runnable r = () -> { assert false; };
    Supplier<String> p = () -> { assert false;  return "Hi";};
    Consumer<String> c1 = (s) -> { assert false: s; };
    Consumer<String> c2 = (s) -> { assert s != null; };
    Function<String, Integer> f = (s) -> { assert false;  return s.length();};
  }

  void testLambdaInAssert() {
    assert ((BooleanSupplier)()->false).getAsBoolean();
  }
}
