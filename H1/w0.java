package H1;

import A2.x;
import E1.C;
import N1.N;
import N1.j;
import N1.t;
import Q1.L;
import Q1.M;
import Q1.o;
import T1.r;
import T1.s;
import T1.u;
import W1.w;
import Y1.f;
import Y1.g;
import b.a;
import g2.G;
import g2.y;
import java.lang.reflect.Method;
import k2.e;
import l2.b;
import l2.c;
import s2.d;
import s3.h;
import z1.i;

public abstract class w0 {
    public static final b a;

    static {
        w0.a = b.j(new c("java.lang.Void"));
    }

    public static k a(t t0) {
        String s = C.F(t0);
        if(s == null) {
            if(t0 instanceof L) {
                String s1 = d.k(t0).getName().b();
                i.d(s1, "descriptor.propertyIfAccessor.name.asString()");
                return new k(new e(w.a(s1), h.f(t0, 1)));
            }
            if(t0 instanceof M) {
                String s2 = d.k(t0).getName().b();
                i.d(s2, "descriptor.propertyIfAccessor.name.asString()");
                return new k(new e(w.b(s2), h.f(t0, 1)));
            }
            s = ((o)t0).getName().b();
            i.d(s, "descriptor.name.asString()");
        }
        return new k(new e(s, h.f(t0, 1)));
    }

    public static t0 b(N1.L l0) {
        i.e(l0, "possiblyOverriddenProperty");
        N1.L l1 = ((N1.L)o2.e.t(l0)).a();
        i.d(l1, "unwrapFakeOverride(possi…rriddenProperty).original");
        k k0 = null;
        if(l1 instanceof x) {
            i.d(j2.k.d, "propertySignature");
            G g0 = ((x)l1).I;
            j2.e e0 = (j2.e)a.z(g0, j2.k.d);
            if(e0 != null) {
                return new n(l1, g0, e0, ((x)l1).J, ((x)l1).K);
            }
        }
        else if(l1 instanceof g) {
            N n0 = ((g)l1).n();
            S1.g g1 = n0 instanceof S1.g ? ((S1.g)n0) : null;
            s s0 = g1 == null ? null : g1.i;
            if(s0 instanceof u) {
                return new l(((u)s0).a);
            }
            if(!(s0 instanceof T1.x)) {
                throw new p0("Incorrect resolution sequence for Java field " + l1 + " (source = " + s0 + ')', 0);
            }
            Method method0 = ((T1.x)s0).a;
            M m0 = l1.e();
            N n1 = m0 == null ? null : m0.n();
            S1.g g2 = n1 instanceof S1.g ? ((S1.g)n1) : null;
            s s1 = g2 == null ? null : g2.i;
            T1.x x0 = s1 instanceof T1.x ? ((T1.x)s1) : null;
            if(x0 != null) {
                k0 = x0.a;
            }
            return new m(method0, ((Method)k0));
        }
        L l2 = l1.b();
        i.b(l2);
        k k1 = w0.a(l2);
        M m1 = l1.e();
        if(m1 != null) {
            k0 = w0.a(m1);
        }
        return new H1.o(k1, k0);
    }

    public static t0 c(t t0) {
        s s0 = null;
        i.e(t0, "possiblySubstitutedFunction");
        t t1 = ((t)o2.e.t(t0)).a();
        i.d(t1, "unwrapFakeOverride(possi…titutedFunction).original");
        if(t1 instanceof A2.b) {
            m2.a a0 = ((A2.b)t1).o0();
            if(a0 instanceof y) {
                e e0 = k2.h.c(((y)a0), ((A2.b)t1).C0(), ((A2.b)t1).d0());
                if(e0 != null) {
                    return new k(e0);
                }
            }
            if(a0 instanceof g2.l) {
                e e1 = k2.h.a(((g2.l)a0), ((A2.b)t1).C0(), ((A2.b)t1).d0());
                if(e1 != null) {
                    j j0 = t0.l();
                    i.d(j0, "possiblySubstitutedFunction.containingDeclaration");
                    return o2.g.b(j0) ? new k(e1) : new H1.j(e1);
                }
            }
            return w0.a(t1);
        }
        if(t1 instanceof f) {
            N n0 = ((f)t1).n();
            S1.g g0 = n0 instanceof S1.g ? ((S1.g)n0) : null;
            s s1 = g0 == null ? null : g0.i;
            if(s1 instanceof T1.x) {
                s0 = (T1.x)s1;
            }
            if(s0 != null) {
                Method method0 = s0.a;
                if(method0 != null) {
                    return new H1.i(method0);
                }
            }
            throw new p0("Incorrect resolution sequence for Java method " + t1, 0);
        }
        if(t1 instanceof Y1.b) {
            N n1 = ((Y1.b)t1).n();
            S1.g g1 = n1 instanceof S1.g ? ((S1.g)n1) : null;
            if(g1 != null) {
                s0 = g1.i;
            }
            if(s0 instanceof r) {
                return new H1.h(((r)s0).a);
            }
            if(!(s0 instanceof T1.o) || !((T1.o)s0).a.isAnnotation()) {
                throw new p0("Incorrect resolution sequence for Java constructor " + t1 + " (" + s0 + ')', 0);
            }
            return new H1.g(((T1.o)s0).a);
        }
        if((!((o)t1).getName().equals(K1.o.c) || !o2.m.n(t1)) && (!((o)t1).getName().equals(K1.o.a) || !o2.m.n(t1)) && (!i.a(((o)t1).getName(), M1.a.e) || !t1.y0().isEmpty())) {
            throw new p0("Unknown origin of " + t1 + " (" + t1.getClass() + ')', 0);
        }
        return w0.a(t1);
    }
}

