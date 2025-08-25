package j$.util.stream;

final class v2 extends h2 {
    long b;
    long c;
    final w2 d;

    v2(w2 w20, o2 o20) {
        this.d = w20;
        super(o20);
        this.b = w20.m;
        this.c = w20.n >= 0L ? w20.n : 0x7FFFFFFFFFFFFFFFL;
    }

    @Override  // j$.util.stream.l2
    public final void accept(double f) {
        long v = this.b;
        if(v == 0L) {
            long v1 = this.c;
            if(v1 > 0L) {
                this.c = v1 - 1L;
                this.a.accept(f);
            }
            return;
        }
        this.b = v - 1L;
    }

    @Override  // j$.util.stream.h2
    public final void l(long v) {
        this.a.l(x0.A(v, this.d.m, this.c));
    }

    @Override  // j$.util.stream.h2
    public final boolean n() {
        return this.c == 0L || this.a.n();
    }
}

