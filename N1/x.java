package n1;

import z1.i;

public final class x {
    public final int a;
    public final Object b;

    public x(int v, Object object0) {
        this.a = v;
        this.b = object0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof x)) {
            return false;
        }
        return this.a == ((x)object0).a ? i.a(this.b, ((x)object0).b) : false;
    }

    @Override
    public final int hashCode() {
        int v = this.a * 0x1F;
        return this.b == null ? v : v + this.b.hashCode();
    }

    @Override
    public final String toString() {
        return "IndexedValue(index=" + this.a + ", value=" + this.b + ')';
    }
}

