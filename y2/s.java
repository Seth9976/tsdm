package y2;

import A2.B;
import A2.a;
import A2.o;
import C2.x;
import N1.E;
import N1.N;
import N1.O;
import N1.j;
import O1.g;
import O1.h;
import Q1.L;
import Q1.M;
import Q1.U;
import Q1.t;
import Q1.w;
import e2.c;
import g2.A;
import g2.G;
import g2.Q;
import g2.Z;
import g2.f0;
import g2.z;
import i2.b;
import i2.e;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import l2.f;
import m2.l;
import n1.m;
import n1.n;
import n1.y;
import o.M0;
import s2.d;
import z1.i;

public final class s {
    public final k a;
    public final c b;

    public s(k k0) {
        i.e(k0, "c");
        super();
        this.a = k0;
        this.b = new c(k0.a.b, k0.a.l);
    }

    public final v a(j j0) {
        if(j0 instanceof E) {
            return new u(((Q1.E)(((E)j0))).m, this.a.b, this.a.d, this.a.g);
        }
        return j0 instanceof o ? ((o)j0).D : null;
    }

    public final O1.i b(l l0, int v, int v1) {
        if(!e.c.c(v).booleanValue()) {
            return h.a;
        }
        y2.o o0 = new y2.o(this, l0, v1, 0);
        return new B(this.a.a.a, o0);
    }

    public final O1.i c(G g0, boolean z) {
        if(!e.c.c(g0.l).booleanValue()) {
            return h.a;
        }
        p p0 = new p(this, z, g0);
        return new B(this.a.a.a, p0);
    }

