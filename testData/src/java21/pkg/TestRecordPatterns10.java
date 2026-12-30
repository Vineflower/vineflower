package pkg;

public class TestRecordPatterns10 {
  record R(String a, String b) {}

  public void testUnusedSecond(Object o) {
    if (o instanceof R(String a, String b)) {
      System.out.println(a);
    }
  }

  public void testUnusedFirst(Object o) {
    if (o instanceof R(String a, String b)) {
      System.out.println(b);
    }
  }
}
