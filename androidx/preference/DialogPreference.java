package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import y.b;

public abstract class DialogPreference extends Preference {
    public DialogPreference(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.a(context0, 0x7F030077, 0x1010091));  // attr:dialogPreferenceStyle
    }

    public DialogPreference(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.b, v, 0);
        if(typedArray0.getString(9) == null) {
            typedArray0.getString(0);
        }
        if(typedArray0.getString(8) == null) {
            typedArray0.getString(1);
        }
        if(typedArray0.getDrawable(6) == null) {
            typedArray0.getDrawable(2);
        }
        if(typedArray0.getString(11) == null) {
            typedArray0.getString(3);
        }
        if(typedArray0.getString(10) == null) {
            typedArray0.getString(4);
        }
        typedArray0.getResourceId(7, typedArray0.getResourceId(5, 0));
        typedArray0.recycle();
    }
}

