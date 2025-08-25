package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import java.util.HashSet;
import y.b;

public class MultiSelectListPreference extends DialogPreference {
    public MultiSelectListPreference(Context context0, AttributeSet attributeSet0) {
        int v = b.a(context0, 0x7F030077, 0x1010091);  // attr:dialogPreferenceStyle
        super(context0, attributeSet0, v);
        new HashSet();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.e, v, 0);
        if(typedArray0.getTextArray(2) == null) {
            typedArray0.getTextArray(0);
        }
        if(typedArray0.getTextArray(3) == null) {
            typedArray0.getTextArray(1);
        }
        typedArray0.recycle();
    }

    @Override  // androidx.preference.Preference
    public final Object c(TypedArray typedArray0, int v) {
        CharSequence[] arr_charSequence = typedArray0.getTextArray(v);
        HashSet hashSet0 = new HashSet();
        for(int v1 = 0; v1 < arr_charSequence.length; ++v1) {
            hashSet0.add(arr_charSequence[v1].toString());
        }
        return hashSet0;
    }
}

