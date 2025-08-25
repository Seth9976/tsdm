package n1;

import A1.a;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import z1.e;

public final class g implements a, Collection {
    public final Object[] i;
    public final boolean j;

    public g(Object[] arr_object, boolean z) {
        this.i = arr_object;
        this.j = z;
    }

    @Override
    public final boolean add(Object object0) {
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
    public final boolean contains(Object object0) {
        return i.z(object0, this.i);
    }

    @Override
    public final boolean containsAll(Collection collection0) {
        z1.i.e(collection0, "elements");
        if(collection0.isEmpty()) {
            return true;
        }
        for(Object object0: collection0) {
            if(!i.z(object0, this.i)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    @Override
    public final boolean isEmpty() {
        return this.i.length == 0;
    }

    @Override
    public final Iterator iterator() {
        return z1.i.f(this.i);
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
    public final int size() {
        return this.i.length;
    }

    @Override
    public final Object[] toArray() {
        Object[] arr_object = this.i;
        Class class0 = Object[].class;
        if(this.j && arr_object.getClass().equals(class0)) {
            return arr_object;
        }
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length, class0);
        z1.i.d(arr_object1, "copyOf(...)");
        return arr_object1;
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        z1.i.e(arr_object, "array");
        return e.b(this, arr_object);
    }
}

