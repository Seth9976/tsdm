package j$.time.chrono;

import j..time.g;
import j..time.k;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.p;
import j..time.temporal.q;
import j..time.temporal.s;
import j..time.temporal.t;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;

public final class D extends d {
    private final transient g a;
    private static final long serialVersionUID = 0x120BD9BE64A3DE1EL;

    D(g g0) {
        Objects.requireNonNull(g0, "isoDate");
        this.a = g0;
    }

    @Override  // j$.time.chrono.d
    public final n E() {
        return this.W() < 1 ? E.BEFORE_ROC : E.ROC;
    }

    @Override  // j$.time.chrono.d
    public final b I(p p0) {
        return (D)super.I(p0);
    }

    @Override  // j$.time.chrono.d
    public final b M(long v, TemporalUnit temporalUnit0) {
        return (D)super.M(v, temporalUnit0);
    }

    @Override  // j$.time.chrono.d
    final b T(long v) {
        return this.Y(this.a.l0(v));
    }

    @Override  // j$.time.chrono.d
    final b U(long v) {
        return this.Y(this.a.m0(v));
    }

    @Override  // j$.time.chrono.d
    final b V(long v) {
        return this.Y(this.a.o0(v));
    }

    private int W() {
        return this.a.a0() - 0x777;
    }

    public final D X(long v, q q0) {
        if(q0 instanceof a) {
            if(this.w(((a)q0)) == v) {
                return this;
            }
            int[] arr_v = C.a;
            int v1 = arr_v[((a)q0).ordinal()];
            g g0 = this.a;
            if(v1 != 4) {
                switch(v1) {
                    case 5: {
                        B.d.K(((a)q0)).b(v, ((a)q0));
                        return this.Y(g0.m0(v - (((long)this.W()) * 12L + ((long)g0.Y()) - 1L)));
                    }
                    case 6: 
                    case 7: {
                        break;
                    }
                    default: {
                        return this.Y(g0.q0(v, q0));
                    }
                }
            }
            int v2 = B.d.K(((a)q0)).a(v, ((a)q0));
            switch(arr_v[((a)q0).ordinal()]) {
                case 4: {
                    return this.W() < 1 ? this.Y(g0.t0(0x778 - v2)) : this.Y(g0.t0(v2 + 0x777));
                }
                case 6: {
                    return this.Y(g0.t0(v2 + 0x777));
                }
                case 7: {
                    return this.Y(g0.t0(0x778 - this.W()));
                }
                default: {
                    return this.Y(g0.q0(v, q0));
                }
            }
        }
        return (D)super.d(v, q0);
    }

    // 去混淆评级： 低(20)
    private D Y(g g0) {
        return g0.equals(this.a) ? this : new D(g0);
    }

    @Override  // j$.time.chrono.b
    public final m a() {
        return B.d;
    }

    @Override  // j$.time.chrono.d
    public final b d(long v, q q0) {
        return this.X(v, q0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal d(long v, q q0) {
        return this.X(v, q0);
    }

    @Override  // j$.time.chrono.d
    public final b e(long v, TemporalUnit temporalUnit0) {
        return (D)super.e(v, temporalUnit0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return (D)super.e(v, temporalUnit0);
    }

    @Override  // j$.time.chrono.d
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof D ? this.a.equals(((D)object0).a) : false;
    }

    @Override  // j$.time.chrono.d
    public final int hashCode() {
        B.d.getClass();
        return this.a.hashCode() ^ 0x89605DCF;
    }

    @Override  // j$.time.chrono.d
    public final b l(j..time.temporal.m m0) {
        return (D)super.l(m0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return (D)super.M(v, chronoUnit0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.chrono.d
    public final Temporal s(g g0) {
        return (D)super.l(g0);
    }

    @Override  // j$.time.chrono.d
    public final t t(q q0) {
        if(q0 instanceof a) {
            if(i.i(this, q0)) {
                switch(((a)q0)) {
                    case 1: 
                    case 2: 
                    case 3: {
                        return this.a.t(q0);
                    }
                    case 4: {
                        t t0 = a.YEAR.o();
                        return this.W() > 0 ? t.j(1L, t0.d() - 0x777L) : t.j(1L, 0x778L - t0.e());
                    }
                    default: {
                        return B.d.K(((a)q0));
                    }
                }
            }
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return q0.B(this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            int v = C.a[((a)q0).ordinal()];
            int v1 = 1;
            if(v != 4) {
                g g0 = this.a;
                switch(v) {
                    case 5: {
                        return ((long)this.W()) * 12L + ((long)g0.Y()) - 1L;
                    }
                    case 6: {
                        return (long)this.W();
                    }
                    case 7: {
                        if(this.W() < 1) {
                            v1 = 0;
                        }
                        return (long)v1;
                    }
                    default: {
                        return g0.w(q0);
                    }
                }
            }
            int v2 = this.W();
            if(v2 < 1) {
                v2 = 1 - v2;
            }
            return (long)v2;
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new F(7, this);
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

