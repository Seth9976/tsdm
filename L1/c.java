package L1;

import B2.n;
import C2.L;
import K1.o;
import N1.N;
import N1.j;
import O1.h;
import Q1.S;
import Q1.b;
import Q1.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import m1.m;
import n1.l;
import n1.u;
import z1.i;

public final class c extends b {
    public final n m;
    public final z2.c n;
    public final e o;
    public final int p;
    public final L1.b q;
    public final f r;
    public final List s;
    public static final l2.b t;
    public static final l2.b u;

    static {
        l2.f f0 = l2.f.e("Function");
        c.t = new l2.b(o.j, f0);
        l2.f f1 = l2.f.e("KFunction");
        c.u = new l2.b(o.h, f1);
    }

    public c(n n0, z2.c c0, e e0, int v) {
        i.e(c0, "containingDeclaration");
        super(n0, e0.a(v));
        this.m = n0;
        this.n = c0;
        this.o = e0;
        this.p = v;
        this.q = new L1.b(this);
        this.r = new f(n0, this);  // 初始化器: Lv2/h;-><init>(LB2/n;LQ1/b;)V
        ArrayList arrayList0 = new ArrayList();
        D1.c c1 = new D1.c(1, v, 1);  // 初始化器: LD1/a;-><init>(III)V
        ArrayList arrayList1 = new ArrayList(n1.o.u(c1));
        Iterator iterator0 = c1.iterator();
        while(((D1.b)iterator0).k) {
            arrayList0.add(S.V0(this, 2, l2.f.e(("P" + ((D1.b)iterator0).a())), arrayList0.size(), this.m));
            arrayList1.add(m.a);
        }
        arrayList0.add(S.V0(this, 3, l2.f.e("R"), arrayList0.size(), this.m));
        this.s = l.Z(arrayList0);
    }

    @Override  // N1.h
    public final boolean A() {
        return false;
    }

    @Override  // N1.e
    public final Collection B0() {
        return u.i;
    }

    @Override  // N1.x
    public final boolean E() {
        return false;
    }

    @Override  // N1.e
    public final boolean E0() {
        return false;
    }

    @Override  // N1.g
    public final L H() {
        return this.q;
    }

    @Override  // Q1.A
    public final v2.n J(D2.f f0) {
        return this.r;
    }

    @Override  // N1.e
    public final int L() {
        return 2;
    }

    @Override  // N1.e
    public final boolean N() {
        return false;
    }

    @Override  // N1.e
    public final Collection T() {
        return u.i;
    }

    @Override  // N1.e
    public final N1.S V() {
        return null;
    }

    @Override  // N1.e
    public final k a0() {
        return null;
    }

    @Override  // N1.e
    public final v2.n b0() {
        return v2.m.b;
    }

    @Override  // N1.e
    public final N1.n c() {
        i.d(N1.o.e, "PUBLIC");
        return N1.o.e;
    }

    @Override  // N1.e
    public final int j() {
        return 4;
    }

    @Override  // N1.e
    public final boolean k() {
        return false;
    }

    @Override  // N1.e
    public final boolean k0() {
        return false;
    }

    @Override  // N1.j
    public final j l() {
        return this.n;
    }

    @Override  // N1.x
    public final boolean m0() {
        return false;
    }

    @Override  // N1.k
    public final N n() {
        return N.c;
    }

    @Override  // N1.e
    public final List r() {
        return this.s;
    }

    @Override  // O1.a
    public final O1.i s() {
        return h.a;
    }

    @Override
    public final String toString() {
        String s = this.getName().b();
        i.d(s, "name.asString()");
        return s;
    }

    @Override  // N1.e
    public final boolean u() {
        return false;
    }

    @Override  // N1.x
    public final boolean z() {
        return false;
    }
}

