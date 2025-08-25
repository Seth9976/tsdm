package a2;

import B2.j;
import B2.k;
import C2.O;
import C2.Z;
import C2.b0;
import C2.x;
import E1.C;
import K0.c;
import N1.L;
import N1.e;
import N1.g;
import N1.s;
import N1.t;
import O1.h;
import Q1.M;
import Q1.N;
import Q1.U;
import Q1.w;
import T1.A;
import T1.o;
import T1.p;
import W1.F;
import Y1.d;
import Z1.a;
import java.lang.annotation.Annotation;
import java.util.AbstractCollection;
import java.util.AbstractSet;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import l2.f;
import n1.B;
import n1.u;
import y1.b;
import z1.i;

public final class n extends y {
    public final e n;
    public final o o;
    public final boolean p;
    public final j q;
    public final j r;
    public final j s;
    public final j t;
    public final k u;

    public n(c c0, e e0, o o0, boolean z, n n0) {
        i.e(c0, "c");
        i.e(e0, "ownerDescriptor");
        i.e(o0, "jClass");
        super(c0, n0);
        this.n = e0;
        this.o = o0;
        this.p = z;
        l l0 = new l(this, c0);
        ((a)c0.i).a.getClass();
        this.q = new j(((a)c0.i).a, l0);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        m m0 = new m(this, 1);
        ((a)c0.i).a.getClass();
        this.r = new j(((a)c0.i).a, m0);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        l l1 = new l(c0, this);
        ((a)c0.i).a.getClass();
        this.s = new j(((a)c0.i).a, l1);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        m m1 = new m(this, 0);
        ((a)c0.i).a.getClass();
        this.t = new j(((a)c0.i).a, m1);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
        A2.k k0 = new A2.k(this, c0, 5);
        this.u = ((a)c0.i).a.c(k0);
    }

    public final void A(Set set0, AbstractCollection abstractCollection0, L2.i i0, b b0) {
        d d0;
        M m0;
        N n1;
        for(Object object0: set0) {
            L l0 = (L)object0;
            if(this.E(l0, b0)) {
                N n0 = this.I(l0, b0);
                i.b(n0);
                if(l0.Y()) {
                    n1 = n.J(l0, b0);
                    i.b(n1);
                }
                else {
                    n1 = null;
                }
                if(n1 != null) {
                    n1.j();
                    n0.j();
                }
                i.e(this.n, "ownerDescriptor");
                int v = n0.j();
                N1.n n2 = n0.c();
                d d1 = new d(this.n, h.a, v, n2, n1 != null, l0.getName(), n0.n(), null, 1, false, null);  // 初始化器: LY1/g;-><init>(LN1/j;LO1/i;ILN1/n;ZLl2/f;LN1/N;LN1/L;IZLm1/f;)V
                x x0 = n0.o;
                i.b(x0);
                w w0 = this.p();
                d1.Z0(x0, u.i, w0, null, u.i);
                Q1.L l1 = o2.m.l(d1, n0.s(), false, n0.n());
                l1.t = n0;
                l1.V0(d1.d());
                if(n1 == null) {
                    m0 = null;
                }
                else {
                    List list0 = n1.y0();
                    i.d(list0, "setterMethod.valueParameters");
                    U u0 = (U)n1.l.G(list0);
                    if(u0 == null) {
                        throw new AssertionError("No parameter found for " + n1);
                    }
                    m0 = o2.m.m(d1, n1.s(), u0.s(), false, n1.c(), n1.n());
                    m0.t = n1;
                }
                d1.W0(l1, m0, null, null);
                d0 = d1;
            }
            else {
                d0 = null;
            }
            if(d0 != null) {
                abstractCollection0.add(d0);
                if(i0 == null) {
                    break;
                }
                i0.add(l0);
                return;
            }
            if(false) {
                break;
            }
        }
    }

