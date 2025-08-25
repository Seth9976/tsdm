package o1;

import A1.a;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map.Entry;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import n1.B;
import z1.i;

public final class f implements a, Serializable, Map {
    public Object[] i;
    public Object[] j;
    public int[] k;
    public int[] l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public g r;
    public h s;
    public g t;
    public boolean u;
    public static final f v;

    static {
        f f0 = new f(0);
        f0.u = true;
        f.v = f0;
    }

    public f() {
        this(8);
    }

    public f(int v) {
        if(v < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] arr_object = new Object[v];
        int[] arr_v = new int[v];
        if(v < 1) {
            v = 1;
        }
        int v1 = Integer.highestOneBit(v * 3);
        super();
        this.i = arr_object;
        this.j = null;
        this.k = arr_v;
        this.l = new int[v1];
        this.m = 2;
        this.n = 0;
        this.o = Integer.numberOfLeadingZeros(v1) + 1;
    }

    public final int a(Object object0) {
        int v;
        this.b();
        while(true) {
            v = this.k(object0);
            int v1 = this.m * 2;
            int v2 = this.l.length / 2;
            if(v1 > v2) {
                v1 = v2;
            }
            int v3 = 0;
        label_7:
            int[] arr_v = this.l;
            int v4 = arr_v[v];
            if(v4 <= 0) {
                int v5 = this.n;
                Object[] arr_object = this.i;
                if(v5 >= arr_object.length) {
                    this.g(1);
                    continue;
                }
                this.n = v5 + 1;
                arr_object[v5] = object0;
                this.k[v5] = v;
                arr_v[v] = v5 + 1;
                ++this.q;
                ++this.p;
                if(v3 > this.m) {
                    this.m = v3;
                }
                return v5;
            }
            if(i.a(this.i[v4 - 1], object0)) {
                return -v4;
            }
            ++v3;
            if(v3 <= v1) {
                break;
            }
            this.l(this.l.length * 2);
        }
        if(v != 0) {
            --v;
            goto label_7;
        }
        v = this.l.length - 1;
        goto label_7;
    }

    public final void b() {
        if(this.u) {
            throw new UnsupportedOperationException();
        }
    }

    @Override
    public final void clear() {
        this.b();
        int v = this.n - 1;
        if(v >= 0) {
            for(int v1 = 0; true; ++v1) {
                int[] arr_v = this.k;
                int v2 = arr_v[v1];
                if(v2 >= 0) {
                    this.l[v2] = 0;
                    arr_v[v1] = -1;
                }
                if(v1 == v) {
                    break;
                }
            }
        }
        B.o(this.i, 0, this.n);
        Object[] arr_object = this.j;
        if(arr_object != null) {
            B.o(arr_object, 0, this.n);
        }
        this.q = 0;
        this.n = 0;
        ++this.p;
    }

    @Override
    public final boolean containsKey(Object object0) {
        return this.i(object0) >= 0;
    }

    @Override
    public final boolean containsValue(Object object0) {
        return this.j(object0) >= 0;
    }

    public final void d(boolean z) {
        int v2;
        Object[] arr_object = this.j;
        int v1 = 0;
        for(int v = 0; true; ++v) {
            v2 = this.n;
            if(v >= v2) {
                break;
            }
            int[] arr_v = this.k;
            int v3 = arr_v[v];
            if(v3 >= 0) {
                this.i[v1] = this.i[v];
                if(arr_object != null) {
                    arr_object[v1] = arr_object[v];
                }
                if(z) {
                    arr_v[v1] = v3;
                    this.l[v3] = v1 + 1;
                }
                ++v1;
            }
        }
        B.o(this.i, v1, v2);
        if(arr_object != null) {
            B.o(arr_object, v1, this.n);
        }
        this.n = v1;
    }

    public final boolean e(Collection collection0) {
        i.e(collection0, "m");
        for(Object object0: collection0) {
            if(object0 != null) {
                try {
                    if(!this.f(((Map.Entry)object0))) {
                        return false;
                    }
                    continue;
                }
                catch(ClassCastException unused_ex) {
                }
            }
            return false;
        }
        return true;
    }

    @Override
    public final Set entrySet() {
        g g0 = this.t;
        if(g0 == null) {
            g0 = new g(this, 0);
            this.t = g0;
        }
        return g0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 == this || object0 instanceof Map && this.q == ((Map)object0).size() && this.e(((Map)object0).entrySet());
    }

