package j$.time.chrono;

import j..time.c;
import j..time.g;
import j..time.k;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.o;
import j..time.temporal.p;
import j..time.temporal.q;
import j..time.temporal.s;
import j..time.temporal.t;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

public final class y extends d {
    private final transient g a;
    private transient z b;
    private transient int c;
    static final g d = null;
    private static final long serialVersionUID = 0xFBC3422406CEF0FDL;

    static {
        y.d = g.g0(0x751, 1, 1);
    }

    y(z z0, int v, g g0) {
        if(g0.b0(y.d)) {
            throw new c("JapaneseDate before Meiji 6 is not supported");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        this.b = z0;
        this.c = v;
        this.a = g0;
    }

    y(g g0) {
        if(g0.b0(y.d)) {
            throw new c("JapaneseDate before Meiji 6 is not supported");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        z z0 = z.h(g0);
        this.b = z0;
        this.c = g0.a0() - z0.n().a0() + 1;
        this.a = g0;
    }

    @Override  // j$.time.chrono.d
    public final n E() {
        return this.b;
    }

    @Override  // j$.time.chrono.d
    public final b I(p p0) {
        return (y)super.I(p0);
    }

    @Override  // j$.time.chrono.d
    public final b M(long v, TemporalUnit temporalUnit0) {
        return (y)super.M(v, temporalUnit0);
    }

    @Override  // j$.time.chrono.d
    final b T(long v) {
        return this.Z(this.a.l0(v));
    }

    @Override  // j$.time.chrono.d
    final b U(long v) {
        return this.Z(this.a.m0(v));
    }

    @Override  // j$.time.chrono.d
    final b V(long v) {
        return this.Z(this.a.o0(v));
    }

    public final z W() {
        return this.b;
    }

    public final y X(long v, ChronoUnit chronoUnit0) {
        return (y)super.e(v, chronoUnit0);
    }

    public final y Y(long v, q q0) {
        if(q0 instanceof a) {
            if(this.w(((a)q0)) == v) {
                return this;
            }
            int[] arr_v = x.a;
            g g0 = this.a;
            switch(arr_v[((a)q0).ordinal()]) {
                case 3: 
                case 8: 
                case 9: {
                    w w0 = w.d;
                    int v1 = w0.K(((a)q0)).a(v, ((a)q0));
                    switch(arr_v[((a)q0).ordinal()]) {
                        case 3: {
                            return this.Z(g0.t0(w0.h(this.b, v1)));
                        }
                        case 8: {
                            return this.Z(g0.t0(w0.h(z.v(v1), this.c)));
                        }
                        case 9: {
                            return this.Z(g0.t0(v1));
                        }
                        default: {
                            return this.Z(g0.q0(v, q0));
                        }
                    }
                }
                default: {
                    return this.Z(g0.q0(v, q0));
                }
            }
        }
        return (y)super.d(v, q0);
    }

    // 去混淆评级： 低(20)
    private y Z(g g0) {
        return g0.equals(this.a) ? this : new y(g0);
    }

    @Override  // j$.time.chrono.b
    public final m a() {
        return w.d;
    }

    public final y a0(o o0) {
        return (y)super.l(o0);
    }

    @Override  // j$.time.chrono.d
    public final b d(long v, q q0) {
        return this.Y(v, q0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal d(long v, q q0) {
        return this.Y(v, q0);
    }

    @Override  // j$.time.chrono.d
    public final b e(long v, TemporalUnit temporalUnit0) {
        return (y)super.e(v, temporalUnit0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return (y)super.e(v, temporalUnit0);
    }

    @Override  // j$.time.chrono.d
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof y ? this.a.equals(((y)object0).a) : false;
    }

    @Override  // j$.time.chrono.d
    public final boolean g(q q0) {
        if(q0 != a.ALIGNED_DAY_OF_WEEK_IN_MONTH && q0 != a.ALIGNED_DAY_OF_WEEK_IN_YEAR && q0 != a.ALIGNED_WEEK_OF_MONTH && q0 != a.ALIGNED_WEEK_OF_YEAR) {
            return q0 instanceof a ? ((a)q0).D() : q0 != null && q0.t(this);
        }
        return false;
    }

    @Override  // j$.time.chrono.d
    public final int hashCode() {
        w.d.getClass();
        return this.a.hashCode() ^ 0xD6FCA3D1;
    }

    @Override  // j$.time.chrono.d
    public final b l(j..time.temporal.m m0) {
        return (y)super.l(m0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return (y)super.M(v, chronoUnit0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.chrono.d
    public final Temporal s(g g0) {
        return (y)super.l(g0);
    }

    @Override  // j$.time.chrono.d
    public final t t(q q0) {
        int v1;
        if(q0 instanceof a) {
            if(!this.g(q0)) {
                throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            int v = x.a[((a)q0).ordinal()];
            g g0 = this.a;
            if(v != 1) {
                z z0 = this.b;
                switch(v) {
                    case 2: {
                        z z1 = z0.r();
                        if(z1 == null || z1.n().a0() != g0.a0()) {
                            v1 = g0.c0() ? 366 : 365;
                        }
                        else {
                            v1 = z1.n().X() - 1;
                        }
                        if(this.c == 1) {
                            v1 -= z0.n().X() - 1;
                        }
                        return t.j(1L, v1);
                    }
                    case 3: {
                        int v2 = z0.n().a0();
                        z z2 = z0.r();
                        return z2 == null ? t.j(1L, 0x3B9AC9FF - v2) : t.j(1L, z2.n().a0() - v2 + 1);
                    }
                    default: {
                        return w.d.K(((a)q0));
                    }
                }
            }
            return t.j(1L, g0.d0());
        }
        return q0.B(this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            int v = this.c;
            z z0 = this.b;
            g g0 = this.a;
            switch(((a)q0)) {
                case 2: {
                    return v == 1 ? ((long)(g0.X() - z0.n().X() + 1)) : ((long)g0.X());
                }
                case 3: {
                    return (long)v;
                }
                case 4: 
                case 5: 
                case 6: 
                case 7: {
                    throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                case 8: {
                    return (long)z0.getValue();
                }
                default: {
                    return g0.w(q0);
                }
            }
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new F(4, this);
    }

    @Override  // j$.time.chrono.d
    public final long x() {
        return this.a.x();
    }

    @Override  // j$.time.chrono.d
    public final e z(k k0) {
        return j..time.chrono.g.S(this, k0);
    }
}

