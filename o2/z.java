package O2;

import N1.y;
import T2.a;
import T2.b;
import T2.k;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import z1.i;

public final class Z extends b {
    public final V b;
    public b0 c;
    public final a0 d;
    public final M e;

    public Z(V v0, a0 a00, M m0) {
        this.d = a00;
        this.e = m0;
        super();
        this.b = v0;
    }

    @Override  // T2.b
    public final void b(Object object0, Object object1) {
        V v0 = this.b;
        V v1 = object1 == null ? v0 : this.c;
        if(v1 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = k.i;
            while(true) {
                if(atomicReferenceFieldUpdater0.compareAndSet(((k)object0), this, v1)) {
                    if(object1 != null) {
                        break;
                    }
                    b0 b00 = this.c;
                    i.b(b00);
                    v0.m(b00);
                    return;
                }
                if(atomicReferenceFieldUpdater0.get(((k)object0)) != this) {
                    break;
                }
            }
        }
    }

    @Override  // T2.b
    public final y c(Object object0) {
        k k0 = (k)object0;
        return this.d.B() == this.e ? null : a.e;
    }
}

