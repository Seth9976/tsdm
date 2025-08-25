package j$.util.stream;

import java.util.function.Consumer;

final class t extends f2 {
    public final int m;
    final Object n;

    public t(b b0, int v, Object object0, int v1) {
        this.m = v1;
        this.n = object0;
        super(b0, v, 1);
    }

    public t(g2 g20, Consumer consumer0) {
        this.m = 3;
        this.n = consumer0;
        super(g20, 0, 1);
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        switch(this.m) {
            case 0: {
                return new s(this, o20, 0);
            }
            case 1: {
                return new V(this, o20, 0);
            }
            case 2: {
                return new d0(this, o20, 0);
            }
            case 3: {
                return new m(this, o20, 1);
            }
            case 4: {
                return new m(this, o20, 2);
            }
            case 5: {
                return new m(this, o20, 3);
            }
            default: {
                return new l(this, o20);
            }
        }
    }
}

