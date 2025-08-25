package j$.util.stream;

import j..util.Spliterator;

abstract class a0 extends b0 {
    public final int l;

    public a0(b b0, int v, int v1) {
        this.l = v1;
        super(b0, v);
    }

    @Override  // j$.util.stream.b
    final boolean Q() {
        return this.l == 0;
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream parallel() {
        if(this.l != 0) {
            this.parallel();
            return this;
        }
        this.parallel();
        return this;
    }

    @Override  // j$.util.stream.IntStream
    public final IntStream sequential() {
        if(this.l != 0) {
            this.sequential();
            return this;
        }
        this.sequential();
        return this;
    }

    @Override  // j$.util.stream.b, j$.util.stream.h
    public final Spliterator spliterator() {
        return this.spliterator();
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        if(this.l != 0) {
            return !this.L() ? this : new v(this, c3.r, 1);
        }
        return !this.L() ? this : new v(this, c3.r, 1);
    }
}

