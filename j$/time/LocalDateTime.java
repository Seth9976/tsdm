package j$.time;

import j..time.chrono.ChronoZonedDateTime;
import j..time.chrono.b;
import j..time.chrono.e;
import j..time.chrono.i;
import j..time.format.DateTimeFormatter;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.t;
import j..util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public final class LocalDateTime implements e, Temporal, m, Serializable {
    private final g a;
    private final k b;
    public static final LocalDateTime c = null;
    public static final LocalDateTime d = null;
    private static final long serialVersionUID = 0x56266AA6A95FFF2EL;

    static {
        LocalDateTime.c = LocalDateTime.f0(g.d, k.e);
        LocalDateTime.d = LocalDateTime.f0(g.e, k.f);
    }

    private LocalDateTime(g g0, k k0) {
        this.a = g0;
        this.b = k0;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return r0 == l.f() ? this.a : i.l(this, r0);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(((g)this.c()).x(), a.EPOCH_DAY).d(this.b().j0(), a.NANO_OF_DAY);
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.chrono.e
    public final int F(e e0) {
        return e0 instanceof LocalDateTime ? this.R(((LocalDateTime)e0)) : i.c(this, e0);
    }

    private int R(LocalDateTime localDateTime0) {
        int v = this.a.R(localDateTime0.a);
        return v == 0 ? this.b.R(localDateTime0.b) : v;
    }

    // 检测为 Lambda 实现
    public static LocalDateTime S(TemporalAccessor temporalAccessor0) [...]

    public final int T() {
        return this.a.V();
    }

    public final DayOfWeek U() {
        return this.a.W();
    }

    public final int V() {
        return this.b.V();
    }

    public final int W() {
        return this.b.W();
    }

    public final int X() {
        return this.a.Y();
    }

    public final int Y() {
        return this.b.X();
    }

    public final int Z() {
        return this.b.Y();
    }

    @Override  // j$.time.chrono.e
    public final j..time.chrono.m a() {
        return ((g)this.c()).a();
    }

    public final int a0() {
        return this.a.a0();
    }

    @Override  // j$.time.chrono.e
    public final k b() {
        return this.b;
    }

    public final boolean b0(LocalDateTime localDateTime0) {
        if(d.b(localDateTime0)) {
            return this.R(localDateTime0) > 0;
        }
        int v = Long.compare(this.a.x(), localDateTime0.a.x());
        return v > 0 || v == 0 && this.b.j0() > localDateTime0.b.j0();
    }

    @Override  // j$.time.chrono.e
    public final b c() {
        return this.a;
    }

    public final boolean c0(LocalDateTime localDateTime0) {
        if(d.b(localDateTime0)) {
            return this.R(localDateTime0) < 0;
        }
        int v = Long.compare(this.a.x(), localDateTime0.a.x());
        return v < 0 || v == 0 && this.b.j0() < localDateTime0.b.j0();
    }

    @Override
    public final int compareTo(Object object0) {
        return this.F(((e)object0));
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        return this.l0(v, q0);
    }

    public static LocalDateTime d0(int v) {
        return new LocalDateTime(g.g0(v, 12, 0x1F), k.Z(0));
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.h0(v, temporalUnit0);
    }

    public static LocalDateTime e0(int v, int v1, int v2, int v3, int v4, int v5, int v6) {
        return new LocalDateTime(g.g0(v, v1, v2), k.a0(v3, v4, v5, v6));
    }

    // 去混淆评级： 低(40)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof LocalDateTime && this.a.equals(((LocalDateTime)object0).a) && this.b.equals(((LocalDateTime)object0).b);
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        long v4;
        long v3;
        boolean z = false;
        LocalDateTime localDateTime0 = LocalDateTime.S(temporal0);
        if(temporalUnit0 instanceof ChronoUnit) {
            k k0 = this.b;
            g g0 = this.a;
            if(((ChronoUnit)temporalUnit0).compareTo(ChronoUnit.DAYS) < 0) {
                g0.getClass();
                long v = localDateTime0.a.x() - g0.x();
                k k1 = localDateTime0.b;
                int v1 = Long.compare(v, 0L);
                if(v1 == 0) {
                    return k0.f(k1, temporalUnit0);
                }
                long v2 = k1.j0() - k0.j0();
                if(v1 > 0) {
                    v3 = v - 1L;
                    v4 = v2 + 86400000000000L;
                }
                else {
                    v3 = v + 1L;
                    v4 = v2 - 86400000000000L;
                }
                switch(((ChronoUnit)temporalUnit0)) {
                    case 1: {
                        return j..time.b.b(j..time.b.g(v3, 86400000000000L), v4);
                    }
                    case 2: {
                        return j..time.b.b(j..time.b.g(v3, 86400000000L), v4 / 1000L);
                    }
                    case 3: {
                        return j..time.b.b(j..time.b.g(v3, 86400000L), v4 / 1000000L);
                    }
                    case 4: {
                        return j..time.b.b(j..time.b.g(v3, 86400L), v4 / 1000000000L);
                    }
                    case 5: {
                        return j..time.b.b(j..time.b.g(v3, 0x5A0L), v4 / 60000000000L);
                    }
                    case 6: {
                        return j..time.b.b(j..time.b.g(v3, 24L), v4 / 3600000000000L);
                    }
                    case 7: {
                        return j..time.b.b(j..time.b.g(v3, 2L), v4 / 43200000000000L);
                    }
                    default: {
                        return j..time.b.b(v3, v4);
                    }
                }
            }
            g g1 = localDateTime0.a;
            g1.getClass();
            if(g0 != null) {
                z = true;
            }
            k k2 = localDateTime0.b;
            if(!z) {
                if(g1.x() > g0.x()) {
                label_37:
                    if(k2.R(k0) < 0) {
                        return g0.f(g1.l0(-1L), temporalUnit0);
                    }
                }
            }
            else if(g1.R(g0) > 0) {
                goto label_37;
            }
            if(g1.b0(g0) && k2.R(k0) > 0) {
                g1 = g1.l0(1L);
            }
            return g0.f(g1, temporalUnit0);
        }
        return temporalUnit0.between(this, localDateTime0);
    }

    public static LocalDateTime f0(g g0, k k0) {
        Objects.requireNonNull(g0, "date");
        Objects.requireNonNull(k0, "time");
        return new LocalDateTime(g0, k0);
    }

    // 去混淆评级： 中等(50)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? ((a)q0).D() || ((a)q0).T() : q0 != null && q0.t(this);
    }

    public static LocalDateTime g0(long v, int v1, z z0) {
        Objects.requireNonNull(z0, "offset");
        a.NANO_OF_SECOND.S(((long)v1));
        long v2 = v + ((long)z0.Z());
        long v3 = j..time.b.f(v2, 86400L);
        int v4 = (int)j..time.b.e(v2, 86400L);
        return new LocalDateTime(g.i0(v3), k.b0(((long)v4) * 1000000000L + ((long)v1)));
    }

    public final LocalDateTime h0(long v, TemporalUnit temporalUnit0) {
        if(temporalUnit0 instanceof ChronoUnit) {
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return this.j0(this.a, 0L, 0L, 0L, v);
                }
                case 2: {
                    LocalDateTime localDateTime0 = this.plusDays(v / 86400000000L);
                    return localDateTime0.j0(localDateTime0.a, 0L, 0L, 0L, v % 86400000000L * 1000L);
                }
                case 3: {
                    LocalDateTime localDateTime1 = this.plusDays(v / 86400000L);
                    return localDateTime1.j0(localDateTime1.a, 0L, 0L, 0L, v % 86400000L * 1000000L);
                }
                case 4: {
                    return this.i0(v);
                }
                case 5: {
                    return this.j0(this.a, 0L, v, 0L, 0L);
                }
                case 6: {
                    return this.j0(this.a, v, 0L, 0L, 0L);
                }
                case 7: {
                    LocalDateTime localDateTime2 = this.plusDays(v / 0x100L);
                    return localDateTime2.j0(localDateTime2.a, v % 0x100L * 12L, 0L, 0L, 0L);
                }
                default: {
                    return this.n0(this.a.k0(v, temporalUnit0), this.b);
                }
            }
        }
        return (LocalDateTime)temporalUnit0.o(this, v);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    public final LocalDateTime i0(long v) {
        return this.j0(this.a, 0L, 0L, v, 0L);
    }

    private LocalDateTime j0(g g0, long v, long v1, long v2, long v3) {
        k k0 = this.b;
        if((v | v1 | v2 | v3) == 0L) {
            return this.n0(g0, k0);
        }
        long v4 = k0.j0();
        long v5 = v % 24L * 3600000000000L + (v1 % 0x5A0L * 60000000000L + (v2 % 86400L * 1000000000L + v3 % 86400000000000L)) + v4;
        long v6 = j..time.b.f(v5, 86400000000000L);
        long v7 = j..time.b.e(v5, 86400000000000L);
        if(v7 != v4) {
            k0 = k.b0(v7);
        }
        return this.n0(g0.l0(v6 + (v / 24L + (v1 / 0x5A0L + (v2 / 86400L + v3 / 86400000000000L)))), k0);
    }

    public final g k0() {
        return this.a;
    }

    public final LocalDateTime l0(long v, q q0) {
        if(q0 instanceof a) {
            return ((a)q0).T() ? this.n0(this.a, this.b.l0(v, q0)) : this.n0(this.a.q0(v, q0), this.b);
        }
        return (LocalDateTime)q0.w(this, v);
    }

    public final LocalDateTime m0(g g0) {
        return this.n0(g0, this.b);
    }

    private LocalDateTime n0(g g0, k k0) {
        return this.a != g0 || this.b != k0 ? new LocalDateTime(g0, k0) : this;
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.h0(0x7FFFFFFFFFFFFFFFL, chronoUnit0).h0(1L, chronoUnit0) : this.h0(-v, chronoUnit0);
    }

    final void o0(DataOutput dataOutput0) {
        this.a.u0(dataOutput0);
        this.b.n0(dataOutput0);
    }

    @Override  // j$.time.chrono.e
    public final ChronoZonedDateTime p(ZoneId zoneId0) {
        return ZonedDateTime.of(this, zoneId0);
    }

    public static LocalDateTime parse(CharSequence charSequence0) {
        Objects.requireNonNull(DateTimeFormatter.ISO_LOCAL_DATE_TIME, "formatter");
        h h0 = (TemporalAccessor temporalAccessor0) -> {
            if(temporalAccessor0 instanceof LocalDateTime) {
                return (LocalDateTime)temporalAccessor0;
            }
            if(temporalAccessor0 instanceof ZonedDateTime) {
                return ((ZonedDateTime)temporalAccessor0).X();
            }
            if(temporalAccessor0 instanceof j..time.q) {
                return ((j..time.q)temporalAccessor0).V();
            }
            try {
                return new LocalDateTime(g.T(temporalAccessor0), k.T(temporalAccessor0));
            }
            catch(c c0) {
                throw new c("Unable to obtain LocalDateTime from TemporalAccessor: " + temporalAccessor0 + " of type " + temporalAccessor0.getClass().getName(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            }
        };
        return (LocalDateTime)DateTimeFormatter.ISO_LOCAL_DATE_TIME.d(charSequence0, h0);
    }

    public LocalDateTime plusDays(long v) {
        return this.n0(this.a.l0(v), this.b);
    }

    public LocalDateTime plusWeeks(long v) {
        return this.n0(this.a.n0(v), this.b);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        if(q0 instanceof a) {
            return ((a)q0).T() ? this.b.q(q0) : this.a.q(q0);
        }
        return l.a(this, q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(g g0) {
        return this.n0(g0, this.b);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        if(q0 instanceof a) {
            if(((a)q0).T()) {
                this.b.getClass();
                return l.d(this.b, q0);
            }
            return this.a.t(q0);
        }
        return q0.B(this);
    }

    @Override
    public final String toString() {
        return this.a.toString() + "T" + this.b.toString();
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            return ((a)q0).T() ? this.b.w(q0) : this.a.w(q0);
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new u(5, this);
    }
}

