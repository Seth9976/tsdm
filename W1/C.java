package W1;

import N1.e;
import d2.j;
import j..util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import l2.f;
import n1.l;
import n1.m;
import n1.s;
import n1.u;
import n1.y;
import q2.g;
import s2.d;
import z1.i;

public final class c {
    public final t a;
    public final ConcurrentHashMap b;
    public static final LinkedHashMap c;

    static {
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        a[] arr_a = a.values();
        for(int v = 0; v < arr_a.length; ++v) {
            a a0 = arr_a[v];
            String s = a0.i;
            if(linkedHashMap0.get(s) == null) {
                linkedHashMap0.put(s, a0);
            }
        }
        c.c = linkedHashMap0;
    }

    public c(t t0) {
        i.e(t0, "javaTypeEnhancementState");
        super();
        this.a = t0;
        this.b = new ConcurrentHashMap();
    }

    public static ArrayList a(Object object0, boolean z) {
        i.e(((O1.c)object0), "<this>");
        Map map0 = ((O1.c)object0).b();
        ArrayList arrayList0 = new ArrayList();
        for(Object object1: map0.entrySet()) {
            f f0 = (f)((Map.Entry)object1).getKey();
            g g0 = (g)((Map.Entry)object1).getValue();
            List list0 = !z || i.a(f0, x.b) ? c.j(g0) : u.i;
            s.w(list0, arrayList0);
        }
        return arrayList0;
    }

