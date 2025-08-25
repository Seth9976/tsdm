package j$.time.chrono;

import j..time.g;
import j..time.k;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.q;
import j..time.temporal.t;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;

public final class r extends d {
    private final transient p a;
    private final transient int b;
    private final transient int c;
    private final transient int d;
    private static final long serialVersionUID = -5207853542612002020L;

    private r(p p0, int v, int v1, int v2) {
        p0.W(v, v1, v2);
        this.a = p0;
        this.b = v;
        this.c = v1;
        this.d = v2;
    }

    private r(p p0, long v) {
        int[] arr_v = p0.X(((int)v));
        this.a = p0;
        this.b = arr_v[0];
        this.c = arr_v[1];
        this.d = arr_v[2];
    }

    @Override  // j$.time.chrono.d
    public final n E() {
        return s.AH;
    }

    @Override  // j$.time.chrono.d
    public final b I(j..time.temporal.p p0) {
        return (r)super.I(p0);
    }

    @Override  // j$.time.chrono.d
    public final b M(long v, TemporalUnit temporalUnit0) {
        return (r)super.M(v, temporalUnit0);
    }

    @Override  // j$.time.chrono.d
    final b T(long v) {
        return this.a0(v);
    }

    @Override  // j$.time.chrono.d
    final b U(long v) {
        return this.b0(v);
    }

    @Override  // j$.time.chrono.d
    final b V(long v) {
        if(v == 0L) {
            return this;
        }
        long v1 = ((long)this.b) + ((long)(((int)v)));
        if(v1 != ((long)(((int)v1)))) {
            throw new ArithmeticException();
        }
        return this.c0(((int)v1), this.c, this.d);
    }

    private int W() {
        return this.a.V(this.b, this.c) + this.d;
    }

    public final int X() {
        return this.a.Z(this.b);
    }

    static r Y(p p0, int v, int v1, int v2) {
        return new r(p0, v, v1, v2);
    }

    static r Z(p p0, long v) {
        return new r(p0, v);
    }

    @Override  // j$.time.chrono.b
    public final m a() {
        return this.a;
    }

    final r a0(long v) {
        long v1 = this.x();
        return new r(this.a, v1 + v);
    }

    final r b0(long v) {
        if(v == 0L) {
            return this;
        }
        long v1 = ((long)this.b) * 12L + ((long)(this.c - 1)) + v;
        long v2 = j..time.b.f(v1, 12L);
        return this.c0(this.a.T(v2), ((int)j..time.b.e(v1, 12L)) + 1, this.d);
    }

    private r c0(int v, int v1, int v2) {
        p p0 = this.a;
        int v3 = p0.Y(v, v1);
        if(v2 > v3) {
            v2 = v3;
        }
        return new r(p0, v, v1, v2);
    }

