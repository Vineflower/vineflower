package pkg;

// Found by fuzzing.
public class TestPatternSwitchBreakMerged {
  public void testStringSwitchAfter() {
    Object o = null;
    switch (o) {
      case Float f:
        switch (o) {
          case Character c:
            break;
          case Byte b:
            return;
          default:
        }
        switch ("default") {
          case "a":
        }
      default:
    }
  }

  public void testLoopAfter() {
    switch (new Object()) {
      case Float f:
        switch (new Object()) {
          case Byte b:
            break;
          case Long l:
            return;
          default:
        }
        for (float g = 126.84F; ; g /= 99.4F) {
        }
      default:
    }
  }
}
