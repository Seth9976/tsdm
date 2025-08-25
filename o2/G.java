package o2;

import C2.B;
import C2.x;
import N1.A;
import N1.S;
import N1.U;
import N1.e;
import N1.j;
import N1.u;
import Q1.L;
import l2.b;
import l2.c;
import l2.f;
import z1.i;

public abstract class g {
    static {
        b.j(new c("kotlin.jvm.JvmInline"));
    }

    public static final boolean a(N1.c c0) {
        i.e(c0, "<this>");
        if(c0 instanceof L) {
            N1.L l0 = ((L)c0).S0();
            i.d(l0, "correspondingProperty");
            return g.d(l0);
        }
        return false;
    }

    public static final boolean b(j j0) {
        i.e(j0, "<this>");
        return j0 instanceof e && ((e)j0).V() instanceof u;
    }

    public static final boolean c(x x0) {
        i.e(x0, "<this>");
        N1.g g0 = x0.I0().i();
        return g0 == null ? false : g.b(g0);
    }

    public static final boolean d(U u0) {
        if(u0.g0() == null) {
            j j0 = u0.l();
            f f0 = null;
            e e0 = j0 instanceof e ? ((e)j0) : null;
            if(e0 != null) {
                S s0 = e0.V();
                u u1 = s0 instanceof u ? ((u)s0) : null;
                if(u1 != null) {
                    f0 = u1.a;
                }
            }
            return i.a(f0, u0.getName());
        }
        return false;
    }

    // 去混淆评级： 低(30)
    public static final boolean e(j j0) {
        return g.b(j0) || j0 instanceof e && ((e)j0).V() instanceof A;
    }

    public static final B f(x x0) {
        i.e(x0, "<this>");
        N1.g g0 = x0.I0().i();
        e e0 = g0 instanceof e ? ((e)g0) : null;
        if(e0 != null) {
            S s0 = e0.V();
            u u0 = s0 instanceof u ? ((u)s0) : null;
            return u0 == null ? null : ((B)u0.b);
        }
        return null;
    }
}

