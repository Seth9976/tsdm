package Q1;

import E1.s;
import N1.E;
import N1.w;
import java.util.ArrayList;
import java.util.List;
import n1.l;
import n1.o;
import v2.m;
import y1.a;
import z1.k;

public final class x extends k implements a {
    public final int j;
    public final y k;

    public x(y y0, int v) {
        this.j = v;
        this.k = y0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.j) {
            case 0: {
                this.k.k.R0();
                return Boolean.valueOf(w.h(((n)this.k.k.s.getValue()), this.k.l));
            }
            case 1: {
                this.k.k.R0();
                return w.i(((n)this.k.k.s.getValue()), this.k.l);
            }
            default: {
                y y0 = this.k;
                s[] arr_s = y.p;
                if(((Boolean)b.a.J(y0.n, arr_s[1])).booleanValue()) {
                    return m.b;
                }
                List list0 = (List)b.a.J(y0.m, arr_s[0]);
                ArrayList arrayList0 = new ArrayList(o.u(list0));
                for(Object object0: list0) {
                    arrayList0.add(((E)object0).s0());
                }
                ArrayList arrayList1 = l.R(arrayList0, new O(y0.k, y0.l));
                return n1.m.f(("package view scope for " + y0.l + " in " + y0.k.getName()), arrayList1);
            }
        }
    }
}

