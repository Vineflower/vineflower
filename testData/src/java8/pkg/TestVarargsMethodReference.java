package pkg;

import java.util.function.Function;
import java.util.function.Supplier;

public class TestVarargsMethodReference {
  public void testCall() {
    Function<Object, String> f = self()::format;
  }

  public void testReassigned(TestVarargsMethodReference ref) {
    ref = ref.self();
    Supplier<String> s = ref::format;
  }

  // The method reference throws when ref is null, the lambda only when it's called
  public void testNullCheck(TestVarargsMethodReference ref) {
    Supplier<String> s = ref::format;
  }

  private TestVarargsMethodReference self() {
    return this;
  }

  private String format(Object... args) {
    return "";
  }
}
