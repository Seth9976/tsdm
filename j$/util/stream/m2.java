package j$.util.stream;

import java.util.Arrays;

final class M2 extends A2 {
    private int[] c;
    private int d;

    @Override  // j$.util.stream.m2
    public final void accept(int v) {
        int v1 = this.d;
        this.d = v1 + 1;
        this.c[v1] = v;
    }

    @Override  // j$.util.stream.i2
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

    @Override  // j$.util.stream.i2
    public final void l(long v) {
        if(v >= 0x7FFFFFF7L) {
            throw new IllegalArgumentException("Stream size exceeds max array size");
        }
        this.c = new int[((int)v)];
    }
}

