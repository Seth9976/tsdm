package androidx.recyclerview.widget;

import O1.b;
import Z.E;
import Z.l;
import Z.m;
import Z.v;
import Z.w;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import s3.h;
import z2.d;

public class LinearLayoutManager extends v {
    public final int h;
    public d i;
    public final b j;
    public final boolean k;
    public final boolean l;
    public boolean m;
    public final boolean n;
    public m o;

    public LinearLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
        this.h = 1;
        this.k = false;
        this.l = false;
        this.m = false;
        this.n = true;
        this.o = null;
        l l0 = new l(0);
        l0.b = -1;
        l0.c = 0x80000000;
        l0.d = false;
        l0.e = false;
        l l1 = v.w(context0, attributeSet0, v, v1);
        int v2 = l1.b;
        if(v2 != 0 && v2 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + v2);
        }
        this.a(null);
        if(v2 != this.h || this.j == null) {
            this.j = b.J0(this, v2);
            this.h = v2;
            this.H();
        }
        boolean z = l1.d;
        this.a(null);
        if(z != this.k) {
            this.k = z;
            this.H();
        }
        this.Q(l1.e);
    }

    @Override  // Z.v
    public final void A(AccessibilityEvent accessibilityEvent0) {
        super.A(accessibilityEvent0);
        if(this.p() > 0) {
            View view0 = this.P(0, this.p(), false);
            if(view0 == null) {
                accessibilityEvent0.setFromIndex(-1);
                View view1 = this.P(this.p() - 1, -1, false);
                if(view1 == null) {
                    accessibilityEvent0.setToIndex(-1);
                    return;
                }
                ((w)view1.getLayoutParams()).getClass();
                throw null;
            }
            ((w)view0.getLayoutParams()).getClass();
            throw null;
        }
    }

    @Override  // Z.v
    public final void B(Parcelable parcelable0) {
        if(parcelable0 instanceof m) {
            this.o = (m)parcelable0;
            this.H();
        }
    }

    @Override  // Z.v
    public final Parcelable C() {
        m m0 = this.o;
        if(m0 != null) {
            Parcelable parcelable0 = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
            parcelable0.a = m0.a;
            parcelable0.b = m0.b;
            parcelable0.c = m0.c;
            return parcelable0;
        }
        Parcelable parcelable1 = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
        if(this.p() > 0) {
            this.M();
            parcelable1.c = this.l;
            if(this.l) {
                View view0 = this.o(0);
                parcelable1.b = this.j.M0() - this.j.K0(view0);
                v.v(view0);
                throw null;
            }
            v.v(this.o(0));
            throw null;
        }
        parcelable1.a = -1;
        return parcelable1;
    }

    public final int J(E e0) {
        if(this.p() == 0) {
            return 0;
        }
        this.M();
        View view0 = this.O(!this.n);
        View view1 = this.N(!this.n);
        return h.h(e0, this.j, view0, view1, this, this.n);
    }

    public final void K(E e0) {
        if(this.p() != 0) {
            this.M();
            View view0 = this.O(!this.n);
            View view1 = this.N(!this.n);
            if(this.p() != 0 && e0.a() != 0 && view0 != null && view1 != null) {
                ((w)view0.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    public final int L(E e0) {
        if(this.p() == 0) {
            return 0;
        }
        this.M();
        View view0 = this.O(!this.n);
        View view1 = this.N(!this.n);
        return h.i(e0, this.j, view0, view1, this, this.n);
    }

    public final void M() {
        if(this.i == null) {
            this.i = new d(29);
        }
    }

    // 去混淆评级： 低(20)
    public final View N(boolean z) {
        return this.l ? this.P(0, this.p(), z) : this.P(this.p() - 1, -1, z);
    }

    // 去混淆评级： 低(20)
    public final View O(boolean z) {
        return this.l ? this.P(this.p() - 1, -1, z) : this.P(0, this.p(), z);
    }

    public final View P(int v, int v1, boolean z) {
        this.M();
        int v2 = z ? 0x6003 : 320;
        return this.h == 0 ? this.c.n(v, v1, v2, 320) : this.d.n(v, v1, v2, 320);
    }

    public void Q(boolean z) {
        this.a(null);
        if(this.m == z) {
            return;
        }
        this.m = z;
        this.H();
    }

    @Override  // Z.v
    public final void a(String s) {
        if(this.o == null) {
            RecyclerView recyclerView0 = this.b;
            if(recyclerView0 != null) {
                recyclerView0.b(s);
            }
        }
    }

    @Override  // Z.v
    public final boolean b() {
        return this.h == 0;
    }

    @Override  // Z.v
    public final boolean c() {
        return this.h == 1;
    }

    @Override  // Z.v
    public final int f(E e0) {
        return this.J(e0);
    }

    @Override  // Z.v
    public final void g(E e0) {
        this.K(e0);
    }

    @Override  // Z.v
    public final int h(E e0) {
        return this.L(e0);
    }

    @Override  // Z.v
    public final int i(E e0) {
        return this.J(e0);
    }

    @Override  // Z.v
    public final void j(E e0) {
        this.K(e0);
    }

    @Override  // Z.v
    public final int k(E e0) {
        return this.L(e0);
    }

    @Override  // Z.v
    public w l() {
        return new w(-2, -2);
    }

    @Override  // Z.v
    public final boolean y() {
        return true;
    }

    @Override  // Z.v
    public final void z(RecyclerView recyclerView0) {
    }
}

