package edu.lab.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidatorTest {
    private final Registration reg = new Registration();

    @Test
    void rejectsNullName() {
        assertThrows(IllegalArgumentException.class, () -> reg.register(null, "20", "sara@example.com"));
    }

    @Test
    void rejectsBlankName() {
        assertThrows(IllegalArgumentException.class, () -> reg.register("   ", "20", "sara@example.com"));
    }

    @Test
    void rejectsShortAndLongName() {
        assertThrows(IllegalArgumentException.class, () -> reg.register("A", "20", "sara@example.com"));
        assertThrows(IllegalArgumentException.class, () -> reg.register("A".repeat(51), "20", "sara@example.com"));
    }

    @Test
    void rejectsNonNumericAge() {
        assertThrows(IllegalArgumentException.class, () -> reg.register("Sara", "twenty", "sara@example.com"));
    }

    @Test
    void testsAgeBoundaries() {
        assertThrows(IllegalArgumentException.class, () -> reg.register("Sara", "-1", "sara@example.com"));
        assertEquals("SARA (0) <sara@example.com>", reg.register("Sara", "0", "sara@example.com"));
        assertEquals("SARA (120) <sara@example.com>", reg.register("Sara", "120", "sara@example.com"));
        assertThrows(IllegalArgumentException.class, () -> reg.register("Sara", "121", "sara@example.com"));
    }

    @Test
    void rejectsInvalidEmail() {
        assertThrows(IllegalArgumentException.class, () -> reg.register("Sara", "20", "abc"));
    }

    @Test
    void acceptsValidRegistration() {
        assertEquals("SARA (20) <sara@example.com>", reg.register("Sara", "20", "sara@example.com"));
    }
}