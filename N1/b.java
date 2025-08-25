package n1;

import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class b extends a implements ListIterator {
    public final d l;

    public b(d d0, int v) {
        this.l = d0;
        super(d0);
        int v1 = d0.d();
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        this.j = v;
    }

    @Override
    public final void add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean hasPrevious() {
        return this.j > 0;
    }

    @Override
    public final int nextIndex() {
        return this.j;
    }

    @Override
    public final Object previous() {
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
        int v = this.j - 1;
        this.j = v;
        return this.l.get(v);
    }

    @Override
    public final int previousIndex() {
        return this.j - 1;
    }

    @Override
    public final void set(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}

