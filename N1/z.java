package n1;

import A1.a;
import java.util.ListIterator;

public final class z implements a, ListIterator {
    public final ListIterator i;
    public final A j;

    public z(A a0, int v) {
        this.j = a0;
        int v1 = l.y(a0, v);
        this.i = a0.i.listIterator(v1);
    }

    @Override
    public final void add(Object object0) {
        this.i.add(object0);
        this.i.previous();
    }

    @Override
    public final boolean hasNext() {
        return this.i.hasPrevious();
    }

    @Override
    public final boolean hasPrevious() {
        return this.i.hasNext();
    }

    @Override
    public final Object next() {
        return this.i.previous();
    }

    @Override
    public final int nextIndex() {
        int v = this.i.previousIndex();
        return n.p(this.j) - v;
    }

    @Override
    public final Object previous() {
        return this.i.next();
    }

    @Override
    public final int previousIndex() {
        int v = this.i.nextIndex();
        return n.p(this.j) - v;
    }

    @Override
    public final void remove() {
        this.i.remove();
    }

    @Override
    public final void set(Object object0) {
        this.i.set(object0);
    }
}

