package edu.lab.capstone;

import edu.lab.validation.Validator;

public final class RecordParser {
    private RecordParser() { }

    public static Enrollment parse(String line, int lineNumber) throws InvalidRecordException {
        String[] parts = line.split(",", -1);
        if (parts.length != 5) {
            throw new InvalidRecordException(lineNumber, "row",
                "expected 5 fields but got " + parts.length);
        }

        String studentId = requireNonBlankField(parts[0], "studentId", lineNumber);
        String name = requireNonBlankField(parts[1], "name", lineNumber);

        int age;
        try {
            age = Validator.parseIntInRange(parts[2], 0, 120, "age");
        } catch (IllegalArgumentException e) {
            throw new InvalidRecordException(lineNumber, "age", e.getMessage());
        }

        String email;
        try {
            email = Validator.requireEmail(parts[3], "email");
        } catch (IllegalArgumentException e) {
            throw new InvalidRecordException(lineNumber, "email", e.getMessage());
        }

        String courseCode = requireNonBlankField(parts[4], "courseCode", lineNumber);

        return new Enrollment(studentId, name, age, email, courseCode);
    }

    private static String requireNonBlankField(String value, String field, int lineNumber)
            throws InvalidRecordException {
        try {
            return Validator.requireNonBlank(value, field);
        } catch (IllegalArgumentException e) {
            throw new InvalidRecordException(lineNumber, field, e.getMessage());
        }
    }

    public static String maskEmail(String email) {
        if (email == null || !email.contains("@")) return "***";
        int at = email.indexOf('@');
        return "***" + email.substring(at);
    }
}