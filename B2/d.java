package b2;

import C2.B;
import C2.I;
import C2.L;
import C2.O;
import C2.P;
import C2.T;
import C2.c;
import C2.x;
import K1.i;
import L0.a;
import N1.Q;
import N1.e;
import N1.g;
import Z.n;
import java.util.ArrayList;
import java.util.List;
import m1.f;
import n1.m;
import n1.o;
import s3.h;

public final class d extends T {
    public final a b;
    public static final b2.a c;
    public static final b2.a d;

    static {
        d.c = h.J(2, false, null, 5).b(3);
        d.d = h.J(2, false, null, 5).b(2);
    }

    public d() {
        this.b = new a(new n(8));
    }

    @Override  // C2.T
    public final O d(x x0) {
        return new P(this.h(x0, new b2.a(2, false, false, null, 62)));
    }

    public final f g(B b0, e e0, b2.a a0) {
        if(b0.I0().k().isEmpty()) {
            return new f(b0, Boolean.FALSE);
        }
        if(i.y(b0)) {
            O o0 = (O)b0.v0().get(0);
            int v = o0.a();
            x x0 = o0.b();
            z1.i.d(x0, "componentTypeProjection.type");
            List list0 = m.j(new P(v, this.h(x0, a0)));
            return new f(C2.d.r(b0.H0(), b0.I0(), list0, b0.J0()), Boolean.FALSE);
        }
        if(c.i(b0)) {
            String[] arr_s = {b0.I0().toString()};
            return new f(E2.i.c(E2.h.v, arr_s), Boolean.FALSE);
        }
        v2.n n0 = e0.X(this);
        z1.i.d(n0, "declaration.getMemberScope(this)");
        I i0 = b0.H0();
        L l0 = e0.H();
        z1.i.d(l0, "declaration.typeConstructor");
        List list1 = e0.H().k();
        z1.i.d(list1, "declaration.typeConstructor.parameters");
        ArrayList arrayList0 = new ArrayList(o.u(list1));
        for(Object object0: list1) {
            z1.i.d(((Q)object0), "parameter");
            x x1 = this.b.t(((Q)object0), a0);
            arrayList0.add(n.e(((Q)object0), a0, this.b, x1));
        }
        return new f(C2.d.t(i0, l0, arrayList0, b0.J0(), n0, new C2.f(e0, this, b0, a0)), Boolean.TRUE);
    }

    public final x h(x x0, b2.a a0) {
        g g0 = x0.I0().i();
        if(g0 instanceof Q) {
            a0.getClass();
            b2.a a1 = b2.a.a(a0, 0, true, null, null, 59);
            return this.h(this.b.t(((Q)g0), a1), a0);
        }
        if(!(g0 instanceof e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + g0).toString());
        }
        g g1 = c.y(x0).I0().i();
        if(!(g1 instanceof e)) {
            throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + g1 + "\" while for lower it\'s \"" + g0 + '\"').toString());
        }
        f f0 = this.g(c.k(x0), ((e)g0), d.c);
        B b0 = (B)f0.i;
        f f1 = this.g(c.y(x0), ((e)g1), d.d);
        B b1 = (B)f1.i;
        return !((Boolean)f0.j).booleanValue() && !((Boolean)f1.j).booleanValue() ? C2.d.j(b0, b1) : new b2.f(b0, b1);
    }
}

