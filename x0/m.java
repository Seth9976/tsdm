package x0;

import java.util.Map.Entry;

public final class m implements Map.Entry {
    public m i;
    public m j;
    public m k;
    public m l;
    public m m;
    public final Object n;
    public final boolean o;
    public Object p;
    public int q;

    public m(boolean z) {
        this.n = null;
        this.o = z;
        this.m = this;
        this.l = this;
    }

    public m(boolean z, m m0, Object object0, m m1, m m2) {
        this.i = m0;
        this.n = object0;
        this.o = z;
        this.q = 1;
        this.l = m1;
        this.m = m2;
        m2.l = this;
        m1.m = this;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 instanceof Map.Entry) {
            Object object1 = this.n;
            if(object1 == null) {
                if(((Map.Entry)object0).getKey() == null) {
                    return this.p == null ? ((Map.Entry)object0).getValue() == null : this.p.equals(((Map.Entry)object0).getValue());
                }
            }
            else if(object1.equals(((Map.Entry)object0).getKey())) {
                return this.p == null ? ((Map.Entry)object0).getValue() == null : this.p.equals(((Map.Entry)object0).getValue());
            }
        }
        return false;
    }

    @Override
    public final Object getKey() {
        return this.n;
    }

    @Override
    public final Object getValue() {
        return this.p;
    }

    @Override
    public final int hashCode() {
        int v = 0;
        int v1 = this.n == null ? 0 : this.n.hashCode();
        Object object0 = this.p;
        if(object0 != null) {
            v = object0.hashCode();
        }
        return v ^ v1;
    }

    @Override
    public final Object setValue(Object object0) {
        if(object0 == null && !this.o) {
            throw new NullPointerException("value == null");
        }
        Object object1 = this.p;
        this.p = object0;
        return object1;
    }

    @Override
    public final String toString() {
        return this.n + "=" + this.p;
    }
}

