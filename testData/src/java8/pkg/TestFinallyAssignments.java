package pkg;

public class TestFinallyAssignments {
  public int testIncrementBeforeReturn(int i) {
    try {
      i++;
      return i;
    } finally {
      System.out.println(i);
    }
  }

  public void testAssignedInFinally(int k) {
    String s;
    try {
      System.out.println("try");
    } finally {
      s = "";
    }
    while (s.length() < k) {
      s = s + "a";
    }
    System.out.println(s);
  }
}
