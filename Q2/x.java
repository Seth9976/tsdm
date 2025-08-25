package q2;

import E2.h;
import N1.e;
import N1.w;
import N1.z;
import z1.i;

public final class x extends n {
    public final int b;

    public x(byte b) {
        this.b = 0;
        super(b);
    }

    public x(int v) {
        this.b = 1;
        super(v);
    }

    public x(long v) {
        this.b = 2;
        super(v);
    }

    public x(short v) {
        this.b = 3;
        super(v);
    }

    @Override  // q2.g
    public final C2.x a(z z0) {
        switch(this.b) {
            case 0: {
                i.e(z0, "module");
                e e1 = w.d(z0, K1.n.R);
                C2.x x1 = e1 == null ? null : e1.q();
                return x1 == null ? E2.i.c(h.H, new String[]{"UByte"}) : x1;
            }
            case 1: {
                i.e(z0, "module");
                e e2 = w.d(z0, K1.n.T);
                C2.x x2 = e2 == null ? null : e2.q();
                return x2 == null ? E2.i.c(h.H, new String[]{"UInt"}) : x2;
            }
            case 2: {
                i.e(z0, "module");
                e e3 = w.d(z0, K1.n.U);
                C2.x x3 = e3 == null ? null : e3.q();
                return x3 == null ? E2.i.c(h.H, new String[]{"ULong"}) : x3;
            }
            default: {
                i.e(z0, "module");
                e e0 = w.d(z0, K1.n.S);
                C2.x x0 = e0 == null ? null : e0.q();
                return x0 == null ? E2.i.c(h.H, new String[]{"UShort"}) : x0;
            }
        }
    }

    @Override  // q2.g
    public final String toString() {
        switch(this.b) {
            case 0: {
                return ((Number)this.a).intValue() + ".toUByte()";
            }
            case 1: {
                return ((Number)this.a).intValue() + ".toUInt()";
            }
            case 2: {
                return ((Number)this.a).longValue() + ".toULong()";
            }
            default: {
                return ((Number)this.a).intValue() + ".toUShort()";
            }
        }
    }
}

