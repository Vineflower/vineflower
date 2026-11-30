package pkg;

// Found by fuzzing.
public class TestBreakAfterFinallyContinue {
  public void test() {
    while(true) {
      switch (0) {
        case 1:
          try {
            throw new NullPointerException();
          } catch (NullPointerException e) {
          } catch (RuntimeException e) {
          } finally {
            continue;
          }
        case 2:
          System.out.println("b");
      }
    }
  }
}
