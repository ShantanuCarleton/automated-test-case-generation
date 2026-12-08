import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DateHelperImprovementTest {

    @Test
    @DisplayName("A1 a slash-separated date is read as 15 January 2020")
    void a1_slashFormat() {
        assertEquals("2020-01-15",
                DateHelper.getDesiredFormat(DateFormats.D_YYYYMMDD,
                        DateHelper.parseAnyDate("15/01/2020")));
    }


    @Test
    @DisplayName("A3 working the format out gives the same answer as being told it")
    void a3_agreesWithParseDate() {

        assertEquals(DateHelper.parseDate("15/01/2020", DateFormats.S_DDMMYYYY),
                DateHelper.parseAnyDate("15/01/2020"));
    }


}