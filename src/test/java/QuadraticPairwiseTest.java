import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class QuadraticPairwiseTest {

    @Test
    @DisplayName("P1 a+ b+ c+ with a positive discriminant")
    void p1() throws NotEnoughPrecisionException {
        assertEquals("x1 = -3\nx2 = -2", QuadraticOutput.solve(1, 5, 6));
    }

    @Test
    @DisplayName("P5 a+ b- c+ with a negative discriminant")
    void p5() throws NotEnoughPrecisionException {
        assertEquals("x1 = 1 + 2i\nx2 = 1 - 2i", QuadraticOutput.solve(1, -2, 5));
    }

    @Test
    @DisplayName("P6 a+ b zero c- with a positive discriminant")
    void p6() throws NotEnoughPrecisionException {
        assertEquals("x1 = 2\nx2 = -2", QuadraticOutput.solve(1, 0, -4));
    }

    @Test
    @DisplayName("P7 a- b- c- with a zero discriminant")
    void p7() throws NotEnoughPrecisionException {
        assertEquals("x1 = -3", QuadraticOutput.solve(-1, -6, -9));
    }

    @Test
    @DisplayName("P8 a- b zero c+ with a positive discriminant")
    void p8() throws NotEnoughPrecisionException {
        assertEquals("x1 = -2\nx2 = 2", QuadraticOutput.solve(-1, 0, 4));
    }

    @Test
    @DisplayName("P9 a+ b+ c+ with a zero discriminant")
    void p9() throws NotEnoughPrecisionException {
        assertEquals("x1 = -2", QuadraticOutput.solve(1, 4, 4));
    }

    @Test
    @DisplayName("P11 a+ b zero c+ with a negative discriminant")
    void p11() throws NotEnoughPrecisionException {
        assertEquals("x1 = 2i\nx2 = -2i", QuadraticOutput.solve(1, 0, 4));
    }
}