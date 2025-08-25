package j$.util.stream;

final class v extends a0 {
    public final int m;

    public v(b b0, int v, int v1) {
        this.m = v1;
        super(b0, v, 1);
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        switch(this.m) {
            case 0: {
                return new s(this, o20, 2);
            }
            case 1: {
                return o20;
            }
            case 2: {
                return new V(this, o20, 5);
            }
            default: {
                return new d0(this, o20, 2);
            }
        }
    }
}

