package j$.util.concurrent;

import j..util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentMap;
import java.util.function.BiConsumer;

public abstract class u {
    public static void a(ConcurrentMap concurrentMap0, BiConsumer biConsumer0) {
        Object object2;
        Object object1;
        Objects.requireNonNull(biConsumer0);
        for(Object object0: concurrentMap0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            try {
                object1 = map$Entry0.getKey();
                object2 = map$Entry0.getValue();
            }
            catch(IllegalStateException unused_ex) {
                continue;
            }
            biConsumer0.accept(object1, object2);
        }
    }

    static String b(Object object0, Object object1) {
        String s1;
        String s = "null";
        if(object0 == null) {
            s1 = "null";
        }
        else {
            s1 = object0.toString();
            if(s1 == null) {
                s1 = "null";
            }
        }
        int v = s1.length();
        if(object1 != null) {
            String s2 = object1.toString();
            if(s2 != null) {
                s = s2;
            }
        }
        char[] arr_c = new char[v + s.length() + 1];
        arr_c[v] = '=';
        return new String(arr_c);
    }
}

