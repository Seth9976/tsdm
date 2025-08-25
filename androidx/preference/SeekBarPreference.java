package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

public class SeekBarPreference extends Preference {
    public final int p;
    public final int q;

    public SeekBarPreference(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0x7F03011A);  // attr:seekBarPreferenceStyle
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.i, 0x7F03011A, 0);  // attr:seekBarPreferenceStyle
        int v = typedArray0.getInt(3, 0);
        int v1 = typedArray0.getInt(1, 100);
        if(v1 < v) {
            v1 = v;
        }
        if(v1 != this.p) {
            this.p = v1;
        }
        int v2 = typedArray0.getInt(4, 0);
        if(v2 != this.q) {
            this.q = Math.min(this.p - v, Math.abs(v2));
        }
        typedArray0.getBoolean(2, true);
        typedArray0.getBoolean(5, false);
        typedArray0.getBoolean(6, false);
        typedArray0.recycle();
    }

    @Override  // androidx.preference.Preference
    public final Object c(TypedArray typedArray0, int v) {
        return typedArray0.getInt(v, 0);
    }
}

