package j$.util.stream;

abstract class f2 extends g2 {
    public final int l;

    public f2(b b0, int v, int v1) {
        this.l = v1;
        super(b0, v);
    }

    @Override  // j$.util.stream.b
    final boolean Q() {
        return this.l == 0;
    }

    @Override  // j$.util.stream.h
    public final h unordered() {
        if(this.l != 0) {
            return !this.L() ? this : new d2(this, c3.r, 1);  // 初始化器: Lj$/util/stream/f2;-><init>(Lj$/util/stream/b;II)V
        }
        return !this.L() ? this : new d2(this, c3.r, 1);  // 初始化器: Lj$/util/stream/f2;-><init>(Lj$/util/stream/b;II)V
    }
}

