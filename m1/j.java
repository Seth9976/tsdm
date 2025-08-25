package m1;

import java.io.Serializable;
import y1.a;
import z1.i;

public final class j implements Serializable, d {
    public a i;
    public volatile Object j;
    public final Object k;

    public j(a a0) {
        this.i = a0;
        this.j = l.a;
        this.k = this;
    }

    @Override  // m1.d
    public final Object getValue() {
        Object object0 = this.j;
        l l0 = l.a;
        if(object0 != l0) {
            return object0;
        }
        synchronized(this.k) {
            Object object2 = this.j;
            if(object2 == l0) {
                a a0 = this.i;
                i.b(a0);
                object2 = a0.d();
                this.j = object2;
                this.i = null;
            }
            return object2;
        }
    }

    @Override
    public final String toString() {
        return this.j == l.a ? "Lazy value not initialized yet." : String.valueOf(this.getValue());
    }
}

