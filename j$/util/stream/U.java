package j$.util.stream;

final class u extends A {
    public final int m;

    public u(b b0, int v, int v1) {
        this.m = v1;
        super(b0, v, 1);
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        switch(this.m) {
            case 0: {
                return new s(this, o20, 1);
            }
            case 1: {
                return o20;
            }
            case 2: {
                return new s(this, o20, 4);
            }
            case 3: {
                return new X(1, o20);
            }
            case 4: {
                return new V(this, o20, 4);
            }
            case 5: {
                return new e0(o20);  // 初始化器: Lj$/util/stream/j2;-><init>(Lj$/util/stream/o2;)V
            }
            default: {
                return new d0(this, o20, 3);
            }
        }
    }
}

