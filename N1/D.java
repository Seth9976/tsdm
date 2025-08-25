package n1;

import A1.a;
import M2.n;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import z1.e;
import z1.i;

public abstract class d implements a, Collection, List {
    @Override
    public final void add(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean addAll(int v, Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean contains(Object object0) {
        if(this.isEmpty()) {
            return false;
        }
        for(Object object1: this) {
            if(i.a(object1, object0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    @Override
    public final boolean containsAll(Collection collection0) {
        i.e(collection0, "elements");
        if(collection0.isEmpty()) {
            return true;
        }
        for(Object object0: collection0) {
            if(!this.contains(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public abstract int d();

    @Override
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof List)) {
            return false;
        }
        i.e(((Collection)object0), "other");
        if(this.size() == ((Collection)object0).size()) {
            Iterator iterator0 = ((Collection)object0).iterator();
            for(Object object1: this) {
                Object object2 = iterator0.next();
                if(i.a(object1, object2)) {
                    continue;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int v = 1;
        for(Object object0: this) {
            v = v * 0x1F + (object0 == null ? 0 : object0.hashCode());
        }
        return v;
    }

    @Override
    public int indexOf(Object object0) {
        int v = 0;
        for(Object object1: this) {
            if(i.a(object1, object0)) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    @Override
    public boolean isEmpty() {
        return this.d() == 0;
    }

    @Override
    public final Iterator iterator() {
        return new n1.a(this);
    }

    @Override
    public int lastIndexOf(Object object0) {
        ListIterator listIterator0 = this.listIterator(this.size());
        while(listIterator0.hasPrevious()) {
            if(i.a(listIterator0.previous(), object0)) {
                return listIterator0.nextIndex();
            }
            if(false) {
                break;
            }
        }
        return -1;
    }

    @Override
    public final ListIterator listIterator() {
        return new b(this, 0);
    }

    @Override
    public final ListIterator listIterator(int v) {
        return new b(this, v);
    }

    @Override
    public final Object remove(int v) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final Object set(int v, Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return this.d();
    }

    @Override
    public final List subList(int v, int v1) {
        return new c(this, v, v1);
    }

    @Override
    public final Object[] toArray() {
        return e.a(this);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        i.e(arr_object, "array");
        return e.b(this, arr_object);
    }

    @Override
    public final String toString() {
        return l.K(this, ", ", "[", "]", new n(this, 2), 24);
    }
}

