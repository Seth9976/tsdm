package s2;

import L2.l;
import N1.E;
import N1.K;
import N1.c;
import N1.g;
import N1.h;
import N1.j;
import N1.k;
import N1.z;
import Q1.I;
import Q1.U;
import l2.e;
import l2.f;
import n1.m;
import z1.i;
import z1.s;

public abstract class d {
    public static final int a;

    static {
        f.e("value");
    }

    public static final boolean a(U u0) {
        Boolean boolean0 = l.g(m.j(u0), a.j, b.q);
        i.d(boolean0, "ifAny(\n        listOf(th…eclaresDefaultValue\n    )");
        return boolean0.booleanValue();
    }

    public static c b(c c0, y1.b b0) {
        i.e(c0, "<this>");
        s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        return (c)l.e(m.j(c0), new a(1), new L2.a(s0, b0));
    }

    public static final l2.c c(k k0) {
        i.e(k0, "<this>");
        e e0 = d.h(k0);
        if(!e0.d()) {
            e0 = null;
        }
        return e0 == null ? null : e0.g();
    }

    public static final N1.e d(O1.c c0) {
        i.e(c0, "<this>");
        g g0 = c0.d().I0().i();
        return g0 instanceof N1.e ? ((N1.e)g0) : null;
    }

    public static final K1.i e(j j0) {
        i.e(j0, "<this>");
        return d.j(j0).g();
    }

    public static final l2.b f(g g0) {
        if(g0 != null) {
            j j0 = g0.l();
            if(j0 != null) {
                if(j0 instanceof E) {
                    f f0 = g0.getName();
                    return new l2.b(((Q1.E)(((E)j0))).m, f0);
                }
                if(j0 instanceof h) {
                    l2.b b0 = d.f(((g)j0));
                    return b0 == null ? null : b0.d(g0.getName());
                }
            }
        }
        return null;
    }

    public static final l2.c g(j j0) {
        i.e(j0, "<this>");
        l2.c c0 = o2.e.h(j0);
        if(c0 == null) {
            c0 = o2.e.g(j0.l()).b(j0.getName()).g();
        }
        if(c0 != null) {
            return c0;
        }
        o2.e.a(4);
        throw null;
    }

    public static final e h(j j0) {
        i.e(j0, "<this>");
        e e0 = o2.e.g(j0);
        i.d(e0, "getFqName(this)");
        return e0;
    }

    public static final void i(z z0) {
        i.e(z0, "<this>");
        if(z0.x(D2.g.a) != null) {
            throw new ClassCastException();
        }
    }

    public static final z j(j j0) {
        i.e(j0, "<this>");
        z z0 = o2.e.d(j0);
        i.d(z0, "getContainingModule(this)");
        return z0;
    }

    public static final c k(c c0) {
        i.e(c0, "<this>");
        if(c0 instanceof K) {
            c0 = ((I)(((K)c0))).S0();
            i.d(c0, "correspondingProperty");
        }
        return c0;
    }
}

