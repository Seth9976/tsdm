package B2;

import l2.c;
import y1.a;
import z1.k;

public final class h {
    public final c a;
    public final k b;

    public h(c c0, a a0) {
        this.a = c0;
        this.b = (k)a0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this != object0) {
            if(object0 != null) {
                Class class0 = object0.getClass();
                return h.class == class0 && this.a.equals(((h)object0).a);
            }
            return false;
        }
        return true;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }
}

