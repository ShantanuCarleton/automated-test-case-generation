import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;


public class QuadraticConsoleTest {

    @Test
    @DisplayName("C1 a normal session reports both roots and says goodbye")
    void c1_happyPath() {
        String out = QuadraticConsole.run("1", "5", "6", "n");
        assertTrue(out.contains("x1 = -3"), "should report the first root");
        assertTrue(out.contains("x2 = -2"), "should report the second root");
        assertTrue(out.contains("Thank you for using"), "should say goodbye on 'n'");
    }

    @Test
    @DisplayName("C2 a of zero is rejected and the question is asked again")
    void c2_zeroIsRejected() {
        String out = QuadraticConsole.run("0", "1", "5", "6", "n");
        assertTrue(out.contains("'a' cannot be zero!"), "should reject a = 0");
        assertTrue(out.contains("x1 = -3"), "should carry on and solve the next equation");
    }

    @Test
    @DisplayName("C3 text that is not a number is rejected")
    void c3_notANumber() {
        String out = QuadraticConsole.run("abc", "1", "5", "6", "n");
        assertTrue(out.contains("not allowed"), "should reject text that is not a number");
        assertTrue(out.contains("x1 = -3"), "should carry on afterwards");
    }

    @Test
    @DisplayName("C4 a number too large for a double is rejected")
    void c4_outOfRange() {
        String out = QuadraticConsole.run("1e400", "1", "5", "6", "n");
        assertTrue(out.contains("too large or too small"), "should reject a value a double cannot hold");
        assertTrue(out.contains("x1 = -3"), "should carry on afterwards");
    }

    @Test
    @DisplayName("C5 answering y solves a second equation")
    void c5_solvesAgain() {
        String out = QuadraticConsole.run("1", "5", "6", "y", "1", "4", "4", "n");
        assertTrue(out.contains("x1 = -3"), "should report the first equation's roots");
        assertTrue(out.contains("x1 = -2"), "should report the second equation's root");
    }

    @Test
    @DisplayName("C6 an equation the solver gives up on is reported, not crashed on")
    void c6_solverGivesUp() {
        String out = QuadraticConsole.run("1", "5", "0", "n");
        assertTrue(out.contains("Failed to find an accurate solution"),
                "should report that no accurate solution was found");
        assertTrue(out.contains("Thank you for using"), "should still finish the session");
    }

    @Test
@DisplayName("C7 the session asks for each coefficient and offers to repeat")
void c7_conversationStructure() {
    String out = QuadraticConsole.run("1", "5", "6", "n");
    assertTrue(out.contains("Quadratic Equation Solver"),
            "should introduce itself before asking for anything");
    assertTrue(out.contains("ax^2 + bx + c"),
            "should explain the form of equation it solves");
    assertTrue(out.contains("Enter a value for 'a':"), "should prompt for a");
    assertTrue(out.contains("Enter a value for 'b':"), "should prompt for b");
    assertTrue(out.contains("Enter a value for 'c':"), "should prompt for c");
    assertTrue(out.contains("Would you like to try again?"),
            "should offer to solve another equation");
}
}