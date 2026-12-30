package pkg;

import java.lang.annotation.ElementType;

public class TestSwitchCaseAssignments {
  // minimized
  public void testFallThrough() {
    Object o;
    switch (0) {
      case 1:
        System.out.println();
        o = "hi";
        switch (o) {
          default:
        }
      case 2:
        o = "hello";
        switch (o) {
          default:
        }
    }
  }
}
