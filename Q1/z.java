package Q1;

import B2.n;
import C2.B;
import C2.I;
import C2.L;
import C2.T;
import C2.W;
import C2.Z;
import C2.c;
import C2.h;
import C2.j;
import C2.x;
import D2.f;
import F2.d;
import L0.a;
import N1.N;
import N1.Q;
import N1.S;
import N1.l;
import O2.p;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import n1.m;
import n1.o;
import o2.e;
import v2.t;
import z1.i;

public final class z extends A {
    public final A i;
    public final W j;
    public W k;
    public ArrayList l;
    public ArrayList m;
    public j n;

    public z(A a0, W w0) {
        this.i = a0;
        this.j = w0;
    }

    @Override  // N1.h
    public final boolean A() {
        return this.i.A();
    }

    @Override  // N1.e
    public final Collection B0() {
        Collection collection0 = this.i.B0();
        if(collection0 != null) {
            return collection0;
        }
        z.S(0x1F);
        throw null;
    }

    @Override  // N1.x
    public final boolean E() {
        return this.i.E();
    }

    @Override  // N1.e
    public final boolean E0() {
        return this.i.E0();
    }

    @Override  // N1.e
    public final w G0() {
        throw new UnsupportedOperationException();
    }

    @Override  // N1.g
    public final L H() {
        L l0 = this.i.H();
        if(this.j.a.e()) {
            if(l0 != null) {
                return l0;
            }
            z.S(0);
            throw null;
        }
        if(this.n == null) {
            W w0 = this.f0();
            Collection collection0 = l0.j();
            ArrayList arrayList0 = new ArrayList(collection0.size());
            for(Object object0: collection0) {
                arrayList0.add(w0.i(1, ((x)object0)));
            }
            this.n = new j(this, this.l, arrayList0, n.e);
        }
        L l1 = this.n;
        if(l1 != null) {
            return l1;
        }
        z.S(1);
        throw null;
    }

    @Override  // Q1.A
    public final v2.n J(f f0) {
        v2.n n0 = this.i.J(f0);
        if(this.j.a.e()) {
            if(n0 != null) {
                return n0;
            }
            z.S(14);
            throw null;
        }
        return new t(n0, this.f0());
    }

    @Override  // N1.e
    public final int L() {
        int v = this.i.L();
        if(v != 0) {
            return v;
        }
        z.S(25);
        throw null;
    }

    @Override  // N1.e
    public final boolean N() {
        return this.i.N();
    }

