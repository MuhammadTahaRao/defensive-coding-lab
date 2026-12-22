package edu.lab.io;

public class SuppressedDemo {
    public static void main(String[] args) {
        System.out.println("--- Case 1: use(true) ---");
        try (NoisyResource a = new NoisyResource("A", true);
             NoisyResource b = new NoisyResource("B", true)) {
            b.use(true);
        } catch (IllegalStateException e) {
            System.out.println("caught: " + e.getMessage());
            for (Throwable t : e.getSuppressed()) {
                System.out.println("suppressed: " + t.getMessage());
            }
        }

        System.out.println("\n--- Case 2: use(false) ---");
        try (NoisyResource a = new NoisyResource("A", true);
             NoisyResource b = new NoisyResource("B", true)) {
            b.use(false);
        } catch (IllegalStateException e) {
            System.out.println("caught: " + e.getMessage());
            for (Throwable t : e.getSuppressed()) {
                System.out.println("suppressed: " + t.getMessage());
            }
        }
    }
}