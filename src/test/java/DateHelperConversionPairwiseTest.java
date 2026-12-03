import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


public class DateHelperConversionPairwiseTest {

    private static String convert(String input, DateFormats source, DateFormats target) {
        return DateHelper.getDesiredFormat(target, DateHelper.parseDate(input, source));
    }

    @Test @DisplayName("Q1 ordinary, numeric 4-digit, same format")
    void q1() {
        assertEquals("15/01/2020",
                convert("15/01/2020", DateFormats.S_DDMMYYYY, DateFormats.S_DDMMYYYY));
    }

    @Test @DisplayName("Q2 ordinary, numeric 2-digit, different layout")
    void q2() {
        assertEquals("2020-01-15",
                convert("15/01/20", DateFormats.S_DDMMyy, DateFormats.D_YYYYMMDD));
    }

    @Test @DisplayName("Q3 ordinary, month name, target adds a time")
    void q3() {
        assertEquals("15-Jan.-2020, 12:00a.m.",
                convert("15-Jan.-2020", DateFormats.D_DDMMYYYY_N, DateFormats.D_DDMMYYYYHHMMA_N));
    }

    @Test @DisplayName("Q4 ordinary, date and time, target drops the time")
    void q4() {
        assertEquals("15/01/2020",
                convert("15/01/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA, DateFormats.S_DDMMYYYY));
    }

    @Test @DisplayName("Q5 leap day, numeric 4-digit, different layout")
    void q5() {
        assertEquals("2020-02-29",
                convert("29/02/2020", DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }

    @Test @DisplayName("Q6 leap day, numeric 2-digit, same format")
    void q6() {
        assertEquals("29/02/20",
                convert("29/02/20", DateFormats.S_DDMMyy, DateFormats.S_DDMMyy));
    }


    @Test @DisplayName("Q12 leap day, month name, different layout")
    void q12() {
        assertEquals("2020-02-29",
                convert("29-Feb.-2020", DateFormats.D_DDMMYYYY_N, DateFormats.D_YYYYMMDD));
    }

    @Test @DisplayName("Q13 leap day, date and time, target drops the time")
    void q13() {
        assertEquals("29/02/2020",
                convert("29/02/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA, DateFormats.S_DDMMYYYY));
    }


    @Test @DisplayName("Q15 leap day, numeric 4-digit, target adds a time")
    void q15() {
        assertEquals("29/02/2020, 12:00a.m.",
                convert("29/02/2020", DateFormats.S_DDMMYYYY, DateFormats.S_DDMMYYYYHHMMA));
    }


}