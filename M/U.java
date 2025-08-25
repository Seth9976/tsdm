package M;

import W2.d;
import s1.b;

public final class u extends b {
    public N l;
    public d m;
    public Object n;
    public final N o;
    public int p;

    public u(N n0, b b0) {
        this.o = n0;
        super(b0);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        this.n = object0;
        this.p |= 0x80000000;
        return N.a(this.o, this);
    }
}

