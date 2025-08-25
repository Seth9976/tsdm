package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import y.b;
import z2.d;

public class Preference implements Comparable {
    public final Context i;
    public final int j;
    public final CharSequence k;
    public final CharSequence l;
    public final String m;
    public final Object n;
    public d o;

    public Preference(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, b.a(context0, 0x7F030106, 0x101008E));  // attr:preferenceStyle
    }

    public Preference(Context context0, AttributeSet attributeSet0, int v) {
        this.j = 0x7FFFFFFF;
        this.i = context0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.f, v, 0);
        typedArray0.getResourceId(23, typedArray0.getResourceId(0, 0));
        String s = typedArray0.getString(26);
        if(s == null) {
            s = typedArray0.getString(6);
        }
        this.m = s;
        CharSequence charSequence0 = typedArray0.getText(34);
        if(charSequence0 == null) {
            charSequence0 = typedArray0.getText(4);
        }
        this.k = charSequence0;
        CharSequence charSequence1 = typedArray0.getText(33);
        if(charSequence1 == null) {
            charSequence1 = typedArray0.getText(7);
        }
        this.l = charSequence1;
        this.j = typedArray0.getInt(28, typedArray0.getInt(8, 0x7FFFFFFF));
        if(typedArray0.getString(22) == null) {
            typedArray0.getString(13);
        }
        typedArray0.getResourceId(27, typedArray0.getResourceId(3, 0x7F0B0032));  // layout:preference
        typedArray0.getResourceId(35, typedArray0.getResourceId(9, 0));
        typedArray0.getBoolean(21, typedArray0.getBoolean(2, true));
        boolean z = typedArray0.getBoolean(30, typedArray0.getBoolean(5, true));
        typedArray0.getBoolean(29, typedArray0.getBoolean(1, true));
        if(typedArray0.getString(19) == null) {
            typedArray0.getString(10);
        }
        typedArray0.getBoolean(16, typedArray0.getBoolean(16, z));
        typedArray0.getBoolean(17, typedArray0.getBoolean(17, z));
        if(typedArray0.hasValue(18)) {
            this.n = this.c(typedArray0, 18);
        }
        else if(typedArray0.hasValue(11)) {
            this.n = this.c(typedArray0, 11);
        }
        typedArray0.getBoolean(0x1F, typedArray0.getBoolean(12, true));
        if(typedArray0.hasValue(0x20)) {
            typedArray0.getBoolean(0x20, typedArray0.getBoolean(14, true));
        }
        typedArray0.getBoolean(24, typedArray0.getBoolean(15, false));
        typedArray0.getBoolean(25, typedArray0.getBoolean(25, true));
        typedArray0.getBoolean(20, typedArray0.getBoolean(20, false));
        typedArray0.recycle();
    }

    public CharSequence a() {
        return this.o == null ? this.l : this.o.l(this);
    }

    public void b() {
    }

    public Object c(TypedArray typedArray0, int v) {
        return null;
    }

    @Override
    public final int compareTo(Object object0) {
        int v = ((Preference)object0).j;
        int v1 = this.j;
        if(v1 != v) {
            return v1 - v;
        }
        CharSequence charSequence0 = ((Preference)object0).k;
        CharSequence charSequence1 = this.k;
        if(charSequence1 == charSequence0) {
            return 0;
        }
        if(charSequence1 == null) {
            return 1;
        }
        return charSequence0 == null ? -1 : charSequence1.toString().compareToIgnoreCase(charSequence0.toString());
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        CharSequence charSequence0 = this.k;
        if(!TextUtils.isEmpty(charSequence0)) {
            stringBuilder0.append(charSequence0);
            stringBuilder0.append(' ');
        }
        CharSequence charSequence1 = this.a();
        if(!TextUtils.isEmpty(charSequence1)) {
            stringBuilder0.append(charSequence1);
            stringBuilder0.append(' ');
        }
        if(stringBuilder0.length() > 0) {
            stringBuilder0.setLength(stringBuilder0.length() - 1);
        }
        return stringBuilder0.toString();
    }
}

