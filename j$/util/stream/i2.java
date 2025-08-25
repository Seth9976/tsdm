package j$.util.stream;

import j..util.Objects;
import j..util.Spliterator;
import java.util.Arrays;
import java.util.function.IntFunction;

final class I2 extends i0 {
    @Override  // j$.util.stream.b
    public final J0 O(b b0, Spliterator spliterator0, IntFunction intFunction0) {
        if(c3.SORTED.t(b0.K())) {
            return b0.C(spliterator0, false, intFunction0);
        }
        long[] arr_v = (long[])((H0)b0.C(spliterator0, true, intFunction0)).d();
        Arrays.sort(arr_v);
        return new o1(arr_v);
    }

    @Override  // j$.util.stream.b
    public final o2 R(int v, o2 o20) {
        Objects.requireNonNull(o20);
        if(c3.SORTED.t(v)) {
            return o20;
        }
        return c3.SIZED.t(v) ? new N2(o20) : new F2(o20);  // 初始化器: Lj$/util/stream/j2;-><init>(Lj$/util/stream/o2;)V / 初始化器: Lj$/util/stream/j2;-><init>(Lj$/util/stream/o2;)V
    }
}

