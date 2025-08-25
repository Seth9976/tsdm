package a2;

import B2.m;
import K0.c;
import N1.Q;
import N1.e;
import O1.g;
import O1.h;
import Q1.U;
import T1.A;
import T1.B;
import T1.C;
import T1.j;
import T1.r;
import T1.x;
import Y1.b;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m1.d;
import m1.f;
import n1.o;
import n1.u;
import y1.a;
import z1.i;
import z1.k;

public final class l extends k implements a {
    public final int j;
    public final c k;
    public final n l;

    public l(c c0, n n0) {
        this.j = 1;
        this.k = c0;
        this.l = n0;
        super(0);
    }

    public l(n n0, c c0) {
        this.j = 0;
        this.l = n0;
        this.k = c0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        c c4;
        f f0;
        x x2;
        c c3;
        g g1;
        b b2;
        u u0;
        e e0;
        c c0;
        if(this.j != 0) {
            ((t2.a)((Z1.a)this.k.i).x).getClass();
            i.e(this.k, "_context_receiver_0");
            i.e(this.l.n, "thisDescriptor");
            return n1.l.b0(new ArrayList());
        }
        n n0 = this.l;
        Constructor[] arr_constructor = n0.o.a.getDeclaredConstructors();
        i.d(arr_constructor, "klass.declaredConstructors");
        List list0 = M2.l.t0(M2.l.r0(new M2.g(n1.i.y(arr_constructor), false, j.q), T1.k.q));
        List list1 = new ArrayList(list0.size());
        Iterator iterator0 = list0.iterator();
        while(true) {
            boolean z = iterator0.hasNext();
            c0 = n0.b;
            e0 = n0.n;
            if(!z) {
                break;
            }
            Object object0 = iterator0.next();
            r r0 = (r)object0;
            b b0 = b.j1(e0, android.support.v4.media.session.a.Q(c0, r0), false, ((Z1.a)c0.i).j.a(r0));
            Z1.e e1 = new Z1.e(c0, b0, r0, e0.r().size());
            c c1 = new c(((Z1.a)c0.i), e1, ((d)c0.k));
            Constructor constructor0 = r0.a;
            Type[] arr_type = constructor0.getGenericParameterTypes();
            i.d(arr_type, "types");
            if(arr_type.length == 0) {
                u0 = u.i;
            }
            else {
                Class class0 = constructor0.getDeclaringClass();
                if(class0.getDeclaringClass() != null && !Modifier.isStatic(class0.getModifiers())) {
                    arr_type = (Type[])n1.i.E(arr_type, 1, arr_type.length);
                }
                Annotation[][] arr2_annotation = constructor0.getParameterAnnotations();
                if(arr2_annotation.length < arr_type.length) {
                    throw new IllegalStateException("Illegal generic signature: " + constructor0);
                }
                if(arr2_annotation.length > arr_type.length) {
                    arr2_annotation = (Annotation[][])n1.i.E(arr2_annotation, arr2_annotation.length - arr_type.length, arr2_annotation.length);
                }
                u0 = r0.d(arr_type, arr2_annotation, constructor0.isVarArgs());
            }
            m m0 = y.u(c1, b0, u0);
            List list2 = e0.r();
            i.d(list2, "classDescriptor.declaredTypeParameters");
            ArrayList arrayList0 = r0.t();
            ArrayList arrayList1 = new ArrayList(o.u(arrayList0));
            for(Object object1: arrayList0) {
                Q q0 = ((Z1.f)c1.j).a(((C)object1));
                i.b(q0);
                arrayList1.add(q0);
            }
            ArrayList arrayList2 = n1.l.Q(arrayList1, list2);
            N1.n n1 = android.support.v4.media.session.a.S(r0.e());
            b0.h1(((List)m0.c), n1, arrayList2);
            b0.a1(false);
            b0.b1(m0.b);
            b0.c1(e0.q());
            ((Z1.a)c1.i).g.getClass();
            ((ArrayList)list1).add(b0);
        }
        T1.o o0 = n0.o;
        boolean z1 = o0.f();
        g g0 = h.a;
        c c2 = this.k;
        if(z1) {
            b b1 = b.j1(e0, g0, true, ((Z1.a)c0.i).j.a(o0));
            ArrayList arrayList3 = o0.e();
            ArrayList arrayList4 = new ArrayList(arrayList3.size());
            b2.a a0 = s3.h.J(2, false, null, 6);
            int v = 0;
            for(Object object2: arrayList3) {
                c2.d d0 = ((A)object2).f();
                C2.x x0 = ((I1.u)c0.m).V(d0, a0);
                arrayList4.add(new U(b1, null, v, g0, ((A)object2).c(), x0, false, false, false, null, ((Z1.a)c0.i).j.a(((A)object2))));
                ++v;
            }
            b2 = null;
            g1 = g0;
            c3 = c2;
            b1.b1(false);
            N1.n n2 = e0.c();
            i.d(n2, "classDescriptor.visibility");
            if(n2.equals(W1.o.b)) {
                n2 = W1.o.c;
                i.d(n2, "PROTECTED_AND_PACKAGE");
            }
            b1.g1(arrayList4, n2);
            b1.a1(false);
            b1.c1(e0.q());
            String s = s3.h.f(b1, 2);
            if(!((ArrayList)list1).isEmpty()) {
                for(Object object3: ((ArrayList)list1)) {
                    if(!s3.h.f(((Q1.k)object3), 2).equals(s)) {
                        continue;
                    }
                    goto label_99;
                }
            }
            ((ArrayList)list1).add(b1);
            ((Z1.a)c3.i).g.getClass();
        }
        else {
            g1 = g0;
            b2 = null;
            c3 = c2;
        }
    label_99:
        ((t2.a)((Z1.a)c3.i).x).getClass();
        i.e(c3, "_context_receiver_0");
        i.e(e0, "thisDescriptor");
        Z1.a a1 = (Z1.a)c3.i;
        if(((ArrayList)list1).isEmpty()) {
            o0.a.isInterface();
            if(o0.a.isAnnotation()) {
                b b3 = b.j1(e0, g1, true, ((Z1.a)c0.i).j.a(o0));
                List list3 = o0.d();
                List list4 = new ArrayList(list3.size());
                b2.a a2 = s3.h.J(2, true, null, 6);
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                for(Object object4: list3) {
                    if(i.a(((x)object4).c(), W1.x.b)) {
                        arrayList5.add(object4);
                    }
                    else {
                        arrayList6.add(object4);
                    }
                }
                x x1 = (x)n1.l.G(arrayList5);
                I1.u u1 = (I1.u)c0.m;
                if(x1 == null) {
                    x2 = null;
                    c4 = c3;
                    b2 = b3;
                }
                else {
                    B b4 = x1.f();
                    if(b4 instanceof T1.i) {
                        x2 = x1;
                        f0 = new f(u1.T(((T1.i)b4), a2, true), u1.V(((T1.i)b4).b, a2));
                    }
                    else {
                        x2 = x1;
                        f0 = new f(u1.V(b4, a2), null);
                    }
                    c4 = c3;
                    b2 = b3;
                    n0.x(((ArrayList)list4), b2, 0, x2, ((C2.x)f0.i), ((C2.x)f0.j));
                }
                int v1 = 0;
                for(Object object5: arrayList6) {
                    n0.x(((ArrayList)list4), b2, v1 + (x2 == null ? 0 : 1), ((x)object5), u1.V(((x)object5).f(), a2), null);
                    ++v1;
                }
                b2.b1(false);
                N1.n n3 = e0.c();
                i.d(n3, "classDescriptor.visibility");
                if(n3.equals(W1.o.b)) {
                    n3 = W1.o.c;
                    i.d(n3, "PROTECTED_AND_PACKAGE");
                }
                b2.g1(list4, n3);
                b2.a1(true);
                b2.c1(e0.q());
                ((Z1.a)c0.i).g.getClass();
            }
            else {
                c4 = c3;
            }
            list1 = n1.n.r(b2);
            return n1.l.Z(a1.r.e(c4, list1));
        }
        return n1.l.Z(a1.r.e(c3, list1));
    }
}

