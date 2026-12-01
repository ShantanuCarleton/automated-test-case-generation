import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class QuadraticCategoryPartitionFaultTest {
    @Test
    @DisplayName("F8 `c` very small")
    void f8_c_very_small() throws NotEnoughPrecisionException {
        assertEquals("x1 = -0.002\nx2 = -0.001", QuadraticOutput.solve(1, 0.003, 0.000002));
    }

    @Test
    @DisplayName("F12 `c` zero")
    void f12_c_zero() throws NotEnoughPrecisionException {
        assertEquals("x1 = -5\nx2 = 0", QuadraticOutput.solve(1, 5, 0));
    }
}
