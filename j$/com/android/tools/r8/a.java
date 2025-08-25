package j$.com.android.tools.r8;

import j..util.Objects;
import j..util.concurrent.t;
import j..util.function.b;
import j..util.function.d;
import j..util.function.f;
import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.DoubleConsumer;
import java.util.function.Function;
import java.util.function.IntConsumer;
import java.util.function.LongConsumer;
import sun.misc.Unsafe;

public abstract class a {
    public static t a(BiConsumer biConsumer0, BiConsumer biConsumer1) {
        Objects.requireNonNull(biConsumer1);
        return new t(1, biConsumer0, biConsumer1);
    }

    public static t b(BiFunction biFunction0, Function function0) {
        Objects.requireNonNull(function0);
        return new t(biFunction0, function0);
    }

    public static b c(DoubleConsumer doubleConsumer0, DoubleConsumer doubleConsumer1) {
        Objects.requireNonNull(doubleConsumer1);
        return new b(doubleConsumer0, doubleConsumer1);
    }

    public static d d(IntConsumer intConsumer0, IntConsumer intConsumer1) {
        Objects.requireNonNull(intConsumer1);
        return new d(intConsumer0, intConsumer1);
    }

    public static f e(LongConsumer longConsumer0, LongConsumer longConsumer1) {
        Objects.requireNonNull(longConsumer1);
        return new f(longConsumer0, longConsumer1);
    }

    public static boolean f(Unsafe unsafe0, Object object0, long v, Object object1) {
        do {
            if(unsafe0.compareAndSwapObject(object0, v, null, object1)) {
                return true;
            }
        }
        while(unsafe0.getObject(object0, v) == null);
        return false;
    }
}

