package X1;

import O1.n;
import O1.o;
import T1.t;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import m1.f;
import n1.s;
import n1.w;
import n1.y;
import q2.b;
import q2.i;

public abstract class e {
    public static final Object a;
    public static final Object b;

    static {
        e.a = y.p(new f[]{new f("PACKAGE", EnumSet.noneOf(o.class)), new f("TYPE", EnumSet.of(o.k, o.w)), new f("ANNOTATION_TYPE", EnumSet.of(o.l)), new f("TYPE_PARAMETER", EnumSet.of(o.m)), new f("FIELD", EnumSet.of(o.o)), new f("LOCAL_VARIABLE", EnumSet.of(o.p)), new f("PARAMETER", EnumSet.of(o.q)), new f("CONSTRUCTOR", EnumSet.of(o.r)), new f("METHOD", EnumSet.of(o.s, o.t, o.u)), new f("TYPE_USE", EnumSet.of(o.v))});
        e.b = y.p(new f[]{new f("RUNTIME", n.i), new f("CLASS", n.j), new f("SOURCE", n.k)});
    }

    public static b a(List list0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof t) {
                arrayList0.add(object0);
            }
        }
        ArrayList arrayList1 = new ArrayList();
        for(Object object1: arrayList0) {
            String s = l2.f.e(((t)object1).b.name()).b();
            EnumSet enumSet0 = (EnumSet)((Map)e.a).get(s);
            if(enumSet0 == null) {
                enumSet0 = w.i;
            }
            s.w(enumSet0, arrayList1);
        }
        ArrayList arrayList2 = new ArrayList(n1.o.u(arrayList1));
        for(Object object2: arrayList1) {
            arrayList2.add(new i(l2.b.j(K1.n.u), l2.f.e(((o)object2).name())));
        }
        return new b(arrayList2, d.j);
    }
}

