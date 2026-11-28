import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Locale;
import java.util.TimeZone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


class SmokeTest {

	// Quadratic: one test per branch of solveQuadratic 

	@Test
	@DisplayName("two distinct real roots")
	void twoRealRoots() throws Exception {
		assertEquals("x1 = -3\nx2 = -2", QuadraticOutput.solve(1, 5, 6));
	}

	@Test
	@DisplayName("double root prints once")
	void doubleRoot() throws Exception {
		assertEquals("x1 = -1", QuadraticOutput.solve(1, 2, 1));
	}

	@Test
	@DisplayName("complex roots with zero real part and unit imaginary part")
	void complexRoots() throws Exception {
		assertEquals("x1 = i\nx2 = -i", QuadraticOutput.solve(1, 0, 1));
	}

	@Test
	@DisplayName("a == 0 trips the precision guard")
	void precisionGuard() {
		assertThrows(NotEnoughPrecisionException.class, () -> QuadraticOutput.solve(0, 2, 3));
	}

	// Environment: proves the JVM flags reached this JVM


}