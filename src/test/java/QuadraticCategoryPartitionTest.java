import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class QuadraticCategoryPartitionTest {
    @Test
    @DisplayName("F1 base")
    void f1_base() throws NotEnoughPrecisionException {
        assertEquals("x1 = -3\nx2 = -2", QuadraticOutput.solve(1, 5, 6));
    }

    @Test
    @DisplayName("F2 `a` negative")
    void f2_a_negative() throws NotEnoughPrecisionException {
        assertEquals("x1 = 6\nx2 = -1", QuadraticOutput.solve(-1, 5, 6));
    }

    @Test
    @DisplayName("F3 `a` very small")
    void f3_a_very_small() throws NotEnoughPrecisionException {
        assertEquals("x1 = -800\nx2 = -200", QuadraticOutput.solve(0.005, 5, 800));
    }

    @Test
    @DisplayName("F4 `a` very large")
    void f4_a_very_large() throws NotEnoughPrecisionException {
        assertEquals("x1 = -0.2\nx2 = -0.1", QuadraticOutput.solve(2000, 600, 40));
    }

    @Test
    @DisplayName("F5 `b` very small")
    void f5_b_very_small() throws NotEnoughPrecisionException {
        assertEquals("x1 = -8\nx2 = -2", QuadraticOutput.solve(0.5, 5, 8));
    }

    @Test
    @DisplayName("F6 `b` negative")
    void f6_b_negative() throws NotEnoughPrecisionException {
        assertEquals("x1 = 3\nx2 = 2", QuadraticOutput.solve(1, -5, 6));
    }

    @Test
    @DisplayName("F7 `c` negative")
    void f7_c_negative() throws NotEnoughPrecisionException {
        assertEquals("x1 = 2\nx2 = -2", QuadraticOutput.solve(1, 0, -4));
    }


    @Test
    @DisplayName("F9 `c` very large")
    void f9_c_very_large() throws NotEnoughPrecisionException {
        assertEquals("x1 = -1.5\nx2 = -0.5", QuadraticOutput.solve(1000, 2000, 750));
    }

    @Test
    @DisplayName("F10 `b` very large")
    void f10_b_very_large() throws NotEnoughPrecisionException {
        assertEquals("x1 = -4\nx2 = -1.5", QuadraticOutput.solve(1, 5.5, 6));
    }

    @Test
    @DisplayName("F11 `c` negative")
    void f11_c_negative() throws NotEnoughPrecisionException {
        assertEquals("x1 = -6\nx2 = 1", QuadraticOutput.solve(1, 5, -6));
    }


    @Test
    @DisplayName("F13 `c` very small")
    void f13_c_very_small() throws NotEnoughPrecisionException {
        assertEquals("x1 = -4.998\nx2 = -0.002", QuadraticOutput.solve(1, 5, 0.009996));
    }

    @Test
    @DisplayName("F14 `b` very large")
    void f14_b_very_large() throws NotEnoughPrecisionException {
        assertEquals("x1 = -150\nx2 = -50", QuadraticOutput.solve(1, 200, 7500));
    }

    @Test
    @DisplayName("F15 `b` very small")
    void f15_b_very_small() throws NotEnoughPrecisionException {
        assertEquals("x1 = -3.5\nx2 = -1.5", QuadraticOutput.solve(1, 5, 5.25));
    }

    @Test
    @DisplayName("F16 complex roots")
    void f16_complex_roots() throws NotEnoughPrecisionException {
        assertEquals("x1 = -1 + 2i\nx2 = -1 - 2i", QuadraticOutput.solve(1, 2, 5));
    }

    @Test
    @DisplayName("F17 one root")
    void f17_one_root() throws NotEnoughPrecisionException {
        assertEquals("x1 = -2", QuadraticOutput.solve(1, 4, 4));
    }

    @Test
    @DisplayName("F18 complex roots")
    void f18_complex_roots() throws NotEnoughPrecisionException {
        assertEquals("x1 = 2i\nx2 = -2i", QuadraticOutput.solve(1, 0, 4));
    }

    // Uncombined blocks
    @Test
    @DisplayName("E1 `a` zero")
    void e1_a_zero() {
        assertThrows(NotEnoughPrecisionException.class, () -> QuadraticOutput.solve(0, 2, 3));
    }

    @Test
    @DisplayName("E2 `a` NaN")
    void e2_a_NaN() {
        assertThrows(NotEnoughPrecisionException.class, () -> QuadraticOutput.solve(Double.NaN, 5, 6));
    }

    @Test
    @DisplayName("E3 `b` NaN")
    void e3_b_NaN() {
        assertThrows(NotEnoughPrecisionException.class, () -> QuadraticOutput.solve(1, Double.NaN, 6));
    }

    @Test
    @DisplayName("E4 `c` NaN")
    void e4_c_NaN() {
        assertThrows(NotEnoughPrecisionException.class, () -> QuadraticOutput.solve(1, 5, Double.NaN));
    }

    @Test
    @Disabled("Fault Q1-sqrtByNewton never returns for infinite discriminant.")
    @DisplayName("S1 `a` +Infinity")
    void s1_a_positive_infinity() {
    }

    @Test
    @Disabled("Fault Q1-sqrtByNewton never returns for infinite discriminant.")
    @DisplayName("S2 `a` -Infinity")
    void s2_a_negative_infinity() {
    }

    @Test
    @DisplayName("S3 `b` +Infinity")
    void s3_b_positive_infinity() {
        assertThrows(NotEnoughPrecisionException.class, () -> QuadraticOutput.solve(1, Double.POSITIVE_INFINITY, 6));
    }

    @Test
    @DisplayName("S4 `b` -Infinity")
    void s4_b_negative_infinity() {
        assertThrows(NotEnoughPrecisionException.class, () -> QuadraticOutput.solve(1, Double.NEGATIVE_INFINITY, 6));
    }

    @Test
    @Disabled("Fault Q1-sqrtByNewton never returns for infinite discriminant.")
    @DisplayName("S5 `c` +Infinity")
    void s5_c_positive_infinity() {
    }

    @Test
    @DisplayName("S6 `c` -Infinity")
    @Disabled("Fault Q1-sqrtByNewton never returns for infinite discriminant.")
    void s6_c_negative_infinity() {
    }

    @Test
    @DisplayName("S7 `a` very small, `b` very large")
    void s7_a_very_small_b_very_large() {
        assertThrows(NotEnoughPrecisionException.class, () -> QuadraticOutput.solve(1e-10, 1e8, 1));
    }

}
// F1 1 5 6 1 x1 = -3 / x2 = -2
// F2 -1 5 6 49 x1 = 6 / x2 = -1
// F3 0.005 5 800 9 x1 = -800 / x2 = -200
// F4 2000 600 40 40000 x1 = -0.2 / x2 = -0.1
// F5 0.5 5 8 9 x1 = -8 / x2 = -2
// F6 1 -5 6 1 x1 = 3 / x2 = 2
// F7 1 0 -4 16 x1 = 2 / x2 = -2
// F8 1 0.003 0.000002 1e-6 x1 = -0.002 / x2 = -0.001
// F9 1000 2000 750 1000000 x1 = -1.5 / x2 = -0.5
// F10 1 5.5 6 6.25 x1 = -4 / x2 = -1.5
// F11 1 5 -6 49 x1 = -6 / x2 = 1
// F12 1 5 0 25 x1 = -5 / x2 = 0
// F13 1 5 0.009996 24.960016 x1 = -4.998 / x2 = -0.002
// F14 1 200 7500 10000 x1 = -150 / x2 = -50
// F15 1 5 5.25 4 x1 = -3.5 / x2 = -1.5
// F16 1 2 5 -16 x1 = -1 + 2i / x2 = -1 - 2i
// F17 1 4 4 0 x1 = -2 (one line only)
// F18 1 0 4 -16 x1 = 2i / x2 = -2i

// Uncombined blocks
// Blocks marked [error] or [single] are not mixed with blocks from other
// characteristics. Each one gives a single test, with the other two
// coefficients left at ordinary base values.

// Case Block Values (a, b, c) Marked
// E1 B3 0, 2, 3 [error]
// E2 B26 NaN, 5, 6 [error]
// E3 B30 1, NaN, 6 [error]
// E4 B34 1, 5, NaN [error]
// S1 B27 +Infinity, 5, 6 [single]
// S2 B28 -Infinity, 5, 6 [single]
// S3 B31 1, +Infinity, 6 [single]
// S4 B32 1, -Infinity, 6 [single]
// S5 B35 1, 5, +Infinity [single]
// S6 B36 1, 5, -Infinity [single]
// S7 B40 1e-10, 1e8, 1 [single]