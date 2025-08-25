package s;

import java.util.Arrays;
import t.a;
import z1.i;

public final class k implements Cloneable {
    public int[] i;
    public Object[] j;
    public int k;

    public k() {
        int v1;
        for(int v = 4; true; ++v) {
            v1 = 40;
            if(v >= 0x20) {
                break;
            }
            int v2 = (1 << v) - 12;
            if(40 <= v2) {
                v1 = v2;
                break;
            }
        }
        this.i = new int[v1 / 4];
        this.j = new Object[v1 / 4];
    }

    public final void a(int v, Object object0) {
        int v1 = this.k;
        if(v1 != 0 && v <= this.i[v1 - 1]) {
            this.c(v, object0);
            return;
        }
        if(v1 >= this.i.length) {
            int v2 = (v1 + 1) * 4;
            for(int v3 = 4; v3 < 0x20; ++v3) {
                int v4 = (1 << v3) - 12;
                if(v2 <= v4) {
                    v2 = v4;
                    break;
                }
            }
            int[] arr_v = Arrays.copyOf(this.i, v2 / 4);
            i.d(arr_v, "copyOf(this, newSize)");
            this.i = arr_v;
            Object[] arr_object = Arrays.copyOf(this.j, v2 / 4);
            i.d(arr_object, "copyOf(this, newSize)");
            this.j = arr_object;
        }
        this.i[v1] = v;
        this.j[v1] = object0;
        this.k = v1 + 1;
    }

    public final k b() {
        Object object0 = super.clone();
        i.c(object0, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        ((k)object0).i = (int[])this.i.clone();
        ((k)object0).j = (Object[])this.j.clone();
        return (k)object0;
    }

    public final void c(int v, Object object0) {
        int v1 = a.a(this.k, v, this.i);
        if(v1 >= 0) {
            this.j[v1] = object0;
            return;
        }
        int v2 = this.k;
        if(~v1 < v2) {
            Object[] arr_object = this.j;
            if(arr_object[~v1] == h.b) {
                this.i[~v1] = v;
                arr_object[~v1] = object0;
                return;
            }
        }
        if(v2 >= this.i.length) {
            int v3 = (v2 + 1) * 4;
            for(int v4 = 4; v4 < 0x20; ++v4) {
                int v5 = (1 << v4) - 12;
                if(v3 <= v5) {
                    v3 = v5;
                    break;
                }
            }
            int[] arr_v = Arrays.copyOf(this.i, v3 / 4);
            i.d(arr_v, "copyOf(this, newSize)");
            this.i = arr_v;
            Object[] arr_object1 = Arrays.copyOf(this.j, v3 / 4);
            i.d(arr_object1, "copyOf(this, newSize)");
            this.j = arr_object1;
        }
        int v6 = this.k;
        if(v6 - ~v1 != 0) {
            n1.i.B(-v1, ~v1, v6, this.i, this.i);
            n1.i.C(this.j, this.j, -v1, ~v1, this.k);
        }
        this.i[~v1] = v;
        this.j[~v1] = object0;
        ++this.k;
    }

    @Override
    public final Object clone() {
        return this.b();
    }

    @Override
    public final String toString() {
        int v = this.k;
        if(v <= 0) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(v * 28);
        stringBuilder0.append('{');
        int v1 = this.k;
        for(int v2 = 0; v2 < v1; ++v2) {
            if(v2 > 0) {
                stringBuilder0.append(", ");
            }
            stringBuilder0.append(this.i[v2]);
            stringBuilder0.append('=');
            Object object0 = this.j[v2];
            if(object0 == this) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object0);
            }
        }
        stringBuilder0.append('}');
        String s = stringBuilder0.toString();
        i.d(s, "buffer.toString()");
        return s;
    }
}

