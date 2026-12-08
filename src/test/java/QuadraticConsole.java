import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

// AI use: written with Claude; see the AI use statement in the report.
// Test helper, not a test. Quadratic.main is an interactive console program: it reads what the
// user types from System.in and prints to System.out. This runs main with the given lines as the
// typed input and returns everything it printed, so tests can check the conversation.
// The program itself is unchanged.
final class QuadraticConsole {

	private QuadraticConsole() {
	}

	// Each argument is one typed line. If main throws (for example when it asks for more input
	// than was given), the exception is passed on to the caller after both streams are restored.
	static String run(String... typedLines) {
		InputStream originalIn = System.in;
		PrintStream originalOut = System.out;
		String typed = typedLines.length == 0 ? "" : String.join("\n", typedLines) + "\n";
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		System.setIn(new ByteArrayInputStream(typed.getBytes(StandardCharsets.UTF_8)));
		System.setOut(new PrintStream(buffer, true, StandardCharsets.UTF_8));
		try {
			Quadratic.main(new String[0]);
		} finally {
			System.setIn(originalIn); // always restore, even when main throws
			System.setOut(originalOut);
		}
		// println ends with the platform separator ("\r\n" on Windows): normalize so results match on every OS.
		return buffer.toString(StandardCharsets.UTF_8)
				.replace(System.lineSeparator(), "\n")
				.stripTrailing();
	}

}
