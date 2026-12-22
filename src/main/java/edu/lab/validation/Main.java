package edu.lab.validation;

public class Main {
    public static void main(String[] args) {
        Registration reg = new Registration();
        String[][] cases = {
            {null, "20", "sara@example.com"},
            {"Sara", "twenty", "sara@example.com"},
            {"Sara", "-5", "sara@example.com"},
            {"Sara", "20", "abc"},
            {"Sara", "20", "sara@example.com"}
        };

        for (String[] c : cases) {
            try {
                System.out.println("SUCCESS: " + reg.register(c[0], c[1], c[2]));
            } catch (IllegalArgumentException e) {
                System.out.println("REJECTED: " + e.getClass().getSimpleName() + ": " + e.getMessage());
            }
        }
    }
}