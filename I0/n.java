package i0;

import android.app.ActivityManager.TaskDescription;
import android.app.Person;
import android.os.Parcelable;
import android.view.DisplayCutout;

public abstract class n {
    public static ActivityManager.TaskDescription e(int v, String s) {
        return new ActivityManager.TaskDescription(s, 0, v);
    }

    public static Person f(Parcelable parcelable0) {
        return (Person)parcelable0;
    }

    public static DisplayCutout i(Object object0) [...] // Inlined contents

    public static boolean p(Object object0) {
        return object0 instanceof DisplayCutout;
    }
}

