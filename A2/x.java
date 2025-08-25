package a2;

import A2.r;
import C2.Z;
import K1.s;
import N1.L;
import N1.j;
import Q1.N;
import Q1.w;
import T1.E;
import T1.i;
import T1.q;
import T1.u;
import T1.z;
import Y1.g;
import android.support.v4.media.session.a;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import l2.f;
import n1.l;
import o2.e;
import o2.m;
import s2.d;
import s3.h;
import y1.b;
import z1.k;

public final class x extends k implements b {
    public final int j;
    public final y k;

    public x(y y0, int v) {
        this.j = v;
        this.k = y0;
        super(1);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        z z1;
        i i0;
        y y0 = this.k;
        switch(this.j) {
            case 0: {
                z1.i.e(((f)object0), "name");
                n n0 = y0.c;
                if(n0 != null) {
                    return (L)n0.g.l(((f)object0));
                }
                u u0 = ((c)y0.e.d()).c(((f)object0));
                if(u0 != null) {
                    Field field0 = u0.a;
                    if(!field0.isEnumConstant()) {
                        boolean z = Modifier.isFinal(((Field)u0.b()).getModifiers());
                        K0.c c0 = y0.b;
                        Z1.c c1 = a.Q(c0, u0);
                        j j0 = y0.q();
                        N1.n n1 = a.S(u0.e());
                        f f0 = u0.c();
                        Z1.a a0 = (Z1.a)c0.i;
                        g g0 = g.a1(j0, c1, n1, !z, f0, a0.j.a(u0), Modifier.isFinal(((Field)u0.b()).getModifiers()) && Modifier.isStatic(((Field)u0.b()).getModifiers()));
                        g0.W0(null, null, null, null);
                        Type type0 = field0.getGenericType();
                        z1.i.d(type0, "member.genericType");
                        if(!(type0 instanceof Class) || !((Class)type0).isPrimitive()) {
                            if(type0 instanceof GenericArrayType || type0 instanceof Class && ((Class)type0).isArray()) {
                                i0 = new i(type0);
                            }
                            else if(type0 instanceof WildcardType) {
                                i0 = new E(((WildcardType)type0));
                            }
                            else {
                                i0 = new q(type0);
                            }
                            z1 = i0;
                        }
                        else {
                            z1 = new z(((Class)type0));
                        }
                        b2.a a1 = h.J(2, false, null, 7);
                        C2.x x0 = ((I1.u)c0.m).V(z1, a1);
                        if((K1.i.F(x0) || K1.i.G(x0)) && Modifier.isFinal(((Field)u0.b()).getModifiers())) {
                            Modifier.isStatic(((Field)u0.b()).getModifiers());
                        }
                        w w0 = y0.p();
                        g0.Z0(x0, n1.u.i, w0, null, n1.u.i);
                        C2.x x1 = g0.d();
                        if(x1 != null) {
                            if(!g0.n && !C2.c.i(x1)) {
                                if(Z.b(x1)) {
                                    g0.X0(null, new r(y0, u0, g0, 2));
                                }
                                else {
                                    K1.i i1 = d.e(g0);
                                    if(K1.i.F(x1) || (D2.d.a.a(i1.u(), x1) || D2.d.a.a(i1.j("Number").q(), x1) || D2.d.a.a(i1.e(), x1) || s.a(x1))) {
                                        g0.X0(null, new r(y0, u0, g0, 2));
                                    }
                                }
                            }
                            a0.g.getClass();
                            return g0;
                        }
                        e.a(67);
                        throw null;
                    }
                }
                return null;
            }
            case 1: {
                z1.i.e(((f)object0), "name");
                n n2 = y0.c;
                if(n2 != null) {
                    return (Collection)n2.f.l(((f)object0));
                }
                ArrayList arrayList1 = new ArrayList();
                for(Object object1: ((c)y0.e.d()).a(((f)object0))) {
                    Y1.f f1 = y0.t(((T1.x)object1));
                    if(y0.r(f1)) {
                        ((Z1.a)y0.b.i).g.getClass();
                        arrayList1.add(f1);
                    }
                }
                y0.j(arrayList1, ((f)object0));
                return arrayList1;
            }
            case 2: {
                z1.i.e(((f)object0), "name");
                LinkedHashSet linkedHashSet0 = new LinkedHashSet(((Collection)y0.f.l(((f)object0))));
                LinkedHashMap linkedHashMap0 = new LinkedHashMap();
                for(Object object2: linkedHashSet0) {
                    String s = h.f(((N)object2), 2);
                    ArrayList arrayList2 = linkedHashMap0.get(s);
                    if(arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap0.put(s, arrayList2);
                    }
                    arrayList2.add(object2);
                }
                for(Object object3: linkedHashMap0.values()) {
                    List list0 = (List)object3;
                    if(list0.size() != 1) {
                        Collection collection0 = m.o(list0, a2.j.l);
                        linkedHashSet0.removeAll(list0);
                        linkedHashSet0.addAll(collection0);
                    }
                }
                y0.m(linkedHashSet0, ((f)object0));
                return l.Z(((Z1.a)y0.b.i).r.e(y0.b, linkedHashSet0));
            }
            default: {
                z1.i.e(((f)object0), "name");
                ArrayList arrayList0 = new ArrayList();
                L2.l.a(arrayList0, y0.g.l(((f)object0)));
                y0.n(arrayList0, ((f)object0));
                return e.n(y0.q(), 5) ? l.Z(arrayList0) : l.Z(((Z1.a)y0.b.i).r.e(y0.b, arrayList0));
            }
        }
    }
}

