package a2;

import N1.Q;
import N1.w;
import T1.C;
import Z1.f;
import java.util.ArrayList;
import n1.o;
import s2.d;
import y1.a;
import z1.k;

public final class g extends k implements a {
    public final int j;
    public final i k;

    public g(i i0, int v) {
        this.j = v;
        this.k = i0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.j) {
            case 0: {
                return w.c(this.k);
            }
            case 1: {
                i i1 = this.k;
                ArrayList arrayList0 = i1.p.t();
                ArrayList arrayList1 = new ArrayList(o.u(arrayList0));
                for(Object object0: arrayList0) {
                    C c0 = (C)object0;
                    Q q0 = ((f)i1.r.j).a(c0);
                    if(q0 == null) {
                        throw new AssertionError("Parameter " + c0 + " surely belongs to class " + i1.p + ", so it must be resolved");
                    }
                    arrayList1.add(q0);
                }
                return arrayList1;
            }
            default: {
                i i0 = this.k;
                if(d.f(i0) != null) {
                    ((Z1.a)i0.o.i).w.getClass();
                }
                return null;
            }
        }
    }
}

