package L1;

import C2.W;
import C2.x;
import I2.t;
import N1.j;
import O1.h;
import O1.i;
import Q1.N;
import Q1.U;
import Q1.u;
import Q1.v;
import b.a;
import d2.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l2.f;
import n1.l;
import n1.o;

public final class g extends N {
    public g(j j0, g g0, int v, boolean z) {
        super(j0, g0, h.a, t.g, v, N1.N.c);
        this.u = true;
        this.C = z;
        this.D = false;
    }

    @Override  // Q1.v
    public final boolean E() {
        return false;
    }

    @Override  // Q1.v
    public final boolean P() {
        return false;
    }

    @Override  // Q1.N
    public final v U0(int v, j j0, N1.t t0, N1.N n0, i i0, f f0) {
        z1.i.e(j0, "newOwner");
        b.i(v, "kind");
        z1.i.e(i0, "annotations");
        return new g(j0, ((g)t0), v, this.C);
    }

    @Override  // Q1.v
    public final v V0(u u0) {
        z1.i.e(u0, "configuration");
        v v0 = (g)super.V0(u0);
        if(v0 == null) {
            return null;
        }
        List list0 = v0.y0();
        z1.i.d(list0, "substituted.valueParameters");
        if(!list0.isEmpty()) {
        alab1:
            for(Object object0: list0) {
                x x0 = ((U)object0).d();
                z1.i.d(x0, "it.type");
                if(a.q(x0) != null) {
                    List list1 = v0.y0();
                    z1.i.d(list1, "substituted.valueParameters");
                    ArrayList arrayList0 = new ArrayList(o.u(list1));
                    for(Object object1: list1) {
                        x x1 = ((U)object1).d();
                        z1.i.d(x1, "it.type");
                        arrayList0.add(a.q(x1));
                    }
                    int v1 = v0.y0().size() - arrayList0.size();
                    boolean z = true;
                    if(v1 == 0) {
                        List list2 = v0.y0();
                        z1.i.d(list2, "valueParameters");
                        ArrayList arrayList1 = l.d0(arrayList0, list2);
                        if(arrayList1.isEmpty()) {
                            break;
                        }
                        Iterator iterator2 = arrayList1.iterator();
                        while(true) {
                            if(!iterator2.hasNext()) {
                                break alab1;
                            }
                            Object object2 = iterator2.next();
                            f f0 = ((U)((m1.f)object2).j).getName();
                            if(!z1.i.a(((f)((m1.f)object2).i), f0)) {
                                break;
                            }
                        }
                    }
                    List list3 = v0.y0();
                    z1.i.d(list3, "valueParameters");
                    ArrayList arrayList2 = new ArrayList(o.u(list3));
                    for(Object object3: list3) {
                        f f1 = ((U)object3).getName();
                        z1.i.d(f1, "it.name");
                        int v2 = ((U)object3).n;
                        int v3 = v2 - v1;
                        if(v3 >= 0) {
                            f f2 = (f)arrayList0.get(v3);
                            if(f2 != null) {
                                f1 = f2;
                            }
                        }
                        arrayList2.add(((U)object3).S0(((g)v0), f1, v2));
                    }
                    u u1 = v0.Y0(W.b);
                    if(!arrayList0.isEmpty()) {
                        for(Object object4: arrayList0) {
                            if(((f)object4) != null) {
                                continue;
                            }
                            goto label_59;
                        }
                    }
                    z = false;
                label_59:
                    u1.D = Boolean.valueOf(z);
                    u1.o = arrayList2;
                    u1.m = ((N)v0).e1();
                    v0 = v0.super.V0(u1);
                    z1.i.b(v0);
                    return v0;
                }
                if(false) {
                    break;
                }
            }
        }
        return v0;
    }

    @Override  // Q1.v
    public final boolean k() {
        return false;
    }
}

