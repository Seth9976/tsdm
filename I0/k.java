package i0;

import G.N;
import f0.b;
import z1.i;

public final class k {
    public final b a;
    public final N b;

    public k(b b0, N n0) {
        i.e(n0, "_windowInsetsCompat");
        super();
        this.a = b0;
        this.b = n0;
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!k.class.equals(class0)) {
            return false;
        }
        i.c(object0, "null cannot be cast to non-null type androidx.window.layout.WindowMetrics");
        return i.a(this.a, ((k)object0).a) ? i.a(this.b, ((k)object0).b) : false;
    }

    @Override
    public final int hashCode() {
        return this.b.hashCode() + this.a.hashCode() * 0x1F;
    }

    @Override
    public final String toString() {
        return "WindowMetrics( bounds=" + this.a + ", windowInsetsCompat=" + this.b + ')';
    }
}

