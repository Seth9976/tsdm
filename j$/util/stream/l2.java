package j$.util.stream;

import java.util.Arrays;

final class L2 extends z2 {
    private double[] c;
    private int d;

    @Override  // j$.util.stream.l2
    public final void accept(double f) {
        int v = this.d;
        this.d = v + 1;
        this.c[v] = f;
    }

    @Override  // j$.util.stream.h2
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

    @Override  // j$.util.stream.h2
    public final void l(long v) {
        if(v >= 0x7FFFFFF7L) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.c = new double[((int)v)];
    }
}

