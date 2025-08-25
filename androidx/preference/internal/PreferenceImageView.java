package androidx.preference.internal;

import W.a;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.ImageView;

@SuppressLint({"AppCompatCustomView"})
public class PreferenceImageView extends ImageView {
    public int i;
    public int j;

    public PreferenceImageView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        this.i = 0x7FFFFFFF;
        this.j = 0x7FFFFFFF;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.h, 0, 0);
        this.setMaxWidth(typedArray0.getDimensionPixelSize(3, 0x7FFFFFFF));
        this.setMaxHeight(typedArray0.getDimensionPixelSize(2, 0x7FFFFFFF));
        typedArray0.recycle();
    }

    @Override  // android.widget.ImageView
    public int getMaxHeight() {
        return this.j;
    }

    @Override  // android.widget.ImageView
    public int getMaxWidth() {
        return this.i;
    }

    @Override  // android.widget.ImageView
    public final void onMeasure(int v, int v1) {
        int v2 = View.MeasureSpec.getMode(v);
        if(v2 == 0x80000000 || v2 == 0) {
            int v3 = this.getMaxWidth();
            if(v3 != 0x7FFFFFFF && (v3 < View.MeasureSpec.getSize(v) || v2 == 0)) {
                v = View.MeasureSpec.makeMeasureSpec(v3, 0x80000000);
            }
        }
        int v4 = View.MeasureSpec.getMode(v1);
        if(v4 == 0x80000000 || v4 == 0) {
            int v5 = this.getMaxHeight();
            if(v5 != 0x7FFFFFFF && (v5 < View.MeasureSpec.getSize(v1) || v4 == 0)) {
                v1 = View.MeasureSpec.makeMeasureSpec(v5, 0x80000000);
            }
        }
        super.onMeasure(v, v1);
    }

    @Override  // android.widget.ImageView
    public void setMaxHeight(int v) {
        this.j = v;
        super.setMaxHeight(v);
    }

    @Override  // android.widget.ImageView
    public void setMaxWidth(int v) {
        this.i = v;
        super.setMaxWidth(v);
    }
}

