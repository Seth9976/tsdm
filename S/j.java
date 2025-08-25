package s;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import t.a;
import z1.i;

public class j {
    public int[] i;
    public Object[] j;
    public int k;

    public j(int v) {
        this.i = v == 0 ? a.a : new int[v];
        this.j = v == 0 ? a.b : new Object[v << 1];
    }

    public final int a(Object object0) {
        int v = this.k * 2;
        Object[] arr_object = this.j;
        if(object0 == null) {
            for(int v1 = 1; v1 < v; v1 += 2) {
                if(arr_object[v1] == null) {
                    return v1 >> 1;
                }
            }
            return -1;
        }
        for(int v2 = 1; v2 < v; v2 += 2) {
            if(object0.equals(arr_object[v2])) {
                return v2 >> 1;
            }
        }
        return -1;
    }

    public final int b(int v, Object object0) {
        int v1 = this.k;
        if(v1 == 0) {
            return -1;
        }
        int v2 = a.a(v1, v, this.i);
        if(v2 < 0 || i.a(object0, this.j[v2 << 1])) {
            return v2;
        }
        int v3;
        for(v3 = v2 + 1; v3 < v1 && this.i[v3] == v; ++v3) {
            if(i.a(object0, this.j[v3 << 1])) {
                return v3;
            }
        }
        for(int v4 = v2 - 1; v4 >= 0 && this.i[v4] == v; --v4) {
            if(i.a(object0, this.j[v4 << 1])) {
                return v4;
            }
        }
        return ~v3;
    }

    public final int c(Object object0) {
        return object0 == null ? this.d() : this.b(object0.hashCode(), object0);
    }

