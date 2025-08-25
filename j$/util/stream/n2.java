package j$.util.stream;

import java.util.Arrays;

final class N2 extends B2 {
    private long[] c;
    private int d;

    @Override  // j$.util.stream.n2
    public final void accept(long v) {
        int v1 = this.d;
        this.d = v1 + 1;
        this.c[v1] = v;
    }

    @Override  // j$.util.stream.j2
    public final void k() {
        int v = 0;
        Arrays.sort(this.c, 0, this.d);
        o2 o20 = this.a;
        o20.l(((long)this.d));
        if(this.b) {
            while(v < this.d && !o20.n()) {
                o20.accept(this.c[v]);
                ++v;
            }
        }
        else {
            while(v < this.d) {
                o20.accept(this.c[v]);
                ++v;
            }
        }
        o20.k();
        this.c = null;
    }

    @Override  // j$.util.stream.j2
    public final void l(long v) {
        if(v >= 0x7FFFFFF7L) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.c = new long[((int)v)];
    }
}

