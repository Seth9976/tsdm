package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import y.b;

public class SwitchPreference extends TwoStatePreference {
    public SwitchPreference(Context context0, AttributeSet attributeSet0) {
        int v = b.a(context0, 0x7F030147, 0x101036D);  // attr:switchPreferenceStyle
        super(context0, attributeSet0, v);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.j, v, 0);
        if(typedArray0.getString(7) == null) {
            typedArray0.getString(0);
        }
        if(typedArray0.getString(6) == null) {
            typedArray0.getString(1);
        }
        if(typedArray0.getString(9) == null) {
            typedArray0.getString(3);
        }
        if(typedArray0.getString(8) == null) {
            typedArray0.getString(4);
        }
        typedArray0.getBoolean(5, typedArray0.getBoolean(2, false));
        typedArray0.recycle();
    }
}

