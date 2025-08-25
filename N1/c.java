package n1;

import java.util.RandomAccess;

public final class c extends d implements RandomAccess {
    public final d i;
    public final int j;
    public final int k;

    public c(d d0, int v, int v1) {
        this.i = d0;
        this.j = v;
        B.d(v, v1, d0.d());
        this.k = v1 - v;
    }

    @Override  // n1.d
    public final int d() {
        return this.k;
    }

    @Override
    public final Object get(int v) {
        int v1 = this.k;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return this.i.get(this.j + v);
    }
}

