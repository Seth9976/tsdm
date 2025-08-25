package o1;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import n1.B;
import n1.e;
import z1.i;

public final class b extends e implements Serializable, RandomAccess {
    public Object[] i;
    public final int j;
    public int k;
    public final b l;
    public final c m;

    public b(Object[] arr_object, int v, int v1, b b0, c c0) {
        i.e(arr_object, "backing");
        i.e(c0, "root");
        super();
        this.i = arr_object;
        this.j = v;
        this.k = v1;
        this.l = b0;
        this.m = c0;
        this.modCount = c0.modCount;
    }

    @Override
    public final void add(int v, Object object0) {
        this.p();
        this.o();
        int v1 = this.k;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        this.n(this.j + v, object0);
    }

    @Override
    public final boolean add(Object object0) {
        this.p();
        this.o();
        this.n(this.j + this.k, object0);
        return true;
    }

    @Override
    public final boolean addAll(int v, Collection collection0) {
        i.e(collection0, "elements");
        this.p();
        this.o();
        int v1 = this.k;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        int v2 = collection0.size();
        this.m(this.j + v, collection0, v2);
        return v2 > 0;
    }

    @Override
    public final boolean addAll(Collection collection0) {
        i.e(collection0, "elements");
        this.p();
        this.o();
        int v = collection0.size();
        this.m(this.j + this.k, collection0, v);
        return v > 0;
    }

    @Override
    public final void clear() {
        this.p();
        this.o();
        this.r(this.j, this.k);
    }

    @Override  // n1.e
    public final int d() {
        this.o();
        return this.k;
    }

    @Override
    public final boolean equals(Object object0) {
        this.o();
        return object0 == this || object0 instanceof List && B.a(this.i, this.j, this.k, ((List)object0));
    }

    @Override
    public final Object get(int v) {
        this.o();
        int v1 = this.k;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return this.i[this.j + v];
    }

    @Override
    public final int hashCode() {
        this.o();
        Object[] arr_object = this.i;
        int v = this.k;
        int v1 = 1;
        for(int v2 = 0; v2 < v; ++v2) {
            Object object0 = arr_object[this.j + v2];
            v1 = v1 * 0x1F + (object0 == null ? 0 : object0.hashCode());
        }
        return v1;
    }

    @Override
    public final int indexOf(Object object0) {
        this.o();
        for(int v = 0; v < this.k; ++v) {
            if(i.a(this.i[this.j + v], object0)) {
                return v;
            }
        }
        return -1;
    }

    @Override
    public final boolean isEmpty() {
        this.o();
        return this.k == 0;
    }

    @Override
    public final Iterator iterator() {
        return this.listIterator(0);
    }

    @Override  // n1.e
    public final Object k(int v) {
        this.p();
        this.o();
        int v1 = this.k;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return this.q(this.j + v);
    }

    @Override
    public final int lastIndexOf(Object object0) {
        this.o();
        for(int v = this.k - 1; v >= 0; --v) {
            if(i.a(this.i[this.j + v], object0)) {
                return v;
            }
        }
        return -1;
    }

    @Override
    public final ListIterator listIterator() {
        return this.listIterator(0);
    }

    @Override
    public final ListIterator listIterator(int v) {
        this.o();
        int v1 = this.k;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return new a(this, v);
    }

    public final void m(int v, Collection collection0, int v1) {
        ++this.modCount;
        c c0 = this.m;
        b b0 = this.l;
        if(b0 == null) {
            c0.m(v, collection0, v1);
        }
        else {
            b0.m(v, collection0, v1);
        }
        this.i = c0.i;
        this.k += v1;
    }

    public final void n(int v, Object object0) {
        ++this.modCount;
        c c0 = this.m;
        b b0 = this.l;
        if(b0 == null) {
            c0.n(v, object0);
        }
        else {
            b0.n(v, object0);
        }
        this.i = c0.i;
        ++this.k;
    }

    public final void o() {
        if(this.m.modCount != this.modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void p() {
        if(this.m.k) {
            throw new UnsupportedOperationException();
        }
    }

    public final Object q(int v) {
        ++this.modCount;
        Object object0 = this.l == null ? this.m.q(v) : this.l.q(v);
        --this.k;
        return object0;
    }

    public final void r(int v, int v1) {
        if(v1 > 0) {
            ++this.modCount;
        }
        b b0 = this.l;
        if(b0 == null) {
            this.m.r(v, v1);
        }
        else {
            b0.r(v, v1);
        }
        this.k -= v1;
    }

    @Override
    public final boolean remove(Object object0) {
        this.p();
        this.o();
        int v = this.indexOf(object0);
        if(v >= 0) {
            this.k(v);
        }
        return v >= 0;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        i.e(collection0, "elements");
        this.p();
        this.o();
        return this.s(this.j, this.k, collection0, false) > 0;
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        i.e(collection0, "elements");
        this.p();
        this.o();
        return this.s(this.j, this.k, collection0, true) > 0;
    }

    public final int s(int v, int v1, Collection collection0, boolean z) {
        int v2 = this.l == null ? this.m.s(v, v1, collection0, z) : this.l.s(v, v1, collection0, z);
        if(v2 > 0) {
            ++this.modCount;
        }
        this.k -= v2;
        return v2;
    }

    @Override
    public final Object set(int v, Object object0) {
        this.p();
        this.o();
        int v1 = this.k;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        Object[] arr_object = this.i;
        Object object1 = arr_object[this.j + v];
        arr_object[this.j + v] = object0;
        return object1;
    }

    @Override
    public final List subList(int v, int v1) {
        B.d(v, v1, this.k);
        return new b(this.i, this.j + v, v1 - v, this, this.m);
    }

    @Override
    public final Object[] toArray() {
        this.o();
        return n1.i.E(this.i, this.j, this.k + this.j);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        i.e(arr_object, "array");
        this.o();
        int v = this.k;
        int v1 = this.j;
        if(arr_object.length < v) {
            Object[] arr_object1 = Arrays.copyOfRange(this.i, v1, v + v1, arr_object.getClass());
            i.d(arr_object1, "copyOfRange(...)");
            return arr_object1;
        }
        n1.i.C(this.i, arr_object, 0, v1, v + v1);
        int v2 = this.k;
        if(v2 < arr_object.length) {
            arr_object[v2] = null;
        }
        return arr_object;
    }

    @Override
    public final String toString() {
        this.o();
        return B.b(this.i, this.j, this.k, this);
    }
}

