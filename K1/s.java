package K1;

import C2.Z;
import C2.x;
import N1.E;
import N1.g;
import N1.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import l2.f;
import n1.l;
import n1.y;
import z1.i;

public abstract class s {
    public static final Set a;
    public static final HashMap b;
    public static final HashMap c;
    public static final LinkedHashSet d;

    static {
        r[] arr_r = r.values();
        ArrayList arrayList0 = new ArrayList(arr_r.length);
        for(int v1 = 0; v1 < arr_r.length; ++v1) {
            arrayList0.add(arr_r[v1].j);
        }
        s.a = l.b0(arrayList0);
        q[] arr_q = q.values();
        ArrayList arrayList1 = new ArrayList(arr_q.length);
        for(int v2 = 0; v2 < arr_q.length; ++v2) {
            arrayList1.add(arr_q[v2].i);
        }
        l.b0(arrayList1);
        s.b = new HashMap();
        s.c = new HashMap();
        f f0 = f.e("ubyteArrayOf");
        m1.f f1 = new m1.f(q.j, f0);
        f f2 = f.e("ushortArrayOf");
        m1.f f3 = new m1.f(q.k, f2);
        f f4 = f.e("uintArrayOf");
        m1.f f5 = new m1.f(q.l, f4);
        f f6 = f.e("ulongArrayOf");
        y.m(new m1.f[]{f1, f3, f5, new m1.f(q.m, f6)});
        r[] arr_r1 = r.values();
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(int v3 = 0; v3 < arr_r1.length; ++v3) {
            linkedHashSet0.add(arr_r1[v3].k.i());
        }
        s.d = linkedHashSet0;
        r[] arr_r2 = r.values();
        for(int v = 0; v < arr_r2.length; ++v) {
            r r0 = arr_r2[v];
            s.b.put(r0.k, r0.i);
            s.c.put(r0.i, r0.k);
        }
    }

    public static final boolean a(x x0) {
        if(!Z.l(x0)) {
            g g0 = x0.I0().i();
            if(g0 != null) {
                j j0 = g0.l();
                if(j0 instanceof E && i.a(((Q1.E)(((E)j0))).m, o.j)) {
                    f f0 = g0.getName();
                    return s.a.contains(f0);
                }
            }
        }
        return false;
    }
}

