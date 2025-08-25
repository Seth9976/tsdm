package androidx.appcompat.widget;

import E1.C;
import G.x;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import h.a;

public class ActionBarContextView extends ViewGroup {
    public int i;
    public boolean j;
    public boolean k;
    public CharSequence l;
    public CharSequence m;
    public View n;
    public LinearLayout o;
    public TextView p;
    public TextView q;
    public final int r;
    public final int s;
    public boolean t;

    public ActionBarContextView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0x7F03001C);  // attr:actionModeStyle
        Drawable drawable0;
        TypedValue typedValue0 = new TypedValue();
        if(context0.getTheme().resolveAttribute(0x7F030002, typedValue0, true) && typedValue0.resourceId != 0) {  // attr:actionBarPopupTheme
            new ContextThemeWrapper(context0, typedValue0.resourceId);
        }
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, a.d, 0x7F03001C, 0);  // attr:actionModeStyle
        if(typedArray0.hasValue(0)) {
            int v = typedArray0.getResourceId(0, 0);
            drawable0 = v == 0 ? typedArray0.getDrawable(0) : C.A(context0, v);
        }
        else {
            drawable0 = typedArray0.getDrawable(0);
        }
        this.setBackground(drawable0);
        this.r = typedArray0.getResourceId(5, 0);
        this.s = typedArray0.getResourceId(4, 0);
        this.i = typedArray0.getLayoutDimension(3, 0);
        typedArray0.getResourceId(2, 0x7F0B0005);  // layout:abc_action_mode_close_item_material
        typedArray0.recycle();
    }

    public final void a() {
        if(this.o == null) {
            LayoutInflater.from(this.getContext()).inflate(0x7F0B0000, this);  // layout:abc_action_bar_title_item
            LinearLayout linearLayout0 = (LinearLayout)this.getChildAt(this.getChildCount() - 1);
            this.o = linearLayout0;
            this.p = (TextView)linearLayout0.findViewById(0x7F08002E);  // id:action_bar_title
            this.q = (TextView)this.o.findViewById(0x7F08002D);  // id:action_bar_subtitle
            int v = this.r;
            if(v != 0) {
                this.p.setTextAppearance(this.getContext(), v);
            }
            int v1 = this.s;
            if(v1 != 0) {
                this.q.setTextAppearance(this.getContext(), v1);
            }
        }
        this.p.setText(this.l);
        this.q.setText(this.m);
        boolean z = TextUtils.isEmpty(this.l);
        boolean z1 = TextUtils.isEmpty(this.m);
        int v2 = 8;
        this.q.setVisibility((z1 ? 8 : 0));
        LinearLayout linearLayout1 = this.o;
        if(!z || !z1) {
            v2 = 0;
        }
        linearLayout1.setVisibility(v2);
        if(this.o.getParent() == null) {
            this.addView(this.o);
        }
    }

    public static int b(View view0, int v, int v1, int v2, boolean z) {
        int v3 = view0.getMeasuredWidth();
        int v4 = view0.getMeasuredHeight();
        int v5 = (v2 - v4) / 2 + v1;
        if(z) {
            view0.layout(v - v3, v5, v, v4 + v5);
            return -v3;
        }
        view0.layout(v, v5, v + v3, v4 + v5);
        return v3;
    }

    public final void c(int v) {
        if(v != this.getVisibility()) {
            super.setVisibility(v);
        }
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new ViewGroup.MarginLayoutParams(this.getContext(), attributeSet0);
    }

    public int getAnimatedVisibility() {
        return this.getVisibility();
    }

    public int getContentHeight() {
        return this.i;
    }

    public CharSequence getSubtitle() {
        return this.m;
    }

    public CharSequence getTitle() {
        return this.l;
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        TypedArray typedArray0 = this.getContext().obtainStyledAttributes(null, a.a, 0x7F030005, 0);  // attr:actionBarStyle
        this.setContentHeight(typedArray0.getLayoutDimension(13, 0));
        typedArray0.recycle();
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 9) {
            this.k = false;
        }
        if(!this.k && (v == 9 && !super.onHoverEvent(motionEvent0))) {
            this.k = true;
        }
        if(v != 3 && v != 10) {
            return true;
        }
        this.k = false;
        return true;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getLayoutDirection() == 1 ? v2 - v - this.getPaddingRight() : this.getPaddingLeft();
        int v5 = this.getPaddingTop();
        int v6 = v3 - v1 - this.getPaddingTop() - this.getPaddingBottom();
        if(this.o != null && this.n == null && this.o.getVisibility() != 8) {
            v4 += ActionBarContextView.b(this.o, v4, v5, v6, true);
        }
        View view0 = this.n;
        if(view0 != null) {
            ActionBarContextView.b(view0, v4, v5, v6, true);
        }
        this.getPaddingLeft();
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v2 = 0x40000000;
        if(View.MeasureSpec.getMode(v) != 0x40000000) {
            throw new IllegalStateException(this.getClass().getSimpleName() + " can only be used with android:layout_width=\"match_parent\" (or fill_parent)");
        }
        if(View.MeasureSpec.getMode(v1) == 0) {
            throw new IllegalStateException(this.getClass().getSimpleName() + " can only be used with android:layout_height=\"wrap_content\"");
        }
        int v3 = View.MeasureSpec.getSize(v);
        int v4 = this.i > 0 ? this.i : View.MeasureSpec.getSize(v1);
        int v5 = this.getPaddingTop();
        int v6 = this.getPaddingBottom() + v5;
        int v7 = v3 - this.getPaddingLeft() - this.getPaddingRight();
        int v8 = v4 - v6;
        int v9 = View.MeasureSpec.makeMeasureSpec(v8, 0x80000000);
        LinearLayout linearLayout0 = this.o;
        if(linearLayout0 != null && this.n == null) {
            if(this.t) {
                this.o.measure(0, v9);
                int v11 = this.o.getMeasuredWidth();
                boolean z = v11 <= v7;
                if(z) {
                    v7 -= v11;
                }
                this.o.setVisibility((z ? 0 : 8));
            }
            else {
                linearLayout0.measure(View.MeasureSpec.makeMeasureSpec(v7, 0x80000000), v9);
                v7 = Math.max(0, v7 - linearLayout0.getMeasuredWidth());
            }
        }
        View view0 = this.n;
        if(view0 != null) {
            ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
            int v12 = viewGroup$LayoutParams0.width;
            if(v12 >= 0) {
                v7 = Math.min(v12, v7);
            }
            int v13 = viewGroup$LayoutParams0.height;
            if(v13 == -2) {
                v2 = 0x80000000;
            }
            if(v13 >= 0) {
                v8 = Math.min(v13, v8);
            }
            this.n.measure(View.MeasureSpec.makeMeasureSpec(v7, (v12 == -2 ? 0x80000000 : 0x40000000)), View.MeasureSpec.makeMeasureSpec(v8, v2));
        }
        if(this.i <= 0) {
            int v14 = this.getChildCount();
            int v15 = 0;
            for(int v10 = 0; v10 < v14; ++v10) {
                int v16 = this.getChildAt(v10).getMeasuredHeight() + v6;
                if(v16 > v15) {
                    v15 = v16;
                }
            }
            this.setMeasuredDimension(v3, v15);
            return;
        }
        this.setMeasuredDimension(v3, v4);
    }

    @Override  // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.j = false;
        }
        if(!this.j && (v == 0 && !super.onTouchEvent(motionEvent0))) {
            this.j = true;
        }
        if(v != 1 && v != 3) {
            return true;
        }
        this.j = false;
        return true;
    }

    public void setContentHeight(int v) {
        this.i = v;
    }

    public void setCustomView(View view0) {
        View view1 = this.n;
        if(view1 != null) {
            this.removeView(view1);
        }
        this.n = view0;
        if(view0 != null) {
            LinearLayout linearLayout0 = this.o;
            if(linearLayout0 != null) {
                this.removeView(linearLayout0);
                this.o = null;
            }
        }
        if(view0 != null) {
            this.addView(view0);
        }
        this.requestLayout();
    }

    public void setSubtitle(CharSequence charSequence0) {
        this.m = charSequence0;
        this.a();
    }

    public void setTitle(CharSequence charSequence0) {
        this.l = charSequence0;
        this.a();
        x.e(this, charSequence0);
    }

    public void setTitleOptional(boolean z) {
        if(z != this.t) {
            this.requestLayout();
        }
        this.t = z;
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        this.c(v);
    }

    @Override  // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}

