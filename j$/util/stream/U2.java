package j$.util.stream;

import j..util.Spliterator;
import j..util.b0;
import java.util.function.IntFunction;

final class u2 extends i0 {
    final long m;
    final long n;

    u2(j0 j00, int v, long v1, long v2) {
        this.m = v1;
        this.n = v2;
        super(j00, v, 0);
    }

    @Override  // j$.util.stream.b
    final J0 O(b b0, Spliterator spliterator0, IntFunction intFunction0) {
        long v = b0.G(spliterator0);
        if(v > 0L && spliterator0.hasCharacteristics(0x4000)) {
            return x0.H(b0, x0.C(b0.J(), spliterator0, this.m, this.n), true);
        }
        if(!c3.ORDERED.t(b0.K())) {
            Spliterator spliterator1 = b0.X(spliterator0);
            long v1 = this.m;
            long v2 = this.n;
            if(v1 <= v) {
                long v3 = v - v1;
                return Long.compare(v2, 0L) < 0 ? x0.H(this, new A3(((b0)spliterator1), 0L, v3), true) : x0.H(this, new A3(((b0)spliterator1), 0L, Math.min(v2, v3)), true);  // 初始化器: Lj$/util/stream/E3;-><init>(Lj$/util/Spliterator;JJ)V / 初始化器: Lj$/util/stream/E3;-><init>(Lj$/util/Spliterator;JJ)V
            }
            return x0.H(this, new A3(((b0)spliterator1), v1, v2), true);  // 初始化器: Lj$/util/stream/E3;-><init>(Lj$/util/Spliterator;JJ)V
        }
        return (J0)new y2(this, b0, spliterator0, intFunction0, this.m, this.n).invoke();
    }

    @Override  // j$.util.stream.b
    final Spliterator P(b b0, Spliterator spliterator0) {
        long v = b0.G(spliterator0);
        long v1 = this.n;
        if(v > 0L && spliterator0.hasCharacteristics(0x4000)) {
            return new u3(((b0)b0.X(spliterator0)), this.m, x0.B(this.m, v1));  // 初始化器: Lj$/util/stream/v3;-><init>(Lj$/util/e0;JJ)V
        }
        if(!c3.ORDERED.t(b0.K())) {
            Spliterator spliterator1 = b0.X(spliterator0);
            long v2 = this.m;
            if(v2 <= v) {
                v1 = Long.compare(v1, 0L) < 0 ? v - v2 : Math.min(v1, v - v2);
                v2 = 0L;
            }
            return new A3(((b0)spliterator1), v2, v1);  // 初始化器: Lj$/util/stream/E3;-><init>(Lj$/util/Spliterator;JJ)V
        }
        return ((J0)new y2(this, b0, spliterator0, new b2(2), this.m, this.n).invoke()).spliterator();
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        return new t2(this, o20);
    }
}