    public final boolean f(Map.Entry map$Entry0) {
        i.e(map$Entry0, "entry");
        int v = this.i(map$Entry0.getKey());
        if(v < 0) {
            return false;
        }
        Object[] arr_object = this.j;
        i.b(arr_object);
        return i.a(arr_object[v], map$Entry0.getValue());
    }

    public final void g(int v) {
        Object[] arr_object3;
        Object[] arr_object = this.i;
        int v1 = this.n;
        int v2 = arr_object.length - v1;
        int v3 = v1 - this.q;
        int v4 = 1;
        if(v2 < v && v2 + v3 >= v && v3 >= arr_object.length / 4) {
            this.d(true);
            return;
        }
        int v5 = v1 + v;
        if(v5 < 0) {
            throw new OutOfMemoryError();
        }
        if(v5 > arr_object.length) {
            int v6 = arr_object.length + (arr_object.length >> 1) - v5 >= 0 ? arr_object.length + (arr_object.length >> 1) : v5;
            if(v6 - 0x7FFFFFF7 > 0) {
                v6 = v5 <= 0x7FFFFFF7 ? 0x7FFFFFF7 : 0x7FFFFFFF;
            }
            Object[] arr_object1 = Arrays.copyOf(arr_object, v6);
            i.d(arr_object1, "copyOf(...)");
            this.i = arr_object1;
            Object[] arr_object2 = this.j;
            if(arr_object2 == null) {
                arr_object3 = null;
            }
            else {
                arr_object3 = Arrays.copyOf(arr_object2, v6);
                i.d(arr_object3, "copyOf(...)");
            }
            this.j = arr_object3;
            int[] arr_v = Arrays.copyOf(this.k, v6);
            i.d(arr_v, "copyOf(...)");
            this.k = arr_v;
            if(v6 >= 1) {
                v4 = v6;
            }
            int v7 = Integer.highestOneBit(v4 * 3);
            if(v7 > this.l.length) {
                this.l(v7);
            }
        }
    }

    @Override
    public final Object get(Object object0) {
        int v = this.i(object0);
        if(v < 0) {
            return null;
        }
        Object[] arr_object = this.j;
        i.b(arr_object);
        return arr_object[v];
    }

    @Override
    public final int hashCode() {
        int v = 0;
        d d0 = new d(this, 0);
        while(d0.hasNext()) {
            int v1 = d0.i;
            f f0 = (f)d0.l;
            if(v1 >= f0.n) {
                throw new NoSuchElementException();
            }
            d0.i = v1 + 1;
            d0.j = v1;
            Object object0 = f0.i[v1];
            Object[] arr_object = f0.j;
            i.b(arr_object);
            Object object1 = arr_object[d0.j];
            d0.f();
            v += (object0 == null ? 0 : object0.hashCode()) ^ (object1 == null ? 0 : object1.hashCode());
        }
        return v;
    }

    public final int i(Object object0) {
        int v = this.k(object0);
        int v1 = this.m;
        while(true) {
            int v2 = this.l[v];
            if(v2 == 0) {
                return -1;
            }
            if(v2 > 0 && i.a(this.i[v2 - 1], object0)) {
                return v2 - 1;
            }
            --v1;
            if(v1 < 0) {
                return -1;
            }
            if(v == 0) {
                v = this.l.length - 1;
            }
            else {
                --v;
            }
        }
    }

    @Override
    public final boolean isEmpty() {
        return this.q == 0;
    }

    public final int j(Object object0) {
        int v = this.n;
    alab1:
        while(true) {
            do {
                --v;
                if(v < 0) {
                    break alab1;
                }
                if(this.k[v] < 0) {
                    continue alab1;
                }
                Object[] arr_object = this.j;
                i.b(arr_object);
            }
            while(!i.a(arr_object[v], object0));
            return v;
        }
        return -1;
    }

    public final int k(Object object0) {
        return object0 == null ? 0 : object0.hashCode() * -1640531527 >>> this.o;
    }

    @Override
    public final Set keySet() {
        g g0 = this.r;
        if(g0 == null) {
            g0 = new g(this, 1);
            this.r = g0;
        }
        return g0;
    }

    public final void l(int v) {
        ++this.p;
        int v1 = 0;
        if(this.n > this.q) {
            this.d(false);
        }
        this.l = new int[v];
        this.o = Integer.numberOfLeadingZeros(v) + 1;
        while(v1 < this.n) {
            int v2 = this.k(this.i[v1]);
            int v3 = this.m;
        label_9:
            int[] arr_v = this.l;
            if(arr_v[v2] == 0) {
                arr_v[v2] = v1 + 1;
                this.k[v1] = v2;
                ++v1;
                continue;
            }
            --v3;
            if(v3 < 0) {
                throw new IllegalStateException("This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?");
            }
            if(v2 == 0) {
                v2 = arr_v.length - 1;
            }
            else {
                --v2;
            }
            goto label_9;
        }
    }

