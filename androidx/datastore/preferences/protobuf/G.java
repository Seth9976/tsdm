package androidx.datastore.preferences.protobuf;

import C2.X;
import d2.b;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Iterator;
import s3.h;

public class g implements Serializable, Iterable {
    public int i;
    public final byte[] j;
    public static final g k;
    public static final e l;

    static {
        g.k = new g(y.b);
        g.l = new e(0);
    }

    public g(byte[] arr_b) {
        this.i = 0;
        arr_b.getClass();
        this.j = arr_b;
    }

    public byte d(int v) {
        return this.j[v];
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 != this) {
            if(!(object0 instanceof g) || this.size() != ((g)object0).size()) {
                return false;
            }
            if(this.size() != 0) {
                if(!(object0 instanceof g)) {
                    return object0.equals(this);
                }
                int v = this.i;
                int v1 = ((g)object0).i;
                if(v == 0 || v1 == 0 || v == v1) {
                    int v2 = this.size();
                    if(v2 > ((g)object0).size()) {
                        throw new IllegalArgumentException("Length too large: " + v2 + this.size());
                    }
                    if(v2 <= ((g)object0).size()) {
                        int v3 = this.n();
                        int v4 = this.n();
                        for(int v5 = ((g)object0).n(); v4 < v3 + v2; ++v5) {
                            if(this.j[v4] != ((g)object0).j[v5]) {
                                return false;
                            }
                            ++v4;
                        }
                        return true;
                    }
                    StringBuilder stringBuilder0 = X.j("Ran off end of other: 0, ", v2, ", ");
                    stringBuilder0.append(((g)object0).size());
                    throw new IllegalArgumentException(stringBuilder0.toString());
                }
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        int v = this.i;
        if(v == 0) {
            int v1 = this.size();
            int v2 = this.n();
            int v3 = v1;
            for(int v4 = v2; v4 < v2 + v1; ++v4) {
                v3 = v3 * 0x1F + this.j[v4];
            }
            if(v3 == 0) {
                v3 = 1;
            }
            this.i = v3;
            return v3;
        }
        return v;
    }

    @Override
    public final Iterator iterator() {
        return new d(this);
    }

    public static int k(int v, int v1, int v2) {
        int v3 = v1 - v;
        if((v | v1 | v3 | v2 - v1) < 0) {
            if(v < 0) {
                throw new IndexOutOfBoundsException("Beginning index: " + v + " < 0");
            }
            throw v1 >= v ? new IndexOutOfBoundsException("End index: " + v1 + " >= " + v2) : new IndexOutOfBoundsException("Beginning index larger than ending index: " + v + ", " + v1);
        }
        return v3;
    }

    public static g l(byte[] arr_b, int v, int v1) {
        g.k(v, v + v1, arr_b.length);
        if(g.l.a != 0) {
            byte[] arr_b1 = new byte[v1];
            System.arraycopy(arr_b, v, arr_b1, 0, v1);
            return new g(arr_b1);
        }
        return new g(Arrays.copyOfRange(arr_b, v, v1 + v));
    }

    public void m(byte[] arr_b, int v) {
        System.arraycopy(this.j, 0, arr_b, 0, v);
    }

    public int n() {
        return 0;
    }

    public byte o(int v) {
        return this.j[v];
    }

    public int size() {
        return this.j.length;
    }

    @Override
    public final String toString() {
        String s1;
        String s = Integer.toHexString(System.identityHashCode(this));
        int v = this.size();
        if(this.size() <= 50) {
            s1 = h.p(this);
        }
        else {
            StringBuilder stringBuilder0 = new StringBuilder();
            int v1 = g.k(0, 0x2F, this.size());
            g g0 = v1 == 0 ? g.k : new f(this.j, this.n(), v1);
            stringBuilder0.append(h.p(g0));
            stringBuilder0.append("...");
            s1 = stringBuilder0.toString();
        }
        StringBuilder stringBuilder1 = new StringBuilder("<ByteString@");
        stringBuilder1.append(s);
        stringBuilder1.append(" size=");
        stringBuilder1.append(v);
        stringBuilder1.append(" contents=\"");
        return b.f(stringBuilder1, s1, "\">");
    }
}