    public final A2.c d(g2.l l0, boolean z) {
        i.c(this.a.c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        O1.i i0 = this.b(l0, l0.l, 1);
        A2.c c0 = new A2.c(((N1.e)this.a.c), null, i0, z, 1, l0, this.a.b, this.a.d, this.a.e, this.a.g, null);
        k k0 = k.b(this.a, c0, n1.u.i);
        List list0 = l0.m;
        i.d(list0, "proto.valueParameterList");
        c0.g1(k0.i.g(list0, l0, 1), y.d(((f0)e.d.c(l0.l))));
        c0.c1(((N1.e)this.a.c).q());
        c0.z = ((N1.e)this.a.c).z();
        c0.D = !e.n.c(l0.l).booleanValue();
        return c0;
    }

    public final A2.y e(g2.y y0) {
        w w0;
        a a0;
        i.e(y0, "proto");
        int v = (y0.k & 1) == 1 ? y0.l : (y0.m >> 8 << 6) + (y0.m & 0x3F);
        O1.i i0 = this.b(y0, v, 1);
        g g0 = h.a;
        k k0 = this.a;
        if((y0.k & 0x20) != 0x20 && (y0.k & 0x40) != 0x40) {
            a0 = g0;
        }
        else {
            y2.o o0 = new y2.o(this, y0, 1, 1);
            a0 = new a(k0.a.a, o0);
        }
        i2.g g1 = d.g(k0.c).c(m.h(k0.b, y0.n)).equals(y2.y.a) ? i2.g.a : k0.e;
        f f0 = m.h(k0.b, y0.n);
        int v1 = y.q(((z)e.o.c(v)));
        Q1.B b0 = k0.d;
        A2.y y1 = new A2.y(k0.c, null, i0, f0, v1, y0, k0.b, b0, g1, k0.g, null);
        List list0 = y0.q;
        i.d(list0, "proto.typeParameterList");
        k k1 = k.b(k0, y1, list0);
        Q q0 = s3.h.B(y0, b0);
        M0 m00 = k1.h;
        if(q0 == null) {
            w0 = null;
        }
        else {
            x x0 = m00.g(q0);
            w0 = x0 == null ? null : o2.m.k(y1, x0, a0);
        }
        N1.e e0 = k0.c instanceof N1.e ? ((N1.e)k0.c) : null;
        w w1 = e0 == null ? null : e0.G0();
        List list1 = y0.t.isEmpty() ? null : y0.t;
        if(list1 == null) {
            List list2 = y0.u;
            i.d(list2, "contextReceiverTypeIdList");
            ArrayList arrayList0 = new ArrayList(n1.o.u(list2));
            for(Object object0: list2) {
                i.d(((Integer)object0), "it");
                arrayList0.add(b0.a(((int)(((Integer)object0)))));
            }
            list1 = arrayList0;
        }
        ArrayList arrayList1 = new ArrayList();
        int v2 = 0;
        for(Object object1: list1) {
            if(v2 >= 0) {
                w w2 = o2.m.e(y1, m00.g(((Q)object1)), null, g0, v2);
                if(w2 != null) {
                    arrayList1.add(w2);
                }
                ++v2;
                continue;
            }
            n.t();
            throw null;
        }
        List list3 = n1.l.Z(((Map)m00.p).values());
        List list4 = y0.w;
        i.d(list4, "proto.valueParameterList");
        y1.g1(w0, w1, arrayList1, list3, k1.i.g(list4, y0, 1), m00.g(s3.h.E(y0, b0)), y2.j.e(((A)e.e.c(v))), y.d(((f0)e.d.c(v))), n1.v.i);
        y1.u = e.p.c(v).booleanValue();
        y1.v = e.q.c(v).booleanValue();
        y1.w = e.t.c(v).booleanValue();
        y1.x = e.r.c(v).booleanValue();
        y1.y = e.s.c(v).booleanValue();
        y1.C = e.u.c(v).booleanValue();
        y1.z = e.v.c(v).booleanValue();
        y1.D = !e.w.c(v).booleanValue();
        k0.a.m.getClass();
        return y1;
    }

    public final A2.x f(G g0) {
        M m1;
        L l2;
        L l1;
        L l0;
        b b7;
        i2.c c3;
        b b6;
        O o2;
        b b5;
        int v9;
        i2.c c2;
        w w1;
        Q q1;
        g g2;
        i.e(g0, "proto");
        int v = (g0.k & 1) == 1 ? g0.l : (g0.m >> 8 << 6) + (g0.m & 0x3F);
        O1.i i0 = this.b(g0, v, 2);
        int v1 = y2.j.e(((A)e.e.c(v)));
        N1.n n0 = y.d(((f0)e.d.c(v)));
        boolean z = e.x.c(v).booleanValue();
        f f0 = m.h(this.a.b, g0.n);
        int v2 = y.q(((z)e.o.c(v)));
        boolean z1 = e.B.c(v).booleanValue();
        boolean z2 = e.A.c(v).booleanValue();
        boolean z3 = e.D.c(v).booleanValue();
        boolean z4 = e.E.c(v).booleanValue();
        boolean z5 = e.F.c(v).booleanValue();
        k k0 = this.a;
        A2.x x0 = new A2.x(this.a.c, null, i0, v1, n0, z, f0, v2, z1, z2, z3, z4, z5, g0, this.a.b, this.a.d, this.a.e, this.a.g);
        Q1.B b0 = this.a.d;
        List list0 = g0.q;
        i.d(list0, "proto.typeParameterList");
        k k1 = k.b(k0, x0, list0);
        boolean z6 = e.y.c(v).booleanValue();
        g g1 = h.a;
        if(!z6 || (g0.k & 0x20) != 0x20 && (g0.k & 0x40) != 0x40) {
            g2 = g1;
        }
        else {
            y2.o o0 = new y2.o(this, g0, 3, 1);
            g2 = new a(k0.a.a, o0);
        }
        Q q0 = s3.h.F(g0, b0);
        M0 m00 = k1.h;
        x x1 = m00.g(q0);
        List list1 = n1.l.Z(((Map)m00.p).values());
        N1.e e0 = k0.c instanceof N1.e ? ((N1.e)k0.c) : null;
        w w0 = e0 == null ? null : e0.G0();
        int v3 = g0.k;
        if((v3 & 0x20) == 0x20) {
            q1 = g0.r;
        }
        else {
            q1 = (v3 & 0x40) == 0x40 ? b0.a(g0.s) : null;
        }
        if(q1 == null) {
            w1 = null;
        }
        else {
            x x2 = m00.g(q1);
            w1 = x2 == null ? null : o2.m.k(x0, x2, g2);
        }
        List list2 = g0.t.isEmpty() ? null : g0.t;
        if(list2 == null) {
            List list3 = g0.u;
            i.d(list3, "contextReceiverTypeIdList");
            ArrayList arrayList0 = new ArrayList(n1.o.u(list3));
            for(Object object0: list3) {
                i.d(((Integer)object0), "it");
                arrayList0.add(b0.a(((int)(((Integer)object0)))));
            }
            list2 = arrayList0;
        }
        ArrayList arrayList1 = new ArrayList(n1.o.u(list2));
        int v4 = 0;
        for(Object object1: list2) {
            if(v4 >= 0) {
                arrayList1.add(o2.m.e(x0, m00.g(((Q)object1)), null, g1, v4));
                ++v4;
                continue;
            }
            n.t();
            throw null;
        }
        x0.Z0(x1, list1, w0, w1, arrayList1);
        b b1 = e.c;
        boolean z7 = b1.c(v).booleanValue();
        i2.c c0 = e.d;
        f0 f00 = (f0)c0.c(v);
        i2.c c1 = e.e;
        A a0 = (A)c1.c(v);
        if(f00 != null) {
            if(a0 != null) {
                int v5 = a0.a();
                int v6 = f00.a();
                int v7 = (z7 ? 1 << b1.a : 0) | v5 << c1.a | v6 << c0.a;
                b b2 = e.J;
                b2.getClass();
                b b3 = e.K;
                b3.getClass();
                b b4 = e.L;
                b4.getClass();
                O o1 = N.c;
                if(z6) {
                    int v8 = (g0.k & 0x100) == 0x100 ? g0.x : v7;
                    boolean z8 = b2.c(v8).booleanValue();
                    boolean z9 = b3.c(v8).booleanValue();
                    boolean z10 = b4.c(v8).booleanValue();
                    O1.i i1 = this.b(g0, v8, 3);
                    if(z8) {
                        c2 = c1;
                        v9 = v7;
                        b5 = b2;
                        o2 = o1;
                        b6 = b3;
                        c3 = c0;
                        b7 = b4;
                        l0 = new L(x0, i1, y2.j.e(((A)c1.c(v8))), y.d(((f0)c0.c(v8))), false, z9, z10, x0.n0(), null, o2);
                    }
                    else {
                        v9 = v7;
                        b5 = b2;
                        c3 = c0;
                        b6 = b3;
                        c2 = c1;
                        o2 = o1;
                        b7 = b4;
                        l0 = o2.m.f(x0, i1);
                    }
                    l1 = l0;
                    l1.V0(x0.o());
                }
                else {
                    v9 = v7;
                    b5 = b2;
                    c3 = c0;
                    b6 = b3;
                    c2 = c1;
                    b7 = b4;
                    o2 = o1;
                    l1 = null;
                }
                if(e.z.c(v).booleanValue()) {
                    int v10 = (g0.k & 0x200) == 0x200 ? g0.y : v9;
                    boolean z11 = b5.c(v10).booleanValue();
                    boolean z12 = b6.c(v10).booleanValue();
                    boolean z13 = b7.c(v10).booleanValue();
                    O1.i i2 = this.b(g0, v10, 4);
                    if(z11) {
                        l2 = l1;
                        M m0 = new M(x0, i2, y2.j.e(((A)c2.c(v10))), y.d(((f0)c3.c(v10))), false, z12, z13, x0.n0(), null, o2);
                        k k2 = k.b(k1, m0, n1.u.i);
                        List list4 = m.j(g0.w);
                        U u0 = (U)n1.l.T(k2.i.g(list4, g0, 4));
                        if(u0 != null) {
                            m0.u = u0;
                            m1 = m0;
                            goto label_145;
                        }
                        M.H0(6);
                        throw null;
                    }
                    else {
                        l2 = l1;
                        m1 = o2.m.g(x0, i2);
                    }
                }
                else {
                    l2 = l1;
                    m1 = null;
                }
            label_145:
                if(e.C.c(v).booleanValue()) {
                    x0.X0(null, new q(this, g0, x0, 1));
                }
                N1.e e1 = k0.c instanceof N1.e ? ((N1.e)k0.c) : null;
                if((e1 == null ? 0 : e1.L()) == 5) {
                    x0.X0(null, new q(this, g0, x0, 3));
                }
                x0.W0(l2, m1, new t(this.c(g0, false)), new t(this.c(g0, true)));  // 初始化器: LO1/b;-><init>(LO1/i;)V / 初始化器: LO1/b;-><init>(LO1/i;)V
                return x0;
            }
            e.a(11);
            throw null;
        }
        e.a(10);
        throw null;
    }

    public final List g(List list0, l l0, int v) {
        Q q1;
        g g0;
        k k0 = this.a;
        i.c(k0.c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        N1.b b0 = (N1.b)k0.c;
        j j0 = b0.l();
        i.d(j0, "callableDescriptor.containingDeclaration");
        v v1 = this.a(j0);
        ArrayList arrayList0 = new ArrayList(n1.o.u(list0));
        int v2 = 0;
        for(Object object0: list0) {
            x x0 = null;
            if(v2 >= 0) {
                int v3 = (((Z)object0).k & 1) == 1 ? ((Z)object0).l : 0;
                if(v1 == null || !e.c.c(v3).booleanValue()) {
                    g0 = h.a;
                }
                else {
                    r r0 = new r(this, v1, l0, v, v2, ((Z)object0));
                    g0 = new B(k0.a.a, r0);
                }
                f f0 = m.h(k0.b, ((Z)object0).m);
                Q1.B b1 = k0.d;
                Q q0 = s3.h.K(((Z)object0), b1);
                M0 m00 = k0.h;
                x x1 = m00.g(q0);
                boolean z = e.G.c(v3).booleanValue();
                boolean z1 = e.H.c(v3).booleanValue();
                boolean z2 = e.I.c(v3).booleanValue();
                int v4 = ((Z)object0).k;
                if((v4 & 16) == 16) {
                    q1 = ((Z)object0).p;
                }
                else {
                    q1 = (v4 & 0x20) == 0x20 ? b1.a(((Z)object0).q) : null;
                }
                if(q1 != null) {
                    x0 = m00.g(q1);
                }
                arrayList0.add(new U(b0, null, v2, g0, f0, x1, z, z1, z2, x0, N.c));
                ++v2;
                continue;
            }
            n.t();
            throw null;
        }
        return n1.l.Z(arrayList0);
    }
}