    public final void m(int v) {
        Object[] arr_object = this.i;
        i.e(arr_object, "<this>");
        arr_object[v] = null;
        Object[] arr_object1 = this.j;
        if(arr_object1 != null) {
            arr_object1[v] = null;
        }
        int v1 = this.k[v];
        int v2 = this.m * 2;
        int v3 = this.l.length / 2;
        if(v2 > v3) {
            v2 = v3;
        }
        int v4 = v2;
        int v5 = 0;
        int v6 = v1;
        while(true) {
            v1 = v1 == 0 ? this.l.length - 1 : v1 - 1;
            ++v5;
            if(v5 > this.m) {
                this.l[v6] = 0;
                break;
            }
            int[] arr_v = this.l;
            int v7 = arr_v[v1];
            if(v7 == 0) {
                arr_v[v6] = 0;
                break;
            }
            if(v7 < 0) {
                arr_v[v6] = -1;
                v6 = v1;
                v5 = 0;
            }
            else {
                int[] arr_v1 = this.l;
                if((this.k(this.i[v7 - 1]) - v1 & arr_v1.length - 1) >= v5) {
                    arr_v1[v6] = v7;
                    this.k[v7 - 1] = v6;
                    v6 = v1;
                    v5 = 0;
                }
            }
            --v4;
            if(v4 < 0) {
                this.l[v6] = -1;
                break;
            }
        }
        this.k[v] = -1;
        --this.q;
        ++this.p;
    }

    @Override
    public final Object put(Object object0, Object object1) {
        this.b();
        int v = this.a(object0);
        Object[] arr_object = this.j;
        if(arr_object == null) {
            int v1 = this.i.length;
            if(v1 < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            arr_object = new Object[v1];
            this.j = arr_object;
        }
        if(v < 0) {
            Object object2 = arr_object[-v - 1];
            arr_object[-v - 1] = object1;
            return object2;
        }
        arr_object[v] = object1;
        return null;
    }

    @Override
    public final void putAll(Map map0) {
        i.e(map0, "from");
        this.b();
        Set set0 = map0.entrySet();
        if(!set0.isEmpty()) {
            this.g(set0.size());
            for(Object object0: set0) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                int v = this.a(map$Entry0.getKey());
                Object[] arr_object = this.j;
                if(arr_object == null) {
                    int v1 = this.i.length;
                    if(v1 < 0) {
                        throw new IllegalArgumentException("capacity must be non-negative.");
                    }
                    arr_object = new Object[v1];
                    this.j = arr_object;
                }
                if(v >= 0) {
                    arr_object[v] = map$Entry0.getValue();
                }
                else {
                    Object object1 = arr_object[-v - 1];
                    if(!i.a(map$Entry0.getValue(), object1)) {
                        arr_object[-v - 1] = map$Entry0.getValue();
                    }
                }
            }
        }
    }

    @Override
    public final Object remove(Object object0) {
        this.b();
        int v = this.i(object0);
        if(v < 0) {
            return null;
        }
        Object[] arr_object = this.j;
        i.b(arr_object);
        Object object1 = arr_object[v];
        this.m(v);
        return object1;
    }

    @Override
    public final int size() {
        return this.q;
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(this.q * 3 + 2);
        stringBuilder0.append("{");
        d d0 = new d(this, 0);
        for(int v = 0; d0.hasNext(); ++v) {
            if(v > 0) {
                stringBuilder0.append(", ");
            }
            int v1 = d0.i;
            f f0 = (f)d0.l;
            if(v1 >= f0.n) {
                throw new NoSuchElementException();
            }
            d0.i = v1 + 1;
            d0.j = v1;
            Object object0 = f0.i[v1];
            if(object0 == f0) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object0);
            }
            stringBuilder0.append('=');
            Object[] arr_object = f0.j;
            i.b(arr_object);
            Object object1 = arr_object[d0.j];
            if(object1 == f0) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object1);
            }
            d0.f();
        }
        stringBuilder0.append("}");
        String s = stringBuilder0.toString();
        i.d(s, "toString(...)");
        return s;
    }

    @Override
    public final Collection values() {
        h h0 = this.s;
        if(h0 == null) {
            h0 = new h(this);
            this.s = h0;
        }
        return h0;
    }
}

