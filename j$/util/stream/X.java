package j$.util.stream;

import j..util.Objects;
import j..util.V;
import jeb.synthetic.TWR;

final class x extends h2 {
    boolean b;
    o c;
    final y d;

    x(y y0, o2 o20) {
        this.d = y0;
        super(o20);
        Objects.requireNonNull(this.a);
        this.c = new o(this.a);
    }

    @Override  // j$.util.stream.l2
    public final void accept(double f) {
        E e0 = (E)((a)this.d.n).apply(f);
        if(e0 != null) {
            try {
                o o0 = this.c;
                if(this.b) {
                    V v0 = e0.sequential().spliterator();
                    while(!this.a.n() && v0.tryAdvance(o0)) {
                    }
                }
                else {
                    e0.sequential().forEach(o0);
                }
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(e0, throwable0);
                throw throwable0;
            }
        }
        if(e0 != null) {
            e0.close();
        }
    }

    @Override  // j$.util.stream.h2
    public final void l(long v) {
        this.a.l(-1L);
    }

    @Override  // j$.util.stream.h2
    public final boolean n() {
        this.b = true;
        return this.a.n();
    }
}

