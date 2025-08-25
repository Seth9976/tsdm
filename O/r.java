package o;

import B2.a;
import E1.C;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;

public final class r {
    public final TextView a;
    public final a b;

    public r(TextView textView0) {
        this.a = textView0;
        this.b = new a(textView0);
    }

    public final void a(AttributeSet attributeSet0, int v) {
        boolean z = true;
        TypedArray typedArray0 = this.a.getContext().obtainStyledAttributes(attributeSet0, h.a.g, v, 0);
        try {
            if(typedArray0.hasValue(14)) {
                z = typedArray0.getBoolean(14, true);
            }
        }
        finally {
            typedArray0.recycle();
        }
        ((C)this.b.j).b0(z);
    }
}

