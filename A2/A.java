package a2;

import C2.f;
import M2.g;
import T1.A;
import T1.o;
import T1.u;
import T1.x;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import n1.l;
import n1.y;
import y1.b;
import z1.i;
import z1.k;

public final class a implements c {
    public final o a;
    public final k b;
    public final f c;
    public final LinkedHashMap d;
    public final LinkedHashMap e;
    public final LinkedHashMap f;

    public a(o o0, b b0) {
        i.e(o0, "jClass");
        super();
        this.a = o0;
        this.b = (k)b0;
        f f0 = new f(this, 16);
        this.c = f0;
        g g0 = new g(l.z(o0.d()), true, f0);
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        M2.f f1 = new M2.f(g0);
        while(f1.hasNext()) {
            Object object0 = f1.next();
            l2.f f2 = ((x)object0).c();
            ArrayList arrayList0 = linkedHashMap0.get(f2);
            if(arrayList0 == null) {
                arrayList0 = new ArrayList();
                linkedHashMap0.put(f2, arrayList0);
            }
            arrayList0.add(object0);
        }
        this.d = linkedHashMap0;
        g g1 = new g(l.z(this.a.b()), true, ((b)this.b));
        LinkedHashMap linkedHashMap1 = new LinkedHashMap();
        M2.f f3 = new M2.f(g1);
        while(f3.hasNext()) {
            Object object1 = f3.next();
            linkedHashMap1.put(((u)object1).c(), object1);
        }
        this.e = linkedHashMap1;
        ArrayList arrayList1 = this.a.e();
        k k0 = this.b;
        ArrayList arrayList2 = new ArrayList();
        for(Object object2: arrayList1) {
            if(((Boolean)((b)k0).l(object2)).booleanValue()) {
                arrayList2.add(object2);
            }
        }
        int v = y.n(n1.o.u(arrayList2));
        if(v < 16) {
            v = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(v);
        for(Object object3: arrayList2) {
            linkedHashMap2.put(((A)object3).c(), object3);
        }
        this.f = linkedHashMap2;
    }

    @Override  // a2.c
    public final Collection a(l2.f f0) {
        i.e(f0, "name");
        Collection collection0 = (List)this.d.get(f0);
        return collection0 != null ? collection0 : n1.u.i;
    }

    @Override  // a2.c
    public final Set b() {
        return this.f.keySet();
    }

    @Override  // a2.c
    public final u c(l2.f f0) {
        i.e(f0, "name");
        return (u)this.e.get(f0);
    }

    @Override  // a2.c
    public final Set d() {
        g g0 = new g(l.z(this.a.b()), true, ((b)this.b));
        Set set0 = new LinkedHashSet();
        M2.f f0 = new M2.f(g0);
        while(f0.hasNext()) {
            set0.add(((u)f0.next()).c());
        }
        return set0;
    }

    @Override  // a2.c
    public final Set e() {
        g g0 = new g(l.z(this.a.d()), true, this.c);
        Set set0 = new LinkedHashSet();
        M2.f f0 = new M2.f(g0);
        while(f0.hasNext()) {
            set0.add(((x)f0.next()).c());
        }
        return set0;
    }

    @Override  // a2.c
    public final A f(l2.f f0) {
        i.e(f0, "name");
        return (A)this.f.get(f0);
    }
}

