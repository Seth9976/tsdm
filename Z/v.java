package Z;

import I1.u;
import L0.a;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public abstract class v {
    public u a;
    public RecyclerView b;
    public final a c;
    public final a d;
    public boolean e;
    public int f;
    public int g;

    public v() {
        Z.u u0 = new Z.u(this, 0);
        Z.u u1 = new Z.u(this, 1);
        this.c = new a(u0);
        this.d = new a(u1);
        this.e = false;
    }

    public void A(AccessibilityEvent accessibilityEvent0) {
        boolean z = true;
        RecyclerView recyclerView0 = this.b;
        if(recyclerView0 != null && accessibilityEvent0 != null) {
            if(!recyclerView0.canScrollVertically(1) && !this.b.canScrollVertically(-1) && !this.b.canScrollHorizontally(-1) && !this.b.canScrollHorizontally(1)) {
                z = false;
            }
            accessibilityEvent0.setScrollable(z);
            this.b.getClass();
        }
    }

    public abstract void B(Parcelable arg1);

    public abstract Parcelable C();

    public void D(int v) {
    }

    public final void E() {
        int v = this.p();
        if(v - 1 < 0) {
            return;
        }
        RecyclerView.j(this.o(v - 1));
        throw null;
    }

    public final void F(B b0) {
        int v = b0.a.size();
        ArrayList arrayList0 = b0.a;
        if(v - 1 < 0) {
            arrayList0.clear();
            if(v > 0) {
                this.b.invalidate();
            }
            return;
        }
        arrayList0.get(v - 1).getClass();
        throw new ClassCastException();
    }

    public final boolean G(RecyclerView recyclerView0, View view0, Rect rect0, boolean z, boolean z1) {
        int v = this.s();
        int v1 = this.u();
        int v2 = this.f;
        int v3 = this.t();
        int v4 = this.g;
        int v5 = this.r();
        int v6 = view0.getLeft() + rect0.left - view0.getScrollX();
        int v7 = view0.getTop() + rect0.top - view0.getScrollY();
        int v8 = v6 - v;
        int v9 = Math.min(0, v8);
        int v10 = v7 - v1;
        int v11 = Math.min(0, v10);
        int v12 = rect0.width() + v6 - (v2 - v3);
        int v13 = Math.max(0, v12);
        int v14 = Math.max(0, rect0.height() + v7 - (v4 - v5));
        if(this.b.getLayoutDirection() != 1) {
            if(v9 == 0) {
                v9 = Math.min(v8, v13);
            }
            v13 = v9;
        }
        else if(v13 == 0) {
            v13 = Math.max(v9, v12);
        }
        if(v11 == 0) {
            v11 = Math.min(v10, v14);
        }
        if(z1) {
            View view1 = recyclerView0.getFocusedChild();
            if(view1 == null) {
                return false;
            }
            int v15 = this.s();
            int v16 = this.u();
            int v17 = this.f;
            int v18 = this.t();
            int v19 = this.g;
            int v20 = this.r();
            Rect rect1 = this.b.o;
            w w0 = (w)view1.getLayoutParams();
            rect1.set(view1.getLeft() - w0.a.left - w0.leftMargin, view1.getTop() - w0.a.top - w0.topMargin, view1.getRight() + w0.a.right + w0.rightMargin, view1.getBottom() + w0.a.bottom + w0.bottomMargin);
            if(rect1.left - v13 < v17 - v18 && rect1.right - v13 > v15 && rect1.top - v11 < v19 - v20 && rect1.bottom - v11 > v16) {
                goto label_37;
            }
            return false;
        }
    label_37:
        if(v13 == 0 && v11 == 0) {
            return false;
        }
        if(z) {
            recyclerView0.scrollBy(v13, v11);
            return true;
        }
        recyclerView0.r(v13, v11);
        return true;
    }

    public final void H() {
        RecyclerView recyclerView0 = this.b;
        if(recyclerView0 != null) {
            recyclerView0.requestLayout();
        }
    }

    public final void I(RecyclerView recyclerView0) {
        if(recyclerView0 == null) {
            this.b = null;
            this.a = null;
            this.f = 0;
            this.g = 0;
            return;
        }
        this.b = recyclerView0;
        this.a = recyclerView0.l;
        this.f = recyclerView0.getWidth();
        this.g = recyclerView0.getHeight();
    }

    public abstract void a(String arg1);

    public abstract boolean b();

    public abstract boolean c();

    public boolean d(w w0) {
        return w0 != null;
    }

    public static int e(int v, int v1, int v2) {
        int v3 = View.MeasureSpec.getMode(v);
        int v4 = View.MeasureSpec.getSize(v);
        switch(v3) {
            case 0x80000000: {
                return Math.min(v4, Math.max(v1, v2));
            }
            case 0x40000000: {
                return v4;
            }
            default: {
                return Math.max(v1, v2);
            }
        }
    }

    public abstract int f(E arg1);

    public abstract void g(E arg1);

    public abstract int h(E arg1);

    public abstract int i(E arg1);

    public abstract void j(E arg1);

    public abstract int k(E arg1);

    public abstract w l();

    public w m(Context context0, AttributeSet attributeSet0) {
        return new w(context0, attributeSet0);
    }

    public w n(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(viewGroup$LayoutParams0 instanceof w) {
            return new w(((w)viewGroup$LayoutParams0));
        }
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new w(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new w(viewGroup$LayoutParams0);
    }

    public final View o(int v) {
        u u0 = this.a;
        if(u0 != null) {
            if(v >= 0) {
                int v1 = ((RecyclerView)((B2.a)u0.j).j).getChildCount();
                for(int v2 = v; v2 < v1; v2 += v3) {
                    b b0 = (b)u0.k;
                    int v3 = v - (v2 - b0.a(v2));
                    if(v3 == 0) {
                        int v4;
                        for(v4 = v2; b0.b(v4); ++v4) {
                        }
                        return ((RecyclerView)((B2.a)u0.j).j).getChildAt(v4);
                    }
                }
            }
            return ((RecyclerView)((B2.a)u0.j).j).getChildAt(-1);
        }
        return null;
    }

    public final int p() {
        u u0 = this.a;
        return u0 == null ? 0 : ((RecyclerView)((B2.a)u0.j).j).getChildCount() - ((ArrayList)u0.l).size();
    }

    public int q(B b0, E e0) {
        RecyclerView recyclerView0 = this.b;
        if(recyclerView0 != null) {
            recyclerView0.getClass();
        }
        return 1;
    }

    public final int r() {
        return this.b == null ? 0 : this.b.getPaddingBottom();
    }

    public final int s() {
        return this.b == null ? 0 : this.b.getPaddingLeft();
    }

    public final int t() {
        return this.b == null ? 0 : this.b.getPaddingRight();
    }

    public final int u() {
        return this.b == null ? 0 : this.b.getPaddingTop();
    }

    public static void v(View view0) {
        ((w)view0.getLayoutParams()).getClass();
        throw null;
    }

    public static l w(Context context0, AttributeSet attributeSet0, int v, int v1) {
        l l0 = new l(1);
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, Y.a.a, v, v1);
        l0.b = typedArray0.getInt(0, 1);
        l0.c = typedArray0.getInt(9, 1);
        l0.d = typedArray0.getBoolean(8, false);
        l0.e = typedArray0.getBoolean(10, false);
        typedArray0.recycle();
        return l0;
    }

    public int x(B b0, E e0) {
        RecyclerView recyclerView0 = this.b;
        if(recyclerView0 != null) {
            recyclerView0.getClass();
        }
        return 1;
    }

    public abstract boolean y();

    public abstract void z(RecyclerView arg1);
}

