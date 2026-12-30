package pkg;

public record TestRecordCompactConstructorAssignment(String s, int i) {
  public TestRecordCompactConstructorAssignment {
    s = "copy";
    i = 7;
  }
}
