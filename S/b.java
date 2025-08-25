package s;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

public final class b implements Set {
    public final e i;

    public b(e e0) {
        this.i = e0;
    }

    @Override
    public final boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void clear() {
        this.i.clear();
    }

    @Override
    public final boolean contains(Object object0) {
        return this.i.containsKey(object0);
    }

    @Override
    public final boolean containsAll(Collection collection0) {
        return this.i.i(collection0);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this != object0) {
            if(!(object0 instanceof Set)) {
                return false;
            }
            Set set0 = (Set)object0;
            try {
                if(this.i.k != set0.size() || !this.i.i(set0)) {
                    return false;
                }
            }
            catch(NullPointerException | ClassCastException unused_ex) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        e e0 = this.i;
        int v = e0.k - 1;
        int v1 = 0;
        while(v >= 0) {
            Object object0 = e0.e(v);
            v1 += (object0 == null ? 0 : object0.hashCode());
            --v;
        }
        return v1;
    }

    @Override
    public final boolean isEmpty() {
        return this.i.isEmpty();
    }

    @Override
    public final Iterator iterator() {
        return new a(this.i, 0);
    }

    @Override
    public final boolean remove(Object object0) {
        e e0 = this.i;
        int v = e0.c(object0);
        if(v >= 0) {
            e0.f(v);
            return true;
        }
        return false;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        return this.i.j(collection0);
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        e e0 = this.i;
        int v = e0.k;
        for(int v1 = v - 1; v1 >= 0; --v1) {
            if(!collection0.contains(e0.e(v1))) {
                e0.f(v1);
            }
        }
        return v != e0.k;
    }

    @Override
    public final int size() {
        return this.i.k;
    }

    @Override
    public final Object[] toArray() {
        e e0 = this.i;
        int v = e0.k;
        Object[] arr_object = new Object[v];
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = e0.e(v1);
        }
        return arr_object;
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        e e0 = this.i;
        int v = e0.k;
        if(arr_object.length < v) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
        }
        for(int v1 = 0; v1 < v; ++v1) {
            arr_object[v1] = e0.e(v1);
        }
        if(arr_object.length > v) {
            arr_object[v] = null;
        }
        return arr_object;
    }
}

