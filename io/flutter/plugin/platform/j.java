package io.flutter.plugin.platform;

import android.content.Context;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager.LayoutParams;

public final class j extends ViewGroup {
    public final Rect i;
    public final Rect j;

    public j(Context context0) {
        super(context0);
        this.i = new Rect();
        this.j = new Rect();
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        for(int v4 = 0; v4 < this.getChildCount(); ++v4) {
            View view0 = this.getChildAt(v4);
            WindowManager.LayoutParams windowManager$LayoutParams0 = (WindowManager.LayoutParams)view0.getLayoutParams();
            this.i.set(v, v1, v2, v3);
            Gravity.apply(windowManager$LayoutParams0.gravity, view0.getMeasuredWidth(), view0.getMeasuredHeight(), this.i, windowManager$LayoutParams0.x, windowManager$LayoutParams0.y, this.j);
            view0.layout(this.j.left, this.j.top, this.j.right, this.j.bottom);
        }
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        for(int v2 = 0; v2 < this.getChildCount(); ++v2) {
            this.getChildAt(v2).measure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(v), 0x80000000), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(v1), 0x80000000));
        }
        super.onMeasure(v, v1);
    }
}

