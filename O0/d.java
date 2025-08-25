package o0;

import android.content.Context;
import android.graphics.drawable.Icon;
import android.location.LocationManager;
import android.os.Parcelable;

public abstract class d {
    public static Icon a(Parcelable parcelable0) [...] // Inlined contents

    public static Object c(Context context0) {
        return context0.getSystemService(LocationManager.class);
    }

    public static boolean d(Parcelable parcelable0) {
        return parcelable0 instanceof Icon;
    }
}

