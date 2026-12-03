import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class QuadraticPairwiseFaultTest {

    @Test
    @DisplayName("P2 a+ b zero c zero: the only root is zero")
    void p2() throws NotEnoughPrecisionException {
        assertEquals("x1 = 0", QuadraticOutput.solve(1, 0, 0));
    }

    @Test
    @DisplayName("P3 a negative with complex roots prints the signs wrongly")
    void p3() throws NotEnoughPrecisionException {
        assertEquals("x1 = 1 + 2i\nx2 = 1 - 2i", QuadraticOutput.solve(-1, 2, -5));
    }

    @Test
    @DisplayName("P4 a- b- c zero: roots are -5 and 0")
    void p4() throws NotEnoughPrecisionException {
        assertEquals("x1 = -5\nx2 = 0", QuadraticOutput.solve(-1, -5, 0));
    }

    @Test
    @DisplayName("P10 a+ b+ c zero: roots are -5 and 0")
    void p10() throws NotEnoughPrecisionException {
        assertEquals("x1 = -5\nx2 = 0", QuadraticOutput.solve(1, 5, 0));
    }
}