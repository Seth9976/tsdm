package j$.util.stream;

final class w extends i0 {
    public final int m;

    public w(b b0, int v, int v1) {
        this.m = v1;
        super(b0, v, 1);
    }

    @Override  // j$.util.stream.b
    final o2 R(int v, o2 o20) {
        switch(this.m) {
            case 0: {
                return new s(this, o20, 3);
            }
            case 1: {
                return new X(0, o20);
            }
            case 2: {
                return new V(this, o20, 3);
            }
            case 3: {
                return new d0(this, o20, 1);
            }
            case 4: {
                return o20;
            }
            default: {
                return new d0(this, o20, 4);
            }
        }
    }
}

