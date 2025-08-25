package d2;

import C2.I;
import C2.L;
import C2.O;
import C2.P;
import C2.Z;
import C2.b0;
import C2.q;
import C2.x;
import E1.C;
import K0.c;
import M1.d;
import N1.Q;
import N1.b;
import N1.k;
import N1.w;
import O2.p;
import Q1.U;
import W1.B;
import W1.n;
import W1.y;
import Y1.a;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import n1.l;
import n1.o;
import n1.u;
import z1.i;

public final class e {
    public x a(a a0, b b0, boolean z, c c0, W1.a a1, s s0, boolean z1, y1.b b1) {
        r r0 = new r(b0, z, c0, a1, false);
        x x0 = (x)b1.l(a0);
        Collection collection0 = a0.p();
        i.d(collection0, "overriddenDescriptors");
        ArrayList arrayList0 = new ArrayList(o.u(collection0));
        for(Object object0: collection0) {
            i.d(((N1.c)object0), "it");
            arrayList0.add(((x)b1.l(((N1.c)object0))));
        }
        return this.b(r0, x0, arrayList0, s0, z1);
    }

    public x b(r r0, x x0, List list0, s s0, boolean z) {
        f f1;
        g g4;
        d2.i i7;
        Iterator iterator4;
        ArrayList arrayList2;
        j j5;
        j j4;
        W1.c c5;
        W1.a a2;
        g g3;
        O1.i i5;
        int v6;
        Q q2;
        O1.i i3;
        f[] arr_f1;
        int v4;
        boolean z2;
        c c1;
        f f0;
        int v3;
        Q q1;
        int v;
        i.e(x0, "<this>");
        ArrayList arrayList0 = r0.e(x0);
        ArrayList arrayList1 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            arrayList1.add(r0.e(((F2.c)object0)));
        }
        c c0 = r0.c;
        boolean z1 = r0.b;
        if(z1 && !list0.isEmpty()) {
            for(Object object1: list0) {
                i.e(((F2.c)object1), "other");
                if(((Z1.a)c0.i).u.a(x0, ((x)(((F2.c)object1))))) {
                    continue;
                }
                v = 1;
                goto label_19;
            }
        }
        v = arrayList0.size();
    label_19:
        f[] arr_f = new f[v];
        int v1 = 0;
        while(v1 < v) {
            d2.a a0 = (d2.a)arrayList0.get(v1);
            d2.i i0 = d2.i.j;
            d2.i i1 = d2.i.k;
            D2.e e0 = D2.e.j;
            g g0 = g.j;
            g g1 = g.i;
            d2.i i2 = d2.i.i;
            k k0 = r0.a;
            Q q0 = a0.c;
            if(a0.a == null) {
                if(q0 == null) {
                    q1 = null;
                    v3 = 0;
                }
                else {
                    int v2 = q0.B();
                    q1 = q0;
                    d2.b.k(v2, "this.variance");
                    v3 = android.support.v4.media.session.a.g(v2);
                }
                if(v3 == 1) {
                    f0 = f.e;
                    c1 = c0;
                    z2 = z1;
                    v4 = v;
                    arr_f1 = arr_f;
                    goto label_149;
                }
            }
            else {
                q1 = q0;
            }
            u u0 = u.i;
            F2.c c2 = a0.a;
            if(c2 == null) {
                z2 = z1;
                i3 = u0;
            }
            else {
                z2 = z1;
                i3 = ((x)c2).s();
            }
            if(c2 == null) {
                q2 = null;
            }
            else {
                L l0 = e0.b0(c2);
                if(l0 != null) {
                    q2 = D2.g.s(l0);
                }
            }
            v4 = v;
            W1.a a1 = r0.d;
            int v5 = a1 == W1.a.n ? 1 : 0;
            if(q1 == null) {
                v6 = v5;
                if(v5 == 0) {
                    ((Z1.a)c0.i).t.getClass();
                }
                if(k0 != null) {
                    O1.i i4 = k0.s();
                    if(i4 != null) {
                        u0 = i4;
                    }
                }
                i3 = l.O(u0, i3);
            }
            else {
                v6 = v5;
            }
            ((Z1.a)c0.i).q.getClass();
            g g2 = null;
            Iterator iterator2 = i3.iterator();
            while(true) {
                if(!iterator2.hasNext()) {
                    i5 = i3;
                    break;
                }
                Object object2 = iterator2.next();
                l2.c c3 = W1.c.d(object2);
                i5 = i3;
                if(y.o.contains(c3)) {
                    g3 = g1;
                    goto label_88;
                }
                else if(y.p.contains(c3)) {
                    g3 = g0;
                label_88:
                    if(g2 == null || g2 == g3) {
                        g2 = g3;
                    }
                    else {
                        g2 = null;
                        break;
                    }
                }
                i3 = i5;
            }
            c1 = c0;
            A2.k k1 = new A2.k(r0, a0, 8);
            W1.c c4 = ((Z1.a)c0.i).q;
            c4.getClass();
            j j0 = null;
            Iterator iterator3 = i5.iterator();
            while(true) {
                if(!iterator3.hasNext()) {
                    a2 = a1;
                    arr_f1 = arr_f;
                    break;
                }
                a2 = a1;
                Object object3 = iterator3.next();
                j j1 = c4.g(object3, ((Boolean)k1.l(object3)).booleanValue());
                if(j1 == null) {
                    Object object4 = c4.i(object3);
                    if(object4 == null) {
                        arr_f1 = arr_f;
                    }
                    else {
                        B b0 = c4.h(object3);
                        if(b0 == null) {
                            b0 = c4.a.a.a;
                        }
                        arr_f1 = arr_f;
                        if(b0 == B.i) {
                            c5 = c4;
                            j1 = null;
                            goto label_129;
                        }
                        else {
                            j j2 = c4.g(object4, ((Boolean)k1.l(object4)).booleanValue());
                            if(j2 != null) {
                                c5 = c4;
                                j1 = j.a(j2, null, b0 == B.j, 1);
                                goto label_129;
                            }
                        }
                    }
                    c5 = c4;
                    j1 = null;
                }
                else {
                    c5 = c4;
                    arr_f1 = arr_f;
                }
            label_129:
                if(j0 == null) {
                label_139:
                    j0 = j1;
                }
                else if(j1 != null && !j1.equals(j0)) {
                    boolean z3 = j0.b;
                    boolean z4 = j1.b;
                    if(!z4 || z3) {
                        if(z4 || !z3) {
                            j0 = null;
                            break;
                        }
                        else {
                            j0 = j1;
                            goto label_140;
                        }
                        goto label_139;
                    }
                }
            label_140:
                c4 = c5;
                a1 = a2;
                arr_f = arr_f1;
            }
            if(j0 == null) {
                n n0 = a0.b == null ? null : ((n)a0.b.a.get((q1 == null || v6 != 0 ? a2 : W1.a.m)));
                j j3 = q2 == null ? null : r.b(q2);
                if(j3 == null) {
                    j4 = n0 == null ? null : n0.a;
                }
                else {
                    j4 = j.a(j3, i1, false, 2);
                }
                boolean z5 = (j3 == null ? null : j3.a) == i1 || q2 != null && n0 != null && n0.c;
                if(q1 == null) {
                    j5 = null;
                }
                else {
                    j5 = r.b(q1);
                    if(j5 == null) {
                        j5 = null;
                    }
                    else if(j5.a == i0) {
                        j5 = j.a(j5, i2, false, 2);
                    }
                }
                if(j5 != null && (j4 == null || (!j5.b || j4.b) && (!j5.b && j4.b || j5.a.compareTo(j4.a) >= 0 && j5.a.compareTo(j4.a) > 0))) {
                    j4 = j5;
                }
                f0 = new f((j4 == null ? null : j4.a), g2, z5, j4 != null && j4.b);
            }
            else {
                f0 = new f(j0.a, g2, j0.a == i1 && q2 != null, j0.b);
            }
        label_149:
            arrayList2 = new ArrayList();
            iterator4 = arrayList1.iterator();
            while(iterator4.hasNext()) {
                Object object5 = iterator4.next();
                d2.a a3 = (d2.a)l.H(v1, ((List)object5));
                if(a3 == null) {
                    f1 = null;
                }
                else {
                    F2.c c6 = a3.a;
                    if(c6 != null) {
                        d2.i i6 = r.d(c6);
                        if(i6 == null) {
                            x x1 = C2.c.e(((x)c6));
                            i7 = x1 == null ? null : r.d(x1);
                        }
                        else {
                            i7 = i6;
                        }
                        l2.e e1 = r.c(e0.d0(c6));
                        if(d.k.containsKey(e1)) {
                            g4 = g1;
                        }
                        else {
                            l2.e e2 = r.c(e0.j(c6));
                            g4 = d.j.containsKey(e2) ? g0 : null;
                        }
                        f1 = new f(i7, g4, e0.o0(c6) || ((x)c6).L0() instanceof h, i7 != i6);
                    }
                }
                if(f1 != null) {
                    arrayList2.add(f1);
                }
            }
            boolean z6 = v1 == 0 && z2;
            boolean z7 = v1 == 0 && k0 instanceof U && ((U)k0).r != null;
            ArrayList arrayList3 = new ArrayList();
            for(Object object6: arrayList2) {
                f f2 = (f)object6;
                d2.i i8 = f2.d ? null : f2.a;
                if(i8 != null) {
                    arrayList3.add(i8);
                }
            }
            Set set0 = l.b0(arrayList3);
            d2.i i9 = f0.a;
            d2.i i10 = f0.d ? null : i9;
            d2.i i11 = i10 == i2 ? i2 : ((d2.i)android.support.v4.media.session.a.R(set0, i1, i0, i10, z6));
            if(i11 == null) {
                ArrayList arrayList4 = new ArrayList();
                for(Object object7: arrayList2) {
                    d2.i i12 = ((f)object7).a;
                    if(i12 != null) {
                        arrayList4.add(i12);
                    }
                }
                Set set1 = l.b0(arrayList4);
                if(i9 != i2) {
                    i2 = (d2.i)android.support.v4.media.session.a.R(set1, i1, i0, i9, z6);
                }
            }
            else {
                i2 = i11;
            }
            ArrayList arrayList5 = new ArrayList();
            for(Object object8: arrayList2) {
                g g5 = ((f)object8).b;
                if(g5 != null) {
                    arrayList5.add(g5);
                }
            }
            boolean z8 = false;
            g g6 = (g)android.support.v4.media.session.a.R(l.b0(arrayList5), g0, g1, f0.b, z6);
            d2.i i13 = i2 == null || z || z7 && i2 == i0 ? null : i2;
            if(i13 == i1) {
                if(f0.c) {
                    z8 = true;
                }
                else if(!arrayList2.isEmpty()) {
                    for(Object object9: arrayList2) {
                        if(((f)object9).c) {
                            z8 = true;
                            break;
                        }
                    }
                }
            }
            arr_f1[v1] = new f(i13, g6, z8, i13 != null && i11 != i2);
            ++v1;
            z1 = z2;
            v = v4;
            c0 = c1;
            arr_f = arr_f1;
        }
        A2.k k2 = new A2.k(s0, arr_f, 7);
        return (b0)e.d(x0.L0(), k2, 0, r0.e).b;
    }

    public static d2.d c(C2.B b0, A2.k k0, int v, int v1, boolean z, boolean z1) {
        O1.i i1;
        P p0;
        D.l l1;
        L l0;
        Boolean boolean0;
        N1.g g1;
        d2.b.i(v1, "<this>");
        if(v1 == 3 && b0.v0().isEmpty()) {
            return new d2.d(null, 1, false);
        }
        N1.g g0 = b0.I0().i();
        if(g0 == null) {
            return new d2.d(null, 1, false);
        }
        f f0 = (f)k0.l(v);
        d2.b.i(v1, "<this>");
        if(v1 == 3 || !(g0 instanceof N1.e)) {
            g1 = null;
        }
        else if(f0.b == g.i && v1 == 1) {
            l2.e e0 = o2.e.g(((N1.e)g0));
            HashMap hashMap0 = d.j;
            if(hashMap0.containsKey(e0)) {
                l2.c c0 = (l2.c)hashMap0.get(o2.e.g(((N1.e)g0)));
                if(c0 == null) {
                    throw new IllegalArgumentException("Given class " + ((N1.e)g0) + " is not a mutable collection");
                }
                g1 = s2.d.e(((N1.e)g0)).i(c0);
            }
            else {
                goto label_18;
            }
        }
        else {
        label_18:
            if(f0.b != g.j || v1 != 2) {
                g1 = null;
            }
            else {
                l2.e e1 = o2.e.g(((N1.e)g0));
                g1 = d.k.containsKey(e1) ? M1.e.a(((N1.e)g0)) : null;
            }
        }
        d2.b.i(v1, "<this>");
        if(v1 == 3) {
            boolean0 = null;
        }
        else {
            switch((f0.a == null ? -1 : t.a[f0.a.ordinal()])) {
                case 1: {
                    boolean0 = Boolean.TRUE;
                    break;
                }
                case 2: {
                    boolean0 = Boolean.FALSE;
                    break;
                }
                default: {
                    boolean0 = null;
                }
            }
        }
        if(g1 == null) {
            l0 = b0.I0();
        }
        else {
            l0 = g1.H();
            if(l0 == null) {
                l0 = b0.I0();
            }
        }
        i.d(l0, "enhancedClassifier?.typeConstructor ?: constructor");
        int v2 = v + 1;
        List list0 = b0.v0();
        List list1 = l0.k();
        i.d(list1, "typeConstructor.parameters");
        Iterator iterator0 = list0.iterator();
        Iterator iterator1 = list1.iterator();
        ArrayList arrayList0 = new ArrayList(Math.min(o.u(list0), o.u(list1)));
        while(iterator0.hasNext() && iterator1.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = iterator1.next();
            Q q0 = (Q)object1;
            O o0 = (O)object0;
            if(z1 && z) {
                l1 = new D.l(null, 0);
            }
            else if(!o0.c()) {
                l1 = e.d(o0.b().L0(), k0, v2, z1);
            }
            else if(((f)k0.l(v2)).a == d2.i.i) {
                b0 b00 = o0.b().L0();
                l1 = new D.l(C2.d.j(C2.c.k(b00).P0(false), C2.c.y(b00).P0(true)), 1);
            }
            else {
                l1 = new D.l(null, 1);
            }
            v2 += l1.a;
            b0 b01 = (b0)l1.b;
            if(b01 != null) {
                int v3 = o0.a();
                d2.b.k(v3, "arg.projectionKind");
                p0 = b.a.n(b01, v3, q0);
            }
            else if(g1 != null && !o0.c()) {
                x x0 = o0.b();
                i.d(x0, "arg.type");
                int v4 = o0.a();
                d2.b.k(v4, "arg.projectionKind");
                p0 = b.a.n(x0, v4, q0);
            }
            else if(g1 == null) {
                p0 = null;
            }
            else {
                p0 = Z.j(q0);
            }
            arrayList0.add(p0);
        }
        int v5 = v2 - v;
        if(g1 == null && boolean0 == null) {
            if(!arrayList0.isEmpty()) {
                for(Object object2: arrayList0) {
                    if(((O)object2) == null) {
                        continue;
                    }
                    goto label_97;
                }
            }
            return new d2.d(null, v5, false);
        }
    label_97:
        O1.i[] arr_i = {b0.s(), (g1 == null ? null : d2.u.b), (boolean0 == null ? null : d2.u.a)};
        ArrayList arrayList1 = new ArrayList();
        for(int v6 = 0; v6 < 3; ++v6) {
            O1.i i0 = arr_i[v6];
            if(i0 != null) {
                arrayList1.add(i0);
            }
        }
        switch(arrayList1.size()) {
            case 0: {
                throw new IllegalStateException("At least one Annotations object expected");
            }
            case 1: {
                i1 = (O1.i)l.T(arrayList1);
                break;
            }
            default: {
                i1 = new O1.j(1, l.Z(arrayList1));
                break;
            }
        }
        I i2 = C2.c.w(i1);
        List list2 = b0.v0();
        Iterator iterator3 = arrayList0.iterator();
        Iterator iterator4 = list2.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(o.u(arrayList0), o.u(list2)));
        while(iterator3.hasNext() && iterator4.hasNext()) {
            Object object3 = iterator3.next();
            Object object4 = iterator4.next();
            O o1 = (O)object4;
            O o2 = (O)object3;
            if(o2 != null) {
                o1 = o2;
            }
            arrayList2.add(o1);
        }
        C2.B b1 = C2.d.r(i2, l0, arrayList2, (boolean0 == null ? b0.J0() : boolean0.booleanValue()));
        if(f0.c) {
            b1 = new h(b1);
        }
        return boolean0 == null || !f0.d ? new d2.d(b1, v5, false) : new d2.d(b1, v5, true);
    }

    public static D.l d(b0 b00, A2.k k0, int v, boolean z) {
        b0 b01 = null;
        if(C2.c.i(b00)) {
            return new D.l(null, 1);
        }
        if(b00 instanceof q) {
            d2.d d0 = e.c(((q)b00).j, k0, v, 1, b00 instanceof b2.f, z);
            d2.d d1 = e.c(((q)b00).k, k0, v, 2, b00 instanceof b2.f, z);
            C2.B b0 = d1.a;
            b0 b02 = d0.a;
            if(b02 != null || b0 != null) {
                if(!d0.c && !d1.c) {
                    C2.B b1 = ((q)b00).k;
                    C2.B b2 = ((q)b00).j;
                    if(b00 instanceof b2.f) {
                        if(b02 == null) {
                            b02 = b2;
                        }
                        if(b0 == null) {
                            b0 = b1;
                        }
                        return new D.l(new b2.f(((C2.B)b02), b0), d0.b);
                    }
                    if(b02 == null) {
                        b02 = b2;
                    }
                    if(b0 == null) {
                        b0 = b1;
                    }
                    return new D.l(C2.d.j(((C2.B)b02), b0), d0.b);
                }
                if(b0 == null) {
                    i.b(b02);
                }
                else {
                    if(b02 == null) {
                        b02 = b0;
                    }
                    b02 = C2.d.j(((C2.B)b02), b0);
                }
                b01 = C2.c.A(b00, b02);
            }
            return new D.l(b01, d0.b);
        }
        if(!(b00 instanceof C2.B)) {
            throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        d2.d d2 = e.c(((C2.B)b00), k0, v, 3, false, z);
        b0 b03 = d2.a;
        if(d2.c) {
            b03 = C2.c.A(b00, b03);
        }
        return new D.l(b03, d2.b);
    }

    // This method was un-flattened
    public ArrayList e(c c0, Collection collection0) {
        m1.f f2;
        boolean z1;
        d2.n n0;
        x x0;
        N1.c c3;
        O1.i i0;
        i.e(c0, "c");
        ArrayList arrayList0 = new ArrayList(o.u(collection0));
        for(Object object0: collection0) {
            N1.c c1 = (N1.c)object0;
            if(c1 instanceof a) {
                a a0 = (a)c1;
                boolean z = true;
                if(a0.n0() != 2 || a0.a().p().size() != 1) {
                    N1.g g0 = w.g(c1);
                    if(g0 == null) {
                        i0 = ((O1.b)c1).s();
                    }
                    else {
                        a2.i i1 = g0 instanceof a2.i ? ((a2.i)g0) : null;
                        List list0 = i1 == null ? null : ((List)i1.s.getValue());
                        if(list0 == null || list0.isEmpty()) {
                            i0 = ((O1.b)c1).s();
                        }
                        else {
                            ArrayList arrayList1 = new ArrayList(o.u(list0));
                            for(Object object1: list0) {
                                arrayList1.add(new a2.f(c0, ((T1.e)object1), true));
                            }
                            ArrayList arrayList2 = l.O(((O1.b)c1).s(), arrayList1);
                            i0 = arrayList2.isEmpty() ? O1.h.a : new O1.j(0, arrayList2);
                        }
                    }
                    c c2 = C.t(c0, i0);
                    if(c1 instanceof Y1.g) {
                        Q1.L l0 = ((Y1.g)c1).E;
                        if(l0 != null && !l0.m) {
                            c3 = l0;
                        }
                    }
                    else {
                        c3 = c1;
                    }
                    Q1.w w0 = a0.g0();
                    W1.a a1 = W1.a.k;
                    if(w0 == null) {
                        x0 = null;
                    }
                    else {
                        N1.t t0 = c3 instanceof N1.t ? ((N1.t)c3) : null;
                        U u0 = t0 == null ? null : ((U)t0.Z(Y1.f.N));
                        x0 = this.a(((a)c1), u0, false, (u0 == null ? c2 : C.t(c2, u0.s())), a1, null, false, d2.o.l);
                    }
                    Y1.f f0 = c1 instanceof Y1.f ? ((Y1.f)c1) : null;
                    if(f0 == null) {
                        n0 = null;
                    }
                    else {
                        N1.j j0 = f0.l();
                        i.c(j0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        String s = b.a.g0(((N1.e)j0), s3.h.f(f0, 3));
                        if(s != null) {
                            n0 = (d2.n)m.d.get(s);
                        }
                    }
                    if(n0 != null) {
                        n0.b.size();
                        a0.y0().size();
                    }
                    i.e(((Z1.a)c0.i).v, "javaTypeEnhancementState");
                    if(W1.s.q.l(W1.q.a) != B.k) {
                        ((Z1.a)c2.i).t.getClass();
                    }
                    else if(c1 instanceof N1.t && i.a(c1.Z(Y1.f.O), Boolean.TRUE)) {
                        z1 = true;
                        goto label_64;
                    }
                    z1 = false;
                label_64:
                    List list1 = c3.y0();
                    i.d(list1, "annotationOwnerForMember.valueParameters");
                    ArrayList arrayList3 = new ArrayList(o.u(list1));
                    for(Object object2: list1) {
                        U u1 = (U)object2;
                        s s1 = n0 == null ? null : ((s)l.H(u1.n, n0.b));
                        C2.f f1 = new C2.f(u1, 20);
                        arrayList3.add(this.a(((a)c1), u1, false, (u1 == null ? c2 : C.t(c2, u1.s())), a1, s1, z1, f1));
                    }
                    N1.L l1 = c1 instanceof N1.L ? ((N1.L)c1) : null;
                    x x1 = this.a(((a)c1), c3, true, c2, (l1 == null || !s3.h.v(l1) ? W1.a.j : W1.a.l), (n0 == null ? null : n0.a), false, d2.o.m);
                    x x2 = a0.o();
                    i.b(x2);
                    d2.o o0 = d2.o.k;
                    if(Z.c(x2, o0, null)) {
                    label_93:
                        W1.h h0 = new W1.h();  // 初始化器: Ljava/lang/Object;-><init>()V
                        f2 = new m1.f(r2.a.a, h0);
                    }
                    else {
                        Q1.w w1 = a0.g0();
                        if((w1 == null ? false : Z.c(w1.d(), o0, null))) {
                            goto label_93;
                        }
                        else {
                            f2 = null;
                            List list2 = a0.y0();
                            i.d(list2, "valueParameters");
                            if(!list2.isEmpty()) {
                                for(Object object3: list2) {
                                    x x3 = ((U)object3).d();
                                    i.d(x3, "it.type");
                                    if(Z.c(x3, o0, null)) {
                                        goto label_93;
                                    }
                                }
                            }
                        }
                    }
                    if(x0 != null || x1 != null) {
                    label_104:
                        if(x0 == null) {
                            Q1.w w2 = a0.g0();
                            x0 = w2 == null ? null : w2.d();
                        }
                        ArrayList arrayList4 = new ArrayList(o.u(arrayList3));
                        int v = 0;
                        for(Object object5: arrayList3) {
                            if(v >= 0) {
                                x x4 = (x)object5;
                                if(x4 == null) {
                                    x4 = ((U)a0.y0().get(v)).d();
                                    i.d(x4, "valueParameters[index].type");
                                }
                                arrayList4.add(x4);
                                ++v;
                                continue;
                            }
                            n1.n.t();
                            throw null;
                        }
                        if(x1 == null) {
                            x1 = a0.o();
                            i.b(x1);
                        }
                        c1 = a0.C(x0, arrayList4, x1, f2);
                    }
                    else {
                        if(!arrayList3.isEmpty()) {
                            for(Object object4: arrayList3) {
                                if(((x)object4) == null) {
                                    continue;
                                }
                                goto label_103;
                            }
                        }
                        z = false;
                    label_103:
                        if(z || f2 != null) {
                            goto label_104;
                        }
                    }
                }
            }
            arrayList0.add(c1);
        }
        return arrayList0;
    }
}

