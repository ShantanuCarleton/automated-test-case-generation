import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class DateHelperBetweenDatesCategoryPartitionTest {

    @Test
    @DisplayName("H1 base- 1 to 10 Jan is 9 days")
    void h1_base() {
        assertEquals(-9L, DateHelper.getDaysBetweenTwoDate("01/01/2020", "10/01/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("H2 same date gives 0 days")
    void h2_sameDate() {
        assertEquals(0L, DateHelper.getDaysBetweenTwoDate("01/01/2020", "01/01/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("H3 1 to 10 Jan is -9 days")
    void h3_negativeDays() {
        assertEquals(9L, DateHelper.getDaysBetweenTwoDate("10/01/2020", "01/01/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("H4 2 Jan to 1 Jan is 1 day")
    void h4_positiveDays() {
        assertEquals(-1L, DateHelper.getDaysBetweenTwoDate("01/01/2020", "02/01/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("H5 1 Jan 6pm to 1 Jan 12pm is 0 days")
    void h5_sameDay() {
        assertEquals(0L, DateHelper.getDaysBetweenTwoDate("01/01/2020, 12:00p.m.", "01/01/2020, 06:00p.m.",
                DateFormats.S_DDMMYYYYHHMMA));
    }

    @Test
    @DisplayName("H6 10 Jan 12pm to 1 Jan 12pm is 9 days")
    void h6_daysWithTime() {
        assertEquals(-9L, DateHelper.getDaysBetweenTwoDate("01/01/2020, 12:00p.m.", "10/01/2020, 12:00p.m.",
                DateFormats.S_DDMMYYYYHHMMA));
    }

    @Test
    @DisplayName("H7 10 Jan to 1 Jan is 216 hours")
    void h7_hours() {
        assertEquals(-216L, DateHelper.getHoursBetweenTwoDate("01/01/2020", "10/01/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("H8 10 Jan to 1 Jan is 12960 minutes")
    void h8_minutes() {
        assertEquals(-12960L, DateHelper.getMinutesBetweenTwoDates("01/01/2020", "10/01/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("E1 null input")
    void e1_null_input() {
        assertThrows(Exception.class,
                () -> DateHelper.getDaysBetweenTwoDate(null, "10/01/2020", DateFormats.S_DDMMYYYY));
    }

    @Test
    @DisplayName("E3 null input")
    void e3_null_input() {
        assertThrows(Exception.class,
                () -> DateHelper.getDaysBetweenTwoDate("01/01/2020", null, DateFormats.S_DDMMYYYY));
    }

}

// | Case | old | newDate | format | method | Expected |
// |---|---|---|---|---|---|
// | H1 | 01/01/2020 | 10/01/2020 | S_DDMMYYYY | days | -9 |
// | H2 | 01/01/2020 | 01/01/2020 | S_DDMMYYYY | days | 0 |
// | H3 | 10/01/2020 | 01/01/2020 | S_DDMMYYYY | days | 9 |
// | H4 | 01/01/2020 | 02/01/2020 | S_DDMMYYYY | days | -1 |
// | H5 | 01/01/2020, 12:00p.m. | 01/01/2020, 06:00p.m. | S_DDMMYYYYHHMMA | days
// | 0 |
// | H6 | 01/01/2020, 12:00p.m. | 10/01/2020, 12:00p.m. | S_DDMMYYYYHHMMA | days
// | -9 |
// | H7 | 01/01/2020 | 10/01/2020 | S_DDMMYYYY | hours | -216 |
// | H8 | 01/01/2020 | 10/01/2020 | S_DDMMYYYY | minutes | -12960 |
// | S1 | 08/03/2020 | 09/03/2020 | S_DDMMYYYY | days | -1 |
// | E1 | null | 10/01/2020 | S_DDMMYYYY | days | rejected |
// | E2 | 01-01-2020 | 10/01/2020 | S_DDMMYYYY | days | rejected |
// | E3 | 01/01/2020 | null | S_DDMMYYYY | days | rejected |
// | E4 | 01/01/2020 | 10-01-2020 | S_DDMMYYYY | days | rejected |