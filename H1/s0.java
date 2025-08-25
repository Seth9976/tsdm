package H1;

import y1.a;
import z1.k;
import z2.d;

public final class s0 extends t0 {
    public final k j;
    public volatile Object k;

    public s0(a a0) {
        this.k = null;
        this.j = (k)a0;
    }

    public final Object d() {
        Object object0 = this.k;
        d d0 = t0.i;
        if(object0 != null) {
            return object0 == d0 ? null : object0;
        }
        Object object1 = ((a)this.j).d();
        if(object1 != null) {
            d0 = object1;
        }
        this.k = d0;
        return object1;
    }
}

