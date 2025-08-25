package j$.util.stream;

import java.util.function.LongConsumer;

final class g0 extends i0 {
    public final int m;
    final Object n;

    public g0(b b0, int v, Object object0, int v1) {
        this.m = v1;
        this.n = object0;
        super(b0, v, 1);
    }

    public g0(j0 j00, LongConsumer longConsumer0) {
        this.m = 1;
        this.n = longConsumer0;
        super(j00, 0, 1);
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        switch(this.m) {
            case 0: {
                return new f0(this, o20);
            }
            case 1: {
                return new d0(this, o20, 5);
            }
            case 2: {
                return new c2(this, o20);
            }
            default: {
                return new m(this, o20, 5);
            }
        }
    }
}