    public final Collection B() {
        e e0 = this.n;
        if(this.p) {
            Collection collection0 = e0.H().j();
            i.d(collection0, "ownerDescriptor.typeConstructor.supertypes");
            return collection0;
        }
        ((a)this.b.i).u.getClass();
        i.e(e0, "classDescriptor");
        Collection collection1 = e0.H().j();
        i.d(collection1, "classDescriptor.typeConstructor.supertypes");
        return collection1;
    }

    public static N C(N n0, t t0, AbstractCollection abstractCollection0) {
        if(!abstractCollection0.isEmpty()) {
            for(Object object0: abstractCollection0) {
                N n1 = (N)object0;
                if(!n0.equals(n1) && n1.J == null && n.F(n1, t0)) {
                    t t1 = n0.h0().S().build();
                    i.b(t1);
                    return (N)t1;
                }
                if(false) {
                    break;
                }
            }
        }
        return n0;
    }

    public static N D(N n0) {
        l2.c c0;
        List list0 = n0.y0();
        i.d(list0, "valueParameters");
        U u0 = (U)n1.l.N(list0);
        if(u0 != null) {
            g g0 = u0.d().I0().i();
            if(g0 == null) {
                c0 = null;
            }
            else {
                l2.e e0 = s2.d.h(g0);
                if(!e0.d()) {
                    e0 = null;
                }
                c0 = e0 == null ? null : e0.g();
            }
            if(!i.a(c0, K1.o.f)) {
                u0 = null;
            }
            if(u0 != null) {
                s s0 = n0.h0();
                List list1 = n0.y0();
                i.d(list1, "valueParameters");
                N n1 = (N)s0.u(n1.l.C(list1)).I(((O)u0.d().v0().get(0)).b()).build();
                if(n1 == null) {
                    return null;
                }
                n1.C = true;
                return n1;
            }
        }
        return null;
    }

    public final boolean E(L l0, b b0) {
        if(!s3.h.v(l0)) {
            N n0 = this.I(l0, b0);
            N n1 = n.J(l0, b0);
            return n0 != null && (!l0.Y() || n1 != null && n1.j() == n0.j());
        }
        return false;
    }

    public static boolean F(t t0, t t1) {
        int v = o2.l.c.n(t1, t0, true).c();
        d2.b.k(v, "DEFAULT.isOverridableByW…iptor, this, true).result");
        return v == 1 && !b.a.o(t1, t0);
    }

    public static boolean G(N n0, N n1) {
        i.e(n0, "<this>");
        if(i.a(n0.getName().b(), "removeAt") && i.a(s3.h.g(n0), F.g.b)) {
            n1 = n1.e1();
        }
        i.d(n1, "if (superDescriptor.isRe…iginal else subDescriptor");
        return n.F(n1, n0);
    }

    public static N H(L l0, String s, b b0) {
        N n0;
        Iterator iterator0 = ((Iterable)b0.l(f.e(s))).iterator();
        do {
            n0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            N n1 = (N)object0;
            if(n1.y0().size() == 0 && (n1.o == null ? false : D2.d.a.b(n1.o, l0.d()))) {
                n0 = n1;
            }
        }
        while(n0 == null);
        return n0;
    }

    public final N I(L l0, b b0) {
        Q1.L l1 = l0.b();
        String s = null;
        Q1.L l2 = l1 == null ? null : ((Q1.L)C.K(l1));
        if(l2 != null) {
            K1.i.z(l2);
            N1.c c0 = s2.d.b(s2.d.k(l2), W1.e.m);
            if(c0 != null) {
                l2.c c1 = s2.d.g(c0);
                f f0 = (f)((Map)W1.g.a).get(c1);
                if(f0 != null) {
                    s = f0.b();
                }
            }
        }
        if(s != null && !C.P(this.n, l2)) {
            return n.H(l0, s, b0);
        }
        String s1 = l0.getName().b();
        i.d(s1, "name.asString()");
        return n.H(l0, W1.w.a(s1), b0);
    }

