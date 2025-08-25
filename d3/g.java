package d3;

import a3.a;
import a3.d;
import j..util.Objects;

public final class g extends d {
    public int c;

    public final h W() {
        a a0 = this.b;
        if(a0 == null) {
            throw new IllegalStateException("origin == null");
        }
        return new h(((byte[])a0.b), this.c);
    }

    public final void X(byte[] arr_b) {
        Objects.requireNonNull(arr_b, "origin");
        this.c = arr_b.length;
        this.b = new a(arr_b);
    }
}