    public static void S(int v) {
        IllegalArgumentException illegalArgumentException0;
        int v1;
        String s;
        switch(v) {
            case 2: 
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 10: 
            case 13: 
            case 23: {
                s = "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
                break;
            }
            default: {
                s = "@NotNull method %s.%s must not return null";
            }
        }
        switch(v) {
            case 2: 
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 10: 
            case 13: 
            case 23: {
                v1 = 3;
                break;
            }
            default: {
                v1 = 2;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 2: 
            case 8: {
                arr_object[0] = "typeArguments";
                break;
            }
            case 5: 
            case 10: {
                arr_object[0] = "typeSubstitution";
                break;
            }
            case 3: 
            case 6: 
            case 13: {
                arr_object[0] = "kotlinTypeRefiner";
                break;
            }
            case 23: {
                arr_object[0] = "substitutor";
                break;
            }
            default: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
            }
        }
        switch(v) {
            case 4: 
            case 7: 
            case 9: 
            case 11: {
                arr_object[1] = "getMemberScope";
                break;
            }
            case 12: 
            case 14: {
                arr_object[1] = "getUnsubstitutedMemberScope";
                break;
            }
            case 15: {
                arr_object[1] = "getStaticScope";
                break;
            }
            case 16: {
                arr_object[1] = "getDefaultType";
                break;
            }
            case 17: {
                arr_object[1] = "getContextReceivers";
                break;
            }
            case 18: {
                arr_object[1] = "getConstructors";
                break;
            }
            case 19: {
                arr_object[1] = "getAnnotations";
                break;
            }
            case 20: {
                arr_object[1] = "getName";
                break;
            }
            case 21: {
                arr_object[1] = "getOriginal";
                break;
            }
            case 22: {
                arr_object[1] = "getContainingDeclaration";
                break;
            }
            case 2: 
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 10: 
            case 13: 
            case 23: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/LazySubstitutingClassDescriptor";
                break;
            }
            case 24: {
                arr_object[1] = "substitute";
                break;
            }
            case 25: {
                arr_object[1] = "getKind";
                break;
            }
            case 26: {
                arr_object[1] = "getModality";
                break;
            }
            case 27: {
                arr_object[1] = "getVisibility";
                break;
            }
            case 28: {
                arr_object[1] = "getUnsubstitutedInnerClassesScope";
                break;
            }
            case 29: {
                arr_object[1] = "getSource";
                break;
            }
            case 30: {
                arr_object[1] = "getDeclaredTypeParameters";
                break;
            }
            case 0x1F: {
                arr_object[1] = "getSealedSubclasses";
                break;
            }
            default: {
                arr_object[1] = "getTypeConstructor";
            }
        }
        switch(v) {
            case 2: 
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 10: {
                arr_object[2] = "getMemberScope";
                break;
            }
            case 13: {
                arr_object[2] = "getUnsubstitutedMemberScope";
                break;
            }
            case 23: {
                arr_object[2] = "substitute";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 2: 
            case 3: 
            case 5: 
            case 6: 
            case 8: 
            case 10: 
            case 13: 
            case 23: {
                illegalArgumentException0 = new IllegalArgumentException(s1);
                break;
            }
            default: {
                illegalArgumentException0 = new IllegalStateException(s1);
            }
        }
        throw illegalArgumentException0;
    }

    @Override  // N1.e
    public final Collection T() {
        Collection collection0 = this.i.T();
        Collection collection1 = new ArrayList(collection0.size());
        for(Object object0: collection0) {
            ((k)object0).getClass();
            u u0 = ((k)object0).Y0(W.b);
            u0.m = ((k)object0).f1();
            u0.E(((k)object0).j());
            u0.j(((k)object0).c());
            u0.e(((k)object0).n0());
            u0.u = false;
            ((ArrayList)collection1).add(((k)u0.F.V0(u0)).i1(this.f0()));
        }
        return collection1;
    }

    @Override  // N1.e
    public final v2.n U() {
        v2.n n0 = this.i.U();
        if(n0 != null) {
            return n0;
        }
        z.S(28);
        throw null;
    }

