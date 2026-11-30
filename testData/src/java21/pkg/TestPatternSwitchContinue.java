package pkg;


// Found by fuzzing.
public class TestPatternSwitchContinue {
  public void testWhile(Object x) {
    while (true) {
      switch (x) {
        case Long l:
          switch (x) {
            default:
              continue;
          }
        case Character c:
        default:
      }
    }
  }
}
