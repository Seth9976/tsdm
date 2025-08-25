package j$.util.stream;

final class r2 extends i2 {
    long b;
    long c;
    final s2 d;

    r2(s2 s20, o2 o20) {
        this.d = s20;
        super(o20);
        this.b = s20.m;
        this.c = s20.n >= 0L ? s20.n : 0x7FFFFFFFFFFFFFFFL;
    }

    @Override  // j$.util.stream.m2
    public final void accept(int v) {
        long v1 = this.b;
        if(v1 == 0L) {
            long v2 = this.c;
            if(v2 > 0L) {
                this.c = v2 - 1L;
                this.a.accept(v);
            }
            return;
        }
        this.b = v1 - 1L;
    }

    @Override  // j$.util.stream.i2
    public final void l(long v) {
        this.a.l(x0.A(v, this.d.m, this.c));
    }

    @Override  // j$.util.stream.i2
    public final boolean n() {
        return this.c == 0L || this.a.n();
    }
}

