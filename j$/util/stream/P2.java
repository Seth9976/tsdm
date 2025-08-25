package j$.util.stream;

final class p2 extends k2 {
    long b;
    long c;
    final q2 d;

    p2(q2 q20, o2 o20) {
        this.d = q20;
        super(o20);
        this.b = q20.m;
        this.c = q20.n >= 0L ? q20.n : 0x7FFFFFFFFFFFFFFFL;
    }

    @Override
    public final void accept(Object object0) {
        long v = this.b;
        if(v == 0L) {
            long v1 = this.c;
            if(v1 > 0L) {
                this.c = v1 - 1L;
                this.a.accept(object0);
            }
            return;
        }
        this.b = v - 1L;
    }

    @Override  // j$.util.stream.k2
    public final void l(long v) {
        this.a.l(x0.A(v, this.d.m, this.c));
    }

    @Override  // j$.util.stream.k2
    public final boolean n() {
        return this.c == 0L || this.a.n();
    }
}

