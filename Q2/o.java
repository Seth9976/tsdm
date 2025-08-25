package q2;

import C2.x;
import z1.i;

public final class o extends q {
    public final x a;

    public o(x x0) {
        this.a = x0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof o ? i.a(this.a, ((o)object0).a) : false;
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public final String toString() {
        return "LocalClass(type=" + this.a + ')';
    }
}

