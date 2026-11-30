package pkg;

// Found by fuzzing.
public class TestCompoundAssignmentInLoopSwitch {
  // minimized
  public void test(int x) {
    {
      String varConflict = "";
    }
    for (int j = 1; true; j *= 2) {
      j /= 1;
      switch (0) {
        case 1:
          j = 0;
          break;
        case 2:
          continue;
        case 3:
          System.out.println("3");
      }

      System.out.println("loop");
    }
  }
}
