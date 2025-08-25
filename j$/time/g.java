package j$.time;

import j..time.chrono.b;
import j..time.chrono.e;
import j..time.chrono.i;
import j..time.chrono.n;
import j..time.chrono.u;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.p;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public final class g implements b, Temporal, m, Serializable {
    private final int a;
    private final short b;
    private final short c;
    public static final g d = null;
    public static final g e = null;
    private static final long serialVersionUID = 0x28D617B1D8F33F1EL;

    static {
        g.d = g.g0(0xC4653601, 1, 1);
        g.e = g.g0(0x3B9AC9FF, 12, 0x1F);
        g.g0(1970, 1, 1);
    }

    private g(int v, int v1, int v2) {
        this.a = v;
        this.b = (short)v1;
        this.c = (short)v2;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return r0 == l.f() ? this : i.k(this, r0);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return i.a(this, temporal0);
    }

    @Override  // j$.time.chrono.b
    public final n E() {
        return this.a < 1 ? u.BCE : u.CE;
    }

    @Override  // j$.time.chrono.b
    public final b I(p p0) {
        if(p0 instanceof t) {
            return this.m0(((t)p0).d()).l0(((long)((t)p0).a()));
        }
        Objects.requireNonNull(p0, "amountToAdd");
        return (g)p0.o(this);
    }

    @Override  // j$.time.chrono.b
    public final b M(long v, TemporalUnit temporalUnit0) {
        return this.k0(-1L, ((ChronoUnit)temporalUnit0));
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.chrono.b
    public final int O(b b0) {
        return b0 instanceof g ? this.R(((g)b0)) : i.b(this, b0);
    }

    final int R(g g0) {
        int v = this.a - g0.a;
        if(v == 0) {
            int v1 = this.b - g0.b;
            return v1 == 0 ? this.c - g0.c : v1;
        }
        return v;
    }

    private static g S(int v, int v1, int v2) {
        int v3 = 28;
        if(v2 > 28) {
            switch(v1) {
                case 2: {
                    j..time.chrono.t.d.getClass();
                    if(j..time.chrono.t.S(v)) {
                        v3 = 29;
                    }
                    break;
                }
                case 4: 
                case 6: 
                case 9: 
                case 11: {
                    v3 = 30;
                    break;
                }
                default: {
                    v3 = 0x1F;
                }
            }
            if(v2 > v3) {
                throw v2 == 29 ? new c("Invalid date \'February 29\' as \'" + v + "\' is not a leap year") : new c("Invalid date \'" + j..time.m.U(v1).name() + " " + v2 + "\'");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V / 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
        return new g(v, v1, v2);
    }

    public static g T(TemporalAccessor temporalAccessor0) {
        Objects.requireNonNull(temporalAccessor0, "temporal");
        g g0 = (g)temporalAccessor0.B(l.f());
        if(g0 == null) {
            throw new c("Unable to obtain LocalDate from TemporalAccessor: " + temporalAccessor0 + " of type " + temporalAccessor0.getClass().getName());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return g0;
    }

    private int U(q q0) {
        int v = this.c;
        int v1 = this.a;
        switch(((a)q0)) {
            case 1: {
                return v;
            }
            case 2: {
                return this.X();
            }
            case 3: {
                return (v - 1) / 7 + 1;
            }
            case 4: {
                return v1 < 1 ? 1 - v1 : v1;
            }
            case 5: {
                return this.W().getValue();
            }
            case 6: {
                return (v - 1) % 7 + 1;
            }
            case 7: {
                return (this.X() - 1) % 7 + 1;
            }
            case 8: {
                throw new s("Invalid field \'EpochDay\' for get() method, use getLong() instead");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            case 9: {
                return (this.X() - 1) / 7 + 1;
            }
            case 10: {
                return this.b;
            }
            case 11: {
                throw new s("Invalid field \'ProlepticMonth\' for get() method, use getLong() instead");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            case 12: {
                return v1;
            }
            case 13: {
                return v1 < 1 ? 0 : 1;
            }
            default: {
                throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
    }

    public final int V() {
        return this.c;
    }

    public final DayOfWeek W() {
        return DayOfWeek.R(((int)j..time.b.e(this.x() + 3L, 7L)) + 1);
    }

    public final int X() {
        return j..time.m.U(this.b).R(this.c0()) + this.c - 1;
    }

    public final int Y() {
        return this.b;
    }

    private long Z() {
        return ((long)this.a) * 12L + ((long)this.b) - 1L;
    }

    @Override  // j$.time.chrono.b
    public final j..time.chrono.m a() {
        return j..time.chrono.t.d;
    }

    public final int a0() {
        return this.a;
    }

    // 去混淆评级： 低(20)
    public final boolean b0(b b0) {
        return b0 instanceof g ? this.R(((g)b0)) < 0 : this.x() < b0.x();
    }

    public final boolean c0() {
        j..time.chrono.t.d.getClass();
        return j..time.chrono.t.S(this.a);
    }

    @Override
    public final int compareTo(Object object0) {
        return this.O(((b)object0));
    }

    @Override  // j$.time.chrono.b
    public final b d(long v, q q0) {
        return this.q0(v, q0);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        return this.q0(v, q0);
    }

    public final int d0() {
        switch(this.b) {
            case 2: {
                return this.c0() ? 29 : 28;
            }
            case 4: 
            case 6: 
            case 9: 
            case 11: {
                return 30;
            }
            default: {
                return 0x1F;
            }
        }
    }

    @Override  // j$.time.chrono.b
    public final b e(long v, TemporalUnit temporalUnit0) {
        return this.k0(v, temporalUnit0);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.k0(v, temporalUnit0);
    }

    private long e0(g g0) {
        return (g0.Z() * 0x20L + ((long)g0.c) - (this.Z() * 0x20L + ((long)this.c))) / 0x20L;
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.chrono.b
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof g && this.R(((g)object0)) == 0;
    }

    @Override  // j$.time.temporal.Temporal, j$.time.chrono.b
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        g g0 = g.T(temporal0);
        if(temporalUnit0 instanceof ChronoUnit) {
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return g0.x() - this.x();
                }
                case 2: {
                    return (g0.x() - this.x()) / 7L;
                }
                case 3: {
                    return this.e0(g0);
                }
                case 4: {
                    return this.e0(g0) / 12L;
                }
                case 5: {
                    return this.e0(g0) / 120L;
                }
                case 6: {
                    return this.e0(g0) / 1200L;
                }
                case 7: {
                    return this.e0(g0) / 12000L;
                }
                case 8: {
                    return g0.w(a.ERA) - this.w(a.ERA);
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return temporalUnit0.between(this, g0);
    }

    public static g f0(j..time.b b0) {
        Objects.requireNonNull(b0, "clock");
        Instant instant0 = Instant.V(System.currentTimeMillis());
        ZoneId zoneId0 = b0.a();
        Objects.requireNonNull(instant0, "instant");
        Objects.requireNonNull(zoneId0, "zone");
        return g.i0(j..time.b.f(instant0.T() + ((long)zoneId0.S().d(instant0).Z()), 86400L));
    }

    @Override  // j$.time.chrono.b, j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return i.i(this, q0);
    }

    public static g g0(int v, int v1, int v2) {
        a.YEAR.S(((long)v));
        a.MONTH_OF_YEAR.S(((long)v1));
        a.DAY_OF_MONTH.S(((long)v2));
        return g.S(v, v1, v2);
    }

    public static g h0(int v, j..time.m m0, int v1) {
        a.YEAR.S(((long)v));
        Objects.requireNonNull(m0, "month");
        a.DAY_OF_MONTH.S(((long)v1));
        return g.S(v, m0.getValue(), v1);
    }

    @Override  // j$.time.chrono.b
    public final int hashCode() {
        return (this.a << 11) + (this.b << 6) + this.c ^ this.a & 0xFFFFF800;
    }

    public static g i0(long v) {
        long v3;
        a.EPOCH_DAY.S(v);
        long v1 = v + 0xAFA6CL;
        if(v1 < 0L) {
            long v2 = (v + 0xAFA6DL) / 146097L - 1L;
            v3 = v2 * 400L;
            v1 += -v2 * 146097L;
        }
        else {
            v3 = 0L;
        }
        long v4 = (v1 * 400L + 0x24FL) / 146097L;
        long v5 = v1 - (v4 / 400L + (v4 / 4L + v4 * 365L - v4 / 100L));
        if(v5 < 0L) {
            --v4;
            v5 = v1 - (v4 / 400L + (v4 / 4L + 365L * v4 - v4 / 100L));
        }
        int v6 = (((int)v5) * 5 + 2) / 0x99;
        return new g(a.YEAR.R(v4 + v3 + ((long)(v6 / 10))), (v6 + 2) % 12 + 1, ((int)v5) - (v6 * 306 + 5) / 10 + 1);
    }

    public static g j0(int v, int v1) {
        a.YEAR.S(((long)v));
        a.DAY_OF_YEAR.S(((long)v1));
        j..time.chrono.t.d.getClass();
        boolean z = j..time.chrono.t.S(v);
        if(v1 == 366 && !z) {
            throw new c("Invalid date \'DayOfYear 366\' as \'" + v + "\' is not a leap year");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        j..time.m m0 = j..time.m.U((v1 - 1) / 0x1F + 1);
        if(v1 > m0.S(z) + m0.R(z) - 1) {
            m0 = m0.V();
        }
        return new g(v, m0.getValue(), v1 - m0.R(z) + 1);
    }

    public final g k0(long v, TemporalUnit temporalUnit0) {
        if(temporalUnit0 instanceof ChronoUnit) {
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return this.l0(v);
                }
                case 2: {
                    return this.n0(v);
                }
                case 3: {
                    return this.m0(v);
                }
                case 4: {
                    return this.o0(v);
                }
                case 5: {
                    return this.o0(j..time.b.g(v, 10L));
                }
                case 6: {
                    return this.o0(j..time.b.g(v, 100L));
                }
                case 7: {
                    return this.o0(j..time.b.g(v, 1000L));
                }
                case 8: {
                    return this.q0(j..time.b.b(this.w(a.ERA), v), a.ERA);
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (g)temporalUnit0.o(this, v);
    }

    @Override  // j$.time.chrono.b
    public final b l(m m0) {
        return this.r0(m0);
    }

    public final g l0(long v) {
        if(v == 0L) {
            return this;
        }
        long v1 = ((long)this.c) + v;
        if(v1 > 0L) {
            int v2 = this.b;
            int v3 = this.a;
            if(v1 <= 28L) {
                return new g(v3, v2, ((int)v1));
            }
            if(v1 <= 59L) {
                long v4 = (long)this.d0();
                if(v1 <= v4) {
                    return new g(v3, v2, ((int)v1));
                }
                if(v2 < 12) {
                    return new g(v3, v2 + 1, ((int)(v1 - v4)));
                }
                a.YEAR.S(((long)(v3 + 1)));
                return new g(v3 + 1, 1, ((int)(v1 - v4)));
            }
        }
        return g.i0(j..time.b.b(this.x(), v));
    }

    public final g m0(long v) {
        if(v == 0L) {
            return this;
        }
        long v1 = ((long)this.a) * 12L + ((long)(this.b - 1)) + v;
        long v2 = j..time.b.f(v1, 12L);
        return g.p0(a.YEAR.R(v2), ((int)j..time.b.e(v1, 12L)) + 1, this.c);
    }

    public final g n0(long v) {
        return this.l0(j..time.b.g(v, 7L));
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.k0(0x7FFFFFFFFFFFFFFFL, chronoUnit0).k0(1L, chronoUnit0) : this.k0(-v, chronoUnit0);
    }

    public final g o0(long v) {
        return v == 0L ? this : g.p0(a.YEAR.R(((long)this.a) + v), this.b, this.c);
    }

    private static g p0(int v, int v1, int v2) {
        switch(v1) {
            case 2: {
                j..time.chrono.t.d.getClass();
                return j..time.chrono.t.S(v) ? new g(v, 2, Math.min(v2, 29)) : new g(v, 2, Math.min(v2, 28));
            }
            case 4: 
            case 6: 
            case 9: 
            case 11: {
                return new g(v, v1, Math.min(v2, 30));
            }
            default: {
                return new g(v, v1, v2);
            }
        }
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return q0 instanceof a ? this.U(q0) : l.a(this, q0);
    }

    public final g q0(long v, q q0) {
        if(q0 instanceof a) {
            ((a)q0).S(v);
            int v1 = this.c;
            int v2 = this.b;
            int v3 = this.a;
            switch(((a)q0)) {
                case 1: {
                    return v1 == ((int)v) ? this : g.g0(v3, v2, ((int)v));
                }
                case 2: {
                    return this.s0(((int)v));
                }
                case 3: {
                    return this.n0(v - this.w(a.ALIGNED_WEEK_OF_MONTH));
                }
                case 4: {
                    if(v3 < 1) {
                        v = 1L - v;
                    }
                    return this.t0(((int)v));
                }
                case 5: {
                    return this.l0(v - ((long)this.W().getValue()));
                }
                case 6: {
                    return this.l0(v - this.w(a.ALIGNED_DAY_OF_WEEK_IN_MONTH));
                }
                case 7: {
                    return this.l0(v - this.w(a.ALIGNED_DAY_OF_WEEK_IN_YEAR));
                }
                case 8: {
                    return g.i0(v);
                }
                case 9: {
                    return this.n0(v - this.w(a.ALIGNED_WEEK_OF_YEAR));
                }
                case 10: {
                    if(v2 != ((int)v)) {
                        a.MONTH_OF_YEAR.S(((long)(((int)v))));
                        return g.p0(v3, ((int)v), v1);
                    }
                    return this;
                }
                case 11: {
                    return this.m0(v - this.Z());
                }
                case 12: {
                    return this.t0(((int)v));
                }
                case 13: {
                    return this.w(a.ERA) == v ? this : this.t0(1 - v3);
                }
                default: {
                    throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (g)q0.w(this, v);
    }

    // 去混淆评级： 低(20)
    public final g r0(m m0) {
        return m0 instanceof g ? ((g)m0) : ((g)m0.D(this));
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(g g0) {
        return this.r0(g0);
    }

    public final g s0(int v) {
        return this.X() == v ? this : g.j0(this.a, v);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final j..time.temporal.t t(q q0) {
        if(q0 instanceof a) {
            if(((a)q0).D()) {
                switch(((a)q0)) {
                    case 1: {
                        return j..time.temporal.t.j(1L, this.d0());
                    }
                    case 2: {
                        return this.c0() ? j..time.temporal.t.j(1L, 366L) : j..time.temporal.t.j(1L, 365L);
                    }
                    case 3: {
                        return j..time.m.U(this.b) != j..time.m.FEBRUARY || this.c0() ? j..time.temporal.t.j(1L, 5L) : j..time.temporal.t.j(1L, 4L);
                    }
                    case 4: {
                        return this.a > 0 ? j..time.temporal.t.j(1L, 0x3B9AC9FFL) : j..time.temporal.t.j(1L, 1000000000L);
                    }
                    default: {
                        return ((a)q0).o();
                    }
                }
            }
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return q0.B(this);
    }

    public final g t0(int v) {
        if(this.a == v) {
            return this;
        }
        a.YEAR.S(((long)v));
        return g.p0(v, this.b, this.c);
    }

    @Override  // j$.time.chrono.b
    public final String toString() {
        int v = this.a;
        StringBuilder stringBuilder0 = new StringBuilder(10);
        if(Math.abs(v) >= 1000) {
            if(v > 0x270F) {
                stringBuilder0.append('+');
            }
            stringBuilder0.append(v);
        }
        else if(v < 0) {
            stringBuilder0.append(v - 10000);
            stringBuilder0.deleteCharAt(1);
        }
        else {
            stringBuilder0.append(v + 10000);
            stringBuilder0.deleteCharAt(0);
        }
        String s = "-";
        stringBuilder0.append((this.b >= 10 ? "-" : "-0"));
        stringBuilder0.append(this.b);
        int v1 = this.c;
        if(v1 < 10) {
            s = "-0";
        }
        stringBuilder0.append(s);
        stringBuilder0.append(v1);
        return stringBuilder0.toString();
    }

    final void u0(DataOutput dataOutput0) {
        dataOutput0.writeInt(this.a);
        dataOutput0.writeByte(((int)this.b));
        dataOutput0.writeByte(((int)this.c));
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            if(q0 == a.EPOCH_DAY) {
                return this.x();
            }
            return q0 == a.PROLEPTIC_MONTH ? this.Z() : ((long)this.U(q0));
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new j..time.u(3, this);
    }

    @Override  // j$.time.chrono.b
    public final long x() {
        long v = (long)this.a;
        long v1 = (0x16FL * ((long)this.b) - 362L) / 12L + (v < 0L ? 365L * v - (v / -400L + (v / -4L - v / -100L)) : (v + 0x18FL) / 400L + ((v + 3L) / 4L - (v + 99L) / 100L) + 365L * v) + ((long)(this.c - 1));
        if(((long)this.b) > 2L) {
            if(!this.c0()) {
                return v1 - 0xAFAAAL;
            }
            --v1;
        }
        return v1 - 0xAFAA8L;
    }

    @Override  // j$.time.chrono.b
    public final e z(k k0) {
        return LocalDateTime.f0(this, k0);
    }
}

