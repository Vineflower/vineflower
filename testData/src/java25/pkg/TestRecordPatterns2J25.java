package pkg;

public class TestRecordPatterns2J25 {
  record R(int a, String b) {}

  public void test(Object o) {
    switch (o) {
      case R(int a, String b) -> System.out.println(a + b);
      default -> {
      }
    }
  }
}
