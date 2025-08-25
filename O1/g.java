package o1;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import n1.f;
import z1.i;

public final class g extends f {
    public final int i;
    public final o1.f j;

    public g(o1.f f0, int v) {
        this.i = v;
        super();
        this.j = f0;
    }

    @Override
    public final boolean add(Object object0) {
        if(this.i != 0) {
            throw new UnsupportedOperationException();
        }
        i.e(((Map.Entry)object0), "element");
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean addAll(Collection collection0) {
        if(this.i != 0) {
            i.e(collection0, "elements");
            throw new UnsupportedOperationException();
        }
        i.e(collection0, "elements");
        throw new UnsupportedOperationException();
    }

    @Override
    public final void clear() {
        if(this.i != 0) {
            this.j.clear();
            return;
        }
        this.j.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        if(this.i != 0) {
            return this.j.containsKey(object0);
        }
        if(!(object0 instanceof Map.Entry)) {
            return false;
        }
        i.e(((Map.Entry)object0), "element");
        return this.j.f(((Map.Entry)object0));
    }

    @Override
    public boolean containsAll(Collection collection0) {
        if(this.i != 0) {
            return super.containsAll(collection0);
        }
        i.e(collection0, "elements");
        return this.j.e(collection0);
    }

    @Override  // n1.f
    public final int d() {
        return this.j.q;
    }

    @Override
    public final boolean isEmpty() {
        return this.j.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        if(this.i != 0) {
            this.j.getClass();
            return new d(this.j, 1);
        }
        this.j.getClass();
        return new d(this.j, 0);
    }

    @Override
    public final boolean remove(Object object0) {
        if(this.i != 0) {
            o1.f f0 = this.j;
            f0.b();
            int v = f0.i(object0);
            if(v < 0) {
                return false;
            }
            f0.m(v);
            return true;
        }
        if(object0 instanceof Map.Entry) {
            i.e(((Map.Entry)object0), "element");
            o1.f f1 = this.j;
            f1.getClass();
            f1.b();
            int v1 = f1.i(((Map.Entry)object0).getKey());
            if(v1 >= 0) {
                Object[] arr_object = f1.j;
                i.b(arr_object);
                if(i.a(arr_object[v1], ((Map.Entry)object0).getValue())) {
                    f1.m(v1);
                    return true;
                }
            }
        }
        return false;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        if(this.i != 0) {
            i.e(collection0, "elements");
            this.j.b();
            return super.removeAll(collection0);
        }
        i.e(collection0, "elements");
        this.j.b();
        return super.removeAll(collection0);
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        if(this.i != 0) {
            i.e(collection0, "elements");
            this.j.b();
            return super.retainAll(collection0);
        }
        i.e(collection0, "elements");
        this.j.b();
        return super.retainAll(collection0);
    }
}

