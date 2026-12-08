import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class QuadraticImprovementTest {

    @Test
    @DisplayName("I1 imaginary part exactly 1, so the coefficient is left out")
    void i1_imaginaryPartIsOne() throws NotEnoughPrecisionException {
        assertEquals("x1 = i\nx2 = -i", QuadraticOutput.solve(1, 0, 1));
    }

    @Test
    @DisplayName("I2 complex roots with a = 2")
    void i2_complexRootsWithLargerA() throws NotEnoughPrecisionException {
        assertEquals("x1 = 1 + 2i\nx2 = 1 - 2i", QuadraticOutput.solve(2, -4, 10));
    }

    //ValidateInput

    @Test
    @DisplayName("V1 a whole number is accepted")
    void v1_wholeNumber() throws NotEnoughPrecisionException {
        assertEquals(5.0, Quadratic.validateInput("5"));
    }

    @Test
    @DisplayName("V2 a decimal is accepted")
    void v2_decimal() throws NotEnoughPrecisionException {
        assertEquals(0.3, Quadratic.validateInput("0.3"));
    }

    @Test
    @DisplayName("V3 a negative number is accepted")
    void v3_negative() throws NotEnoughPrecisionException {
        assertEquals(-12.0, Quadratic.validateInput("-12"));
    }

    @Test
    @DisplayName("V4 e-notation is accepted")
    void v4_eNotation() throws NotEnoughPrecisionException {
        assertEquals(1.0E10, Quadratic.validateInput("1.0E10"));
    }

    @Test
    @DisplayName("V5 text that is not a number is rejected")
    void v5_notANumber() {
        assertThrows(NumberFormatException.class, () -> Quadratic.validateInput("abc"));
    }

    @Test
    @DisplayName("V6 a value too large for a double is rejected")
    void v6_outOfRange() {
        // 1e400 overflows to infinity
        assertThrows(NotEnoughPrecisionException.class, () -> Quadratic.validateInput("1e400"));
    }
}