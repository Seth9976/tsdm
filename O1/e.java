package o1;

import A1.a;
import java.util.ConcurrentModificationException;
import java.util.Map.Entry;
import z1.i;

public final class e implements a, Map.Entry {
    public final f i;
    public final int j;
    public final int k;

    public e(f f0, int v) {
        i.e(f0, "map");
        super();
        this.i = f0;
        this.j = v;
        this.k = f0.p;
    }

    public final void a() {
        if(this.i.p != this.k) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    // 去混淆评级： 低(30)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof Map.Entry && i.a(((Map.Entry)object0).getKey(), this.getKey()) && i.a(((Map.Entry)object0).getValue(), this.getValue());
    }

    @Override
    public final Object getKey() {
        this.a();
        return this.i.i[this.j];
    }

    @Override
    public final Object getValue() {
        this.a();
        Object[] arr_object = this.i.j;
        i.b(arr_object);
        return arr_object[this.j];
    }

    @Override
    public final int hashCode() {
        Object object0 = this.getKey();
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        Object object1 = this.getValue();
        if(object1 != null) {
            v = object1.hashCode();
        }
        return v1 ^ v;
    }

    @Override
    public final Object setValue(Object object0) {
        this.a();
        f f0 = this.i;
        f0.b();
        Object[] arr_object = f0.j;
        if(arr_object == null) {
            int v = f0.i.length;
            if(v < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            arr_object = new Object[v];
            f0.j = arr_object;
        }
        Object object1 = arr_object[this.j];
        arr_object[this.j] = object0;
        return object1;
    }

    @Override
    public final String toString() {
        return this.getKey() + '=' + this.getValue();
    }
}