    @Override  // j$.time.chrono.d
    public final b d(long v, q q0) {
        return this.d0(v, q0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal d(long v, q q0) {
        return this.d0(v, q0);
    }

    public final r d0(long v, q q0) {
        if(q0 instanceof a) {
            p p0 = this.a;
            p0.K(((a)q0)).b(v, ((a)q0));
            int v1 = (int)v;
            int v2 = this.d;
            int v3 = this.c;
            int v4 = this.b;
            switch(((a)q0)) {
                case 1: {
                    return this.c0(v4, v3, v1);
                }
                case 2: {
                    return this.a0(((long)(Math.min(v1, this.X()) - this.W())));
                }
                case 3: {
                    return this.a0((v - this.w(a.ALIGNED_WEEK_OF_MONTH)) * 7L);
                }
                case 4: {
                    return this.a0(v - ((long)(((int)j..time.b.e(this.x() + 3L, 7L)) + 1)));
                }
                case 5: {
                    return this.a0(v - this.w(a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                }
                case 6: {
                    return this.a0(v - this.w(a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                }
                case 7: {
                    return new r(p0, v);
                }
                case 8: {
                    return this.a0((v - this.w(a.ALIGNED_WEEK_OF_YEAR)) * 7L);
                }
                case 9: {
                    return this.c0(v4, v1, v2);
                }
                case 10: {
                    return this.b0(v - (((long)v4) * 12L + ((long)v3) - 1L));
                }
                case 11: {
                    if(v4 < 1) {
                        v1 = 1 - v1;
                    }
                    return this.c0(v1, v3, v2);
                }
                case 12: {
                    return this.c0(v1, v3, v2);
                }
                case 13: {
                    return this.c0(1 - v4, v3, v2);
                }
                default: {
                    throw new j..time.temporal.s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (r)super.d(v, q0);
    }

    @Override  // j$.time.chrono.d
    public final b e(long v, TemporalUnit temporalUnit0) {
        return (r)super.e(v, temporalUnit0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return (r)super.e(v, temporalUnit0);
    }

    // 去混淆评级： 低(30)
    @Override  // j$.time.chrono.d
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof r && this.b == ((r)object0).b && this.c == ((r)object0).c && this.d == ((r)object0).d && this.a.equals(((r)object0).a);
    }

    @Override  // j$.time.chrono.d
    public final int hashCode() {
        this.a.getClass();
        return (this.b << 11) + (this.c << 6) + this.d ^ (this.b & 0xFFFFF800 ^ 2100100019);
    }

    @Override  // j$.time.chrono.d
    public final b l(j..time.temporal.m m0) {
        return (r)super.l(m0);
    }

    @Override  // j$.time.chrono.d
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return (r)super.M(v, chronoUnit0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.chrono.d
    public final Temporal s(g g0) {
        return (r)super.l(g0);
    }

    @Override  // j$.time.chrono.d
    public final t t(q q0) {
        if(q0 instanceof a) {
            if(i.i(this, q0)) {
                p p0 = this.a;
                switch(((a)q0)) {
                    case 1: {
                        return t.j(1L, p0.Y(this.b, this.c));
                    }
                    case 2: {
                        return t.j(1L, this.X());
                    }
                    case 3: {
                        return t.j(1L, 5L);
                    }
                    default: {
                        return p0.K(((a)q0));
                    }
                }
            }
            throw new j..time.temporal.s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return q0.B(this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            int v = this.c;
            int v1 = 1;
            int v2 = this.d;
            int v3 = this.b;
            switch(((a)q0)) {
                case 1: {
                    return (long)v2;
                }
                case 2: {
                    return (long)this.W();
                }
                case 3: {
                    return (long)((v2 - 1) / 7 + 1);
                }
                case 4: {
                    return (long)(((int)j..time.b.e(this.x() + 3L, 7L)) + 1);
                }
                case 5: {
                    return (long)((v2 - 1) % 7 + 1);
                }
                case 6: {
                    return (long)((this.W() - 1) % 7 + 1);
                }
                case 7: {
                    return this.x();
                }
                case 8: {
                    return (long)((this.W() - 1) / 7 + 1);
                }
                case 9: {
                    return (long)v;
                }
                case 10: {
                    return ((long)v3) * 12L + ((long)v) - 1L;
                }
                case 11: {
                    return (long)v3;
                }
                case 12: {
                    return (long)v3;
                }
                case 13: {
                    if(v3 <= 1) {
                        v1 = 0;
                    }
                    return (long)v1;
                }
                default: {
                    throw new j..time.temporal.s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return q0.s(this);
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        objectOutput0.writeObject(this.a);
        objectOutput0.writeInt(l.a(this, a.YEAR));
        objectOutput0.writeByte(l.a(this, a.MONTH_OF_YEAR));
        objectOutput0.writeByte(l.a(this, a.DAY_OF_MONTH));
    }

    private Object writeReplace() {
        return new F(6, this);
    }

    @Override  // j$.time.chrono.d
    public final long x() {
        return this.a.W(this.b, this.c, this.d);
    }

    @Override  // j$.time.chrono.d
    public final e z(k k0) {
        return j..time.chrono.g.S(this, k0);
    }
}