    public static N J(L l0, b b0) {
        N n0;
        String s = l0.getName().b();
        i.d(s, "name.asString()");
        Iterator iterator0 = ((Iterable)b0.l(f.e(W1.w.b(s)))).iterator();
        do {
            n0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            N n1 = (N)object0;
            if(n1.y0().size() == 1 && (n1.o != null && K1.i.D(n1.o, K1.n.d))) {
                List list0 = n1.y0();
                i.d(list0, "descriptor.valueParameters");
                x x0 = ((U)n1.l.T(list0)).d();
                x x1 = l0.d();
                if(D2.d.a.a(x0, x1)) {
                    n0 = n1;
                }
            }
        }
        while(n0 == null);
        return n0;
    }

    public final LinkedHashSet K(f f0) {
        Collection collection0 = this.B();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(Object object0: collection0) {
            n1.s.w(((x)object0).s0().f(f0, V1.b.m), linkedHashSet0);
        }
        return linkedHashSet0;
    }

    public final Set L(f f0) {
        Collection collection0 = this.B();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: collection0) {
            Collection collection1 = ((x)object0).s0().g(f0, V1.b.m);
            ArrayList arrayList1 = new ArrayList(n1.o.u(collection1));
            for(Object object1: collection1) {
                arrayList1.add(((L)object1));
            }
            n1.s.w(arrayList1, arrayList0);
        }
        return n1.l.b0(arrayList0);
    }

    public static boolean M(N n0, t t0) {
        String s = s3.h.f(n0, 2);
        t t1 = t0.a();
        i.d(t1, "builtinWithErasedParameters.original");
        return s.equals(s3.h.f(t1, 2)) && !n.F(n0, t0);
    }

    public final boolean N(N n0) {
        List list0;
        f f0 = n0.getName();
        i.d(f0, "function.name");
        String s = f0.b();
        i.d(s, "name.asString()");
        if(N2.m.d0(s, "get") || N2.m.d0(s, "is")) {
            f f2 = s3.h.z(f0, "get", null, 12);
            if(f2 == null) {
                f2 = s3.h.z(f0, "is", null, 8);
            }
            list0 = n1.n.r(f2);
        }
        else if(N2.m.d0(s, "set")) {
            f[] arr_f = {s3.h.z(f0, "set", null, 4), s3.h.z(f0, "set", "is", 4)};
            list0 = new ArrayList();
            for(int v = 0; v < 2; ++v) {
                f f1 = arr_f[v];
                if(f1 != null) {
                    ((ArrayList)list0).add(f1);
                }
            }
        }
        else {
            list0 = (List)W1.g.b.get(f0);
            if(list0 == null) {
                list0 = u.i;
            }
        }
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                Set set0 = this.L(((f)object0));
                if(set0.isEmpty()) {
                    continue;
                }
                Iterator iterator1 = set0.iterator();
            label_31:
                if(!iterator1.hasNext()) {
                    continue;
                }
                Object object1 = iterator1.next();
                L l0 = (L)object1;
                if(!this.E(l0, new A2.k(n0, this, 4))) {
                    goto label_31;
                }
                if(l0.Y()) {
                    return false;
                }
                String s1 = n0.getName().b();
                i.d(s1, "function.name.asString()");
                if(N2.m.d0(s1, "set")) {
                    goto label_31;
                }
                return false;
            }
        }
        f f3 = n0.getName();
        i.d(f3, "name");
        f f4 = (f)F.k.get(f3);
        if(f4 != null) {
            LinkedHashSet linkedHashSet0 = this.K(f4);
            ArrayList arrayList0 = new ArrayList();
            for(Object object2: linkedHashSet0) {
                i.e(((N)object2), "<this>");
                if(C.K(((N)object2)) != null) {
                    arrayList0.add(object2);
                }
            }
            if(!arrayList0.isEmpty()) {
                s s2 = n0.h0();
                s2.q(f4);
                s2.T();
                s2.n();
                t t0 = s2.build();
                i.b(t0);
                if(!arrayList0.isEmpty()) {
                    for(Object object3: arrayList0) {
                        if(n.G(((N)object3), ((N)t0))) {
                            return false;
                        }
                        if(false) {
                            break;
                        }
                    }
                }
            }
        }
        f f5 = n0.getName();
        i.d(f5, "name");
        if(W1.f.b(f5)) {
            f f6 = n0.getName();
            i.d(f6, "name");
            LinkedHashSet linkedHashSet1 = this.K(f6);
            ArrayList arrayList1 = new ArrayList();
            for(Object object4: linkedHashSet1) {
                t t1 = W1.f.a(((N)object4));
                if(t1 != null) {
                    arrayList1.add(t1);
                }
            }
            if(!arrayList1.isEmpty()) {
                for(Object object5: arrayList1) {
                    if(n.M(n0, ((t)object5))) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        N n1 = n.D(n0);
        if(n1 != null) {
            f f7 = n0.getName();
            i.d(f7, "name");
            LinkedHashSet linkedHashSet2 = this.K(f7);
            if(!linkedHashSet2.isEmpty()) {
                for(Object object6: linkedHashSet2) {
                    if(!((N)object6).i() || !n.F(n1, ((N)object6))) {
                        continue;
                    }
                    return false;
                }
            }
        }
        return true;
    }

    public final void O(f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        i.e(((a)this.b.i).n, "<this>");
        i.e(this.n, "scopeOwner");
    }

    @Override  // v2.o
    public final g d(f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        this.O(f0, b0);
        n n0 = this.c;
        if(n0 != null) {
            k k0 = n0.u;
            if(k0 != null) {
                g g0 = (e)k0.l(f0);
                return g0 == null ? ((g)this.u.l(f0)) : g0;
            }
        }
        return (g)this.u.l(f0);
    }

    @Override  // a2.y
    public final Collection f(f f0, V1.b b0) {
        i.e(f0, "name");
        this.O(f0, b0);
        return super.f(f0, b0);
    }

    @Override  // a2.y
    public final Collection g(f f0, V1.b b0) {
        i.e(f0, "name");
        this.O(f0, b0);
        return super.g(f0, b0);
    }

    @Override  // a2.y
    public final Set h(v2.f f0, v2.k k0) {
        i.e(f0, "kindFilter");
        Set set0 = (Set)this.r.d();
        return B.l(((Map)this.t.d()).keySet(), set0);
    }

    @Override  // a2.y
    public final Set i(v2.f f0, v2.k k0) {
        i.e(f0, "kindFilter");
        e e0 = this.n;
        Collection collection0 = e0.H().j();
        i.d(collection0, "ownerDescriptor.typeConstructor.supertypes");
        Set set0 = new LinkedHashSet();
        for(Object object0: collection0) {
            n1.s.w(((x)object0).s0().a(), set0);
        }
        ((AbstractCollection)set0).addAll(((a2.c)this.e.d()).e());
        ((AbstractCollection)set0).addAll(((a2.c)this.e.d()).b());
        ((AbstractCollection)set0).addAll(this.h(f0, k0));
        ((t2.a)((a)this.b.i).x).getClass();
        i.e(this.b, "_context_receiver_0");
        i.e(e0, "thisDescriptor");
        ((AbstractCollection)set0).addAll(new ArrayList());
        return set0;
    }

    @Override  // a2.y
    public final void j(ArrayList arrayList0, f f0) {
        i.e(f0, "name");
        boolean z = this.o.f();
        e e0 = this.n;
        c c0 = this.b;
        if(z) {
            j j0 = this.e;
            if(((a2.c)j0.d()).f(f0) != null) {
                if(!arrayList0.isEmpty()) {
                    for(Object object0: arrayList0) {
                        if(!((N)object0).y0().isEmpty()) {
                            continue;
                        }
                        goto label_23;
                    }
                }
                A a0 = ((a2.c)j0.d()).f(f0);
                i.b(a0);
                Y1.f f1 = Y1.f.h1(e0, android.support.v4.media.session.a.Q(c0, a0), a0.c(), ((a)c0.i).j.a(a0), true);
                b2.a a1 = s3.h.J(2, false, null, 6);
                c2.d d0 = a0.f();
                x x0 = ((I1.u)c0.m).V(d0, a1);
                f1.g1(null, this.p(), u.i, u.i, u.i, x0, 3, N1.o.e, null);
                f1.L = 1;
                ((a)c0.i).g.getClass();
                arrayList0.add(f1);
            }
        }
    label_23:
        ((t2.a)((a)c0.i).x).getClass();
        i.e(c0, "_context_receiver_0");
        i.e(e0, "thisDescriptor");
        i.e(f0, "name");
    }

    @Override  // a2.y
    public final a2.c k() {
        return new a2.a(this.o, a2.j.k);
    }

    @Override  // a2.y
    public final void m(LinkedHashSet linkedHashSet0, f f0) {
        i.e(f0, "name");
        LinkedHashSet linkedHashSet1 = this.K(f0);
        if(!F.j.contains(f0) && !W1.f.b(f0)) {
            if(!linkedHashSet1.isEmpty()) {
                for(Object object0: linkedHashSet1) {
                    if(!((t)object0).i()) {
                        continue;
                    }
                    goto label_18;
                }
            }
            ArrayList arrayList0 = new ArrayList();
            for(Object object1: linkedHashSet1) {
                if(this.N(((N)object1))) {
                    arrayList0.add(object1);
                }
            }
            this.y(linkedHashSet0, f0, arrayList0, false);
            return;
        }
    label_18:
        L2.i i0 = new L2.i();
        LinkedHashSet linkedHashSet2 = b.a.b0(f0, linkedHashSet1, u.i, this.n, y2.l.a, ((a)this.b.i).u.d);
        this.z(f0, linkedHashSet0, linkedHashSet2, linkedHashSet0, new A2.n(1, 1, this));
        this.z(f0, linkedHashSet0, linkedHashSet2, i0, new A2.n(1, 2, this));
        ArrayList arrayList1 = new ArrayList();
        for(Object object2: linkedHashSet1) {
            if(this.N(((N)object2))) {
                arrayList1.add(object2);
            }
        }
        this.y(linkedHashSet0, f0, n1.l.Q(i0, arrayList1), true);
    }

    @Override  // a2.y
    public final void n(ArrayList arrayList0, f f0) {
        Set set1;
        i.e(f0, "name");
        c c0 = this.b;
        if(this.o.a.isAnnotation()) {
            T1.x x0 = (T1.x)n1.l.U(((a2.c)this.e.d()).a(f0));
            if(x0 != null) {
                Z1.c c1 = android.support.v4.media.session.a.Q(c0, x0);
                N1.n n0 = android.support.v4.media.session.a.S(x0.e());
                f f1 = x0.c();
                S1.g g0 = ((a)c0.i).j.a(x0);
                Y1.g g1 = Y1.g.a1(this.n, c1, n0, false, f1, g0, false);
                Q1.L l0 = o2.m.f(g1, h.a);
                g1.W0(l0, null, null, null);
                i.e(c0, "<this>");
                Z1.e e0 = new Z1.e(c0, g1, x0, 0);
                x x1 = y.l(x0, new c(((a)c0.i), e0, ((m1.d)c0.k)));
                w w0 = this.p();
                g1.Z0(x1, u.i, w0, null, u.i);
                l0.u = x1;
                arrayList0.add(g1);
            }
        }
        Set set0 = this.L(f0);
        if(set0.isEmpty()) {
            return;
        }
        L2.i i0 = new L2.i();
        L2.i i1 = new L2.i();
        this.A(set0, arrayList0, i0, new a2.k(this, 0));
        if(i0.isEmpty()) {
            set1 = n1.l.b0(set0);
        }
        else {
            LinkedHashSet linkedHashSet0 = new LinkedHashSet();
            for(Object object0: set0) {
                if(!i0.contains(object0)) {
                    linkedHashSet0.add(object0);
                }
            }
            set1 = linkedHashSet0;
        }
        this.A(set1, i1, null, new a2.k(this, 1));
        arrayList0.addAll(b.a.b0(f0, B.l(i1, set0), arrayList0, this.n, ((a)c0.i).f, ((a)c0.i).u.d));
    }

    @Override  // a2.y
    public final Set o(v2.f f0) {
        i.e(f0, "kindFilter");
        if(this.o.a.isAnnotation()) {
            return this.a();
        }
        Set set0 = new LinkedHashSet(((a2.c)this.e.d()).d());
        Collection collection0 = this.n.H().j();
        i.d(collection0, "ownerDescriptor.typeConstructor.supertypes");
        for(Object object0: collection0) {
            n1.s.w(((x)object0).s0().c(), set0);
        }
        return set0;
    }

    @Override  // a2.y
    public final w p() {
        e e0 = this.n;
        if(e0 != null) {
            return e0.G0();
        }
        o2.e.a(0);
        throw null;
    }

    @Override  // a2.y
    public final N1.j q() {
        return this.n;
    }

    // 去混淆评级： 低(20)
    @Override  // a2.y
    public final boolean r(Y1.f f0) {
        return this.o.a.isAnnotation() ? false : this.N(f0);
    }

    @Override  // a2.y
    public final v s(T1.x x0, ArrayList arrayList0, x x1, List list0) {
        i.e(x0, "method");
        ((a)this.b.i).e.getClass();
        if(this.n == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'owner\' of kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$1.resolvePropagatedSignature must not be null");
        }
        List list1 = Collections.EMPTY_LIST;
        if(list1 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'signatureErrors\' of kotlin/reflect/jvm/internal/impl/load/java/components/SignaturePropagator$PropagatedSignature.<init> must not be null");
        }
        return new v(x1, list0, arrayList0, list1);
    }

    @Override  // a2.y
    public final String toString() {
        return "Lazy Java member scope for " + this.o.c();
    }

    public static final ArrayList v(n n0, f f0) {
        Collection collection0 = ((a2.c)n0.e.d()).a(f0);
        ArrayList arrayList0 = new ArrayList(n1.o.u(collection0));
        for(Object object0: collection0) {
            arrayList0.add(n0.t(((T1.x)object0)));
        }
        return arrayList0;
    }

    public static final ArrayList w(n n0, f f0) {
        LinkedHashSet linkedHashSet0 = n0.K(f0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: linkedHashSet0) {
            i.e(((N)object0), "<this>");
            if(C.K(((N)object0)) == null && W1.f.a(((N)object0)) == null) {
                arrayList0.add(object0);
            }
        }
        return arrayList0;
    }

    public final void x(ArrayList arrayList0, Y1.b b0, int v, T1.x x0, x x1, x x2) {
        T1.t t0;
        O1.g g0 = h.a;
        f f0 = x0.c();
        b0 b00 = null;
        if(x1 != null) {
            b0 b01 = Z.g(x1, false);
            Object object0 = x0.a.getDefaultValue();
            if(object0 == null) {
                t0 = null;
            }
            else {
                Class class0 = object0.getClass();
                if(Enum.class.isAssignableFrom(class0)) {
                    t0 = new T1.t(null, ((Enum)object0));
                }
                else if(object0 instanceof Annotation) {
                    t0 = new T1.g(null, ((Annotation)object0));
                }
                else if(object0 instanceof Object[]) {
                    t0 = new T1.h(null, ((Object[])object0));
                }
                else if(object0 instanceof Class) {
                    t0 = new p(null, ((Class)object0));
                }
                else {
                    t0 = new T1.v(null, object0);
                }
            }
            if(x2 != null) {
                b00 = Z.g(x2, false);
            }
            arrayList0.add(new U(b0, null, v, g0, f0, b01, t0 != null, false, false, b00, ((a)this.b.i).j.a(x0)));
            return;
        }
        Z.a(2);
        throw null;
    }

    public final void y(LinkedHashSet linkedHashSet0, f f0, ArrayList arrayList0, boolean z) {
        LinkedHashSet linkedHashSet1 = b.a.b0(f0, arrayList0, linkedHashSet0, this.n, ((a)this.b.i).f, ((a)this.b.i).u.d);
        if(!z) {
            linkedHashSet0.addAll(linkedHashSet1);
            return;
        }
        ArrayList arrayList1 = n1.l.Q(linkedHashSet1, linkedHashSet0);
        ArrayList arrayList2 = new ArrayList(n1.o.u(linkedHashSet1));
        for(Object object0: linkedHashSet1) {
            N n0 = (N)object0;
            N n1 = (N)C.L(n0);
            if(n1 != null) {
                n0 = n.C(n0, n1, arrayList1);
            }
            arrayList2.add(n0);
        }
        linkedHashSet0.addAll(arrayList2);
    }

    public final void z(f f0, LinkedHashSet linkedHashSet0, LinkedHashSet linkedHashSet1, AbstractSet abstractSet0, b b0) {
        N n6;
        N n5;
        Iterator iterator0 = linkedHashSet1.iterator();
        while(iterator0.hasNext()) {
            N n0 = null;
            Object object0 = iterator0.next();
            N n1 = (N)object0;
            N n2 = (N)C.K(n1);
            N n3 = null;
            if(n2 != null) {
                String s = C.F(n2);
                i.b(s);
                for(Object object1: ((Collection)b0.l(f.e(s)))) {
                    s s1 = ((N)object1).h0();
                    s1.q(f0);
                    s1.T();
                    s1.n();
                    t t0 = s1.build();
                    i.b(t0);
                    N n4 = (N)t0;
                    if(n.G(n2, n4)) {
                        n0 = n.C(n4, n2, linkedHashSet0);
                        break;
                    }
                }
            }
            L2.l.a(abstractSet0, n0);
            t t1 = W1.f.a(n1);
            if(t1 == null) {
                n6 = null;
            }
            else {
                f f1 = ((Q1.o)t1).getName();
                i.d(f1, "overridden.name");
                for(Object object2: ((Iterable)b0.l(f1))) {
                    if(!n.M(((N)object2), t1)) {
                        continue;
                    }
                    goto label_33;
                }
                object2 = null;
            label_33:
                if(((N)object2) == null) {
                    n5 = null;
                }
                else {
                    s s2 = ((N)object2).h0();
                    List list0 = t1.y0();
                    i.d(list0, "overridden.valueParameters");
                    ArrayList arrayList0 = new ArrayList(n1.o.u(list0));
                    for(Object object3: list0) {
                        arrayList0.add(((U)object3).d());
                    }
                    List list1 = ((N)object2).y0();
                    i.d(list1, "override.valueParameters");
                    s2.u(b.a.j(arrayList0, list1, t1));
                    s2.T();
                    s2.n();
                    s2.J();
                    n5 = (N)s2.build();
                }
                if(n5 != null) {
                    if(!this.N(n5)) {
                        n5 = null;
                    }
                    if(n5 != null) {
                        n6 = n.C(n5, t1, linkedHashSet0);
                    }
                }
            }
            L2.l.a(abstractSet0, n6);
            if(n1.i()) {
                f f2 = n1.getName();
                i.d(f2, "descriptor.name");
                for(Object object4: ((Iterable)b0.l(f2))) {
                    N n7 = n.D(((N)object4));
                    if(n7 == null || !n.F(n7, n1)) {
                        n7 = null;
                    }
                    if(n7 != null) {
                        n3 = n7;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            L2.l.a(abstractSet0, n3);
        }
    }
}

