import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DateHelperBetweenDatesCategoryPartitionFaultTest {
    @Test
    @DisplayName("S1 9 Mar to 8 Mar is 1 day")
    void s1_daylightSaving() {
        assertEquals(-1L, DateHelper.getDaysBetweenTwoDate("08/03/2020", "09/03/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("E2 10 Jan to 1 Jan is rejected")
    void e2_oldDoesNotMatch() {
        assertThrows(Exception.class,
                () -> DateHelper.getDaysBetweenTwoDate("01-01-2020", "10/01/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("E4 10 Jan to 1 Jan is rejected")
    void e4_newDoesNotMatch() {
        assertThrows(Exception.class,
                () -> DateHelper.getDaysBetweenTwoDate("01/01/2020", "10-01-2020", DateFormats.S_DDMMYYYY));
    }
}