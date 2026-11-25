package android.text.format;

import java.util.Calendar;

// AI use: written with Claude (Anthropic); see the AI use statement in the report.
// Stub: stand-in for the Android class of the same name, so DateHelper compiles and runs on a plain JVM.
// It provides only the members DateHelper uses.
public class DateUtils {
    // Same meaning as Android: true if the timestamp falls on today's date in the default time zone.
    public static boolean isToday(long when) {
        Calendar now = Calendar.getInstance();
        Calendar then = Calendar.getInstance();
        then.setTimeInMillis(when);
        return now.get(Calendar.YEAR) == then.get(Calendar.YEAR)
                && now.get(Calendar.DAY_OF_YEAR) == then.get(Calendar.DAY_OF_YEAR);
    }
}
