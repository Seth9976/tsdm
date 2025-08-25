package w2;

import C2.B;
import C2.x;
import N1.e;
import z1.i;

public final class c implements d {
    public final e i;

    public c(e e0) {
        i.e(e0, "classDescriptor");
        super();
        this.i = e0;
    }

    @Override  // w2.d
    public final x d() {
        x x0 = this.i.q();
        i.d(x0, "classDescriptor.defaultType");
        return x0;
    }

    @Override
    public final boolean equals(Object object0) {
        e e0 = null;
        c c0 = object0 instanceof c ? ((c)object0) : null;
        if(c0 != null) {
            e0 = c0.i;
        }
        return i.a(this.i, e0);
    }

    @Override
    public final int hashCode() {
        return this.i.hashCode();
    }

    @Override
    public final String toString() {
        B b0 = this.i.q();
        i.d(b0, "classDescriptor.defaultType");
        return "Class{" + b0 + '}';
    }
}

