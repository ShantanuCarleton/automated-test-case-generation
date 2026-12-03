import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;

public class DateHelperCategoryPartitionFaultTest {

    private static String convert(String input, DateFormats source, DateFormats target) {
        return DateHelper.getDesiredFormat(target, DateHelper.parseDate(input, source));
    }

    @Test 
    @DisplayName("E2 empty input")
    void e2_empty_input(){
        assertThrows(Exception.class, () -> convert("", DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }

    @Test
    @DisplayName("E3 invalid format")
    void e3_invalid_format(){
        assertThrows(Exception.class, () -> convert("15-01-2020", DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }

        @Test
    @DisplayName("F3 invalid day")
    void f3_invalid_day() {
        assertThrows(Exception.class, () -> convert("32/01/2020", DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }

    @Test
    @DisplayName("F4 invalid month")
    void f4_invalid_month() {
        assertThrows(Exception.class, () -> convert("15/13/2020", DateFormats.S_DDMMYYYY, DateFormats.D_YYYYMMDD));
    }
}