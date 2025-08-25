package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

public abstract class TwoStatePreference extends Preference {
    public TwoStatePreference(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
    }

    @Override  // androidx.preference.Preference
    public final Object c(TypedArray typedArray0, int v) {
        return Boolean.valueOf(typedArray0.getBoolean(v, false));
    }
}

