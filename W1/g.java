package W1;

import K1.n;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import l2.c;
import l2.f;
import n1.l;
import n1.o;
import n1.y;
import z1.i;

public abstract class g {
    public static final Object a;
    public static final LinkedHashMap b;
    public static final Set c;
    public static final Set d;

    static {
        f f0 = f.e("name");
        c c0 = n.j.b(f0).g();
        i.d(c0, "child(Name.identifier(name)).toSafe()");
        m1.f f1 = new m1.f(c0, f.e("name"));
        f f2 = f.e("ordinal");
        c c1 = n.j.b(f2).g();
        i.d(c1, "child(Name.identifier(name)).toSafe()");
        m1.f f3 = new m1.f(c1, f.e("ordinal"));
        f f4 = f.e("size");
        m1.f f5 = new m1.f(n.B.c(f4), f.e("size"));
        f f6 = f.e("size");
        m1.f f7 = new m1.f(n.F.c(f6), f.e("size"));
        f f8 = f.e("length");
        c c2 = n.e.b(f8).g();
        i.d(c2, "child(Name.identifier(name)).toSafe()");
        m1.f f9 = new m1.f(c2, f.e("length"));
        f f10 = f.e("keys");
        m1.f f11 = new m1.f(n.F.c(f10), f.e("keySet"));
        f f12 = f.e("values");
        m1.f f13 = new m1.f(n.F.c(f12), f.e("values"));
        f f14 = f.e("entries");
        Map map0 = y.p(new m1.f[]{f1, f3, f5, f7, f9, f11, f13, new m1.f(n.F.c(f14), f.e("entrySet"))});
        g.a = map0;
        Set set0 = map0.entrySet();
        ArrayList arrayList0 = new ArrayList(o.u(set0));
        for(Object object0: set0) {
            arrayList0.add(new m1.f(((c)((Map.Entry)object0).getKey()).f(), ((Map.Entry)object0).getValue()));
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object1: arrayList0) {
            f f15 = (f)((m1.f)object1).j;
            ArrayList arrayList1 = linkedHashMap0.get(f15);
            if(arrayList1 == null) {
                arrayList1 = new ArrayList();
                linkedHashMap0.put(f15, arrayList1);
            }
            arrayList1.add(((f)((m1.f)object1).i));
        }
        LinkedHashMap linkedHashMap1 = new LinkedHashMap(y.n(linkedHashMap0.size()));
        for(Object object2: linkedHashMap0.entrySet()) {
            Object object3 = ((Map.Entry)object2).getKey();
            Iterable iterable0 = (Iterable)((Map.Entry)object2).getValue();
            i.e(iterable0, "<this>");
            linkedHashMap1.put(object3, l.Z(l.a0(iterable0)));
        }
        g.b = linkedHashMap1;
        Set set1 = ((Map)g.a).keySet();
        g.c = set1;
        ArrayList arrayList2 = new ArrayList(o.u(set1));
        for(Object object4: set1) {
            arrayList2.add(((c)object4).f());
        }
        g.d = l.b0(arrayList2);
    }
}

