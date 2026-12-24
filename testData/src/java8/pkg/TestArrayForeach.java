package pkg;

public class TestArrayForeach {
  public void test1() {
    int[] array = new int[]{1, 2, 3, 4};
    for (int i : array) {
      System.out.println(i);
    }
  }

  public void test2() {
    int[] array = new int[]{1, 2, 3, 4};
    for (int i : array) {
      throw new IllegalStateException();
    }
  }

  public void test3() {
    int[] array = new int[]{1, 2, 3, 4};
    for (int i : array) {
      while (true);
    }
  }
}
