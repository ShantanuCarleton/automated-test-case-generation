package android.app;

import android.content.Context;
import android.widget.TimePicker;

// AI use: written with Claude (Anthropic); see the AI use statement in the report.
// Stub: stand-in for the Android class of the same name, so DateHelper compiles and runs on a plain JVM.
// It provides only the members DateHelper uses.
public class TimePickerDialog {
    public interface OnTimeSetListener {
        void onTimeSet(TimePicker view, int hourOfDay, int minute);
    }

    public TimePickerDialog(Context context, OnTimeSetListener listener, int hourOfDay, int minute, boolean is24HourView) {
    }

    public void show() {
    }
}
