package j$.util.stream;

import j..util.Spliterator;

abstract class i0 extends j0 {
    public final int l;

    public i0(b b0, int v, int v1) {
        this.l = v1;
        super(b0, v);
    }

    @Override  // j$.util.stream.b
    final boolean Q() {
        return this.l == 0;
    }

    @Override  // j$.util.stream.m0
    public final m0 parallel() {
        if(this.l != 0) {
            this.parallel();
            return this;
        }
        this.parallel();
        return this;
    }

    @Override  // j$.util.stream.m0
    public final m0 sequential() {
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
            return !this.L() ? this : new w(this, c3.r, 4);
        }
        return !this.L() ? this : new w(this, c3.r, 4);
    }
}

