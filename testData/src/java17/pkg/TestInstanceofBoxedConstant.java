package pkg;


public class TestInstanceofBoxedConstant {
  public void testIfConst() {
    if ((Object) 0 instanceof Long l) {
      System.out.println("Integer == Long");
    }
  }

  public void testLoopConst() {
    while ((Object) 0F instanceof Long) {
      System.out.println("Float == Long");
    }
  }

  public void testAssignConst() {
    boolean b = (Object)0L instanceof Integer i;
  }

  public void testIf(int x) {
    if ((Object) x instanceof Long l) {
      System.out.println("Integer == Long");
    }
  }

  public void testLoop(float x) {
    while ((Object) x instanceof Long) {
      System.out.println("Float == Long");
    }
  }

  public void testAssign(long x) {
    boolean b = (Object)x instanceof Integer i;
  }

  public void testLocalConst() {
    Object o = 0;
    if (o instanceof Float f) {
      System.out.println(f);
    }
  }

  public void testLocalNew() {
    Object o = new StringBuilder();
    if (o instanceof Integer i) {
      System.out.println(i);
    }
  }
}
