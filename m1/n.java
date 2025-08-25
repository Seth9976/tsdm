package m1;

import java.io.Serializable;
import y1.a;
import z1.i;
import z1.k;

public final class n implements Serializable, d {
    public k i;
    public Object j;

    @Override  // m1.d
    public final Object getValue() {
        if(this.j == l.a) {
            k k0 = this.i;
            i.b(k0);
            this.j = ((a)k0).d();
            this.i = null;
        }
        return this.j;
    }

    @Override
    public final String toString() {
        return this.j == l.a ? "Lazy value not initialized yet." : String.valueOf(this.getValue());
    }
}

