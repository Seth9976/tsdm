package j$.util;

import j..util.stream.Stream;
import j..util.stream.x0;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;
import java.util.function.Consumer;

final class s extends v {
    private static final long serialVersionUID = 0x6D0066A59F08EAB5L;

    @Override  // j$.util.m
    public final boolean contains(Object object0) {
        if(!(object0 instanceof Map.Entry)) {
            return false;
        }
        q q0 = new q(((Map.Entry)object0));
        return this.a.contains(q0);
    }

    @Override  // j$.util.m
    public final boolean containsAll(Collection collection0) {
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

    @Override  // j$.util.v
    public final boolean equals(Object object0) {
        if(object0 == this) {
            return true;
        }
        if(!(object0 instanceof Set)) {
            return false;
        }
        return ((Set)object0).size() == this.a.size() ? this.containsAll(((Set)object0)) : false;
    }

    @Override  // j$.util.m
    public final void forEach(Consumer consumer0) {
        Objects.requireNonNull(consumer0);
        p p0 = new p(consumer0);
        Collection.-EL.a(this.a, p0);
    }

    @Override  // j$.util.m
    public final Iterator iterator() {
        return new l(this);
    }

    @Override  // j$.util.m
    public final Stream parallelStream() {
        return x0.f0(this.spliterator(), true);
    }

    @Override  // j$.util.m
    public final Spliterator spliterator() {
        return new r(Collection.-EL.c(this.a));
    }

    @Override  // j$.util.m
    public final Stream stream() {
        return x0.f0(this.spliterator(), false);
    }

    @Override  // j$.util.m
    public final Object[] toArray() {
        Object[] arr_object = this.a.toArray();
        for(int v = 0; v < arr_object.length; ++v) {
            arr_object[v] = new q(((Map.Entry)arr_object[v]));
        }
        return arr_object;
    }

    @Override  // j$.util.m
    public final Object[] toArray(Object[] arr_object) {
        Object[] arr_object1 = arr_object.length == 0 ? arr_object : Arrays.copyOf(arr_object, 0);
        Object[] arr_object2 = this.a.toArray(arr_object1);
        for(int v = 0; v < arr_object2.length; ++v) {
            arr_object2[v] = new q(((Map.Entry)arr_object2[v]));
        }
        if(arr_object2.length > arr_object.length) {
            return arr_object2;
        }
        System.arraycopy(arr_object2, 0, arr_object, 0, arr_object2.length);
        if(arr_object.length > arr_object2.length) {
            arr_object[arr_object2.length] = null;
        }
        return arr_object;
    }
}

