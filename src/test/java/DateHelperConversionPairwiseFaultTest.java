import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;

public class DateHelperConversionPairwiseFaultTest {

        private static String convert(String input, DateFormats source, DateFormats target) {
        return DateHelper.getDesiredFormat(target, DateHelper.parseDate(input, source));
    }

        @Test @DisplayName("Q7 day out of range, numeric 4-digit, target adds a time")
    void q7() {
        assertThrows(Exception.class, () ->
                convert("32/01/2020", DateFormats.S_DDMMYYYY, DateFormats.S_DDMMYYYYHHMMA));
    }

    @Test @DisplayName("Q8 day out of range, month name, same format")
    void q8() {
        assertThrows(Exception.class, () ->
                convert("32-Jan.-2020", DateFormats.D_DDMMYYYY_N, DateFormats.D_DDMMYYYY_N));
    }

    @Test @DisplayName("Q9 day out of range, date and time, different layout")
    void q9() {
        assertThrows(Exception.class, () ->
                convert("32/01/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA, DateFormats.D_YYYYMMDDHHMMA));
    }
    
    @Test @DisplayName("Q10 month out of range, numeric 2-digit, target adds a time")
    void q10() {
        assertThrows(Exception.class, () ->
                convert("15/13/20", DateFormats.S_DDMMyy, DateFormats.S_DDMMyyHHMMA));
    }

    @Test @DisplayName("Q11 month out of range, date and time, same format")
    void q11() {
        assertThrows(Exception.class, () ->
                convert("15/13/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA, DateFormats.S_DDMMYYYYHHMMA));
    }

    
    @Test @DisplayName("Q14 month out of range, numeric 4-digit, different layout")
    void q14() {
        assertThrows(Exception.class, () ->
                convert("15/13/2020", DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }

        @Test @DisplayName("Q16 day out of range, numeric 2-digit, same format")
    void q16() {
        assertThrows(Exception.class, () ->
                convert("32/01/20", DateFormats.S_DDMMyy, DateFormats.S_DDMMyy));
    }

    @Test @DisplayName("Q17 day out of range, date and time, target drops the time")
    void q17() {
        assertThrows(Exception.class, () ->
                convert("32/01/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA, DateFormats.S_DDMMYYYY));
    }

    @Test @DisplayName("Q18 month out of range, date and time, target drops the time")
    void q18() {
        assertThrows(Exception.class, () ->
                convert("15/13/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA, DateFormats.S_DDMMYYYY));
    }
}
