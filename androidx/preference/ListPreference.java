package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import y.b;
import z2.d;

public class ListPreference extends DialogPreference {
    public final CharSequence[] p;
    public final String q;

    public ListPreference(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.a(context0, 0x7F030077, 0x1010091));  // attr:dialogPreferenceStyle
    }

    public ListPreference(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.d, v, 0);
        CharSequence[] arr_charSequence = typedArray0.getTextArray(2);
        if(arr_charSequence == null) {
            arr_charSequence = typedArray0.getTextArray(0);
        }
        this.p = arr_charSequence;
        if(typedArray0.getTextArray(3) == null) {
            typedArray0.getTextArray(1);
        }
        if(typedArray0.getBoolean(4, typedArray0.getBoolean(4, false))) {
            if(d.m == null) {
                d.m = new d(20);
            }
            this.o = d.m;
            this.b();
        }
        typedArray0.recycle();
        TypedArray typedArray1 = context0.obtainStyledAttributes(attributeSet0, a.f, v, 0);
        String s = typedArray1.getString(33);
        if(s == null) {
            s = typedArray1.getString(7);
        }
        this.q = s;
        typedArray1.recycle();
    }

    @Override  // androidx.preference.Preference
    public final CharSequence a() {
        d d0 = this.o;
        if(d0 != null) {
            return d0.l(this);
        }
        CharSequence charSequence0 = super.a();
        String s = this.q;
        if(s != null) {
            CharSequence charSequence1 = String.format(s, "");
            if(!TextUtils.equals(charSequence1, charSequence0)) {
                Log.w("ListPreference", "Setting a summary with a String formatting marker is no longer supported. You should use a SummaryProvider instead.");
                return charSequence1;
            }
        }
        return charSequence0;
    }

    @Override  // androidx.preference.Preference
    public final Object c(TypedArray typedArray0, int v) {
        return typedArray0.getString(v);
    }
}