    public final void clear() {
        if(this.k > 0) {
            this.i = a.a;
            this.j = a.b;
            this.k = 0;
        }
        if(this.k > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object object0) {
        return this.c(object0) >= 0;
    }

    public boolean containsValue(Object object0) {
        return this.a(object0) >= 0;
    }

    public final int d() {
        int v = this.k;
        if(v == 0) {
            return -1;
        }
        int v1 = a.a(v, 0, this.i);
        if(v1 < 0 || this.j[v1 << 1] == null) {
            return v1;
        }
        int v2;
        for(v2 = v1 + 1; v2 < v && this.i[v2] == 0; ++v2) {
            if(this.j[v2 << 1] == null) {
                return v2;
            }
        }
        for(int v3 = v1 - 1; v3 >= 0 && this.i[v3] == 0; --v3) {
            if(this.j[v3 << 1] == null) {
                return v3;
            }
        }
        return ~v2;
    }

    public final Object e(int v) {
        if(v < 0 || v >= this.k) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v).toString());
        }
        return this.j[v << 1];
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        try {
            if(object0 instanceof j) {
                int v = this.k;
                if(v != ((j)object0).k) {
                    return false;
                }
                for(int v1 = 0; v1 < v; ++v1) {
                    Object object1 = this.e(v1);
                    Object object2 = this.h(v1);
                    Object object3 = ((j)object0).get(object1);
                    if(object2 == null) {
                        if(object3 != null || !((j)object0).containsKey(object1)) {
                            return false;
                        }
                    }
                    else if(!object2.equals(object3)) {
                        return false;
                    }
                }
                return true;
            }
            if(!(object0 instanceof Map) || this.k != ((Map)object0).size()) {
                return false;
            }
            int v2 = this.k;
            for(int v3 = 0; v3 < v2; ++v3) {
                Object object4 = this.e(v3);
                Object object5 = this.h(v3);
                Object object6 = ((Map)object0).get(object4);
                if(object5 == null) {
                    if(object6 != null || !((Map)object0).containsKey(object4)) {
                        return false;
                    }
                }
                else if(!object5.equals(object6)) {
                    return false;
                }
            }
            return true;
        }
        catch(NullPointerException | ClassCastException unused_ex) {
        }
        return false;
    }

    public final Object f(int v) {
        if(v >= 0) {
            int v1 = this.k;
            if(v < v1) {
                Object[] arr_object = this.j;
                Object object0 = arr_object[(v << 1) + 1];
                if(v1 <= 1) {
                    this.clear();
                    return object0;
                }
                int[] arr_v = this.i;
                int v2 = 8;
                if(arr_v.length <= 8 || v1 >= arr_v.length / 3) {
                    if(v < v1 - 1) {
                        n1.i.B(v, v + 1, v1, arr_v, arr_v);
                        n1.i.C(this.j, this.j, v << 1, v + 1 << 1, v1 << 1);
                    }
                    Object[] arr_object2 = this.j;
                    int v3 = v1 - 1 << 1;
                    arr_object2[v3] = null;
                    arr_object2[v3 + 1] = null;
                }
                else {
                    if(v1 > 8) {
                        v2 = v1 + (v1 >> 1);
                    }
                    int[] arr_v1 = Arrays.copyOf(arr_v, v2);
                    i.d(arr_v1, "copyOf(this, newSize)");
                    this.i = arr_v1;
                    Object[] arr_object1 = Arrays.copyOf(this.j, v2 << 1);
                    i.d(arr_object1, "copyOf(this, newSize)");
                    this.j = arr_object1;
                    if(v1 != this.k) {
                        throw new ConcurrentModificationException();
                    }
                    if(v > 0) {
                        n1.i.B(0, 0, v, arr_v, this.i);
                        n1.i.C(arr_object, this.j, 0, 0, v << 1);
                    }
                    if(v < v1 - 1) {
                        n1.i.B(v, v + 1, v1, arr_v, this.i);
                        n1.i.C(arr_object, this.j, v << 1, v + 1 << 1, v1 << 1);
                    }
                }
                if(v1 != this.k) {
                    throw new ConcurrentModificationException();
                }
                this.k = v1 - 1;
                return object0;
            }
        }
        throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v).toString());
    }

    public final Object g(int v, Object object0) {
        if(v < 0 || v >= this.k) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v).toString());
        }
        int v1 = (v << 1) + 1;
        Object[] arr_object = this.j;
        Object object1 = arr_object[v1];
        arr_object[v1] = object0;
        return object1;
    }

    public Object get(Object object0) {
        int v = this.c(object0);
        return v < 0 ? null : this.j[(v << 1) + 1];
    }

    public final Object getOrDefault(Object object0, Object object1) {
        int v = this.c(object0);
        return v < 0 ? object1 : this.j[(v << 1) + 1];
    }

    public final Object h(int v) {
        if(v < 0 || v >= this.k) {
            throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v).toString());
        }
        return this.j[(v << 1) + 1];
    }

    @Override
    public final int hashCode() {
        int[] arr_v = this.i;
        Object[] arr_object = this.j;
        int v = this.k;
        int v2 = 0;
        int v3 = 0;
        for(int v1 = 1; v2 < v; v1 += 2) {
            Object object0 = arr_object[v1];
            v3 += (object0 == null ? 0 : object0.hashCode()) ^ arr_v[v2];
            ++v2;
        }
        return v3;
    }

    public final boolean isEmpty() {
        return this.k <= 0;
    }

    public final Object put(Object object0, Object object1) {
        int v = this.k;
        int v1 = object0 == null ? 0 : object0.hashCode();
        int v2 = object0 == null ? this.d() : this.b(v1, object0);
        if(v2 >= 0) {
            int v3 = (v2 << 1) + 1;
            Object[] arr_object = this.j;
            Object object2 = arr_object[v3];
            arr_object[v3] = object1;
            return object2;
        }
        int v4 = 8;
        int[] arr_v = this.i;
        if(v >= arr_v.length) {
            if(v >= 8) {
                v4 = (v >> 1) + v;
            }
            else if(v < 4) {
                v4 = 4;
            }
            int[] arr_v1 = Arrays.copyOf(arr_v, v4);
            i.d(arr_v1, "copyOf(this, newSize)");
            this.i = arr_v1;
            Object[] arr_object1 = Arrays.copyOf(this.j, v4 << 1);
            i.d(arr_object1, "copyOf(this, newSize)");
            this.j = arr_object1;
            if(v != this.k) {
                throw new ConcurrentModificationException();
            }
        }
        if(~v2 < v) {
            n1.i.B(-v2, ~v2, v, this.i, this.i);
            n1.i.C(this.j, this.j, -v2 << 1, ~v2 << 1, this.k << 1);
        }
        int v5 = this.k;
        if(v == v5) {
            int[] arr_v2 = this.i;
            if(~v2 < arr_v2.length) {
                arr_v2[~v2] = v1;
                Object[] arr_object2 = this.j;
                arr_object2[~v2 << 1] = object0;
                arr_object2[(~v2 << 1) + 1] = object1;
                this.k = v5 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object object0, Object object1) {
        Object object2 = this.get(object0);
        return object2 == null ? this.put(object0, object1) : object2;
    }

    public Object remove(Object object0) {
        int v = this.c(object0);
        return v < 0 ? null : this.f(v);
    }

    public final boolean remove(Object object0, Object object1) {
        int v = this.c(object0);
        if(v >= 0 && i.a(object1, this.h(v))) {
            this.f(v);
            return true;
        }
        return false;
    }

    public final Object replace(Object object0, Object object1) {
        int v = this.c(object0);
        return v < 0 ? null : this.g(v, object1);
    }

    public final boolean replace(Object object0, Object object1, Object object2) {
        int v = this.c(object0);
        if(v >= 0 && i.a(object1, this.h(v))) {
            this.g(v, object2);
            return true;
        }
        return false;
    }

    public final int size() {
        return this.k;
    }

    @Override
    public final String toString() {
        if(this.isEmpty()) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(this.k * 28);
        stringBuilder0.append('{');
        int v = this.k;
        for(int v1 = 0; v1 < v; ++v1) {
            if(v1 > 0) {
                stringBuilder0.append(", ");
            }
            Object object0 = this.e(v1);
            if(object0 == stringBuilder0) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object0);
            }
            stringBuilder0.append('=');
            Object object1 = this.h(v1);
            if(object1 == stringBuilder0) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object1);
            }
        }
        stringBuilder0.append('}');
        String s = stringBuilder0.toString();
        i.d(s, "StringBuilder(capacity).…builderAction).toString()");
        return s;
    }
}

