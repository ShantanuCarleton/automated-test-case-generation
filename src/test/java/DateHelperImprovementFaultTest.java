import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;

public class DateHelperImprovementFaultTest {
    
    @Test
    @DisplayName("A2 a dash-separated date is read as 15 January 2020")
    void a2_dashFormat() {
        assertEquals("2020-01-15",
                DateHelper.getDesiredFormat(DateFormats.D_YYYYMMDD,
                        DateHelper.parseAnyDate("2020-01-15")));
    }

        @Test
    @DisplayName("A4 text that is not a date in any format is rejected")
    void a4_notADate() {
        assertThrows(Exception.class, () -> DateHelper.parseAnyDate("hello world"));
    }
}
