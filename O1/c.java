package o1;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import n1.B;
import n1.e;
import z1.i;

public final class c extends e implements Serializable, RandomAccess {
    public Object[] i;
    public int j;
    public boolean k;
    public static final c l;

    static {
        c c0 = new c(0);
        c0.k = true;
        c.l = c0;
    }

    public c(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        this.i = new Object[v];
    }

    @Override
    public final void add(int v, Object object0) {
        this.o();
        int v1 = this.j;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        ++this.modCount;
        this.p(v, 1);
        this.i[v] = object0;
    }

    @Override
    public final boolean add(Object object0) {
        this.o();
        int v = this.j;
        ++this.modCount;
        this.p(v, 1);
        this.i[v] = object0;
        return true;
    }

    @Override
    public final boolean addAll(int v, Collection collection0) {
        i.e(collection0, "elements");
        this.o();
        int v1 = this.j;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        int v2 = collection0.size();
        this.m(v, collection0, v2);
        return v2 > 0;
    }

    @Override
    public final boolean addAll(Collection collection0) {
        i.e(collection0, "elements");
        this.o();
        int v = collection0.size();
        this.m(this.j, collection0, v);
        return v > 0;
    }

    @Override
    public final void clear() {
        this.o();
        this.r(0, this.j);
    }

    @Override  // n1.e
    public final int d() {
        return this.j;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 == this || object0 instanceof List && B.a(this.i, 0, this.j, ((List)object0));
    }

    @Override
    public final Object get(int v) {
        int v1 = this.j;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return this.i[v];
    }

    @Override
    public final int hashCode() {
        Object[] arr_object = this.i;
        int v = this.j;
        int v1 = 1;
        for(int v2 = 0; v2 < v; ++v2) {
            Object object0 = arr_object[v2];
            v1 = v1 * 0x1F + (object0 == null ? 0 : object0.hashCode());
        }
        return v1;
    }

    @Override
    public final int indexOf(Object object0) {
        for(int v = 0; v < this.j; ++v) {
            if(i.a(this.i[v], object0)) {
                return v;
            }
        }
        return -1;
    }

    @Override
    public final boolean isEmpty() {
        return this.j == 0;
    }

    @Override
    public final Iterator iterator() {
        return this.listIterator(0);
    }

    @Override  // n1.e
    public final Object k(int v) {
        this.o();
        int v1 = this.j;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return this.q(v);
    }

    @Override
    public final int lastIndexOf(Object object0) {
        for(int v = this.j - 1; v >= 0; --v) {
            if(i.a(this.i[v], object0)) {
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
        int v1 = this.j;
        if(v < 0 || v > v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        return new a(this, v);
    }

    public final void m(int v, Collection collection0, int v1) {
        ++this.modCount;
        this.p(v, v1);
        Iterator iterator0 = collection0.iterator();
        for(int v2 = 0; v2 < v1; ++v2) {
            Object[] arr_object = this.i;
            Object object0 = iterator0.next();
            arr_object[v + v2] = object0;
        }
    }

    public final void n(int v, Object object0) {
        ++this.modCount;
        this.p(v, 1);
        this.i[v] = object0;
    }

    public final void o() {
        if(this.k) {
            throw new UnsupportedOperationException();
        }
    }

    public final void p(int v, int v1) {
        int v2 = this.j + v1;
        if(v2 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] arr_object = this.i;
        if(v2 > arr_object.length) {
            int v3 = arr_object.length + (arr_object.length >> 1) - v2 >= 0 ? arr_object.length + (arr_object.length >> 1) : v2;
            if(v3 - 0x7FFFFFF7 > 0) {
                v3 = v2 <= 0x7FFFFFF7 ? 0x7FFFFFF7 : 0x7FFFFFFF;
            }
            Object[] arr_object1 = Arrays.copyOf(arr_object, v3);
            i.d(arr_object1, "copyOf(...)");
            this.i = arr_object1;
        }
        n1.i.C(this.i, this.i, v + v1, v, this.j);
        this.j += v1;
    }

    public final Object q(int v) {
        ++this.modCount;
        Object[] arr_object = this.i;
        Object object0 = arr_object[v];
        n1.i.C(arr_object, arr_object, v, v + 1, this.j);
        Object[] arr_object1 = this.i;
        int v1 = this.j - 1;
        i.e(arr_object1, "<this>");
        arr_object1[v1] = null;
        --this.j;
        return object0;
    }

    public final void r(int v, int v1) {
        if(v1 > 0) {
            ++this.modCount;
        }
        n1.i.C(this.i, this.i, v, v + v1, this.j);
        B.o(this.i, this.j - v1, this.j);
        this.j -= v1;
    }

    @Override
    public final boolean remove(Object object0) {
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
        this.o();
        return this.s(0, this.j, collection0, false) > 0;
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        i.e(collection0, "elements");
        this.o();
        return this.s(0, this.j, collection0, true) > 0;
    }

    public final int s(int v, int v1, Collection collection0, boolean z) {
        int v2 = 0;
        int v3 = 0;
        while(v2 < v1) {
            int v4 = v + v2;
            if(collection0.contains(this.i[v4]) == z) {
                ++v2;
                this.i[v3 + v] = this.i[v4];
                ++v3;
            }
            else {
                ++v2;
            }
        }
        int v5 = v1 - v3;
        n1.i.C(this.i, this.i, v + v3, v1 + v, this.j);
        B.o(this.i, this.j - v5, this.j);
        if(v5 > 0) {
            ++this.modCount;
        }
        this.j -= v5;
        return v5;
    }

    @Override
    public final Object set(int v, Object object0) {
        this.o();
        int v1 = this.j;
        if(v < 0 || v >= v1) {
            throw new IndexOutOfBoundsException("index: " + v + ", size: " + v1);
        }
        Object[] arr_object = this.i;
        Object object1 = arr_object[v];
        arr_object[v] = object0;
        return object1;
    }

    @Override
    public final List subList(int v, int v1) {
        B.d(v, v1, this.j);
        return new b(this.i, v, v1 - v, null, this);
    }

    @Override
    public final Object[] toArray() {
        return n1.i.E(this.i, 0, this.j);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        i.e(arr_object, "array");
        int v = this.j;
        if(arr_object.length < v) {
            Object[] arr_object1 = Arrays.copyOfRange(this.i, 0, v, arr_object.getClass());
            i.d(arr_object1, "copyOfRange(...)");
            return arr_object1;
        }
        n1.i.C(this.i, arr_object, 0, 0, v);
        int v1 = this.j;
        if(v1 < arr_object.length) {
            arr_object[v1] = null;
        }
        return arr_object;
    }

    @Override
    public final String toString() {
        return B.b(this.i, 0, this.j, this);
    }
}

