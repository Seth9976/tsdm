package Z;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;

public class w extends ViewGroup.MarginLayoutParams {
    public final Rect a;
    public boolean b;

    public w(int v, int v1) {
        super(v, v1);
        this.a = new Rect();
        this.b = true;
    }

    public w(w w0) {
        super(w0);
        this.a = new Rect();
        this.b = true;
    }

    public w(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.a = new Rect();
        this.b = true;
    }

    public w(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        super(viewGroup$LayoutParams0);
        this.a = new Rect();
        this.b = true;
    }

    public w(ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0) {
        super(viewGroup$MarginLayoutParams0);
        this.a = new Rect();
        this.b = true;
    }
}

