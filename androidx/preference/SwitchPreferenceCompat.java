package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;

public class SwitchPreferenceCompat extends TwoStatePreference {
    public SwitchPreferenceCompat(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0x7F030146);  // attr:switchPreferenceCompatStyle
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.k, 0x7F030146, 0);  // attr:switchPreferenceCompatStyle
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

