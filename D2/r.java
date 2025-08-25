package d2;

import C2.B;
import C2.f;
import C2.q;
import C2.x;
import D2.g;
import K0.c;
import N1.Q;
import N1.k;
import W1.a;
import W1.u;
import a2.D;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import l2.e;
import m1.d;
import z1.i;

public final class r {
    public final k a;
    public final boolean b;
    public final c c;
    public final a d;
    public final boolean e;

    public r(k k0, boolean z, c c0, a a0, boolean z1) {
        i.e(c0, "containerContext");
        super();
        this.a = k0;
        this.b = z;
        this.c = c0;
        this.d = a0;
        this.e = z1;
    }

    public static void a(Object object0, ArrayList arrayList0, f f0) {
        arrayList0.add(object0);
        Iterable iterable0 = (Iterable)f0.l(object0);
        if(iterable0 != null) {
            for(Object object1: iterable0) {
                r.a(object1, arrayList0, f0);
            }
        }
    }

    public static j b(Q q0) {
        List list1;
        i.e(q0, "<this>");
        if(q0 instanceof D) {
            List list0 = q0.getUpperBounds();
            i.d(list0, "this.upperBounds");
            if(!list0.isEmpty()) {
            alab1:
                for(Object object0: list0) {
                    if(!g.B(((F2.c)object0))) {
                        if(!list0.isEmpty()) {
                            for(Object object1: list0) {
                                if(r.d(((F2.c)object1)) == null) {
                                    continue;
                                }
                                list1 = list0;
                                goto label_31;
                            }
                        }
                        if(list0.isEmpty()) {
                            break;
                        }
                        Iterator iterator2 = list0.iterator();
                        while(true) {
                            if(!iterator2.hasNext()) {
                                break alab1;
                            }
                            Object object2 = iterator2.next();
                            i.e(((F2.c)object2), "<this>");
                            if(C2.c.e(((x)(((F2.c)object2)))) == null) {
                                continue;
                            }
                            list1 = new ArrayList();
                            for(Object object3: list0) {
                                i.e(((F2.c)object3), "<this>");
                                x x0 = C2.c.e(((x)(((F2.c)object3))));
                                if(x0 != null) {
                                    ((ArrayList)list1).add(x0);
                                }
                            }
                        label_31:
                            if(!list1.isEmpty()) {
                                for(Object object4: list1) {
                                    if(!g.H(((F2.c)object4))) {
                                        return list1 == list0 ? new j(d2.i.k, false) : new j(d2.i.k, true);
                                    }
                                    if(false) {
                                        break;
                                    }
                                }
                            }
                            return list1 == list0 ? new j(d2.i.j, false) : new j(d2.i.j, true);
                        }
                    }
                    if(false) {
                        break;
                    }
                }
            }
        }
        return null;
    }

    public static e c(B b0) {
        N1.g g0 = b0.I0().i();
        N1.e e0 = g0 instanceof N1.e ? ((N1.e)g0) : null;
        return e0 == null ? null : o2.e.g(e0);
    }

    public static d2.i d(F2.c c0) {
        B b1;
        B b0;
        i.e(c0, "<this>");
        q q0 = g.g(c0);
        if(q0 == null) {
            b0 = g.h(c0);
            i.b(b0);
        }
        else {
            b0 = g.N(q0);
            if(b0 == null) {
                b0 = g.h(c0);
                i.b(b0);
            }
        }
        if(g.F(b0)) {
            return d2.i.j;
        }
        q q1 = g.g(c0);
        if(q1 == null) {
            b1 = g.h(c0);
            i.b(b1);
        }
        else {
            b1 = g.Y(q1);
            if(b1 == null) {
                b1 = g.h(c0);
                i.b(b1);
                return g.F(b1) ? null : d2.i.k;
            }
        }
        return g.F(b1) ? null : d2.i.k;
    }

    public final ArrayList e(F2.c c0) {
        u u0 = (u)((d)this.c.l).getValue();
        i.e(c0, "<this>");
        O1.i i0 = ((x)c0).s();
        d2.a a0 = new d2.a(c0, ((Z1.a)this.c.i).q.b(u0, i0), null);
        f f0 = new f(this, 19);
        ArrayList arrayList0 = new ArrayList(1);
        r.a(a0, arrayList0, f0);
        return arrayList0;
    }
}

