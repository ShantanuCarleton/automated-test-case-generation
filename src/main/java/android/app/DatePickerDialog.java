package android.app;

import android.content.Context;
import android.widget.DatePicker;

// AI use: written with Claude (Anthropic); see the AI use statement in the report.
// Stub: stand-in for the Android class of the same name, so DateHelper compiles and runs on a plain JVM.
// It provides only the members DateHelper uses.
public class DatePickerDialog {
    public interface OnDateSetListener {
        void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth);
    }

    public DatePickerDialog(Context context, OnDateSetListener listener, int year, int monthOfYear, int dayOfMonth) {
    }

    public void show() {
    }
}
