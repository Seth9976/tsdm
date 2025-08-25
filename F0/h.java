package f0;

import A2.l;
import N2.m;
import java.math.BigInteger;
import m1.j;
import z1.i;

public final class h implements Comparable {
    public final int i;
    public final int j;
    public final int k;
    public final String l;
    public final j m;
    public static final h n;

    static {
        new h("", 0, 0, 0);
        h.n = new h("", 0, 1, 0);
        new h("", 1, 0, 0);
    }

    public h(String s, int v, int v1, int v2) {
        this.i = v;
        this.j = v1;
        this.k = v2;
        this.l = s;
        this.m = new j(new l(this, 24));
    }

    @Override
    public final int compareTo(Object object0) {
        i.e(((h)object0), "other");
        Object object1 = this.m.getValue();
        i.d(object1, "<get-bigInteger>(...)");
        Object object2 = ((h)object0).m.getValue();
        i.d(object2, "<get-bigInteger>(...)");
        return ((BigInteger)object1).compareTo(((BigInteger)object2));
    }

    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof h ? this.i == ((h)object0).i && this.j == ((h)object0).j && this.k == ((h)object0).k : false;
    }

    @Override
    public final int hashCode() {
        return ((this.i + 0x20F) * 0x1F + this.j) * 0x1F + this.k;
    }

    @Override
    public final String toString() {
        return m.U(this.l) ? this.i + '.' + this.j + '.' + this.k + "" : this.i + '.' + this.j + '.' + this.k + ("-" + this.l);
    }
}

