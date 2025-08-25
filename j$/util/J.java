package j$.util;

import j..util.concurrent.t;
import j..util.concurrent.u;
import j..util.concurrent.v;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Set;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.Function;

final class j implements Map, Serializable, java.util.Map {
    private final java.util.Map a;
    final Object b;
    private transient Set c;
    private transient Set d;
    private transient Collection e;
    private static final long serialVersionUID = 0x1B73F9094B4B397BL;

    j(java.util.Map map0) {
        this.a = (java.util.Map)Objects.requireNonNull(map0);
        this.b = this;
    }

    @Override
    public final void clear() {
        synchronized(this.b) {
            this.a.clear();
        }
    }

    @Override  // j$.util.Map
    public final Object compute(Object object0, BiFunction biFunction0) {
        Object object4;
        Object object3;
        Object object2;
        synchronized(this.b) {
            java.util.Map map0 = this.a;
            if(map0 instanceof Map) {
                object2 = ((Map)map0).compute(object0, biFunction0);
            }
            else if(map0 instanceof ConcurrentMap) {
            alab1:
                do {
                    do {
                        object3 = ((ConcurrentMap)map0).get(object0);
                    label_9:
                        object4 = biFunction0.apply(object0, object3);
                        if(object4 == null) {
                            continue alab1;
                        }
                        if(object3 == null) {
                            goto label_14;
                        }
                    }
                    while(!((ConcurrentMap)map0).replace(object0, object3, object4));
                    return object4;
                label_14:
                    object3 = ((ConcurrentMap)map0).putIfAbsent(object0, object4);
                    if(object3 != null) {
                        goto label_9;
                    }
                    return object4;
                }
                while(object3 != null && !((ConcurrentMap)map0).remove(object0, object3));
                object2 = null;
            }
            else {
                object2 = Map.-CC.$default$compute(map0, object0, biFunction0);
            }
            return object2;
        }
    }

    @Override  // j$.util.Map
    public final Object computeIfAbsent(Object object0, Function function0) {
        synchronized(this.b) {
        }
        return Map.-EL.computeIfAbsent(this.a, object0, function0);
    }

    @Override  // j$.util.Map
    public final Object computeIfPresent(Object object0, BiFunction biFunction0) {
        Object object4;
        Object object2;
        synchronized(this.b) {
            java.util.Map map0 = this.a;
            if(map0 instanceof Map) {
                object2 = ((Map)map0).computeIfPresent(object0, biFunction0);
            }
            else if(map0 instanceof ConcurrentMap) {
                object2 = null;
                Objects.requireNonNull(biFunction0);
            alab1:
                do {
                    do {
                        Object object3 = ((ConcurrentMap)map0).get(object0);
                        if(object3 == null) {
                            return object2;
                        }
                        object4 = biFunction0.apply(object0, object3);
                        if(object4 != null) {
                            continue alab1;
                        }
                    }
                    while(!((ConcurrentMap)map0).remove(object0, object3));
                    break;
                }
                while(!((ConcurrentMap)map0).replace(object0, object3, object4));
                object2 = object4;
            }
            else {
                object2 = Map.-CC.$default$computeIfPresent(map0, object0, biFunction0);
            }
            return object2;
        }
    }

    @Override
    public final boolean containsKey(Object object0) {
        synchronized(this.b) {
        }
        return this.a.containsKey(object0);
    }

    @Override
    public final boolean containsValue(Object object0) {
        synchronized(this.b) {
        }
        return this.a.containsValue(object0);
    }

    @Override
    public final Set entrySet() {
        synchronized(this.b) {
            if(this.d == null) {
                this.d = new k(this.a.entrySet(), this.b);  // 初始化器: Lj$/util/i;-><init>(Ljava/util/Collection;Ljava/lang/Object;)V
            }
            return this.d;
        }
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Object object1 = this.b;
        return this.a.equals(object0);
    }

    @Override  // j$.util.Map
    public final void forEach(BiConsumer biConsumer0) {
        synchronized(this.b) {
            Map.-EL.a(this.a, biConsumer0);
        }
    }

    @Override
    public final Object get(Object object0) {
        synchronized(this.b) {
        }
        return this.a.get(object0);
    }

    @Override  // j$.util.Map
    public final Object getOrDefault(Object object0, Object object1) {
        synchronized(this.b) {
        }
        return Map.-EL.getOrDefault(this.a, object0, object1);
    }

    @Override
    public final int hashCode() {
        synchronized(this.b) {
        }
        return this.a.hashCode();
    }

    @Override
    public final boolean isEmpty() {
        synchronized(this.b) {
        }
        return this.a.isEmpty();
    }

    @Override
    public final Set keySet() {
        synchronized(this.b) {
            if(this.c == null) {
                this.c = new k(this.a.keySet(), this.b);  // 初始化器: Lj$/util/i;-><init>(Ljava/util/Collection;Ljava/lang/Object;)V
            }
            return this.c;
        }
    }

