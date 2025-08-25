package o1;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import n1.f;

public final class i extends f implements Serializable {
    public final o1.f i;
    public static final i j;

    static {
        i.j = new i(o1.f.v);
    }

    public i(o1.f f0) {
        z1.i.e(f0, "backing");
        super();
        this.i = f0;
    }

    @Override
    public final boolean add(Object object0) {
        return this.i.a(object0) >= 0;
    }

    @Override
    public final boolean addAll(Collection collection0) {
        z1.i.e(collection0, "elements");
        this.i.b();
        return super.addAll(collection0);
    }

    @Override
    public final void clear() {
        this.i.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        return this.i.containsKey(object0);
    }

    @Override  // n1.f
    public final int d() {
        return this.i.q;
    }

    @Override
    public final boolean isEmpty() {
        return this.i.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        this.i.getClass();
        return new d(this.i, 1);
    }

    @Override
    public final boolean remove(Object object0) {
        o1.f f0 = this.i;
        f0.b();
        int v = f0.i(object0);
        if(v < 0) {
            return false;
        }
        f0.m(v);
        return true;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        z1.i.e(collection0, "elements");
        this.i.b();
        return super.removeAll(collection0);
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        z1.i.e(collection0, "elements");
        this.i.b();
        return super.retainAll(collection0);
    }
}

