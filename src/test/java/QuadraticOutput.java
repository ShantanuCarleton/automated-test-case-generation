import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

// AI use: written with Claude (Anthropic); see the AI use statement in the report.
// Test helper, not a test. Quadratic.solveQuadratic prints its roots instead of returning them,
// so this captures System.out and returns the printed text for the test oracles to compare.
// The solver itself is unchanged.
final class QuadraticOutput {

	private QuadraticOutput() {
	}

	// A NotEnoughPrecisionException from the solver is passed on to the caller.
	static String solve(double a, double b, double c) throws NotEnoughPrecisionException {
		PrintStream original = System.out;
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
		try {
			Quadratic.solveQuadratic(a, b, c);
		} finally {
			System.setOut(original); // always restore, even when the solver throws
		}
		// println ends with the platform separator ("\r\n" on Windows), but the break between
		// x1 and x2 is a literal "\n" inside Quadratic: normalize so results match on every OS.
		return buffer.toString(StandardCharsets.UTF_8)
				.replace(System.lineSeparator(), "\n")
				.stripTrailing();
	}

}
