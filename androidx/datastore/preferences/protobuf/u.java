package androidx.datastore.preferences.protobuf;

import C2.X;
import java.util.Arrays;
import java.util.RandomAccess;

public final class U extends b implements RandomAccess {
    public Object[] j;
    public int k;
    public static final U l;

    static {
        U.l = new U(new Object[0], 0, false);
    }

    public U(Object[] arr_object, int v, boolean z) {
        this.i = z;
        this.j = arr_object;
        this.k = v;
    }

    @Override
    public final void add(int v, Object object0) {
        this.d();
        if(v >= 0) {
            int v1 = this.k;
            if(v <= v1) {
                Object[] arr_object = this.j;
                if(v1 < arr_object.length) {
                    System.arraycopy(arr_object, v, arr_object, v + 1, v1 - v);
                }
                else {
                    Object[] arr_object1 = new Object[v1 * 3 / 2 + 1];
                    System.arraycopy(arr_object, 0, arr_object1, 0, v);
                    System.arraycopy(this.j, v, arr_object1, v + 1, this.k - v);
                    this.j = arr_object1;
                }
                this.j[v] = object0;
                ++this.k;
                ++this.modCount;
                return;
            }
        }
        StringBuilder stringBuilder0 = X.j("Index:", v, ", Size:");
        stringBuilder0.append(this.k);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    @Override
    public final boolean add(Object object0) {
        this.d();
        int v = this.k;
        Object[] arr_object = this.j;
        if(v == arr_object.length) {
            this.j = Arrays.copyOf(arr_object, v * 3 / 2 + 1);
        }
        int v1 = this.k;
        this.k = v1 + 1;
        this.j[v1] = object0;
        ++this.modCount;
        return true;
    }

    @Override
    public final Object get(int v) {
        this.k(v);
        return this.j[v];
    }

    public final void k(int v) {
        if(v >= 0 && v < this.k) {
            return;
        }
        StringBuilder stringBuilder0 = X.j("Index:", v, ", Size:");
        stringBuilder0.append(this.k);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public final U l(int v) {
        if(v < this.k) {
            throw new IllegalArgumentException();
        }
        return new U(Arrays.copyOf(this.j, v), this.k, true);
    }

    @Override  // androidx.datastore.preferences.protobuf.b
    public final Object remove(int v) {
        this.d();
        this.k(v);
        Object[] arr_object = this.j;
        Object object0 = arr_object[v];
        int v1 = this.k;
        if(v < v1 - 1) {
            System.arraycopy(arr_object, v + 1, arr_object, v, v1 - v - 1);
        }
        --this.k;
        ++this.modCount;
        return object0;
    }

    @Override
    public final Object set(int v, Object object0) {
        this.d();
        this.k(v);
        Object[] arr_object = this.j;
        Object object1 = arr_object[v];
        arr_object[v] = object0;
        ++this.modCount;
        return object1;
    }

    @Override
    public final int size() {
        return this.k;
    }
}

