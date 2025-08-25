package q2;

import C2.x;
import K1.k;
import N1.z;
import z1.i;

public final class c extends g {
    public final int b;

    public c(double f) {
        this.b = 1;
        super(f);
    }

    public c(float f) {
        this.b = 2;
        super(f);
    }

    public c(Object object0) {
        this.b = 0;
        super(object0);
    }

    @Override  // q2.g
    public final x a(z z0) {
        switch(this.b) {
            case 0: {
                i.e(z0, "module");
                K1.i i1 = z0.g();
                i1.getClass();
                return i1.s(k.n);
            }
            case 1: {
                i.e(z0, "module");
                K1.i i2 = z0.g();
                i2.getClass();
                return i2.s(k.u);
            }
            default: {
                i.e(z0, "module");
                K1.i i0 = z0.g();
                i0.getClass();
                return i0.s(k.s);
            }
        }
    }

    @Override  // q2.g
    public String toString() {
        switch(this.b) {
            case 1: {
                return ((Number)this.a).doubleValue() + ".toDouble()";
            }
            case 2: {
                return ((Number)this.a).floatValue() + ".toFloat()";
            }
            default: {
                return super.toString();
            }
        }
    }
}

