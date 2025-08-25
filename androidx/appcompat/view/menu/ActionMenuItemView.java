package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.View;
import android.widget.Button;
import n.a;
import n.b;
import n.h;
import n.j;
import n.p;
import n1.m;
import o.G;
import o.k;

public class ActionMenuItemView extends G implements View.OnClickListener, p, k {
    public j p;
    public CharSequence q;
    public Drawable r;
    public h s;
    public a t;
    public b u;
    public boolean v;
    public boolean w;
    public final int x;
    public int y;
    public final int z;

    public ActionMenuItemView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0);
        Resources resources0 = context0.getResources();
        this.v = this.h();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, h.a.c, 0, 0);
        this.x = typedArray0.getDimensionPixelSize(0, 0);
        typedArray0.recycle();
        this.z = (int)(resources0.getDisplayMetrics().density * 32.0f + 0.5f);
        this.setOnClickListener(this);
        this.y = -1;
        this.setSaveEnabled(false);
    }

    @Override  // n.p
    public final void a(j j0) {
        this.p = j0;
        this.setIcon(j0.getIcon());
        this.setTitle(j0.getTitleCondensed());
        this.setId(j0.a);
        this.setVisibility((j0.isVisible() ? 0 : 8));
        this.setEnabled(j0.isEnabled());
        if(j0.hasSubMenu() && this.t == null) {
            this.t = new a(this);
        }
    }

    @Override  // o.k
    public final boolean b() {
        return !TextUtils.isEmpty(this.getText());
    }

    @Override  // o.k
    public final boolean c() {
        return !TextUtils.isEmpty(this.getText()) && this.p.getIcon() == null;
    }

    @Override  // android.widget.TextView
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override  // n.p
    public j getItemData() {
        return this.p;
    }

    public final boolean h() {
        Configuration configuration0 = this.getContext().getResources().getConfiguration();
        return configuration0.screenWidthDp >= 480 || configuration0.screenWidthDp >= 640 && configuration0.screenHeightDp >= 480 || configuration0.orientation == 2;
    }

    public final void i() {
        int v = !TextUtils.isEmpty(this.q) & (this.r == null || (this.p.y & 4) == 4 && (this.v || this.w) ? 1 : 0);
        CharSequence charSequence0 = null;
        this.setText((v == 0 ? null : this.q));
        CharSequence charSequence1 = this.p.q;
        if(TextUtils.isEmpty(charSequence1)) {
            this.setContentDescription((v == 0 ? this.p.e : null));
        }
        else {
            this.setContentDescription(charSequence1);
        }
        CharSequence charSequence2 = this.p.r;
        if(TextUtils.isEmpty(charSequence2)) {
            if(v == 0) {
                charSequence0 = this.p.e;
            }
            m.n(this, charSequence0);
            return;
        }
        m.n(this, charSequence2);
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        h h0 = this.s;
        if(h0 != null) {
            h0.a(this.p);
        }
    }

    @Override  // android.widget.TextView
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.v = this.h();
        this.i();
    }

    @Override  // o.G
    public final void onMeasure(int v, int v1) {
        boolean z = TextUtils.isEmpty(this.getText());
        if(!z) {
            int v2 = this.y;
            if(v2 >= 0) {
                super.setPadding(v2, this.getPaddingTop(), this.getPaddingRight(), this.getPaddingBottom());
            }
        }
        super.onMeasure(v, v1);
        int v3 = View.MeasureSpec.getMode(v);
        int v4 = View.MeasureSpec.getSize(v);
        int v5 = this.getMeasuredWidth();
        int v6 = v3 == 0x80000000 ? Math.min(v4, this.x) : this.x;
        if(v3 != 0x40000000 && this.x > 0 && v5 < v6) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(v6, 0x40000000), v1);
        }
        if(z && this.r != null) {
            super.setPadding((this.getMeasuredWidth() - this.r.getBounds().width()) / 2, this.getPaddingTop(), this.getPaddingRight(), this.getPaddingBottom());
        }
    }

    @Override  // android.widget.TextView
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        super.onRestoreInstanceState(null);
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.TextView
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        return !this.p.hasSubMenu() || (this.t == null || !this.t.onTouch(this, motionEvent0)) ? super.onTouchEvent(motionEvent0) : true;
    }

    public void setCheckable(boolean z) {
    }

    public void setChecked(boolean z) {
    }

    public void setExpandedFormat(boolean z) {
        if(this.w != z) {
            this.w = z;
            j j0 = this.p;
            if(j0 != null) {
                j0.n.k = true;
                j0.n.o(true);
            }
        }
    }

    public void setIcon(Drawable drawable0) {
        this.r = drawable0;
        if(drawable0 != null) {
            int v = drawable0.getIntrinsicWidth();
            int v1 = drawable0.getIntrinsicHeight();
            int v2 = this.z;
            if(v > v2) {
                v1 = (int)(((float)v1) * (((float)v2) / ((float)v)));
                v = v2;
            }
            if(v1 > v2) {
                v = (int)(((float)v) * (((float)v2) / ((float)v1)));
            }
            else {
                v2 = v1;
            }
            drawable0.setBounds(0, 0, v, v2);
        }
        this.setCompoundDrawables(drawable0, null, null, null);
        this.i();
    }

    public void setItemInvoker(h h0) {
        this.s = h0;
    }

    @Override  // android.widget.TextView
    public final void setPadding(int v, int v1, int v2, int v3) {
        this.y = v;
        super.setPadding(v, v1, v2, v3);
    }

    public void setPopupCallback(b b0) {
        this.u = b0;
    }

    public void setTitle(CharSequence charSequence0) {
        this.q = charSequence0;
        this.i();
    }
}

