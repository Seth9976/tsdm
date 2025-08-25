package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import y.b;

public class CheckBoxPreference extends TwoStatePreference {
    public CheckBoxPreference(Context context0, AttributeSet attributeSet0) {
        int v = b.a(context0, 0x7F03004F, 0x101008F);  // attr:checkBoxPreferenceStyle
        super(context0, attributeSet0, v);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.a, v, 0);
        if(typedArray0.getString(5) == null) {
            typedArray0.getString(0);
        }
        if(typedArray0.getString(4) == null) {
            typedArray0.getString(1);
        }
        typedArray0.getBoolean(3, typedArray0.getBoolean(2, false));
        typedArray0.recycle();
    }
}

