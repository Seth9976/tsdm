package j$.time;

import j..time.chrono.ChronoZonedDateTime;
import j..time.chrono.e;
import j..time.chrono.i;
import j..time.chrono.m;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..time.temporal.t;
import j..time.zone.b;
import j..time.zone.f;
import j..util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;

public final class ZonedDateTime implements ChronoZonedDateTime, Temporal, Serializable {
    private final LocalDateTime a;
    private final z b;
    private final ZoneId c;
    private static final long serialVersionUID = -6260982410461394882L;

    private ZonedDateTime(LocalDateTime localDateTime0, ZoneId zoneId0, z z0) {
        this.a = localDateTime0;
        this.b = z0;
        this.c = zoneId0;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return r0 == l.f() ? this.a.k0() : i.m(this, r0);
    }

    private static ZonedDateTime D(long v, int v1, ZoneId zoneId0) {
        z z0 = zoneId0.S().d(Instant.X(v, v1));
        return new ZonedDateTime(LocalDateTime.g0(v, v1, z0), zoneId0, z0);
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final e G() {
        return this.a;
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final long Q() {
        return i.p(this);
    }

    public static ZonedDateTime R(Temporal temporal0) {
        if(temporal0 instanceof ZonedDateTime) {
            return (ZonedDateTime)temporal0;
        }
        try {
            ZoneId zoneId0 = ZoneId.R(temporal0);
            return temporal0.g(a.INSTANT_SECONDS) ? ZonedDateTime.D(temporal0.w(a.INSTANT_SECONDS), temporal0.q(a.NANO_OF_SECOND), zoneId0) : ZonedDateTime.of(LocalDateTime.f0(g.T(temporal0), k.T(temporal0)), zoneId0);
        }
        catch(c c0) {
        }
        throw new c("Unable to obtain ZonedDateTime from TemporalAccessor: " + temporal0 + " of type " + temporal0.getClass().getName(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
    }

    public static ZonedDateTime S(Instant instant0, ZoneId zoneId0) {
        Objects.requireNonNull(instant0, "instant");
        Objects.requireNonNull(zoneId0, "zone");
        return ZonedDateTime.D(instant0.T(), instant0.U(), zoneId0);
    }

    public static ZonedDateTime T(LocalDateTime localDateTime0, ZoneId zoneId0, z z0) {
        Objects.requireNonNull(localDateTime0, "localDateTime");
        Objects.requireNonNull(zoneId0, "zone");
        if(zoneId0 instanceof z) {
            return new ZonedDateTime(localDateTime0, zoneId0, ((z)zoneId0));
        }
        f f0 = zoneId0.S();
        List list0 = f0.g(localDateTime0);
        if(list0.size() == 1) {
            return new ZonedDateTime(localDateTime0, zoneId0, ((z)list0.get(0)));
        }
        if(list0.size() == 0) {
            b b0 = f0.f(localDateTime0);
            return new ZonedDateTime(localDateTime0.i0(b0.s().s()), zoneId0, b0.t());
        }
        if(z0 == null || !list0.contains(z0)) {
            z0 = (z)Objects.requireNonNull(((z)list0.get(0)), "offset");
        }
        return new ZonedDateTime(localDateTime0, zoneId0, z0);
    }

    public final ZonedDateTime U(long v, TemporalUnit temporalUnit0) {
        if(temporalUnit0 instanceof ChronoUnit) {
            LocalDateTime localDateTime0 = this.a;
            if(((ChronoUnit)temporalUnit0).compareTo(ChronoUnit.DAYS) >= 0 && ((ChronoUnit)temporalUnit0) != ChronoUnit.FOREVER) {
                return this.W(localDateTime0.h0(v, temporalUnit0));
            }
            LocalDateTime localDateTime1 = localDateTime0.h0(v, temporalUnit0);
            Objects.requireNonNull(localDateTime1, "localDateTime");
            z z0 = this.b;
            Objects.requireNonNull(z0, "offset");
            ZoneId zoneId0 = this.c;
            Objects.requireNonNull(zoneId0, "zone");
            if(zoneId0.S().g(localDateTime1).contains(z0)) {
                return new ZonedDateTime(localDateTime1, zoneId0, z0);
            }
            localDateTime1.getClass();
            return ZonedDateTime.D(i.o(localDateTime1, z0), localDateTime1.Y(), zoneId0);
        }
        return (ZonedDateTime)temporalUnit0.o(this, v);
    }

    static ZonedDateTime V(ObjectInput objectInput0) {
        LocalDateTime localDateTime0 = LocalDateTime.f0(g.g0(objectInput0.readInt(), objectInput0.readByte(), objectInput0.readByte()), k.i0(objectInput0));
        z z0 = z.e0(objectInput0);
        ZoneId zoneId0 = (ZoneId)u.a(objectInput0);
        Objects.requireNonNull(localDateTime0, "localDateTime");
        Objects.requireNonNull(z0, "offset");
        Objects.requireNonNull(zoneId0, "zone");
        if(zoneId0 instanceof z && !z0.equals(zoneId0)) {
            throw new IllegalArgumentException("ZoneId must match ZoneOffset");
        }
        return new ZonedDateTime(localDateTime0, zoneId0, z0);
    }

    private ZonedDateTime W(LocalDateTime localDateTime0) {
        return ZonedDateTime.T(localDateTime0, this.c, this.b);
    }

    public final LocalDateTime X() {
        return this.a;
    }

    public final ZonedDateTime Y(ZoneId zoneId0) {
        Objects.requireNonNull(zoneId0, "zone");
        if(this.c.equals(zoneId0)) {
            return this;
        }
        this.a.getClass();
        return ZonedDateTime.D(i.o(this.a, this.b), this.a.Y(), zoneId0);
    }

    final void Z(DataOutput dataOutput0) {
        this.a.o0(dataOutput0);
        this.b.f0(dataOutput0);
        this.c.W(((ObjectOutput)dataOutput0));
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final m a() {
        return ((g)this.c()).a();
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final k b() {
        return this.a.b();
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final j..time.chrono.b c() {
        return this.a.k0();
    }

    @Override
    public final int compareTo(Object object0) {
        return i.d(this, ((ChronoZonedDateTime)object0));
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        if(q0 instanceof a) {
            int v1 = B.a[((a)q0).ordinal()];
            ZoneId zoneId0 = this.c;
            if(v1 != 1) {
                LocalDateTime localDateTime0 = this.a;
                if(v1 != 2) {
                    return this.W(localDateTime0.l0(v, q0));
                }
                z z0 = z.c0(((a)q0).R(v));
                return z0.equals(this.b) || !zoneId0.S().g(localDateTime0).contains(z0) ? this : new ZonedDateTime(localDateTime0, zoneId0, z0);
            }
            return ZonedDateTime.D(v, this.getNano(), zoneId0);
        }
        return (ZonedDateTime)q0.w(this, v);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.U(v, temporalUnit0);
    }

    // 去混淆评级： 中等(50)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof ZonedDateTime && this.a.equals(((ZonedDateTime)object0).a) && this.b.equals(((ZonedDateTime)object0).b) && this.c.equals(((ZonedDateTime)object0).c);
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        ZonedDateTime zonedDateTime0 = ZonedDateTime.R(temporal0);
        if(temporalUnit0 instanceof ChronoUnit) {
            ZonedDateTime zonedDateTime1 = zonedDateTime0.Y(this.c);
            return ((ChronoUnit)temporalUnit0).compareTo(ChronoUnit.DAYS) < 0 || ((ChronoUnit)temporalUnit0) == ChronoUnit.FOREVER ? j..time.q.R(this.a, this.b).f(j..time.q.R(zonedDateTime1.a, zonedDateTime1.b), temporalUnit0) : this.a.f(zonedDateTime1.a, temporalUnit0);
        }
        return temporalUnit0.between(this, zonedDateTime0);
    }

    // 去混淆评级： 低(30)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a || q0 != null && q0.t(this);
    }

    public int getDayOfMonth() {
        return this.a.T();
    }

    public DayOfWeek getDayOfWeek() {
        return this.a.U();
    }

    public int getHour() {
        return this.a.V();
    }

    public int getMinute() {
        return this.a.W();
    }

    public int getMonthValue() {
        return this.a.X();
    }

    public int getNano() {
        return this.a.Y();
    }

    public int getSecond() {
        return this.a.Z();
    }

    public int getYear() {
        return this.a.a0();
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode() ^ Integer.rotateLeft(this.c.hashCode(), 3);
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final z i() {
        return this.b;
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final boolean isBefore(ChronoZonedDateTime chronoZonedDateTime0) {
        return i.h(this, chronoZonedDateTime0);
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime j(ZoneId zoneId0) {
        return this.Y(zoneId0);
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime k(ZoneId zoneId0) {
        Objects.requireNonNull(zoneId0, "zone");
        return this.c.equals(zoneId0) ? this : ZonedDateTime.T(this.a, zoneId0, this.b);
    }

    public static ZonedDateTime now(ZoneId zoneId0) {
        Objects.requireNonNull(zoneId0, "zone");
        j..time.a a0 = zoneId0 == z.f ? j..time.a.b : new j..time.a(zoneId0);
        Objects.requireNonNull(a0, "clock");
        a0.getClass();
        return ZonedDateTime.S(Instant.V(System.currentTimeMillis()), a0.a());
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.U(0x7FFFFFFFFFFFFFFFL, chronoUnit0).U(1L, chronoUnit0) : this.U(-v, chronoUnit0);
    }

    public static ZonedDateTime of(int v, int v1, int v2, int v3, int v4, int v5, int v6, ZoneId zoneId0) {
        return ZonedDateTime.T(LocalDateTime.e0(v, v1, v2, v3, v4, v5, v6), zoneId0, null);
    }

    public static ZonedDateTime of(LocalDateTime localDateTime0, ZoneId zoneId0) {
        return ZonedDateTime.T(localDateTime0, zoneId0, null);
    }

    public ZonedDateTime plusDays(long v) {
        return this.W(this.a.plusDays(v));
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        if(q0 instanceof a) {
            switch(((a)q0)) {
                case 1: {
                    throw new s("Invalid field \'InstantSeconds\' for get() method, use getLong() instead");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                case 2: {
                    return this.b.Z();
                }
                default: {
                    return this.a.q(q0);
                }
            }
        }
        return i.e(this, q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(g g0) {
        return this.W(LocalDateTime.f0(g0, this.a.b()));
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        if(q0 instanceof a) {
            return q0 == a.INSTANT_SECONDS || q0 == a.OFFSET_SECONDS ? ((a)q0).o() : this.a.t(q0);
        }
        return q0.B(this);
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final Instant toInstant() {
        return Instant.X(this.Q(), this.b().X());
    }

    @Override
    public final String toString() {
        String s = this.a.toString() + this.b.toString();
        return this.b == this.c ? s : s + "[" + this.c.toString() + "]";
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final ZoneId u() {
        return this.c;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            switch(((a)q0)) {
                case 1: {
                    return i.p(this);
                }
                case 2: {
                    return (long)this.b.Z();
                }
                default: {
                    return this.a.w(q0);
                }
            }
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new u(6, this);
    }
}

