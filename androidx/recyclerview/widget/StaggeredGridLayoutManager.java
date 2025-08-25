package androidx.recyclerview.widget;

import O1.b;
import Z.B;
import Z.E;
import Z.J;
import Z.L;
import Z.M;
import Z.N;
import Z.l;
import Z.n;
import Z.v;
import Z.w;
import android.content.Context;
import android.graphics.Rect;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.accessibility.AccessibilityEvent;
import java.util.BitSet;
import s3.h;

public class StaggeredGridLayoutManager extends v {
    public final int h;
    public final N[] i;
    public final b j;
    public final b k;
    public final int l;
    public final boolean m;
    public final boolean n;
    public final L o;
    public final int p;
    public M q;
    public final boolean r;
    public final D.b s;

    public StaggeredGridLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
        this.h = -1;
        this.m = false;
        this.n = false;
        L l0 = new L();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.o = l0;
        this.p = 2;
        new Rect();
        new n(this, 3);
        this.r = true;
        this.s = new D.b(this, 4);
        l l1 = v.w(context0, attributeSet0, v, v1);
        int v3 = l1.b;
        if(v3 != 0 && v3 != 1) {
            throw new IllegalArgumentException("invalid orientation.");
        }
        this.a(null);
        if(v3 != this.l) {
            this.l = v3;
            this.j = this.k;
            this.k = this.j;
            this.H();
        }
        int v4 = l1.c;
        this.a(null);
        if(v4 != this.h) {
            l0.a = null;
            this.H();
            this.h = v4;
            new BitSet(this.h);
            this.i = new N[this.h];
            for(int v2 = 0; v2 < this.h; ++v2) {
                this.i[v2] = new N(this, v2);
            }
            this.H();
        }
        boolean z = l1.d;
        this.a(null);
        M m0 = this.q;
        if(m0 != null && m0.h != z) {
            m0.h = z;
        }
        this.m = z;
        this.H();
        this.j = b.J0(this, this.l);
        this.k = b.J0(this, 1 - this.l);
    }

    @Override  // Z.v
    public final void A(AccessibilityEvent accessibilityEvent0) {
        super.A(accessibilityEvent0);
        if(this.p() > 0) {
            View view0 = this.O(false);
            if(view0 != null && this.N(false) != null) {
                ((w)view0.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    @Override  // Z.v
    public final void B(Parcelable parcelable0) {
        if(parcelable0 instanceof M) {
            this.q = (M)parcelable0;
            this.H();
        }
    }

    @Override  // Z.v
    public final Parcelable C() {
        M m0 = this.q;
        if(m0 != null) {
            Parcelable parcelable0 = new M();  // 初始化器: Ljava/lang/Object;-><init>()V
            parcelable0.c = m0.c;
            parcelable0.a = m0.a;
            parcelable0.b = m0.b;
            parcelable0.d = m0.d;
            parcelable0.e = m0.e;
            parcelable0.f = m0.f;
            parcelable0.h = m0.h;
            parcelable0.i = m0.i;
            parcelable0.j = m0.j;
            parcelable0.g = m0.g;
            return parcelable0;
        }
        Parcelable parcelable1 = new M();  // 初始化器: Ljava/lang/Object;-><init>()V
        parcelable1.h = this.m;
        parcelable1.i = false;
        parcelable1.j = false;
        parcelable1.e = 0;
        if(this.p() > 0) {
            this.P();
            parcelable1.a = 0;
            View view0 = this.n ? this.N(true) : this.O(true);
            if(view0 == null) {
                parcelable1.b = -1;
                parcelable1.c = this.h;
                parcelable1.d = new int[this.h];
                for(int v = 0; v < this.h; ++v) {
                    N n0 = this.i[v];
                    int v1 = n0.b;
                    if(v1 == 0x80000000) {
                        if(n0.a.size() == 0) {
                            v1 = 0x80000000;
                        }
                        else {
                            View view1 = (View)n0.a.get(0);
                            J j0 = (J)view1.getLayoutParams();
                            n0.b = n0.e.j.L0(view1);
                            j0.getClass();
                            v1 = n0.b;
                        }
                    }
                    if(v1 != 0x80000000) {
                        v1 -= this.j.N0();
                    }
                    parcelable1.d[v] = v1;
                }
                return parcelable1;
            }
            ((w)view0.getLayoutParams()).getClass();
            throw null;
        }
        parcelable1.a = -1;
        parcelable1.b = -1;
        parcelable1.c = 0;
        return parcelable1;
    }

    @Override  // Z.v
    public final void D(int v) {
        if(v == 0) {
            this.J();
        }
    }

    public final boolean J() {
        int v = this.h;
        boolean z = this.n;
        if(this.p() != 0 && this.p != 0 && this.e) {
            if(z) {
                this.Q();
                this.P();
            }
            else {
                this.P();
                this.Q();
            }
            int v1 = this.p();
            int v2 = v1 - 1;
            new BitSet(v).set(0, v, true);
            if(this.l == 1) {
                boolean z1 = this.b.getLayoutDirection() == 1;
            }
            if(z) {
                v1 = -1;
            }
            else {
                v2 = 0;
            }
            if(v2 == v1) {
                return false;
            }
            ((J)this.o(v2).getLayoutParams()).getClass();
            throw null;
        }
        return false;
    }

    public final int K(E e0) {
        if(this.p() == 0) {
            return 0;
        }
        View view0 = this.O(!this.r);
        View view1 = this.N(!this.r);
        return h.h(e0, this.j, view0, view1, this, this.r);
    }

    public final void L(E e0) {
        if(this.p() != 0) {
            View view0 = this.O(!this.r);
            View view1 = this.N(!this.r);
            if(this.p() != 0 && e0.a() != 0 && view0 != null && view1 != null) {
                ((w)view0.getLayoutParams()).getClass();
                throw null;
            }
        }
    }

    public final int M(E e0) {
        if(this.p() == 0) {
            return 0;
        }
        View view0 = this.O(!this.r);
        View view1 = this.N(!this.r);
        return h.i(e0, this.j, view0, view1, this, this.r);
    }

    public final View N(boolean z) {
        int v = this.j.N0();
        int v1 = this.j.M0();
        int v2 = this.p() - 1;
        View view0 = null;
        while(v2 >= 0) {
            View view1 = this.o(v2);
            int v3 = this.j.L0(view1);
            int v4 = this.j.K0(view1);
            if(v4 > v && v3 < v1) {
                if(v4 <= v1 || !z) {
                    return view1;
                }
                if(view0 == null) {
                    view0 = view1;
                }
            }
            --v2;
        }
        return view0;
    }

    public final View O(boolean z) {
        int v = this.j.N0();
        int v1 = this.j.M0();
        int v2 = this.p();
        View view0 = null;
        for(int v3 = 0; v3 < v2; ++v3) {
            View view1 = this.o(v3);
            int v4 = this.j.L0(view1);
            if(this.j.K0(view1) > v && v4 < v1) {
                if(v4 >= v || !z) {
                    return view1;
                }
                if(view0 == null) {
                    view0 = view1;
                }
            }
        }
        return view0;
    }

    public final void P() {
        if(this.p() == 0) {
            return;
        }
        v.v(this.o(0));
        throw null;
    }

    public final void Q() {
        int v = this.p();
        if(v == 0) {
            return;
        }
        v.v(this.o(v - 1));
        throw null;
    }

    @Override  // Z.v
    public final void a(String s) {
        if(this.q == null) {
            RecyclerView recyclerView0 = this.b;
            if(recyclerView0 != null) {
                recyclerView0.b(s);
            }
        }
    }

    @Override  // Z.v
    public final boolean b() {
        return this.l == 0;
    }

    @Override  // Z.v
    public final boolean c() {
        return this.l == 1;
    }

    @Override  // Z.v
    public final boolean d(w w0) {
        return w0 instanceof J;
    }

    @Override  // Z.v
    public final int f(E e0) {
        return this.K(e0);
    }

    @Override  // Z.v
    public final void g(E e0) {
        this.L(e0);
    }

    @Override  // Z.v
    public final int h(E e0) {
        return this.M(e0);
    }

    @Override  // Z.v
    public final int i(E e0) {
        return this.K(e0);
    }

    @Override  // Z.v
    public final void j(E e0) {
        this.L(e0);
    }

    @Override  // Z.v
    public final int k(E e0) {
        return this.M(e0);
    }

    @Override  // Z.v
    public final w l() {
        return this.l == 0 ? new J(-2, -1) : new J(-1, -2);  // 初始化器: LZ/w;-><init>(II)V / 初始化器: LZ/w;-><init>(II)V
    }

    @Override  // Z.v
    public final w m(Context context0, AttributeSet attributeSet0) {
        return new J(context0, attributeSet0);  // 初始化器: LZ/w;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    }

    // 去混淆评级： 低(20)
    @Override  // Z.v
    public final w n(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new J(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new J(viewGroup$LayoutParams0);  // 初始化器: LZ/w;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V / 初始化器: LZ/w;-><init>(Landroid/view/ViewGroup$LayoutParams;)V
    }

    @Override  // Z.v
    public final int q(B b0, E e0) {
        if(this.l == 1) {
            return this.h;
        }
        super.q(b0, e0);
        return 1;
    }

    @Override  // Z.v
    public final int x(B b0, E e0) {
        if(this.l == 0) {
            return this.h;
        }
        super.x(b0, e0);
        return 1;
    }

    @Override  // Z.v
    public final boolean y() {
        return this.p != 0;
    }

    @Override  // Z.v
    public final void z(RecyclerView recyclerView0) {
        RecyclerView recyclerView1 = this.b;
        if(recyclerView1 != null) {
            recyclerView1.removeCallbacks(this.s);
        }
        for(int v = 0; v < this.h; ++v) {
            N n0 = this.i[v];
            n0.a.clear();
            n0.b = 0x80000000;
            n0.c = 0x80000000;
        }
        recyclerView0.requestLayout();
    }
}

