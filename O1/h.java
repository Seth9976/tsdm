package o1;

import A1.a;
import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;
import z1.i;

public final class h extends AbstractCollection implements a, Collection {
    public final f i;

    public h(f f0) {
        this.i = f0;
    }

    @Override
    public final boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean addAll(Collection collection0) {
        i.e(collection0, "elements");
        throw new UnsupportedOperationException();
    }

    @Override
    public final void clear() {
        this.i.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        return this.i.containsValue(object0);
    }

    @Override
    public final boolean isEmpty() {
        return this.i.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        this.i.getClass();
        return new d(this.i, 2);
    }

    @Override
    public final boolean remove(Object object0) {
        f f0 = this.i;
        f0.b();
        int v = f0.j(object0);
        if(v < 0) {
            return false;
        }
        f0.m(v);
        return true;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        i.e(collection0, "elements");
        this.i.b();
        return super.removeAll(collection0);
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        i.e(collection0, "elements");
        this.i.b();
        return super.retainAll(collection0);
    }

    @Override
    public final int size() {
        return this.i.q;
    }
}

