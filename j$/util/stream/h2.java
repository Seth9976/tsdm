package j$.util.stream;

import j..util.Objects;
import j..util.Spliterator;
import java.util.Arrays;
import java.util.function.IntFunction;

final class H2 extends a0 {
    @Override  // j$.util.stream.b
    public final J0 O(b b0, Spliterator spliterator0, IntFunction intFunction0) {
        if(c3.SORTED.t(b0.K())) {
            return b0.C(spliterator0, false, intFunction0);
        }
        int[] arr_v = (int[])((F0)b0.C(spliterator0, true, intFunction0)).d();
        Arrays.sort(arr_v);
        return new f1(arr_v);
    }

    @Override  // j$.util.stream.b
    public final o2 R(int v, o2 o20) {
        Objects.requireNonNull(o20);
        if(c3.SORTED.t(v)) {
            return o20;
        }
        return c3.SIZED.t(v) ? new M2(o20) : new E2(o20);  // 初始化器: Lj$/util/stream/i2;-><init>(Lj$/util/stream/o2;)V / 初始化器: Lj$/util/stream/i2;-><init>(Lj$/util/stream/o2;)V
    }
}

