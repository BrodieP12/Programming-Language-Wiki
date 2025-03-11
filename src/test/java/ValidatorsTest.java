import org.example.shared.Validators;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ValidatorsTest {

    @Test
    void isANumber() {
    }

    @Test
    void isValidEmail() {
        assertTrue(Validators.isValidEmail("a@b.com"));
        assertTrue(Validators.isValidEmail("marc.hauschildt@kirkwood.edu"));
        assertFalse(Validators.isValidEmail("a@b"));
        assertFalse(Validators.isValidEmail("marc.hauschildt@kirkwood"));
        assertFalse(Validators.isValidEmail(""));
        assertFalse(Validators.isValidEmail("a"));
        assertFalse(Validators.isValidEmail("@kirkwood.edu"));
    }

    @Test
    void isValidPhone() {
        assertTrue(Validators.isValidPhone("1234567890"));
        assertTrue(Validators.isValidPhone("(123)4567890"));
        assertTrue(Validators.isValidPhone("(123)-456-7890"));
        assertTrue(Validators.isValidPhone("123-456-7890"));
        assertTrue(Validators.isValidPhone("123.456.7890"));
        assertTrue(Validators.isValidPhone("123 456 7890"));
        assertFalse(Validators.isValidPhone("12345678"));
        assertFalse(Validators.isValidPhone("(123)-45-67890"));
        assertFalse(Validators.isValidPhone("123--456--7890"));
        assertFalse(Validators.isValidPhone("+1 (123) 456-7890"));
        assertFalse(Validators.isValidPhone("123.4567.890"));
        assertFalse(Validators.isValidPhone("abc-123-4567"));
    }
}