package id.ac.uniska.pbo2.siperpus.util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class ValidatorTest {
    @Test void npmHarusSepuluhDigit() {
        assertTrue(Validator.npmValid("2410010099"));
        assertFalse(Validator.npmValid("123"));
    }
    @Test void stokHarusAngka() {
        assertTrue(Validator.stokValid("3"));
        assertFalse(Validator.stokValid("-1"));
    }
}
