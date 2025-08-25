package m1;

import java.io.Serializable;
import z1.i;

public final class k implements Serializable {
    public final Object i;
    public final Object j;
    public final Object k;

    public k(Object object0, Object object1, Object object2) {
        this.i = object0;
        this.j = object1;
        this.k = object2;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof k)) {
            return false;
        }
        if(!i.a(this.i, ((k)object0).i)) {
            return false;
        }
        return i.a(this.j, ((k)object0).j) ? i.a(this.k, ((k)object0).k) : false;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.i == null ? 0 : this.i.hashCode();
        int v2 = this.j == null ? 0 : this.j.hashCode();
        Object object0 = this.k;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return (v1 * 0x1F + v2) * 0x1F + v;
    }

    @Override
    public final String toString() {
        return "(" + this.i + ", " + this.j + ", " + this.k + ')';
    }
}

