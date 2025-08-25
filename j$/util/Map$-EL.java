package j$.util;

import j..util.concurrent.u;
import java.util.Map;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;
import java.util.function.Function;

public final class Map.-EL {
    public static void a(Map map0, BiConsumer biConsumer0) {
        if(map0 instanceof j..util.Map) {
            ((j..util.Map)map0).forEach(biConsumer0);
            return;
        }
        if(map0 instanceof ConcurrentMap) {
            u.a(((ConcurrentMap)map0), biConsumer0);
            return;
        }
        Map.-CC.$default$forEach(map0, biConsumer0);
    }

    public static Object b(Map map0, Object object0, Object object1) {
        if(map0 instanceof j..util.Map) {
            return ((j..util.Map)map0).putIfAbsent(object0, object1);
        }
        Object object2 = map0.get(object0);
        return object2 == null ? map0.put(object0, object1) : object2;
    }

    public static Object computeIfAbsent(Map map0, Object object0, Function function0) {
        if(map0 instanceof j..util.Map) {
            return ((j..util.Map)map0).computeIfAbsent(object0, function0);
        }
        if(map0 instanceof ConcurrentMap) {
            Objects.requireNonNull(function0);
            Object object1 = ((ConcurrentMap)map0).get(object0);
            if(object1 == null) {
                Object object2 = function0.apply(object0);
                if(object2 != null) {
                    Object object3 = ((ConcurrentMap)map0).putIfAbsent(object0, object2);
                    return object3 == null ? object2 : object3;
                }
            }
            return object1;
        }
        return Map.-CC.$default$computeIfAbsent(map0, object0, function0);
    }

    public static Object getOrDefault(Map map0, Object object0, Object object1) {
        if(map0 instanceof j..util.Map) {
            return ((j..util.Map)map0).getOrDefault(object0, object1);
        }
        if(map0 instanceof ConcurrentMap) {
            Object object2 = ((ConcurrentMap)map0).get(object0);
            return object2 == null ? object1 : object2;
        }
        Object object3 = map0.get(object0);
        return object3 != null || map0.containsKey(object0) ? object3 : object1;
    }
}

