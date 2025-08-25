package a2;

import M2.g;
import T1.c;
import T1.u;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import n1.B;
import n1.l;
import n1.o;
import n1.y;
import y1.a;
import z1.i;
import z1.k;

public final class m extends k implements a {
    public final int j;
    public final n k;

    public m(n n0, int v) {
        this.j = v;
        this.k = n0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.j) {
            case 0: {
                List list0 = this.k.o.b();
                ArrayList arrayList0 = new ArrayList();
                for(Object object0: list0) {
                    if(((u)object0).a.isEnumConstant()) {
                        arrayList0.add(object0);
                    }
                }
                int v = y.n(o.u(arrayList0));
                if(v < 16) {
                    v = 16;
                }
                LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
                for(Object object1: arrayList0) {
                    linkedHashMap0.put(((u)object1).c(), object1);
                }
                return linkedHashMap0;
            }
            case 1: {
                Class[] arr_class = this.k.o.a.getDeclaredClasses();
                i.d(arr_class, "klass.declaredClasses");
                return l.b0(M2.l.t0(M2.l.s0(new g(n1.i.y(arr_class), false, c.m), c.n)));
            }
            default: {
                Set set0 = this.k.a();
                return B.l(this.k.c(), set0);
            }
        }
    }
}

