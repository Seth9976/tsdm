package x0;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class k implements Iterator {
    public m i;
    public m j;
    public int k;
    public final n l;
    public final int m;

    public k(n n0, int v) {
        this.m = v;
        super();
        this.l = n0;
        this.i = n0.n.l;
        this.j = null;
        this.k = n0.m;
    }

    public final Object a() {
        return this.b();
    }

    public final m b() {
        m m0 = this.i;
        n n0 = this.l;
        if(m0 == n0.n) {
            throw new NoSuchElementException();
        }
        if(n0.m != this.k) {
            throw new ConcurrentModificationException();
        }
        this.i = m0.l;
        this.j = m0;
        return m0;
    }

    @Override
    public final boolean hasNext() {
        return this.i != this.l.n;
    }

    @Override
    public Object next() {
        return this.m == 1 ? this.b().n : this.a();
    }

    @Override
    public final void remove() {
        m m0 = this.j;
        if(m0 == null) {
            throw new IllegalStateException();
        }
        this.l.c(m0, true);
        this.j = null;
        this.k = this.l.m;
    }
}

