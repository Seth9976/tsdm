package j$.util.stream;

import j..util.Objects;
import j..util.b0;
import jeb.synthetic.TWR;

final class f0 extends j2 {
    boolean b;
    c0 c;
    final g0 d;

    f0(g0 g00, o2 o20) {
        this.d = g00;
        super(o20);
        Objects.requireNonNull(this.a);
        this.c = new c0(this.a);
    }

    @Override  // j$.util.stream.n2
    public final void accept(long v) {
        m0 m00 = (m0)((a)this.d.n).apply(v);
        if(m00 != null) {
            try {
                c0 c00 = this.c;
                if(this.b) {
                    b0 b00 = m00.sequential().spliterator();
                    while(!this.a.n() && b00.tryAdvance(c00)) {
                    }
                }
                else {
                    m00.sequential().forEach(c00);
                }
            }
            catch(Throwable throwable0) {
                TWR.safeClose$NT(m00, throwable0);
                throw throwable0;
            }
        }
        if(m00 != null) {
            m00.close();
        }
    }

    @Override  // j$.util.stream.j2
    public final void l(long v) {
        this.a.l(-1L);
    }

    @Override  // j$.util.stream.j2
    public final boolean n() {
        this.b = true;
        return this.a.n();
    }
}

