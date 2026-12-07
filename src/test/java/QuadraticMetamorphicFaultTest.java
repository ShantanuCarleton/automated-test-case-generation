import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class QuadraticMetamorphicFaultTest {
        @Test @DisplayName("MR2-d seed (1,2,5) -> follow-up (-1,-2,-5)")
    void mr2_d() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, 2, 5), QuadraticOutput.solve(-1, -2, -5));
    }

    @Test @DisplayName("MR2-e seed (1,0,4) -> follow-up (-1,0,-4)")
    void mr2_e() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, 0, 4), QuadraticOutput.solve(-1, 0, -4));
    }
}
