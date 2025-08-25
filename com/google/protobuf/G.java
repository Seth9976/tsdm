package com.google.protobuf;

import C2.X;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

public final class g extends d implements I, p0, RandomAccess {
    public boolean[] j;
    public int k;
    public static final g l;

    static {
        g g0 = new g(new boolean[0], 0);
        g.l = g0;
        g0.i = false;
    }

    public g(boolean[] arr_z, int v) {
        this.j = arr_z;
        this.k = v;
    }

    @Override
    public final void add(int v, Object object0) {
        boolean z = ((Boolean)object0).booleanValue();
        this.d();
        if(v >= 0) {
            int v1 = this.k;
            if(v <= v1) {
                boolean[] arr_z = this.j;
                if(v1 < arr_z.length) {
                    System.arraycopy(arr_z, v, arr_z, v + 1, v1 - v);
                }
                else {
                    boolean[] arr_z1 = new boolean[v1 * 3 / 2 + 1];
                    System.arraycopy(arr_z, 0, arr_z1, 0, v);
                    System.arraycopy(this.j, v, arr_z1, v + 1, this.k - v);
                    this.j = arr_z1;
                }
                this.j[v] = z;
                ++this.k;
                ++this.modCount;
                return;
            }
        }
        StringBuilder stringBuilder0 = X.j("Index:", v, ", Size:");
        stringBuilder0.append(this.k);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    @Override  // com.google.protobuf.d
    public final boolean add(Object object0) {
        this.k(((Boolean)object0).booleanValue());
        return true;
    }

    @Override  // com.google.protobuf.d
    public final boolean addAll(Collection collection0) {
        this.d();
        collection0.getClass();
        if(!(collection0 instanceof g)) {
            return super.addAll(collection0);
        }
        int v = ((g)collection0).k;
        if(v == 0) {
            return false;
        }
        int v1 = this.k;
        if(0x7FFFFFFF - v1 < v) {
            throw new OutOfMemoryError();
        }
        int v2 = v1 + v;
        boolean[] arr_z = this.j;
        if(v2 > arr_z.length) {
            this.j = Arrays.copyOf(arr_z, v2);
        }
        System.arraycopy(((g)collection0).j, 0, this.j, this.k, ((g)collection0).k);
        this.k = v2;
        ++this.modCount;
        return true;
    }

    @Override
    public final boolean contains(Object object0) {
        return this.indexOf(object0) != -1;
    }

    @Override  // com.google.protobuf.d
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof g)) {
            return super.equals(object0);
        }
        if(this.k != ((g)object0).k) {
            return false;
        }
        boolean[] arr_z = ((g)object0).j;
        for(int v = 0; v < this.k; ++v) {
            if(this.j[v] != arr_z[v]) {
                return false;
            }
        }
        return true;
    }

    @Override  // com.google.protobuf.O
    public final O f(int v) {
        if(v < this.k) {
            throw new IllegalArgumentException();
        }
        return new g(Arrays.copyOf(this.j, v), this.k);
    }

    @Override
    public final Object get(int v) {
        this.l(v);
        return Boolean.valueOf(this.j[v]);
    }

    @Override  // com.google.protobuf.d
    public final int hashCode() {
        int v1 = 1;
        for(int v = 0; v < this.k; ++v) {
            v1 = v1 * 0x1F + (this.j[v] ? 0x4CF : 0x4D5);
        }
        return v1;
    }

    @Override
    public final int indexOf(Object object0) {
        if(!(object0 instanceof Boolean)) {
            return -1;
        }
        boolean z = ((Boolean)object0).booleanValue();
        int v = this.k;
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.j[v1] == z) {
                return v1;
            }
        }
        return -1;
    }

    public final void k(boolean z) {
        this.d();
        int v = this.k;
        boolean[] arr_z = this.j;
        if(v == arr_z.length) {
            boolean[] arr_z1 = new boolean[v * 3 / 2 + 1];
            System.arraycopy(arr_z, 0, arr_z1, 0, v);
            this.j = arr_z1;
        }
        int v1 = this.k;
        this.k = v1 + 1;
        this.j[v1] = z;
    }

    public final void l(int v) {
        if(v >= 0 && v < this.k) {
            return;
        }
        StringBuilder stringBuilder0 = X.j("Index:", v, ", Size:");
        stringBuilder0.append(this.k);
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    @Override  // com.google.protobuf.d
    public final Object remove(int v) {
        this.d();
        this.l(v);
        boolean[] arr_z = this.j;
        boolean z = arr_z[v];
        int v1 = this.k;
        if(v < v1 - 1) {
            System.arraycopy(arr_z, v + 1, arr_z, v, v1 - v - 1);
        }
        --this.k;
        ++this.modCount;
        return Boolean.valueOf(z);
    }

    @Override
    public final void removeRange(int v, int v1) {
        this.d();
        if(v1 < v) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        System.arraycopy(this.j, v1, this.j, v, this.k - v1);
        this.k -= v1 - v;
        ++this.modCount;
    }

    @Override
    public final Object set(int v, Object object0) {
        this.d();
        this.l(v);
        boolean[] arr_z = this.j;
        boolean z = arr_z[v];
        arr_z[v] = ((Boolean)object0).booleanValue();
        return Boolean.valueOf(z);
    }

    @Override
    public final int size() {
        return this.k;
    }
}