    @Override  // j$.util.Map
    public final Object merge(Object object0, Object object1, BiFunction biFunction0) {
        Object object4;
        Object object3;
        synchronized(this.b) {
            java.util.Map map0 = this.a;
            if(map0 instanceof Map) {
                object1 = ((Map)map0).merge(object0, object1, biFunction0);
            }
            else if(map0 instanceof ConcurrentMap) {
                Objects.requireNonNull(biFunction0);
                Objects.requireNonNull(object1);
            alab1:
                do {
                    do {
                        object3 = ((ConcurrentMap)map0).get(object0);
                    label_11:
                        if(object3 == null) {
                            goto label_20;
                        }
                        object4 = biFunction0.apply(object3, object1);
                        if(object4 == null) {
                            continue alab1;
                        }
                    }
                    while(!((ConcurrentMap)map0).replace(object0, object3, object4));
                    return object4;
                }
                while(!((ConcurrentMap)map0).remove(object0, object3));
                return null;
            label_20:
                object3 = ((ConcurrentMap)map0).putIfAbsent(object0, object1);
                if(object3 != null) {
                    goto label_11;
                }
            }
            else {
                object1 = Map.-CC.$default$merge(map0, object0, object1, biFunction0);
            }
            return object1;
        }
    }

    @Override
    public final Object put(Object object0, Object object1) {
        synchronized(this.b) {
        }
        return this.a.put(object0, object1);
    }

    @Override
    public final void putAll(java.util.Map map0) {
        synchronized(this.b) {
            this.a.putAll(map0);
        }
    }

    @Override  // j$.util.Map
    public final Object putIfAbsent(Object object0, Object object1) {
        synchronized(this.b) {
        }
        return Map.-EL.b(this.a, object0, object1);
    }

    @Override
    public final Object remove(Object object0) {
        synchronized(this.b) {
        }
        return this.a.remove(object0);
    }

    @Override  // j$.util.Map
    public final boolean remove(Object object0, Object object1) {
        boolean z;
        synchronized(this.b) {
            java.util.Map map0 = this.a;
            if(map0 instanceof Map) {
                z = ((Map)map0).remove(object0, object1);
            }
            else {
                Object object3 = map0.get(object0);
                if(!Objects.equals(object3, object1) || object3 == null && !map0.containsKey(object0)) {
                    z = false;
                }
                else {
                    map0.remove(object0);
                    z = true;
                }
            }
            return z;
        }
    }

    @Override  // j$.util.Map
    public final Object replace(Object object0, Object object1) {
        Object object3;
        synchronized(this.b) {
            java.util.Map map0 = this.a;
            if(map0 instanceof Map) {
                object3 = ((Map)map0).replace(object0, object1);
            }
            else {
                object3 = map0.get(object0) != null || map0.containsKey(object0) ? map0.put(object0, object1) : null;
            }
            return object3;
        }
    }

    @Override  // j$.util.Map
    public final boolean replace(Object object0, Object object1, Object object2) {
        boolean z;
        synchronized(this.b) {
            java.util.Map map0 = this.a;
            if(map0 instanceof Map) {
                z = ((Map)map0).replace(object0, object1, object2);
            }
            else {
                Object object4 = map0.get(object0);
                if(!Objects.equals(object4, object1) || object4 == null && !map0.containsKey(object0)) {
                    z = false;
                }
                else {
                    map0.put(object0, object2);
                    z = true;
                }
            }
            return z;
        }
    }

    @Override  // j$.util.Map
    public final void replaceAll(BiFunction biFunction0) {
        synchronized(this.b) {
            java.util.Map map0 = this.a;
            if(map0 instanceof Map) {
                ((Map)map0).replaceAll(biFunction0);
            }
            else if(map0 instanceof ConcurrentMap) {
                Objects.requireNonNull(biFunction0);
                t t0 = new t(0, ((ConcurrentMap)map0), biFunction0);
                if(((ConcurrentMap)map0) instanceof v) {
                    ((v)(((ConcurrentMap)map0))).forEach(t0);
                }
                else {
                    u.a(((ConcurrentMap)map0), t0);
                }
            }
            else {
                Map.-CC.$default$replaceAll(map0, biFunction0);
            }
        }
    }

    @Override
    public final int size() {
        synchronized(this.b) {
        }
        return this.a.size();
    }

    @Override
    public final String toString() {
        synchronized(this.b) {
        }
        return this.a.toString();
    }

    @Override
    public final Collection values() {
        synchronized(this.b) {
            if(this.e == null) {
                this.e = new i(this.a.values(), this.b);
            }
            return this.e;
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream0) {
        synchronized(this.b) {
            objectOutputStream0.defaultWriteObject();
        }
    }
}

