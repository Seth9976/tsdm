package j$.util.stream;

final class t2 extends j2 {
    long b;
    long c;
    final u2 d;

    t2(u2 u20, o2 o20) {
        this.d = u20;
        super(o20);
        this.b = u20.m;
        this.c = u20.n >= 0L ? u20.n : 0x7FFFFFFFFFFFFFFFL;
    }

    @Override  // j$.util.stream.n2
    public final void accept(long v) {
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

    @Override  // j$.util.stream.j2
    public final void l(long v) {
        this.a.l(x0.A(v, this.d.m, this.c));
    }

    @Override  // j$.util.stream.j2
    public final boolean n() {
        return this.c == 0L || this.a.n();
    }
}

