package s;

import A1.a;
import A1.b;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import n1.i;

public final class f implements a, b, Collection, Set {
    public int[] i;
    public Object[] j;
    public int k;

    public f(int v) {
        this.i = t.a.a;
        this.j = t.a.b;
        if(v > 0) {
            h.a(this, v);
        }
    }

    @Override
    public final boolean add(Object object0) {
        int v2;
        int v1;
        int v = this.k;
        if(object0 == null) {
            v1 = h.b(this, null, 0);
            v2 = 0;
        }
        else {
            int v3 = object0.hashCode();
            v2 = v3;
            v1 = h.b(this, object0, v3);
        }
        if(v1 >= 0) {
            return false;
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
            Object[] arr_object = this.j;
            h.a(this, v4);
            if(v != this.k) {
                throw new ConcurrentModificationException();
            }
            int[] arr_v1 = this.i;
            if(arr_v1.length != 0) {
                i.B(0, 0, arr_v.length, arr_v, arr_v1);
                i.D(arr_object, this.j, 0, arr_object.length, 6);
            }
        }
        if(~v1 < v) {
            i.B(-v1, ~v1, v, this.i, this.i);
            i.C(this.j, this.j, -v1, ~v1, v);
        }
        int v5 = this.k;
        if(v == v5) {
            int[] arr_v2 = this.i;
            if(~v1 < arr_v2.length) {
                arr_v2[~v1] = v2;
                this.j[~v1] = object0;
                this.k = v5 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override
    public final boolean addAll(Collection collection0) {
        z1.i.e(collection0, "elements");
        int v = collection0.size() + this.k;
        int v1 = this.k;
        int[] arr_v = this.i;
        boolean z = false;
        if(arr_v.length < v) {
            Object[] arr_object = this.j;
            h.a(this, v);
            int v2 = this.k;
            if(v2 > 0) {
                i.B(0, 0, v2, arr_v, this.i);
                i.D(arr_object, this.j, 0, this.k, 6);
            }
        }
        if(this.k != v1) {
            throw new ConcurrentModificationException();
        }
        for(Object object0: collection0) {
            z |= this.add(object0);
        }
        return z;
    }

    @Override
    public final void clear() {
        if(this.k != 0) {
            this.i = t.a.a;
            this.j = t.a.b;
            this.k = 0;
        }
        if(this.k != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public final boolean contains(Object object0) {
        return (object0 == null ? h.b(this, null, 0) : h.b(this, object0, object0.hashCode())) >= 0;
    }

    @Override
    public final boolean containsAll(Collection collection0) {
        z1.i.e(collection0, "elements");
        for(Object object0: collection0) {
            if(!this.contains(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public final Object d(int v) {
        int v1 = this.k;
        Object[] arr_object = this.j;
        Object object0 = arr_object[v];
        if(v1 <= 1) {
            this.clear();
            return object0;
        }
        int[] arr_v = this.i;
        int v2 = 8;
        if(arr_v.length <= 8 || v1 >= arr_v.length / 3) {
            if(v < v1 - 1) {
                i.B(v, v + 1, v1, arr_v, arr_v);
                i.C(this.j, this.j, v, v + 1, v1);
            }
            this.j[v1 - 1] = null;
        }
        else {
            if(v1 > 8) {
                v2 = v1 + (v1 >> 1);
            }
            h.a(this, v2);
            if(v > 0) {
                i.B(0, 0, v, arr_v, this.i);
                i.D(arr_object, this.j, 0, v, 6);
            }
            if(v < v1 - 1) {
                i.B(v, v + 1, v1, arr_v, this.i);
                i.C(arr_object, this.j, v, v + 1, v1);
            }
        }
        if(v1 != this.k) {
            throw new ConcurrentModificationException();
        }
        this.k = v1 - 1;
        return object0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof Set) || this.k != ((Set)object0).size()) {
            return false;
        }
        try {
            int v = this.k;
            for(int v1 = 0; true; ++v1) {
                if(v1 >= v) {
                    return true;
                }
                if(!((Set)object0).contains(this.j[v1])) {
                    break;
                }
            }
        }
        catch(NullPointerException | ClassCastException unused_ex) {
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int[] arr_v = this.i;
        int v = this.k;
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += arr_v[v1];
        }
        return v2;
    }

    @Override
    public final boolean isEmpty() {
        return this.k <= 0;
    }

    @Override
    public final Iterator iterator() {
        return new s.a(this);
    }

    @Override
    public final boolean remove(Object object0) {
        int v = object0 == null ? h.b(this, null, 0) : h.b(this, object0, object0.hashCode());
        if(v >= 0) {
            this.d(v);
            return true;
        }
        return false;
    }

    @Override
    public final boolean removeAll(Collection collection0) {
        z1.i.e(collection0, "elements");
        boolean z = false;
        for(Object object0: collection0) {
            z |= this.remove(object0);
        }
        return z;
    }

    @Override
    public final boolean retainAll(Collection collection0) {
        z1.i.e(collection0, "elements");
        int v = this.k - 1;
        boolean z = false;
        while(-1 < v) {
            if(!collection0.contains(this.j[v])) {
                this.d(v);
                z = true;
            }
            --v;
        }
        return z;
    }

    @Override
    public final int size() {
        return this.k;
    }

    @Override
    public final Object[] toArray() {
        return i.E(this.j, 0, this.k);
    }

    @Override
    public final Object[] toArray(Object[] arr_object) {
        z1.i.e(arr_object, "array");
        int v = this.k;
        if(arr_object.length < v) {
            arr_object = (Object[])Array.newInstance(arr_object.getClass().getComponentType(), v);
        }
        else if(arr_object.length > v) {
            arr_object[v] = null;
        }
        i.C(this.j, arr_object, 0, 0, this.k);
        return arr_object;
    }

    @Override
    public final String toString() {
        if(this.isEmpty()) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(this.k * 14);
        stringBuilder0.append('{');
        int v = this.k;
        for(int v1 = 0; v1 < v; ++v1) {
            if(v1 > 0) {
                stringBuilder0.append(", ");
            }
            Object object0 = this.j[v1];
            if(object0 == this) {
                stringBuilder0.append("(this Set)");
            }
            else {
                stringBuilder0.append(object0);
            }
        }
        stringBuilder0.append('}');
        String s = stringBuilder0.toString();
        z1.i.d(s, "StringBuilder(capacity).…builderAction).toString()");
        return s;
    }
}