    public final W1.u b(W1.u u0, O1.i i0) {
        n n2;
        j j2;
        boolean z2;
        m1.f f0;
        boolean z1;
        n n1;
        B b2;
        i.e(i0, "annotations");
        t t0 = this.a;
        if(!t0.b) {
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: i0) {
                B b0 = B.i;
                B b1 = B.j;
                if(t0.b) {
                    n1 = null;
                }
                else {
                    l2.c c0 = c.d(object0);
                    n n0 = (n)b.f.get(c0);
                    if(n0 != null) {
                        l2.c c1 = c.d(object0);
                        if(c1 == null || !((Map)b.e).containsKey(c1)) {
                            B b3 = this.h(object0);
                            b2 = b3 == null ? t0.a.a : b3;
                        }
                        else {
                            b2 = (B)W1.s.q.l(c1);
                        }
                        if(b2 == b0) {
                            b2 = null;
                        }
                        if(b2 != null) {
                            j j0 = j.a(n0.a, null, b2 == b1, 1);
                            i.e(n0.b, "qualifierApplicabilityTypes");
                            n1 = new n(j0, n0.b, n0.c);
                        }
                    }
                }
                if(n1 == null) {
                    if(t0.a.d) {
                        f0 = null;
                    }
                    else {
                        Object object1 = c.c(object0, b.c);
                        if(object1 != null) {
                            for(Object object2: c.e(object0)) {
                                if(this.i(object2) == null) {
                                    continue;
                                }
                                goto label_39;
                            }
                            object2 = null;
                        label_39:
                            if(object2 != null) {
                                ArrayList arrayList1 = c.a(object1, true);
                                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                                for(Object object3: arrayList1) {
                                    a a0 = (a)c.c.get(((String)object3));
                                    if(a0 != null) {
                                        linkedHashSet0.add(a0);
                                    }
                                }
                                if(linkedHashSet0.contains(a.m)) {
                                    Set set0 = n1.i.O(a.values());
                                    a a1 = a.n;
                                    LinkedHashSet linkedHashSet1 = new LinkedHashSet(y.n(set0.size()));
                                    boolean z = false;
                                    for(Object object4: set0) {
                                        if(z || !i.a(object4, a1)) {
                                            z1 = true;
                                        }
                                        else {
                                            z = true;
                                            z1 = false;
                                        }
                                        if(z1) {
                                            linkedHashSet1.add(object4);
                                        }
                                    }
                                    linkedHashSet0 = n1.B.l(linkedHashSet0, linkedHashSet1);
                                }
                                f0 = new m1.f(object2, linkedHashSet0);
                            }
                        }
                    }
                    if(f0 == null) {
                        n2 = null;
                    }
                    else {
                        Set set1 = (Set)f0.j;
                        B b4 = this.h(object0);
                        Object object5 = f0.i;
                        if(b4 == null) {
                            B b5 = this.h(object5);
                            b4 = b5 == null ? t0.a.a : b5;
                        }
                        if(b4 == b0) {
                            n2 = null;
                        }
                        else {
                            i.e(object5, "$this$extractNullability");
                            j j1 = this.g(object5, false);
                            if(j1 == null) {
                                Object object6 = this.i(object5);
                                if(object6 != null) {
                                    B b6 = this.h(object5);
                                    if(b6 == null) {
                                        b6 = t0.a.a;
                                    }
                                    if(b6 != b0) {
                                        z2 = false;
                                        j j3 = this.g(object6, false);
                                        if(j3 == null) {
                                            n2 = null;
                                            j2 = null;
                                        }
                                        else {
                                            n2 = null;
                                            j2 = j.a(j3, null, b6 == b1, 1);
                                        }
                                        goto label_100;
                                    }
                                }
                                j2 = null;
                            }
                            else {
                                j2 = j1;
                            }
                            z2 = false;
                            n2 = null;
                        label_100:
                            if(j2 != null) {
                                if(b4 == b1) {
                                    z2 = true;
                                }
                                n2 = new n(j.a(j2, null, z2, 1), set1);
                            }
                        }
                    }
                }
                else {
                    n2 = n1;
                }
                if(n2 != null) {
                    arrayList0.add(n2);
                }
            }
            if(!arrayList0.isEmpty()) {
                EnumMap enumMap0 = u0 == null ? new EnumMap(a.class) : new EnumMap(u0.a);
                boolean z3 = false;
                for(Object object7: arrayList0) {
                    n n3 = (n)object7;
                    for(Object object8: n3.b) {
                        enumMap0.put(((a)object8), n3);
                        z3 = true;
                    }
                }
                return z3 ? new W1.u(enumMap0) : u0;
            }
        }
        return u0;
    }

    public static Object c(Object object0, l2.c c0) {
        for(Object object1: c.e(object0)) {
            if(i.a(c.d(object1), c0)) {
                return object1;
            }
            if(false) {
                break;
            }
        }
        return null;
    }

    public static l2.c d(Object object0) {
        i.e(((O1.c)object0), "<this>");
        return ((O1.c)object0).a();
    }

    public static Iterable e(Object object0) {
        i.e(((O1.c)object0), "<this>");
        e e0 = d.d(((O1.c)object0));
        if(e0 != null) {
            Iterable iterable0 = e0.s();
            if(iterable0 != null) {
                return iterable0;
            }
        }
        return u.i;
    }

    public static boolean f(Object object0, l2.c c0) {
        Iterable iterable0 = c.e(object0);
        if(!(iterable0 instanceof Collection) || !((Collection)iterable0).isEmpty()) {
            for(Object object1: iterable0) {
                if(i.a(c.d(object1), c0)) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public final j g(Object object0, boolean z) {
        l2.c c0 = c.d(object0);
        if(c0 != null) {
            this.a.getClass();
            B b0 = (B)W1.s.q.l(c0);
            b0.getClass();
            if(b0 == B.i) {
                return null;
            }
            boolean z1 = W1.y.g.contains(c0);
            d2.i i0 = d2.i.j;
            boolean z2 = true;
            if(z1) {
                goto label_30;
            }
            boolean z3 = W1.y.j.contains(c0);
            d2.i i1 = d2.i.k;
            if(z3) {
                goto label_29;
            }
            if((c0.equals(W1.y.a) ? true : c0.equals(W1.y.d))) {
                goto label_30;
            }
            d2.i i2 = d2.i.i;
            if((c0.equals(W1.y.b) ? true : c0.equals(W1.y.e))) {
                i0 = i2;
                goto label_30;
            }
            if(c0.equals(W1.y.h)) {
                String s = (String)l.F(c.a(object0, false));
                if(s == null) {
                    goto label_29;
                }
                switch(s) {
                    case "ALWAYS": {
                        goto label_29;
                    }
                    case "MAYBE": 
                    case "NEVER": {
                        goto label_30;
                    }
                    case "UNKNOWN": {
                        i0 = i2;
                        goto label_30;
                    }
                    default: {
                        return null;
                    }
                }
            }
            if(c0.equals(W1.y.k)) {
                goto label_30;
            }
            if(c0.equals(W1.y.l) || c0.equals(W1.y.n)) {
            label_29:
                i0 = i1;
            label_30:
                if(b0 != B.j && !z) {
                    z2 = false;
                }
                return new j(i0, z2);
            }
            else if(c0.equals(W1.y.m)) {
                goto label_30;
            }
        }
        return null;
    }

    public final B h(Object object0) {
        t t0 = this.a;
        l2.c c0 = c.d(object0);
        B b0 = (B)t0.a.c.get(c0);
        if(b0 != null) {
            return b0;
        }
        Object object1 = c.c(object0, b.d);
        if(object1 != null) {
            String s = (String)l.F(c.a(object1, false));
            if(s != null) {
                B b1 = t0.a.b;
                if(b1 == null) {
                    switch(s) {
                        case "IGNORE": {
                            return B.i;
                        }
                        case "STRICT": {
                            return B.k;
                        }
                        case "WARN": {
                            return B.j;
                        }
                        default: {
                            return null;
                        }
                    }
                }
                return b1;
            }
        }
        return null;
    }

    public final Object i(Object object0) {
        i.e(object0, "annotation");
        if(!this.a.a.d) {
            l2.c c0 = c.d(object0);
            if(l.A(b.g, c0) || c.f(object0, b.b)) {
                return object0;
            }
            if(c.f(object0, b.a)) {
                ConcurrentHashMap concurrentHashMap0 = this.b;
                e e0 = d.d(((O1.c)object0));
                i.b(e0);
                Object object1 = concurrentHashMap0.get(e0);
                if(object1 != null) {
                    return object1;
                }
                Object object2 = null;
                for(Object object3: c.e(object0)) {
                    Object object4 = this.i(object3);
                    if(object4 != null) {
                        object2 = object4;
                        break;
                    }
                }
                if(object2 != null) {
                    Object object5 = concurrentHashMap0.putIfAbsent(e0, object2);
                    return object5 == null ? object2 : object5;
                }
            }
        }
        return null;
    }

    public static List j(g g0) {
        if(g0 instanceof q2.b) {
            List list0 = new ArrayList();
            for(Object object0: ((Iterable)((q2.b)g0).a)) {
                s.w(c.j(((g)object0)), list0);
            }
            return list0;
        }
        return g0 instanceof q2.i ? m.j(((q2.i)g0).c.c()) : u.i;
    }
}

