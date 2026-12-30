package pkg;

public class TestBoxedComparison {
  public boolean testUnboxLeft(Integer x, Integer y) {
    return (int) x == y;
  }

  public boolean testUnboxRight(Integer x, Integer y) {
    return x == (int) y;
  }
}
