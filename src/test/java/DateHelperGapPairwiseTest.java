import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DateHelperGapPairwiseTest {

    private static final DateFormats D = DateFormats.S_DDMMYYYY;
    private static final DateFormats T = DateFormats.S_DDMMYYYYHHMMA;

    @Test @DisplayName("Q1 old later, several days, date only, days")
    void q1() {
        assertEquals(9L, DateHelper.getDaysBetweenTwoDate("10/01/2020", "01/01/2020", D));
    }

    @Test @DisplayName("Q2 old later, exactly one hour, date and time, hours")
    void q2() {
        assertEquals(1L, DateHelper.getHoursBetweenTwoDate(
                "01/01/2020, 01:00p.m.", "01/01/2020, 12:00p.m.", T));
    }

    @Test @DisplayName("Q3 same instant, date only, hours")
    void q3() {
        assertEquals(0L, DateHelper.getHoursBetweenTwoDate("01/01/2020", "01/01/2020", D));
    }

    @Test @DisplayName("Q4 old earlier, several minutes, date and time, minutes")
    void q4() {
        assertEquals(-5L, DateHelper.getMinutesBetweenTwoDates(
                "01/01/2020, 12:00p.m.", "01/01/2020, 12:05p.m.", T));
    }

    @Test @DisplayName("Q5 same instant, date and time, days")
    void q5() {
        assertEquals(0L, DateHelper.getDaysBetweenTwoDate(
                "01/01/2020, 12:00p.m.", "01/01/2020, 12:00p.m.", T));
    }

    @Test @DisplayName("Q6 old earlier by exactly one day, date only, days")
    void q6() {
        assertEquals(-1L, DateHelper.getDaysBetweenTwoDate("01/01/2020", "02/01/2020", D));
    }

    @Test @DisplayName("Q7 same instant, date only, minutes")
    void q7() {
        assertEquals(0L, DateHelper.getMinutesBetweenTwoDates("01/01/2020", "01/01/2020", D));
    }

    @Test @DisplayName("Q8 old later by exactly one minute, date and time, minutes")
    void q8() {
        assertEquals(1L, DateHelper.getMinutesBetweenTwoDates(
                "01/01/2020, 12:01p.m.", "01/01/2020, 12:00p.m.", T));
    }

    @Test @DisplayName("Q9 old earlier, several hours, date only, hours")
    void q9() {
        assertEquals(-216L, DateHelper.getHoursBetweenTwoDate("01/01/2020", "10/01/2020", D));
    }

    @Test @DisplayName("Q10 old later by twenty hours, date and time, days")
    void q10() {
        assertEquals(0L, DateHelper.getDaysBetweenTwoDate(
                "01/01/2020, 08:00p.m.", "01/01/2020, 12:00a.m.", T));
    }

    @Test @DisplayName("Q11 old earlier by twenty hours, date and time, days")
    void q11() {
        assertEquals(0L, DateHelper.getDaysBetweenTwoDate(
                "01/01/2020, 12:00a.m.", "01/01/2020, 08:00p.m.", T));
    }
}
