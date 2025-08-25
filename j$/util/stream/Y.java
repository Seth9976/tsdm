package j$.util.stream;

import java.util.function.DoubleConsumer;

final class y extends A {
    public final int m;
    final Object n;

    public y(B b0, DoubleConsumer doubleConsumer0) {
        this.m = 1;
        this.n = doubleConsumer0;
        super(b0, 0, 1);
    }

    public y(b b0, int v, Object object0, int v1) {
        this.m = v1;
        this.n = object0;
        super(b0, v, 1);
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        switch(this.m) {
            case 0: {
                return new x(this, o20);
            }
            case 1: {
                return new s(this, o20, 5);
            }
            case 2: {
                return new m(this, o20, 6);
            }
            default: {
                return new c2(this, o20);
            }
        }
    }
}

