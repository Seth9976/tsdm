package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import y.b;
import z2.d;

public class EditTextPreference extends DialogPreference {
    public EditTextPreference(Context context0, AttributeSet attributeSet0) {
        int v = b.a(context0, 0x7F030090, 0x1010092);  // attr:editTextPreferenceStyle
        super(context0, attributeSet0, v);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.c, v, 0);
        if(typedArray0.getBoolean(0, typedArray0.getBoolean(0, false))) {
            if(d.l == null) {
                d.l = new d(19);
            }
            this.o = d.l;
        }
        typedArray0.recycle();
    }

    @Override  // androidx.preference.Preference
    public final Object c(TypedArray typedArray0, int v) {
        return typedArray0.getString(v);
    }
}

