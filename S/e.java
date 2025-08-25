package s;

import androidx.datastore.preferences.protobuf.b0;
import j..util.Map.-CC;
import j..util.Map;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;
import z1.i;

public final class e extends j implements Map, java.util.Map {
    public b0 l;
    public b m;
    public d n;

    @Override  // j$.util.Map
    public final Object compute(Object object0, BiFunction biFunction0) {
        return Map.-CC.$default$compute(this, object0, biFunction0);
    }

    @Override  // j$.util.Map
    public final Object computeIfAbsent(Object object0, Function function0) {
        return Map.-CC.$default$computeIfAbsent(this, object0, function0);
    }

    @Override  // j$.util.Map
    public final Object computeIfPresent(Object object0, BiFunction biFunction0) {
        return Map.-CC.$default$computeIfPresent(this, object0, biFunction0);
    }

    @Override
    public final Set entrySet() {
        b0 b00 = this.l;
        if(b00 == null) {
            b00 = new b0(this, 2);
            this.l = b00;
        }
        return b00;
    }

    @Override  // j$.util.Map
    public final void forEach(BiConsumer biConsumer0) {
        Map.-CC.$default$forEach(this, biConsumer0);
    }

    public final boolean i(Collection collection0) {
        for(Object object0: collection0) {
            if(!super.containsKey(object0)) {
                return false;
            }
            if(false) {
                break;
            }
        }
        return true;
    }

    public final boolean j(Collection collection0) {
        int v = this.k;
        for(Object object0: collection0) {
            super.remove(object0);
        }
        return v != this.k;
    }

    @Override
    public final Set keySet() {
        b b0 = this.m;
        if(b0 == null) {
            b0 = new b(this);
            this.m = b0;
        }
        return b0;
    }

    @Override  // j$.util.Map
    public final Object merge(Object object0, Object object1, BiFunction biFunction0) {
        return Map.-CC.$default$merge(this, object0, object1, biFunction0);
    }

    @Override
    public final void putAll(java.util.Map map0) {
        int v = map0.size() + this.k;
        int v1 = this.k;
        int[] arr_v = this.i;
        if(arr_v.length < v) {
            int[] arr_v1 = Arrays.copyOf(arr_v, v);
            i.d(arr_v1, "copyOf(this, newSize)");
            this.i = arr_v1;
            Object[] arr_object = Arrays.copyOf(this.j, v * 2);
            i.d(arr_object, "copyOf(this, newSize)");
            this.j = arr_object;
        }
        if(this.k != v1) {
            throw new ConcurrentModificationException();
        }
        for(Object object0: map0.entrySet()) {
            this.put(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
    }

    @Override  // j$.util.Map
    public final void replaceAll(BiFunction biFunction0) {
        Map.-CC.$default$replaceAll(this, biFunction0);
    }

    @Override
    public final Collection values() {
        d d0 = this.n;
        if(d0 == null) {
            d0 = new d(this);
            this.n = d0;
        }
        return d0;
    }
}

