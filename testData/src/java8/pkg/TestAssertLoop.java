package pkg;

import java.util.Iterator;

public class TestAssertLoop {
  int ternaryAlwaysFalse(boolean b) {
    while (true) {
      assert b ? false : false : 0;
    }
  }

  int ternaryAlwaysFalseEnd(boolean b) {
    while (true) {
      System.out.println("Before");
      assert b ? false : false : 0;
    }
  }

  int ternaryAlwaysFalseBegin(boolean b) {
    while (true) {
      assert b ? false : false : 0;
      System.out.println("After");
    }
  }

  void endOfLoop(Iterator<String> i) {
    while (i.hasNext()) {
      String s = i.next();
      assert s != null;
    }
  }

  void startOfLoop(Iterator<String> i) {
    do {
      assert i != null;
      String s = i.next();
    } while (i.hasNext());
  }
}
