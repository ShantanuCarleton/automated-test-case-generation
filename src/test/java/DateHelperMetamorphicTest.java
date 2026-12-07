import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DateHelperMetamorphicTest {

    private static final DateFormats D = DateFormats.S_DDMMYYYY;
    private static final DateFormats T = DateFormats.S_DDMMYYYYHHMMA;

    private static String roundTrip(String input, DateFormats a, DateFormats b) {
        String out = DateHelper.getDesiredFormat(b, DateHelper.parseDate(input, a));
        return DateHelper.getDesiredFormat(a, DateHelper.parseDate(out, b));
    }

    // MR1: swapping the dates negates the answer

    @Test @DisplayName("MR1-a days, 1 to 10 January, swapped")
    void mr1_a() {
        long seed = DateHelper.getDaysBetweenTwoDate("10/01/2020", "01/01/2020", D);
        long followUp = DateHelper.getDaysBetweenTwoDate("01/01/2020", "10/01/2020", D);
        assertEquals(-seed, followUp);
    }

    @Test @DisplayName("MR1-b hours, same pair, swapped")
    void mr1_b() {
        long seed = DateHelper.getHoursBetweenTwoDate("10/01/2020", "01/01/2020", D);
        long followUp = DateHelper.getHoursBetweenTwoDate("01/01/2020", "10/01/2020", D);
        assertEquals(-seed, followUp);
    }

    @Test @DisplayName("MR1-c minutes, same pair, swapped")
    void mr1_c() {
        long seed = DateHelper.getMinutesBetweenTwoDates("10/01/2020", "01/01/2020", D);
        long followUp = DateHelper.getMinutesBetweenTwoDates("01/01/2020", "10/01/2020", D);
        assertEquals(-seed, followUp);
    }

    @Test @DisplayName("MR1-d hours, a one-hour gap, swapped")
    void mr1_d() {
        long seed = DateHelper.getHoursBetweenTwoDate(
                "01/01/2020, 01:00p.m.", "01/01/2020, 12:00p.m.", T);
        long followUp = DateHelper.getHoursBetweenTwoDate(
                "01/01/2020, 12:00p.m.", "01/01/2020, 01:00p.m.", T);
        assertEquals(-seed, followUp);
    }

    // MR2: the same gap in a different unit

    @Test @DisplayName("MR2-a nine days: hours = 24 x days")
    void mr2_a() {
        long days = DateHelper.getDaysBetweenTwoDate("10/01/2020", "01/01/2020", D);
        long hours = DateHelper.getHoursBetweenTwoDate("10/01/2020", "01/01/2020", D);
        assertEquals(24 * days, hours);
    }

    @Test @DisplayName("MR2-b nine days: minutes = 60 x hours")
    void mr2_b() {
        long hours = DateHelper.getHoursBetweenTwoDate("10/01/2020", "01/01/2020", D);
        long minutes = DateHelper.getMinutesBetweenTwoDates("10/01/2020", "01/01/2020", D);
        assertEquals(60 * hours, minutes);
    }

    @Test @DisplayName("MR2-c one day: hours = 24 x days")
    void mr2_c() {
        long days = DateHelper.getDaysBetweenTwoDate("02/01/2020", "01/01/2020", D);
        long hours = DateHelper.getHoursBetweenTwoDate("02/01/2020", "01/01/2020", D);
        assertEquals(24 * days, hours);
    }

    @Test @DisplayName("MR2-d one day: minutes = 60 x hours")
    void mr2_d() {
        long hours = DateHelper.getHoursBetweenTwoDate("02/01/2020", "01/01/2020", D);
        long minutes = DateHelper.getMinutesBetweenTwoDates("02/01/2020", "01/01/2020", D);
        assertEquals(60 * hours, minutes);
    }

    @Test @DisplayName("MR2-e negative gap: hours = 24 x days")
    void mr2_e() {
        long days = DateHelper.getDaysBetweenTwoDate("01/01/2020", "10/01/2020", D);
        long hours = DateHelper.getHoursBetweenTwoDate("01/01/2020", "10/01/2020", D);
        assertEquals(24 * days, hours);
    }

    @Test @DisplayName("MR2-f negative gap: minutes = 60 x hours")
    void mr2_f() {
        long hours = DateHelper.getHoursBetweenTwoDate("01/01/2020", "10/01/2020", D);
        long minutes = DateHelper.getMinutesBetweenTwoDates("01/01/2020", "10/01/2020", D);
        assertEquals(60 * hours, minutes);
    }

    // MR3: convert out and back again

    @Test @DisplayName("MR3-a 15/01/2020 through yyyy-MM-dd and back")
    void mr3_a() {
        assertEquals("15/01/2020", roundTrip("15/01/2020", D, DateFormats.D_YYYYMMDD));
    }

    @Test @DisplayName("MR3-b 29/02/2020, a leap day, through yyyy-MM-dd and back")
    void mr3_b() {
        assertEquals("29/02/2020", roundTrip("29/02/2020", D, DateFormats.D_YYYYMMDD));
    }

    @Test @DisplayName("MR3-c a month-name format through yyyy-MM-dd and back")
    void mr3_c() {
        assertEquals("15-Jan.-2020",
                roundTrip("15-Jan.-2020", DateFormats.D_DDMMYYYY_N, DateFormats.D_YYYYMMDD));
    }

    @Test @DisplayName("MR3-d a format carrying a time, to another that also does, and back")
    void mr3_d() {
        assertEquals("15/01/2020, 02:30p.m.",
                roundTrip("15/01/2020, 02:30p.m.", T, DateFormats.D_YYYYMMDDHHMMA));
    }

    @Test @DisplayName("MR3-e a two-digit year widened to four and narrowed back")
    void mr3_e() {
        assertEquals("15/01/20",
                roundTrip("15/01/20", DateFormats.S_DDMMyy, DateFormats.D_YYYYMMDD));
    }
}