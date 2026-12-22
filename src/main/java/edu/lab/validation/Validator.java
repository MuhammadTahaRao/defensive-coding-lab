package edu.lab.validation;

import java.util.regex.Pattern;

public final class Validator {
    private static final Pattern EMAIL =
        Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private Validator() { }

    public static String requireNonBlank(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be null or blank");
        }
        return value.trim();
    }

    public static String requireLength(String value, int min, int max, String field) {
        String clean = requireNonBlank(value, field);
        if (clean.length() < min || clean.length() > max) {
            throw new IllegalArgumentException(
                String.format("%s length must be between %d and %d but was %d", field, min, max, clean.length()));
        }
        return clean;
    }

    public static int requireInRange(int value, int min, int max, String field) {
        if (value < min || value > max) {
            throw new IllegalArgumentException(
                String.format("%s must be between %d and %d but was %d", field, min, max, value));
        }
        return value;
    }

    public static int parseIntInRange(String text, int min, int max, String field) {
        String clean = requireNonBlank(text, field);
        final int value;
        try {
            value = Integer.parseInt(clean);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                field + " must be a whole number but was \"" + clean + "\"", e);
        }
        return requireInRange(value, min, max, field);
    }

    public static String requireEmail(String value, String field) {
        String clean = requireNonBlank(value, field);
        if (!EMAIL.matcher(clean).matches()) {
            throw new IllegalArgumentException(field + " is not a valid address: " + clean);
        }
        return clean;
    }
}