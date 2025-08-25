package C2;

import A2.v;
import N1.E;
import N1.Q;
import N1.c;
import N1.e;
import N1.j;
import N1.z;
import Q1.C;
import Q1.G;
import Q1.U;
import T1.q;
import W1.F;
import Z.n;
import a2.D;
import b2.a;
import b2.d;
import d2.r;
import e2.p;
import g2.X;
import g2.e0;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import n1.l;
import n1.m;
import n1.o;
import n1.u;
import n1.y;
import o.M0;
import s3.h;
import y1.b;
import z1.i;
import z1.k;
import z1.t;

public final class f extends k implements b {
    public final int j;
    public final Object k;

    public f(e e0, d d0, B b0, a a0) {
        this.j = 18;
        this.k = e0;
        super(1);
    }

    public f(Object object0, int v) {
        this.j = v;
        this.k = object0;
        super(1);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        l2.b b6;
        d2.a a2;
        b2.f f0;
        Object object5;
        O o0;
        x x0 = null;
        switch(this.j) {
            case 0: {
                i.e(((C2.e)object0), "supertypes");
                g g0 = (g)this.k;
                g0.d().getClass();
                Collection collection0 = ((C2.e)object0).a;
                i.e(collection0, "superTypes");
                if(collection0.isEmpty()) {
                    x x1 = g0.c();
                    List list0 = x1 == null ? null : m.j(x1);
                    if(list0 == null) {
                        list0 = u.i;
                    }
                    collection0 = list0;
                }
                if(collection0 instanceof List) {
                    x0 = (List)collection0;
                }
                if(x0 == null) {
                    x0 = l.Z(collection0);
                }
                List list1 = g0.l(((List)x0));
                i.e(list1, "<set-?>");
                ((C2.e)object0).b = list1;
                return m1.m.a;
            }
            case 1: {
                i.e(((D2.f)object0), "kotlinTypeRefiner");
                w w0 = (w)this.k;
                w0.getClass();
                ArrayList arrayList0 = new ArrayList(o.u(w0.b));
                boolean z = false;
                for(Object object1: w0.b) {
                    arrayList0.add(((x)object1).K0(((D2.f)object0)));
                    z = true;
                }
                if(z) {
                    x x2 = w0.a;
                    if(x2 != null) {
                        x0 = x2.K0(((D2.f)object0));
                    }
                    LinkedHashSet linkedHashSet0 = new LinkedHashSet(arrayList0);
                    linkedHashSet0.hashCode();
                    w w1 = new w(linkedHashSet0);
                    w1.a = x0;
                    x0 = w1;
                }
                if(x0 != null) {
                    w0 = x0;
                }
                return w0.b();
            }
            case 2: {
                i.d(((x)object0), "it");
                return ((b)this.k).l(((x)object0)).toString();
            }
            case 3: {
                Q q0 = ((N)object0).a;
                L0.a a0 = (L0.a)this.k;
                a0.getClass();
                a a1 = ((N)object0).b;
                Set set0 = a1.e;
                if(set0 != null && set0.contains(q0.a())) {
                    return a0.s(a1);
                }
                B b0 = q0.q();
                i.d(b0, "typeParameter.defaultType");
                LinkedHashSet linkedHashSet1 = new LinkedHashSet();
                b.a.r(b0, b0, linkedHashSet1, set0);
                int v = y.n(o.u(linkedHashSet1));
                if(v < 16) {
                    v = 16;
                }
                LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
                for(Object object2: linkedHashSet1) {
                    Q q1 = (Q)object2;
                    if(set0 == null || !set0.contains(q1)) {
                        Set set1 = a1.e;
                        Set set2 = set1 == null ? n1.B.p(q0) : n1.B.m(set1, q0);
                        o0 = n.e(q1, a1, a0, a0.t(q1, a.a(a1, 0, false, set2, null, 0x2F)));
                    }
                    else {
                        o0 = Z.k(q1, a1);
                    }
                    linkedHashMap0.put(q1.H(), o0);
                }
                W w2 = new W(new H(linkedHashMap0, 1));
                List list2 = q0.getUpperBounds();
                i.d(list2, "typeParameter.upperBounds");
                o1.i i0 = a0.w(w2, list2, a1);
                if(!i0.i.isEmpty()) {
                    if(i0.i.q != 1) {
                        throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
                    }
                    return (x)l.S(i0);
                }
                return a0.s(a1);
            }
            case 4: {
                M.N n0 = (M.N)this.k;
                if(((Throwable)object0) != null) {
                    M.O o1 = new M.O(((Throwable)object0));
                    n0.p.X(o1);
                }
                if(n0.r.j != m1.l.a) {
                    ((O.i)n0.r.getValue()).close();
                }
                return m1.m.a;
            }
            case 5: {
                if(((c)object0).n0() == 1) {
                    ((M1.n)this.k).getClass();
                    j j0 = ((c)object0).l();
                    i.c(j0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    l2.e e0 = o2.e.g(((e)j0));
                    return M1.d.j.containsKey(e0);
                }
                return false;
            }
            case 6: {
                i.e(((z)object0), "module");
                return ((z)object0).g().h(((K1.i)this.k).u());
            }
            case 7: {
                i.d(((b0)object0), "type");
                if(!C2.c.i(((b0)object0))) {
                    N1.g g1 = ((b0)object0).I0().i();
                    return !(g1 instanceof Q) || i.a(((Q)g1).l(), ((A2.z)this.k)) ? false : true;
                }
                return false;
            }
            case 8: {
                i.e(((l2.c)object0), "fqName");
                ((G)((C)this.k).n).getClass();
                i.e(((C)this.k).k, "storageManager");
                return new Q1.y(((C)this.k), ((l2.c)object0), ((C)this.k).k);
            }
            case 9: {
                Throwable throwable0 = (Throwable)object0;
                ((O2.f)this.k).resumeWith(m1.m.a);
                return m1.m.a;
            }
            case 10: {
                if(((Method)object0).isSynthetic()) {
                    return false;
                }
                if(((T1.o)this.k).a.isEnum()) {
                    String s = ((Method)object0).getName();
                    if(i.a(s, "values")) {
                        Class[] arr_class = ((Method)object0).getParameterTypes();
                        i.d(arr_class, "method.parameterTypes");
                        return arr_class.length == 0 ? false : true;
                    }
                    if(i.a(s, "valueOf")) {
                        return Arrays.equals(((Method)object0).getParameterTypes(), new Class[]{String.class}) ? false : true;
                    }
                    return true;
                }
                return true;
            }
            case 11: {
                i.e(((c)object0), "it");
                String s1 = h.g(((Q1.N)this.k));
                return Boolean.valueOf(F.i.containsKey(s1));
            }
            case 12: {
                i.d(((l2.c)object0), "it");
                Object object3 = ((L0.a)this.k).j;
                LinkedHashMap linkedHashMap1 = new LinkedHashMap();
                for(Object object4: ((Map)object3).entrySet()) {
                    Map.Entry map$Entry0 = (Map.Entry)object4;
                    l2.c c0 = (l2.c)map$Entry0.getKey();
                    if(((l2.c)object0).equals(c0)) {
                        linkedHashMap1.put(map$Entry0.getKey(), map$Entry0.getValue());
                    }
                    else {
                        i.e(c0, "packageName");
                        if(i.a((((l2.c)object0).d() ? null : ((l2.c)object0).e()), c0)) {
                            linkedHashMap1.put(map$Entry0.getKey(), map$Entry0.getValue());
                        }
                    }
                }
                if(linkedHashMap1.isEmpty()) {
                    linkedHashMap1 = null;
                }
                if(linkedHashMap1 != null) {
                    Iterator iterator3 = linkedHashMap1.entrySet().iterator();
                    if(iterator3.hasNext()) {
                        object5 = iterator3.next();
                        if(iterator3.hasNext()) {
                            int v1 = h.I(((l2.c)((Map.Entry)object5).getKey()), ((l2.c)object0)).b().length();
                            while(true) {
                                Object object6 = iterator3.next();
                                int v2 = h.I(((l2.c)((Map.Entry)object6).getKey()), ((l2.c)object0)).b().length();
                                if(v1 > v2) {
                                    object5 = object6;
                                    v1 = v2;
                                }
                                if(!iterator3.hasNext()) {
                                    break;
                                }
                            }
                        }
                    }
                    else {
                        object5 = null;
                    }
                    if(((Map.Entry)object5) != null) {
                        return ((Map.Entry)object5).getValue();
                    }
                }
                return null;
            }
            case 13: {
                Throwable throwable1 = (Throwable)object0;
                ((W2.h)this.k).b();
                return m1.m.a;
            }
            case 14: {
                i.e(((T1.e)object0), "annotation");
                return X1.c.b(((Z1.c)this.k).i, ((T1.e)object0), ((Z1.c)this.k).k);
            }
            case 15: {
                i.e(((T1.C)object0), "typeParameter");
                Z1.e e1 = (Z1.e)this.k;
                Integer integer0 = (Integer)((LinkedHashMap)e1.d).get(((T1.C)object0));
                if(integer0 != null) {
                    i.e(((K0.c)e1.b), "<this>");
                    return new D(E1.C.t(new K0.c(((Z1.a)((K0.c)e1.b).i), e1, ((m1.d)((K0.c)e1.b).k)), ((N1.k)e1.c).s()), ((T1.C)object0), e1.a + integer0.intValue(), ((N1.k)e1.c));
                }
                return null;
            }
            case 16: {
                i.e(((T1.x)object0), "m");
                if(((Boolean)((b)((a2.a)this.k).b).l(((T1.x)object0))).booleanValue()) {
                    Class class0 = ((Method)((T1.x)object0).b()).getDeclaringClass();
                    i.d(class0, "member.declaringClass");
                    if(class0.isInterface()) {
                        switch(((T1.x)object0).c().b()) {
                            case "equals": {
                                T1.D d0 = (T1.D)l.V(((T1.x)object0).g());
                                T1.B b1 = d0 == null ? null : d0.a;
                                if(b1 instanceof q) {
                                    x0 = (q)b1;
                                }
                                return x0 == null || (!(x0.b instanceof T1.o) || !((T1.o)x0.b).c().b().equals("java.lang.Object"));
                            }
                            case "hashCode": 
                            case "toString": {
                                return ((ArrayList)((T1.x)object0).g()).isEmpty() ? false : true;
                            }
                            default: {
                                return true;
                            }
                        }
                    }
                    return true;
                }
                return false;
            }
            case 17: {
                i.e(((D2.f)object0), "it");
                a2.i i1 = (a2.i)this.k;
                return i1.q == null ? new a2.n(i1.r, i1, i1.p, false, i1.y) : new a2.n(i1.r, i1, i1.p, true, i1.y);
            }
            case 18: {
                i.e(((D2.f)object0), "kotlinTypeRefiner");
                e e2 = (e)this.k;
                if(e2 == null) {
                    e2 = null;
                }
                if(e2 != null) {
                    s2.d.f(e2);
                }
                return null;
            }
            case 19: {
                i.e(((d2.a)object0), "it");
                r r0 = (r)this.k;
                F2.c c1 = ((d2.a)object0).a;
                if(r0.e) {
                    if(c1 == null) {
                        f0 = null;
                    }
                    else {
                        C2.q q2 = D2.g.g(c1);
                        f0 = q2 == null || !(q2 instanceof b2.f) ? null : ((b2.f)q2);
                    }
                    if(f0 == null) {
                        goto label_213;
                    }
                }
                else {
                label_213:
                    if(c1 != null) {
                        B b2 = D2.g.h(c1);
                        if(b2 == null) {
                            C2.q q3 = D2.g.g(c1);
                            if(q3 == null) {
                                b2 = D2.g.h(c1);
                                i.b(b2);
                            }
                            else {
                                b2 = D2.g.N(q3);
                                if(b2 == null) {
                                    b2 = D2.g.h(c1);
                                    i.b(b2);
                                }
                            }
                        }
                        L l0 = D2.g.W(b2);
                        if(l0 != null) {
                            List list3 = l0.k();
                            i.d(list3, "this.parameters");
                            if(c1 instanceof x) {
                                List list4 = ((x)c1).v0();
                                Iterator iterator4 = list3.iterator();
                                Iterator iterator5 = list4.iterator();
                                ArrayList arrayList1 = new ArrayList(Math.min(o.u(list3), o.u(list4)));
                                while(iterator4.hasNext() && iterator5.hasNext()) {
                                    Object object7 = iterator4.next();
                                    Object object8 = iterator5.next();
                                    O o2 = (O)object8;
                                    Q q4 = (Q)object7;
                                    boolean z1 = D2.g.K(o2);
                                    W1.u u0 = ((d2.a)object0).b;
                                    if(z1) {
                                        a2 = new d2.a(null, u0, q4);
                                    }
                                    else {
                                        b0 b00 = D2.g.r(o2);
                                        O1.i i2 = b00.s();
                                        a2 = new d2.a(b00, ((Z1.a)r0.c.i).q.b(u0, i2), q4);
                                    }
                                    arrayList1.add(a2);
                                }
                                return arrayList1;
                            }
                            StringBuilder stringBuilder0 = new StringBuilder("ClassicTypeSystemContext couldn\'t handle: ");
                            stringBuilder0.append(c1);
                            stringBuilder0.append(", ");
                            Class class1 = c1.getClass();
                            throw new IllegalArgumentException(d2.b.g(t.a, class1, stringBuilder0).toString());
                        }
                    }
                }
                return null;
            }
            case 20: {
                i.e(((c)object0), "it");
                x x3 = ((U)((c)object0).y0().get(((U)this.k).n)).d();
                i.d(x3, "it.valueParameters[p.index].type");
                return x3;
            }
            case 21: {
                i.e(((S1.c)object0), "kotlinClass");
                ((e2.d)this.k).getClass();
                HashMap hashMap0 = new HashMap();
                HashMap hashMap1 = new HashMap();
                HashMap hashMap2 = new HashMap();
                e2.c c2 = new e2.c(((e2.d)this.k), hashMap0, hashMap1);
                Class class2 = ((S1.c)object0).a;
                i.e(class2, "klass");
                Method[] arr_method = class2.getDeclaredMethods();
                i.d(arr_method, "klass.declaredMethods");
                for(int v3 = 0; v3 < arr_method.length; ++v3) {
                    Method method0 = arr_method[v3];
                    l2.f f1 = l2.f.e(method0.getName());
                    StringBuilder stringBuilder1 = new StringBuilder("(");
                    Class[] arr_class1 = method0.getParameterTypes();
                    i.d(arr_class1, "method.parameterTypes");
                    Class[] arr_class2 = arr_class1;
                    for(int v4 = 0; v4 < arr_class1.length; ++v4) {
                        Class class3 = arr_class2[v4];
                        i.d(class3, "parameterType");
                        stringBuilder1.append(T1.d.b(class3));
                    }
                    stringBuilder1.append(")");
                    Class class4 = method0.getReturnType();
                    i.d(class4, "method.returnType");
                    stringBuilder1.append(T1.d.b(class4));
                    String s2 = stringBuilder1.toString();
                    i.d(s2, "sb.toString()");
                    A2.m m0 = c2.G0(f1, s2);
                    Annotation[] arr_annotation = method0.getDeclaredAnnotations();
                    i.d(arr_annotation, "method.declaredAnnotations");
                    for(int v5 = 0; v5 < arr_annotation.length; ++v5) {
                        Annotation annotation0 = arr_annotation[v5];
                        i.d(annotation0, "annotation");
                        Class class5 = n1.j.m(n1.j.l(annotation0));
                        l2.b b3 = T1.d.a(class5);
                        S1.a a3 = new S1.a(annotation0);
                        M0 m00 = ((e2.d)((e2.c)m0.l).j).p(b3, a3, ((ArrayList)m0.k));
                        if(m00 != null) {
                            android.support.v4.media.session.a.N(m00, annotation0, class5);
                        }
                    }
                    Annotation[][] arr2_annotation = method0.getParameterAnnotations();
                    i.d(arr2_annotation, "method.parameterAnnotations");
                    Annotation[][] arr2_annotation1 = arr2_annotation;
                    for(int v6 = 0; v6 < arr2_annotation1.length; ++v6) {
                        Annotation[] arr_annotation1 = arr2_annotation1[v6];
                        i.d(arr_annotation1, "annotations");
                        for(int v7 = 0; v7 < arr_annotation1.length; ++v7) {
                            Annotation annotation1 = arr_annotation1[v7];
                            Class class6 = n1.j.m(n1.j.l(annotation1));
                            M0 m01 = m0.i(v6, T1.d.a(class6), new S1.a(annotation1));
                            if(m01 != null) {
                                android.support.v4.media.session.a.N(m01, annotation1, class6);
                            }
                        }
                    }
                    m0.m();
                }
                Constructor[] arr_constructor = class2.getDeclaredConstructors();
                i.d(arr_constructor, "klass.declaredConstructors");
                for(int v8 = 0; v8 < arr_constructor.length; ++v8) {
                    Constructor constructor0 = arr_constructor[v8];
                    l2.f f2 = l2.h.e;
                    i.d(constructor0, "constructor");
                    StringBuilder stringBuilder2 = new StringBuilder("(");
                    Class[] arr_class3 = constructor0.getParameterTypes();
                    i.d(arr_class3, "constructor.parameterTypes");
                    Class[] arr_class4 = arr_class3;
                    for(int v9 = 0; v9 < arr_class3.length; ++v9) {
                        Class class7 = arr_class4[v9];
                        i.d(class7, "parameterType");
                        stringBuilder2.append(T1.d.b(class7));
                    }
                    stringBuilder2.append(")V");
                    String s3 = stringBuilder2.toString();
                    i.d(s3, "sb.toString()");
                    A2.m m1 = c2.G0(f2, s3);
                    Annotation[] arr_annotation2 = constructor0.getDeclaredAnnotations();
                    i.d(arr_annotation2, "constructor.declaredAnnotations");
                    for(int v10 = 0; v10 < arr_annotation2.length; ++v10) {
                        Annotation annotation2 = arr_annotation2[v10];
                        i.d(annotation2, "annotation");
                        Class class8 = n1.j.m(n1.j.l(annotation2));
                        l2.b b4 = T1.d.a(class8);
                        S1.a a4 = new S1.a(annotation2);
                        M0 m02 = ((e2.d)((e2.c)m1.l).j).p(b4, a4, ((ArrayList)m1.k));
                        if(m02 != null) {
                            android.support.v4.media.session.a.N(m02, annotation2, class8);
                        }
                    }
                    Annotation[][] arr2_annotation2 = constructor0.getParameterAnnotations();
                    i.d(arr2_annotation2, "parameterAnnotations");
                    if(arr2_annotation2.length != 0) {
                        int v11 = constructor0.getParameterTypes().length - arr2_annotation2.length;
                        int v12 = arr2_annotation2.length;
                        for(int v13 = 0; v13 < v12; ++v13) {
                            Annotation[] arr_annotation3 = arr2_annotation2[v13];
                            i.d(arr_annotation3, "annotations");
                            for(int v14 = 0; v14 < arr_annotation3.length; ++v14) {
                                Annotation annotation3 = arr_annotation3[v14];
                                Class class9 = n1.j.m(n1.j.l(annotation3));
                                M0 m03 = m1.i(v13 + v11, T1.d.a(class9), new S1.a(annotation3));
                                if(m03 != null) {
                                    android.support.v4.media.session.a.N(m03, annotation3, class9);
                                }
                            }
                        }
                    }
                    m1.m();
                }
                Field[] arr_field = class2.getDeclaredFields();
                i.d(arr_field, "klass.declaredFields");
                for(int v15 = 0; v15 < arr_field.length; ++v15) {
                    Field field0 = arr_field[v15];
                    l2.f f3 = l2.f.e(field0.getName());
                    Class class10 = field0.getType();
                    i.d(class10, "field.type");
                    String s4 = T1.d.b(class10);
                    i.e(s4, "desc");
                    String s5 = f3.b();
                    i.d(s5, "name.asString()");
                    p p0 = new p(s5 + '#' + s4);
                    ArrayList arrayList2 = new ArrayList();
                    Annotation[] arr_annotation4 = field0.getDeclaredAnnotations();
                    i.d(arr_annotation4, "field.declaredAnnotations");
                    for(int v16 = 0; v16 < arr_annotation4.length; ++v16) {
                        Annotation annotation4 = arr_annotation4[v16];
                        i.d(annotation4, "annotation");
                        Class class11 = n1.j.m(n1.j.l(annotation4));
                        l2.b b5 = T1.d.a(class11);
                        S1.a a5 = new S1.a(annotation4);
                        M0 m04 = ((e2.d)c2.j).p(b5, a5, arrayList2);
                        if(m04 != null) {
                            android.support.v4.media.session.a.N(m04, annotation4, class11);
                        }
                    }
                    if(!arrayList2.isEmpty()) {
                        ((HashMap)c2.k).put(p0, arrayList2);
                    }
                }
                return new e2.a(hashMap0, hashMap1, hashMap2);
            }
            case 22: {
                i.d(object0, "it");
                ((L2.i)this.k).add(object0);
                return m1.m.a;
            }
            case 23: {
                i.e(((z)object0), "it");
                return ((z)object0).g().q(((K1.k)this.k));
            }
            case 24: {
                i.e(((z)object0), "it");
                return (x)this.k;
            }
            case 25: {
                i.e(((l2.c)object0), "fqName");
                M1.o o3 = (M1.o)this.k;
                z2.c c3 = o3.c(((l2.c)object0));
                if(c3 != null) {
                    y2.i i3 = o3.c;
                    if(i3 != null) {
                        c3.T0(i3);
                        return c3;
                    }
                    i.h("components");
                    throw null;
                }
                return null;
            }
            case 26: {
                i.e(((y2.f)object0), "key");
                y2.g g2 = (y2.g)this.k;
                g2.getClass();
                y2.i i4 = g2.a;
                Iterator iterator6 = i4.k.iterator();
                while(true) {
                    boolean z2 = iterator6.hasNext();
                    b6 = ((y2.f)object0).a;
                    if(!z2) {
                        break;
                    }
                    Object object9 = iterator6.next();
                    e e3 = ((P1.c)object9).a(b6);
                    if(e3 != null) {
                        return e3;
                    }
                }
                if(!y2.g.c.contains(b6)) {
                    y2.d d1 = ((y2.f)object0).b;
                    if(d1 == null) {
                        d1 = i4.d.z(b6);
                        if(d1 != null) {
                            goto label_455;
                        }
                    }
                    else {
                    label_455:
                        l2.b b7 = b6.f();
                        i2.a a6 = d1.c;
                        i2.f f4 = d1.a;
                        g2.j j1 = d1.b;
                        if(b7 == null) {
                            l2.c c4 = b6.g();
                            i.d(c4, "classId.packageFqName");
                            for(Object object10: N1.w.i(i4.f, c4)) {
                                if(!(((E)object10) instanceof z2.c)) {
                                    goto label_479;
                                }
                                l2.f f6 = b6.i();
                                i.d(f6, "classId.shortClassName");
                                ((z2.c)(((E)object10))).getClass();
                                if(!((v)((z2.c)(((E)object10))).s0()).m().contains(f6)) {
                                    continue;
                                }
                                goto label_479;
                            }
                            object10 = null;
                        label_479:
                            if(((E)object10) != null) {
                                X x4 = j1.M;
                                i.d(x4, "classProto.typeTable");
                                Q1.B b8 = new Q1.B(x4);
                                e0 e00 = j1.O;
                                i.d(e00, "classProto.versionRequirementTable");
                                if(e00.j.size() == 0) {
                                    return new A2.o(g2.a.a(((E)object10), f4, b8, i2.g.a, a6, null), j1, f4, a6, d1.d);
                                }
                                i.d(e00.j, "table.requirementList");
                                i2.g g3 = new i2.g();  // 初始化器: Ljava/lang/Object;-><init>()V
                                return new A2.o(g2.a.a(((E)object10), f4, b8, g3, a6, null), j1, f4, a6, d1.d);
                            }
                        }
                        else {
                            e e4 = g2.a(b7, null);
                            A2.o o4 = e4 instanceof A2.o ? ((A2.o)e4) : null;
                            if(o4 != null) {
                                l2.f f5 = b6.i();
                                i.d(f5, "classId.shortClassName");
                                if(o4.v0().m().contains(f5)) {
                                    return new A2.o(o4.t, j1, f4, a6, d1.d);
                                }
                            }
                        }
                    }
                }
                return null;
            }
            default: {
                i.e(((l2.b)object0), "it");
                ((z2.c)this.k).getClass();
                return N1.N.c;
            }
        }
    }
}

