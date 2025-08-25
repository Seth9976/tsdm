package i0;

import f0.b;
import z1.i;

public final class c {
    public final b a;
    public final i0.b b;
    public final i0.b c;

    public c(b b0, i0.b b1, i0.b b2) {
        this.a = b0;
        this.b = b1;
        this.c = b2;
        int v = b0.a;
        int v1 = b0.b;
        if(b0.c - v == 0 && b0.d - v1 == 0) {
            throw new IllegalArgumentException("Bounds must be non zero");
        }
        if(v != 0 && v1 != 0) {
            throw new IllegalArgumentException("Bounding rectangle must start at the top or left window edge for folding features");
        }
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        Class class0 = object0 == null ? null : object0.getClass();
        if(!c.class.equals(class0)) {
            return false;
        }
        i.c(object0, "null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
        if(!i.a(this.a, ((c)object0).a)) {
            return false;
        }
        return i.a(this.b, ((c)object0).b) ? i.a(this.c, ((c)object0).c) : false;
    }

    @Override
    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() + this.a.hashCode() * 0x1F) * 0x1F;
    }

    @Override
    public final String toString() {
        return c.class.getSimpleName() + " { " + this.a + ", type=" + this.b + ", state=" + this.c + " }";
    }
}

