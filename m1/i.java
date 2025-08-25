package m1;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import y1.a;
import z1.k;

public final class i implements Serializable, d {
    public volatile k i;
    public volatile Object j;
    public static final AtomicReferenceFieldUpdater k;

    static {
        i.k = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "j");
    }

    @Override  // m1.d
    public final Object getValue() {
        Object object0 = this.j;
        l l0 = l.a;
        if(object0 != l0) {
            return object0;
        }
        k k0 = this.i;
        if(k0 != null) {
            Object object1 = ((a)k0).d();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = i.k;
            while(true) {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, l0, object1)) {
                    this.i = null;
                    return object1;
                }
                if(atomicReferenceFieldUpdater0.get(this) != l0) {
                    break;
                }
            }
        }
        return this.j;
    }

    @Override
    public final String toString() {
        return this.j == l.a ? "Lazy value not initialized yet." : String.valueOf(this.getValue());
    }
}