    @Override  // N1.e
    public final S V() {
        S s0 = this.i.V();
        if(s0 == null) {
            return null;
        }
        W w0 = this.j;
        if(s0 instanceof N1.u) {
            B b0 = (B)((N1.u)s0).b;
            if(b0 != null && !w0.a.e()) {
                b0 = (B)this.f0().i(1, b0);
            }
            return new N1.u(((N1.u)s0).a, b0);
        }
        if(!(s0 instanceof N1.A)) {
            throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        ArrayList arrayList0 = new ArrayList(o.u(((N1.A)s0).a));
        for(Object object0: ((N1.A)s0).a) {
            l2.f f0 = (l2.f)((m1.f)object0).i;
            B b1 = (B)(((d)((m1.f)object0).j));
            if(b1 != null && !w0.a.e()) {
                b1 = (B)this.f0().i(1, b1);
            }
            arrayList0.add(new m1.f(f0, b1));
        }
        return new N1.A(arrayList0);
    }

    @Override  // N1.e
    public final v2.n X(T t0) {
        s2.d.i(e.d(this));
        return this.m(t0, f.a);
    }

    @Override  // N1.e
    public final N1.e a() {
        N1.e e0 = this.i.a();
        if(e0 != null) {
            return e0;
        }
        z.S(21);
        throw null;
    }

    @Override  // N1.e
    public final k a0() {
        return this.i.a0();
    }

    @Override  // N1.e
    public final v2.n b0() {
        v2.n n0 = this.i.b0();
        if(n0 != null) {
            return n0;
        }
        z.S(15);
        throw null;
    }

    @Override  // N1.e
    public final N1.n c() {
        N1.n n0 = this.i.c();
        if(n0 != null) {
            return n0;
        }
        z.S(27);
        throw null;
    }

    @Override  // N1.P
    public final N1.k f(W w0) {
        if(w0 != null) {
            return w0.a.e() ? this : new z(this, W.e(w0.f(), this.f0().f()));
        }
        z.S(23);
        throw null;
    }

    public final W f0() {
        if(this.k == null) {
            W w0 = this.j;
            if(w0.a.e()) {
                this.k = w0;
                return this.k;
            }
            List list0 = this.i.H().k();
            this.l = new ArrayList(list0.size());
            this.k = c.u(list0, w0.f(), this, this.l);
            ArrayList arrayList0 = this.l;
            i.e(arrayList0, "<this>");
            ArrayList arrayList1 = new ArrayList();
            for(Object object0: arrayList0) {
                if(!((Q)object0).p0()) {
                    arrayList1.add(object0);
                }
            }
            this.m = arrayList1;
        }
        return this.k;
    }

    @Override  // N1.j
    public final l2.f getName() {
        l2.f f0 = this.i.getName();
        if(f0 != null) {
            return f0;
        }
        z.S(20);
        throw null;
    }

    @Override  // N1.e
    public final v2.n i0() {
        s2.d.i(e.d(this.i));
        return this.J(f.a);
    }

    @Override  // N1.e
    public final int j() {
        int v = this.i.j();
        if(v != 0) {
            return v;
        }
        z.S(26);
        throw null;
    }

    @Override  // N1.e
    public final boolean k() {
        return this.i.k();
    }

    @Override  // N1.e
    public final boolean k0() {
        return this.i.k0();
    }

    @Override  // N1.j
    public final N1.j l() {
        N1.j j0 = this.i.l();
        if(j0 != null) {
            return j0;
        }
        z.S(22);
        throw null;
    }

    @Override  // Q1.A
    public final v2.n m(T t0, f f0) {
        v2.n n0 = this.i.m(t0, f0);
        if(this.j.a.e()) {
            if(n0 != null) {
                return n0;
            }
            z.S(7);
            throw null;
        }
        return new t(n0, this.f0());
    }

    @Override  // N1.x
    public final boolean m0() {
        return this.i.m0();
    }

    @Override  // N1.k
    public final N n() {
        return N.c;
    }

    @Override  // N1.e
    public final B q() {
        List list0 = Z.d(this.H().k());
        O1.i i0 = this.s();
        if(i0.isEmpty()) {
            I.j.getClass();
            return C2.d.s(I.k, this.H(), list0, this.i0(), false);
        }
        List list1 = m.j(new h(i0));
        I.j.getClass();
        return C2.d.s(a.k(list1), this.H(), list0, this.i0(), false);
    }

    @Override  // N1.e
    public final List r() {
        this.f0();
        List list0 = this.m;
        if(list0 != null) {
            return list0;
        }
        z.S(30);
        throw null;
    }

    @Override  // O1.a
    public final O1.i s() {
        O1.i i0 = this.i.s();
        if(i0 != null) {
            return i0;
        }
        z.S(19);
        throw null;
    }

    @Override  // N1.e
    public final boolean u() {
        return this.i.u();
    }

    @Override  // N1.e
    public final List u0() {
        List list0 = Collections.EMPTY_LIST;
        if(list0 != null) {
            return list0;
        }
        z.S(17);
        throw null;
    }

    @Override  // N1.j
    public final Object x0(l l0, Object object0) {
        return l0.h(this, object0);
    }

    @Override  // N1.x
    public final boolean z() {
        return this.i.z();
    }
}

