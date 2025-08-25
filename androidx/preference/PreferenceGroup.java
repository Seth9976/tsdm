package androidx.preference;

import W.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import java.util.ArrayList;

public abstract class PreferenceGroup extends Preference {
    public PreferenceGroup(Context context0, AttributeSet attributeSet0) {
        this(context0, attributeSet0, 0);
    }

    public PreferenceGroup(Context context0, AttributeSet attributeSet0, int v) {
        super(context0, attributeSet0, v);
        new Handler(Looper.getMainLooper());
        new ArrayList();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.g, v, 0);
        typedArray0.getBoolean(2, typedArray0.getBoolean(2, true));
        if(typedArray0.hasValue(1) && typedArray0.getInt(1, typedArray0.getInt(1, 0x7FFFFFFF)) != 0x7FFFFFFF && TextUtils.isEmpty(this.m)) {
            Log.e("PreferenceGroup", this.getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        typedArray0.recycle();
    }
}

