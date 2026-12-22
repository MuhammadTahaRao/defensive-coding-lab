package edu.lab.capstone;

public class InvalidRecordException extends Exception {
    private final int lineNumber;
    private final String field;

    public InvalidRecordException(int lineNumber, String field, String message) {
        super(String.format("Line %d [%s]: %s", lineNumber, field, message));
        this.lineNumber = lineNumber;
        this.field = field;
    }

    public int getLineNumber() { return lineNumber; }
    public String getField() { return field; }
}