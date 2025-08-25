package o1;

import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import n1.e;

public final class a implements A1.a, ListIterator {
    public final int i;
    public int j;
    public int k;
    public int l;
    public final e m;

    public a(b b0, int v) {
        this.i = 0;
        super();
        this.m = b0;
        this.j = v;
        this.k = -1;
        this.l = b0.modCount;
    }

    public a(c c0, int v) {
        this.i = 1;
        super();
        this.m = c0;
        this.j = v;
        this.k = -1;
        this.l = c0.modCount;
    }

    public void a() {
        if(((b)this.m).m.modCount != this.l) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public final void add(Object object0) {
        if(this.i != 0) {
            this.b();
            int v = this.j;
            this.j = v + 1;
            ((c)this.m).add(v, object0);
            this.k = -1;
            this.l = ((c)this.m).modCount;
            return;
        }
        this.a();
        int v1 = this.j;
        this.j = v1 + 1;
        ((b)this.m).add(v1, object0);
        this.k = -1;
        this.l = ((b)this.m).modCount;
    }

    public void b() {
        if(((c)this.m).modCount != this.l) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public final boolean hasNext() {
        return this.i == 0 ? this.j < ((b)this.m).k : this.j < ((c)this.m).j;
    }

    @Override
    public final boolean hasPrevious() {
        return this.j > 0;
    }

    @Override
    public final Object next() {
        if(this.i != 0) {
            this.b();
            int v = this.j;
            c c0 = (c)this.m;
            if(v >= c0.j) {
                throw new NoSuchElementException();
            }
            this.j = v + 1;
            this.k = v;
            return c0.i[v];
        }
        this.a();
        int v1 = this.j;
        b b0 = (b)this.m;
        if(v1 >= b0.k) {
            throw new NoSuchElementException();
        }
        this.j = v1 + 1;
        this.k = v1;
        return b0.i[b0.j + v1];
    }

    @Override
    public final int nextIndex() {
        return this.j;
    }

    @Override
    public final Object previous() {
        if(this.i != 0) {
            this.b();
            int v = this.j;
            if(v <= 0) {
                throw new NoSuchElementException();
            }
            this.j = v - 1;
            this.k = v - 1;
            return ((c)this.m).i[v - 1];
        }
        this.a();
        int v1 = this.j;
        if(v1 <= 0) {
            throw new NoSuchElementException();
        }
        this.j = v1 - 1;
        this.k = v1 - 1;
        return ((b)this.m).i[((b)this.m).j + (v1 - 1)];
    }

    @Override
    public final int previousIndex() {
        return this.j - 1;
    }

    @Override
    public final void remove() {
        if(this.i != 0) {
            this.b();
            int v = this.k;
            if(v == -1) {
                throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
            }
            ((c)this.m).k(v);
            this.j = this.k;
            this.k = -1;
            this.l = ((c)this.m).modCount;
            return;
        }
        this.a();
        int v1 = this.k;
        if(v1 == -1) {
            throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
        }
        ((b)this.m).k(v1);
        this.j = this.k;
        this.k = -1;
        this.l = ((b)this.m).modCount;
    }

    @Override
    public final void set(Object object0) {
        if(this.i != 0) {
            this.b();
            int v = this.k;
            if(v == -1) {
                throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
            }
            ((c)this.m).set(v, object0);
            return;
        }
        this.a();
        int v1 = this.k;
        if(v1 == -1) {
            throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
        }
        ((b)this.m).set(v1, object0);
    }
}

