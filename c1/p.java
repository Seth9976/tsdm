package c1;

import F0.l;
import java.nio.ByteBuffer;
import z2.d;

public final class p {
    public final f a;
    public final String b;
    public final q c;
    public final d d;

    public p(f f0, String s) {
        this(f0, s, w.a, null);
    }

    public p(f f0, String s, q q0, d d0) {
        this.a = f0;
        this.b = s;
        this.c = q0;
        this.d = d0;
    }

    public final void a(String s, Object object0, l l0) {
        m m0 = new m(s, object0);
        ByteBuffer byteBuffer0 = this.c.a(m0);
        a a0 = l0 == null ? null : new a(this, l0, 1);
        this.a.w(this.b, byteBuffer0, a0);
    }

    public final void b(n n0) {
        L0.a a0 = null;
        String s = this.b;
        f f0 = this.a;
        d d0 = this.d;
        if(d0 != null) {
            if(n0 != null) {
                a0 = new L0.a(this, n0, 26, false);
            }
            f0.C(s, a0, d0);
            return;
        }
        if(n0 != null) {
            a0 = new L0.a(this, n0, 26, false);
        }
        f0.c(s, a0);
    }
}

