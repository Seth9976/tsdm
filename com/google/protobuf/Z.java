package com.google.protobuf;

import C2.X;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

public final class z extends d implements L, p0, RandomAccess {
    public float[] j;
    public int k;
    public static final z l;

    static {
        z z0 = new z(new float[0], 0);
        z.l = z0;
        z0.i = false;
    }

    public z(float[] arr_f, int v) {
        this.j = arr_f;
        this.k = v;
    }

    @Override
    public final void add(int v, Object object0) {
        float f = (float)(((Float)object0));
        this.d();
        if(v >= 0) {
            int v1 = this.k;
            if(v <= v1) {
                float[] arr_f = this.j;
                if(v1 < arr_f.length) {
                    System.arraycopy(arr_f, v, arr_f, v + 1, v1 - v);
                }
                else {
                    float[] arr_f1 = new float[v1 * 3 / 2 + 1];
                    System.arraycopy(arr_f, 0, arr_f1, 0, v);
                    System.arraycopy(this.j, v, arr_f1, v + 1, this.k - v);
                    this.j = arr_f1;
                }
                this.j[v] = f;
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
        this.k(((float)(((Float)object0))));
        return true;
    }

    @Override  // com.google.protobuf.d
    public final boolean addAll(Collection collection0) {
        this.d();
        collection0.getClass();
        if(!(collection0 instanceof z)) {
            return super.addAll(collection0);
        }
        int v = ((z)collection0).k;
        if(v == 0) {
            return false;
        }
        int v1 = this.k;
        if(0x7FFFFFFF - v1 < v) {
            throw new OutOfMemoryError();
        }
        int v2 = v1 + v;
        float[] arr_f = this.j;
        if(v2 > arr_f.length) {
            this.j = Arrays.copyOf(arr_f, v2);
        }
        System.arraycopy(((z)collection0).j, 0, this.j, this.k, ((z)collection0).k);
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
        if(!(object0 instanceof z)) {
            return super.equals(object0);
        }
        if(this.k != ((z)object0).k) {
            return false;
        }
        float[] arr_f = ((z)object0).j;
        for(int v = 0; v < this.k; ++v) {
            if(Float.floatToIntBits(this.j[v]) != Float.floatToIntBits(arr_f[v])) {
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
        return new z(Arrays.copyOf(this.j, v), this.k);
    }

    @Override
    public final Object get(int v) {
        this.l(v);
        return (float)this.j[v];
    }

    @Override  // com.google.protobuf.d
    public final int hashCode() {
        int v = 1;
        for(int v1 = 0; v1 < this.k; ++v1) {
            v = v * 0x1F + Float.floatToIntBits(this.j[v1]);
        }
        return v;
    }

    @Override
    public final int indexOf(Object object0) {
        if(!(object0 instanceof Float)) {
            return -1;
        }
        float f = (float)(((Float)object0));
        int v = this.k;
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.j[v1] == f) {
                return v1;
            }
        }
        return -1;
    }

    public final void k(float f) {
        this.d();
        int v = this.k;
        float[] arr_f = this.j;
        if(v == arr_f.length) {
            float[] arr_f1 = new float[v * 3 / 2 + 1];
            System.arraycopy(arr_f, 0, arr_f1, 0, v);
            this.j = arr_f1;
        }
        int v1 = this.k;
        this.k = v1 + 1;
        this.j[v1] = f;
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
        float[] arr_f = this.j;
        float f = arr_f[v];
        int v1 = this.k;
        if(v < v1 - 1) {
            System.arraycopy(arr_f, v + 1, arr_f, v, v1 - v - 1);
        }
        --this.k;
        ++this.modCount;
        return f;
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
        float[] arr_f = this.j;
        float f = arr_f[v];
        arr_f[v] = (float)(((Float)object0));
        return f;
    }

    @Override
    public final int size() {
        return this.k;
    }
}

