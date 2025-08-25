package androidx.datastore.preferences.protobuf;

import sun.misc.Unsafe;

public final class g0 extends i0 {
    public final int b;

    public g0(Unsafe unsafe0, int v) {
        this.b = v;
        super(unsafe0);
    }

    @Override  // androidx.datastore.preferences.protobuf.i0
    public final boolean c(long v, Object object0) {
        if(this.b != 0) {
            return j0.g ? j0.b(v, object0) : j0.c(v, object0);
        }
        return j0.g ? j0.b(v, object0) : j0.c(v, object0);
    }

    @Override  // androidx.datastore.preferences.protobuf.i0
    public final double d(long v, Object object0) {
        return Double.longBitsToDouble(this.g(v, object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.i0
    public final float e(long v, Object object0) {
        return Float.intBitsToFloat(this.f(v, object0));
    }

    @Override  // androidx.datastore.preferences.protobuf.i0
    public final void j(long v, Object object0, boolean z) {
        if(this.b != 0) {
            if(j0.g) {
                j0.k(object0, v, ((byte)z));
                return;
            }
            j0.l(object0, v, ((byte)z));
            return;
        }
        if(j0.g) {
            j0.k(object0, v, ((byte)z));
            return;
        }
        j0.l(object0, v, ((byte)z));
    }

    @Override  // androidx.datastore.preferences.protobuf.i0
    public final void k(Object object0, long v, byte b) {
        if(this.b != 0) {
            if(j0.g) {
                j0.k(object0, v, b);
                return;
            }
            j0.l(object0, v, b);
            return;
        }
        if(j0.g) {
            j0.k(object0, v, b);
            return;
        }
        j0.l(object0, v, b);
    }

    @Override  // androidx.datastore.preferences.protobuf.i0
    public final void l(Object object0, long v, double f) {
        if(this.b != 0) {
            this.o(object0, v, Double.doubleToLongBits(f));
            return;
        }
        this.o(object0, v, Double.doubleToLongBits(f));
    }

    @Override  // androidx.datastore.preferences.protobuf.i0
    public final void m(Object object0, long v, float f) {
        if(this.b != 0) {
            this.n(v, object0, Float.floatToIntBits(f));
            return;
        }
        this.n(v, object0, Float.floatToIntBits(f));
    }

    @Override  // androidx.datastore.preferences.protobuf.i0
    public final boolean r() {
        return false;
    }
}

