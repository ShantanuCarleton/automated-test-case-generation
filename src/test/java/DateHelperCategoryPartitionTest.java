import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;

public class DateHelperCategoryPartitionTest {

    private static String convert(String input, DateFormats source, DateFormats target) {
        return DateHelper.getDesiredFormat(target, DateHelper.parseDate(input, source));
    }

    @Test
    @DisplayName("F1 base")
    void f1_base() {
        assertEquals("2020-01-15", convert("15/01/2020", DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }

    @Test
    @DisplayName("F2 leap year")
    void f2_leap_year() {
        assertEquals("2020-02-29", convert("29/02/2020", DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }

    @Test
    @DisplayName("F5 2-digit year")
    void f5_2_digit_year() {
        assertEquals("2020-01-15", convert("15/01/20", DateFormats.S_DDMMyy, DateFormats.D_YYYYMMDD));
    }

    @Test
    @DisplayName("F6 month as text")
    void f6_month_as_text() {
        assertEquals("2020-01-15", convert("15-Jan.-2020", DateFormats.D_DDMMYYYY_N, DateFormats.D_YYYYMMDD));
    }

    @Test
    @DisplayName("F7 date and time")
    void f7_date_and_time() {
        assertEquals("2020-01-15, 02:30p.m.",
                convert("15/01/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA, DateFormats.D_YYYYMMDDHHMMA));
    }

    @Test
    @DisplayName("F8 same source and target format")
    void f8_same_source_and_target_format() {
        assertEquals("15/01/2020", convert("15/01/2020", DateFormats.S_DDMMYYYY, DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("F9 date and time to date only")
    void f9_date_and_time_to_date_only() {
        assertEquals("2020-01-15",
                convert("15/01/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA, DateFormats.D_YYYYMMDD));
    }

    @Test
    @DisplayName("F10 date only to date and time")
    void f10_date_only_to_date_and_time() {
        assertEquals("15/01/2020, 12:00a.m.",
                convert("15/01/2020", DateFormats.S_DDMMYYYY, DateFormats.S_DDMMYYYYHHMMA));
    }

    @Test
    @DisplayName("E1 null input")
    void e1_null_input() {
        assertThrows(Exception.class, () -> convert(null, DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }

}