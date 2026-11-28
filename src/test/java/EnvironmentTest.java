import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Locale;
import java.util.TimeZone;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import com.fastaccess.tfl.helper.DateHelper;
import com.fastaccess.tfl.helper.DateHelper.DateFormats;

public class EnvironmentTest {
    @Test
    @DisplayName("time zone flag reached this JVM")
    void timeZoneIsPinned() {
        assertEquals("America/Toronto", TimeZone.getDefault().getID());
    }

    @Test
    @DisplayName("locale flag reached this JVM")
    void localeIsPinned() {
        assertEquals("en_CA", Locale.getDefault().toString());
    }

    @Test
    @DisplayName("en_CA renders the AM/PM marker as p.m., not PM")
    void amPmMarkerIsDotted() {
        assertEquals("15/01/2020, 02:30p.m.",
                DateHelper.getDesiredFormat(DateFormats.S_DDMMYYYYHHMMA, 1579116600000L));
    }

    @Test
    @DisplayName("a date string written with PM does not parse under en_CA")
    void pmFormDoesNotParse() {
        assertEquals(0L, DateHelper.parseDate("15/01/2020, 02:30PM", DateFormats.S_DDMMYYYYHHMMA));
        assertEquals(1579116600000L, DateHelper.parseDate("15/01/2020, 02:30p.m.", DateFormats.S_DDMMYYYYHHMMA));
    }
}
