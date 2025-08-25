package j$.util.stream;

import j..util.Objects;
import j..util.Spliterator;
import j..util.e;
import java.util.Arrays;
import java.util.Comparator;
import java.util.function.IntFunction;

final class J2 extends f2 {
    private final boolean m;
    private final Comparator n;

    J2(g2 g20) {
        super(g20, c3.q | c3.o, 0);
        this.m = true;
        this.n = e.r();
    }

    J2(g2 g20, Comparator comparator0) {
        super(g20, c3.q | c3.p, 0);
        this.m = false;
        this.n = (Comparator)Objects.requireNonNull(comparator0);
    }

    @Override  // j$.util.stream.b
    public final J0 O(b b0, Spliterator spliterator0, IntFunction intFunction0) {
        if(c3.SORTED.t(b0.K()) && this.m) {
            return b0.C(spliterator0, false, intFunction0);
        }
        Object[] arr_object = b0.C(spliterator0, true, intFunction0).o(intFunction0);
        Arrays.sort(arr_object, this.n);
        return new M0(arr_object);
    }

    @Override  // j$.util.stream.b
    public final o2 R(int v, o2 o20) {
        Objects.requireNonNull(o20);
        if(c3.SORTED.t(v) && this.m) {
            return o20;
        }
        Comparator comparator0 = this.n;
        return c3.SIZED.t(v) ? new O2(o20, comparator0) : new K2(o20, comparator0);  // 初始化器: Lj$/util/stream/C2;-><init>(Lj$/util/stream/o2;Ljava/util/Comparator;)V / 初始化器: Lj$/util/stream/C2;-><init>(Lj$/util/stream/o2;Ljava/util/Comparator;)V
    }
}

