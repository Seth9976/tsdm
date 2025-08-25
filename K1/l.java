package K1;

import M1.h;
import N1.H;
import Q1.B;
import Q1.C;
import Q1.n;
import Q1.y;
import java.util.ArrayList;
import java.util.List;
import l2.f;
import y1.a;
import z1.i;
import z1.k;

public final class l extends k implements a {
    public final int j;
    public final C k;

    public l(C c0, int v) {
        this.j = v;
        this.k = c0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        switch(this.j) {
            case 0: {
                return ((y)this.k.O(o.h)).o;
            }
            case 1: {
                return new h(this.k);
            }
            default: {
                C c0 = this.k;
                B b0 = c0.o;
                if(b0 != null) {
                    c0.R0();
                    List list0 = b0.a;
                    list0.contains(c0);
                    for(Object object0: list0) {
                        ((C)object0).getClass();
                    }
                    ArrayList arrayList0 = new ArrayList(n1.o.u(list0));
                    for(Object object1: list0) {
                        H h0 = ((C)object1).p;
                        i.b(h0);
                        arrayList0.add(h0);
                    }
                    return new n("CompositeProvider@ModuleDescriptor for " + c0.getName(), arrayList0);
                }
                f f0 = c0.getName();
                i.d(f0.i, "name.toString()");
                throw new AssertionError("Dependencies of module " + f0.i + " were not set before querying module content");
            }
        }
    }
}

