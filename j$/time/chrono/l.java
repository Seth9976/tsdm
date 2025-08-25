package j$.time.chrono;

import j..time.Instant;
import j..time.LocalDateTime;
import j..time.ZoneId;
import j..time.k;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.t;
import j..time.z;
import j..time.zone.b;
import j..time.zone.f;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.List;

final class l implements ChronoZonedDateTime, Serializable {
    private final transient g a;
    private final transient z b;
    private final transient ZoneId c;
    private static final long serialVersionUID = 0xB6FA480E92B4D959L;

    private l(ZoneId zoneId0, z z0, g g0) {
        this.a = (g)Objects.requireNonNull(g0, "dateTime");
        this.b = (z)Objects.requireNonNull(z0, "offset");
        this.c = (ZoneId)Objects.requireNonNull(zoneId0, "zone");
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return i.m(this, r0);
    }

    static l D(m m0, Temporal temporal0) {
        if(!m0.equals(((l)temporal0).a())) {
            throw new ClassCastException("Chronology mismatch, required: " + m0.n() + ", actual: " + ((l)temporal0).a().n());
        }
        return (l)temporal0;
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final e G() {
        return this.a;
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final long Q() {
        return i.p(this);
    }

    static ChronoZonedDateTime R(ZoneId zoneId0, z z0, g g0) {
        Objects.requireNonNull(g0, "localDateTime");
        Objects.requireNonNull(zoneId0, "zone");
        if(zoneId0 instanceof z) {
            return new l(zoneId0, ((z)zoneId0), g0);
        }
        f f0 = zoneId0.S();
        LocalDateTime localDateTime0 = LocalDateTime.S(g0);
        List list0 = f0.g(localDateTime0);
        if(list0.size() == 1) {
            z0 = (z)list0.get(0);
        }
        else if(list0.size() == 0) {
            b b0 = f0.f(localDateTime0);
            g0 = g0.U(b0.s().s());
            z0 = b0.t();
        }
        else if(z0 == null || !list0.contains(z0)) {
            z0 = (z)list0.get(0);
        }
        Objects.requireNonNull(z0, "offset");
        return new l(zoneId0, z0, g0);
    }

    static l S(m m0, Instant instant0, ZoneId zoneId0) {
        z z0 = zoneId0.S().d(instant0);
        Objects.requireNonNull(z0, "offset");
        return new l(zoneId0, z0, ((g)m0.C(LocalDateTime.g0(instant0.T(), instant0.U(), z0))));
    }

    public final ChronoZonedDateTime T(long v, TemporalUnit temporalUnit0) {
        if(temporalUnit0 instanceof ChronoUnit) {
            g g0 = this.a.T(v, temporalUnit0);
            return l.D(this.a(), g0.D(this));
        }
        return l.D(this.a(), temporalUnit0.o(this, v));
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final m a() {
        return this.c().a();
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final k b() {
        return ((g)this.G()).b();
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final j..time.chrono.b c() {
        return ((g)this.G()).c();
    }

    @Override
    public final int compareTo(Object object0) {
        return i.d(this, ((ChronoZonedDateTime)object0));
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        if(q0 instanceof a) {
            int v1 = j..time.chrono.k.a[((a)q0).ordinal()];
            if(v1 != 1) {
                ZoneId zoneId0 = this.c;
                g g0 = this.a;
                if(v1 != 2) {
                    g g1 = g0.X(v, q0);
                    return l.R(zoneId0, this.b, g1);
                }
                Instant instant0 = g0.W(z.c0(((a)q0).R(v)));
                return l.S(this.a(), instant0, zoneId0);
            }
            return this.T(v - i.p(this), ChronoUnit.SECONDS);
        }
        return l.D(this.a(), q0.w(this, v));
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.T(v, temporalUnit0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof ChronoZonedDateTime && i.d(this, ((ChronoZonedDateTime)object0)) == 0;
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        Objects.requireNonNull(temporal0, "endExclusive");
        ChronoZonedDateTime chronoZonedDateTime0 = this.a().A(temporal0);
        if(temporalUnit0 instanceof ChronoUnit) {
            e e0 = chronoZonedDateTime0.j(this.b).G();
            return this.a.f(e0, temporalUnit0);
        }
        Objects.requireNonNull(temporalUnit0, "unit");
        return temporalUnit0.between(this, chronoZonedDateTime0);
    }

    // 去混淆评级： 低(30)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a || q0 != null && q0.t(this);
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
        Objects.requireNonNull(zoneId0, "zone");
        if(this.c.equals(zoneId0)) {
            return this;
        }
        Instant instant0 = this.a.W(this.b);
        return l.S(this.a(), instant0, zoneId0);
    }

    @Override  // j$.time.chrono.ChronoZonedDateTime
    public final ChronoZonedDateTime k(ZoneId zoneId0) {
        return l.R(zoneId0, this.b, this.a);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return l.D(this.a(), j..time.temporal.l.b(this, v, chronoUnit0));
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return i.e(this, q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(j..time.g g0) {
        return l.D(this.a(), g0.D(this));
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        if(q0 instanceof a) {
            return q0 == a.INSTANT_SECONDS || q0 == a.OFFSET_SECONDS ? ((a)q0).o() : ((g)this.G()).t(q0);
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
                    return this.Q();
                }
                case 2: {
                    return (long)this.i().Z();
                }
                default: {
                    return ((g)this.G()).w(q0);
                }
            }
        }
        return q0.s(this);
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        objectOutput0.writeObject(this.a);
        objectOutput0.writeObject(this.b);
        objectOutput0.writeObject(this.c);
    }

    private Object writeReplace() {
        return new F(3, this);
    }
}

