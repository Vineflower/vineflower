package pkg;

import java.util.Random;

// Found by fuzzing.
public class TestWhileAfterStringSwitch {
  // minimized?
  public void test(Random rng, Object x) {
    switch ("hello") {
      case "a":
      case "b":
    }
    Object o = x;
    while (rng.nextBoolean()) {
    }
    switch (0) {
      case 0:
        if (o == null) {
        }
    }
  }
}