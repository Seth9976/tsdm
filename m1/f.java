package m1;

import java.io.Serializable;
import z1.i;

public final class f implements Serializable {
    public final Object i;
    public final Object j;

    public f(Object object0, Object object1) {
        this.i = object0;
        this.j = object1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof f)) {
            return false;
        }
        return i.a(this.i, ((f)object0).i) ? i.a(this.j, ((f)object0).j) : false;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.i == null ? 0 : this.i.hashCode();
        Object object0 = this.j;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public final String toString() {
        return "(" + this.i + ", " + this.j + ')';
    }
}

