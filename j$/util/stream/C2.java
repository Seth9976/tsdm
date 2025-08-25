package j$.util.stream;

import j..util.Objects;
import j..util.V;
import j..util.Y;
import j..util.b0;
import jeb.synthetic.TWR;

final class c2 extends k2 {
    public final int b;
    boolean c;
    Object d;
    final b e;

    public c2(W w0, o2 o20) {
        this.b = 1;
        this.e = w0;
        super(o20);
        Objects.requireNonNull(this.a);
        this.d = new U(this.a);
    }

    public c2(g0 g00, o2 o20) {
        this.b = 0;
        this.e = g00;
        super(o20);
        Objects.requireNonNull(this.a);
        this.d = new c0(this.a);
    }

    public c2(y y0, o2 o20) {
        this.b = 2;
        this.e = y0;
        super(o20);
        Objects.requireNonNull(this.a);
        this.d = new o(this.a);
    }

    @Override
    public final void accept(Object object0) {
        switch(this.b) {
            case 0: {
                m0 m00 = (m0)((a)((g0)this.e).n).apply(object0);
                if(m00 != null) {
                    try {
                        boolean z1 = this.c;
                    }
                    catch(Throwable throwable1) {
                        goto label_30;
                    }
                    c0 c00 = (c0)this.d;
                    try {
                        if(z1) {
                            b0 b00 = m00.sequential().spliterator();
                            while(!this.a.n() && b00.tryAdvance(c00)) {
                            }
                        }
                        else {
                            m00.sequential().forEach(c00);
                        }
                    }
                    catch(Throwable throwable1) {
                    label_30:
                        TWR.safeClose$NT(m00, throwable1);
                        throw throwable1;
                    }
                }
                if(m00 != null) {
                    m00.close();
                }
                return;
            }
            case 1: {
                IntStream intStream0 = (IntStream)((a)((W)this.e).n).apply(object0);
                if(intStream0 != null) {
                    try {
                        boolean z2 = this.c;
                    }
                    catch(Throwable throwable2) {
                        goto label_47;
                    }
                    U u0 = (U)this.d;
                    try {
                        if(z2) {
                            Y y0 = intStream0.sequential().spliterator();
                            while(!this.a.n() && y0.tryAdvance(u0)) {
                            }
                        }
                        else {
                            intStream0.sequential().forEach(u0);
                        }
                    }
                    catch(Throwable throwable2) {
                    label_47:
                        TWR.safeClose$NT(intStream0, throwable2);
                        throw throwable2;
                    }
                }
                if(intStream0 != null) {
                    intStream0.close();
                }
                return;
            }
            default: {
                E e0 = (E)((a)((y)this.e).n).apply(object0);
                if(e0 != null) {
                    try {
                        boolean z = this.c;
                    }
                    catch(Throwable throwable0) {
                        goto label_13;
                    }
                    o o0 = (o)this.d;
                    try {
                        if(z) {
                            V v0 = e0.sequential().spliterator();
                            while(!this.a.n() && v0.tryAdvance(o0)) {
                            }
                        }
                        else {
                            e0.sequential().forEach(o0);
                        }
                    }
                    catch(Throwable throwable0) {
                    label_13:
                        TWR.safeClose$NT(e0, throwable0);
                        throw throwable0;
                    }
                }
                if(e0 != null) {
                    e0.close();
                }
            }
        }
    }

    @Override  // j$.util.stream.k2
    public final void l(long v) {
        switch(this.b) {
            case 0: {
                this.a.l(-1L);
                return;
            }
            case 1: {
                this.a.l(-1L);
                return;
            }
            default: {
                this.a.l(-1L);
            }
        }
    }

    @Override  // j$.util.stream.k2
    public final boolean n() {
        switch(this.b) {
            case 0: {
                this.c = true;
                return this.a.n();
            }
            case 1: {
                this.c = true;
                return this.a.n();
            }
            default: {
                this.c = true;
                return this.a.n();
            }
        }
    }
}

