import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class QuadraticMetamorphicTest {

    //  MR1: scaling by k = 2 leaves the roots alone 

    @Test @DisplayName("MR1-a seed (1,5,6) -> follow-up (2,10,12)")
    void mr1_a() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, 5, 6), QuadraticOutput.solve(2, 10, 12));
    }

    @Test @DisplayName("MR1-b seed (1,-5,6) -> follow-up (2,-10,12)")
    void mr1_b() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, -5, 6), QuadraticOutput.solve(2, -10, 12));
    }

    @Test @DisplayName("MR1-c seed (1,4,4) -> follow-up (2,8,8)")
    void mr1_c() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, 4, 4), QuadraticOutput.solve(2, 8, 8));
    }

    @Test @DisplayName("MR1-d seed (1,2,5) -> follow-up (2,4,10)")
    void mr1_d() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, 2, 5), QuadraticOutput.solve(2, 4, 10));
    }

    @Test @DisplayName("MR1-e seed (1,0,4) -> follow-up (2,0,8)")
    void mr1_e() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, 0, 4), QuadraticOutput.solve(2, 0, 8));
    }

    @Test @DisplayName("MR1-f seed (2000,600,40) -> follow-up (4000,1200,80)")
    void mr1_f() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(2000, 600, 40), QuadraticOutput.solve(4000, 1200, 80));
    }

    // MR2: negating every coefficient leaves the roots alone 

    @Test @DisplayName("MR2-a seed (1,5,6) -> follow-up (-1,-5,-6)")
    void mr2_a() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, 5, 6), QuadraticOutput.solve(-1, -5, -6));
    }

    @Test @DisplayName("MR2-b seed (1,-5,6) -> follow-up (-1,5,-6)")
    void mr2_b() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, -5, 6), QuadraticOutput.solve(-1, 5, -6));
    }

    @Test @DisplayName("MR2-c seed (1,4,4) -> follow-up (-1,-4,-4)")
    void mr2_c() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(1, 4, 4), QuadraticOutput.solve(-1, -4, -4));
    }

    @Test @DisplayName("MR2-f seed (2000,600,40) -> follow-up (-2000,-600,-40)")
    void mr2_f() throws NotEnoughPrecisionException {
        assertEquals(QuadraticOutput.solve(2000, 600, 40), QuadraticOutput.solve(-2000, -600, -40));
    }

    // MR3: negating b negates both roots 

    @Test @DisplayName("MR3-a seed (1,5,6) prints -3 and -2 -> follow-up (1,-5,6) prints 3 and 2")
    void mr3_a() throws NotEnoughPrecisionException {
        assertEquals("x1 = 3\nx2 = 2", QuadraticOutput.solve(1, -5, 6));
    }

    @Test @DisplayName("MR3-b seed (1,-5,6) prints 3 and 2 -> follow-up (1,5,6) prints -3 and -2")
    void mr3_b() throws NotEnoughPrecisionException {
        assertEquals("x1 = -3\nx2 = -2", QuadraticOutput.solve(1, 5, 6));
    }

    @Test @DisplayName("MR3-c seed (1,4,4) prints -2 -> follow-up (1,-4,4) prints 2")
    void mr3_c() throws NotEnoughPrecisionException {
        assertEquals("x1 = 2", QuadraticOutput.solve(1, -4, 4));
    }

    @Test @DisplayName("MR3-d seed (2000,600,40) prints -0.2 and -0.1 -> follow-up (2000,-600,40) prints 0.2 and 0.1")
    void mr3_d() throws NotEnoughPrecisionException {
        assertEquals("x1 = 0.2\nx2 = 0.1", QuadraticOutput.solve(2000, -600, 40));
    }
}