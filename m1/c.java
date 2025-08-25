package m1;

import z1.i;

public final class c implements Comparable {
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public static final c m;

    static {
        c.m = new c(2, 1, 20);
    }

    public c(int v, int v1, int v2) {
        this.i = v;
        this.j = v1;
        this.k = v2;
        if(v < 0 || v >= 0x100 || v1 < 0 || v1 >= 0x100 || v2 < 0 || v2 >= 0x100) {
            throw new IllegalArgumentException(("Version components are out of range: " + v + '.' + v1 + '.' + v2).toString());
        }
        this.l = (v << 16) + (v1 << 8) + v2;
    }

    @Override
    public final int compareTo(Object object0) {
        i.e(((c)object0), "other");
        return this.l - ((c)object0).l;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        c c0 = object0 instanceof c ? ((c)object0) : null;
        return c0 == null ? false : this.l == c0.l;
    }

    @Override
    public final int hashCode() {
        return this.l;
    }

    @Override
    public final String toString() {
        return this.i + '.' + this.j + '.' + this.k;
    }
}

