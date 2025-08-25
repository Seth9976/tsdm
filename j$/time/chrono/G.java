package j$.time.chrono;

import j..time.Instant;
import j..time.ZoneId;
import j..time.k;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.t;
import j..time.z;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

final class g implements e, Temporal, m, Serializable {
    private final transient b a;
    private final transient k b;
    private static final long serialVersionUID = 4556003607393004514L;

    private g(b b0, k k0) {
        Objects.requireNonNull(b0, "date");
        Objects.requireNonNull(k0, "time");
        this.a = b0;
        this.b = k0;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return i.l(this, r0);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(this.c().x(), a.EPOCH_DAY).d(this.b().j0(), a.NANO_OF_DAY);
    }

    @Override  // j$.time.chrono.e
    public final int F(e e0) {
        return i.c(this, e0);
    }

    static g R(j..time.chrono.m m0, Temporal temporal0) {
        if(!m0.equals(((g)temporal0).a.a())) {
            throw new ClassCastException("Chronology mismatch, required: " + m0.n() + ", actual: " + ((g)temporal0).a.a().n());
        }
        return (g)temporal0;
    }

    static g S(b b0, k k0) {
        return new g(b0, k0);
    }

    public final g T(long v, TemporalUnit temporalUnit0) {
        b b0 = this.a;
        if(temporalUnit0 instanceof ChronoUnit) {
            k k0 = this.b;
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return this.V(this.a, 0L, 0L, 0L, v);
                }
                case 2: {
                    g g0 = this.Y(b0.e(v / 86400000000L, ChronoUnit.DAYS), k0);
                    return g0.V(g0.a, 0L, 0L, 0L, v % 86400000000L * 1000L);
                }
                case 3: {
                    g g1 = this.Y(b0.e(v / 86400000L, ChronoUnit.DAYS), k0);
                    return g1.V(g1.a, 0L, 0L, 0L, v % 86400000L * 1000000L);
                }
                case 4: {
                    return this.U(v);
                }
                case 5: {
                    return this.V(this.a, 0L, v, 0L, 0L);
                }
                case 6: {
                    return this.V(this.a, v, 0L, 0L, 0L);
                }
                case 7: {
                    g g2 = this.Y(b0.e(v / 0x100L, ChronoUnit.DAYS), k0);
                    return g2.V(g2.a, v % 0x100L * 12L, 0L, 0L, 0L);
                }
                default: {
                    return this.Y(b0.e(v, temporalUnit0), k0);
                }
            }
        }
        return g.R(b0.a(), temporalUnit0.o(this, v));
    }

    final g U(long v) {
        return this.V(this.a, 0L, 0L, v, 0L);
    }

    private g V(b b0, long v, long v1, long v2, long v3) {
        k k0 = this.b;
        if((v | v1 | v2 | v3) == 0L) {
            return this.Y(b0, k0);
        }
        long v4 = k0.j0();
        long v5 = v % 24L * 3600000000000L + (v1 % 0x5A0L * 60000000000L + (v2 % 86400L * 1000000000L + v3 % 86400000000000L)) + v4;
        long v6 = j..time.b.f(v5, 86400000000000L);
        long v7 = j..time.b.e(v5, 86400000000000L);
        if(v7 != v4) {
            k0 = k.b0(v7);
        }
        return this.Y(b0.e(v6 + (v / 24L + (v1 / 0x5A0L + (v2 / 86400L + v3 / 86400000000000L))), ChronoUnit.DAYS), k0);
    }

    public final Instant W(z z0) {
        return Instant.X(i.o(this, z0), this.b.X());
    }

    public final g X(long v, q q0) {
        b b0 = this.a;
        if(q0 instanceof a) {
            return ((a)q0).T() ? this.Y(b0, this.b.l0(v, q0)) : this.Y(b0.d(v, q0), this.b);
        }
        return g.R(b0.a(), q0.w(this, v));
    }

    private g Y(Temporal temporal0, k k0) {
        return this.a != temporal0 || this.b != k0 ? new g(d.R(this.a.a(), temporal0), k0) : this;
    }

    @Override  // j$.time.chrono.e
    public final j..time.chrono.m a() {
        return this.a.a();
    }

    @Override  // j$.time.chrono.e
    public final k b() {
        return this.b;
    }

    @Override  // j$.time.chrono.e
    public final b c() {
        return this.a;
    }

    @Override
    public final int compareTo(Object object0) {
        return this.F(((e)object0));
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        return this.X(v, q0);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.T(v, temporalUnit0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof e && i.c(this, ((e)object0)) == 0;
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        Objects.requireNonNull(temporal0, "endExclusive");
        b b0 = this.a;
        e e0 = b0.a().C(temporal0);
        if(temporalUnit0 instanceof ChronoUnit) {
            ChronoUnit chronoUnit0 = ChronoUnit.DAYS;
            k k0 = this.b;
            if(((ChronoUnit)temporalUnit0).compareTo(chronoUnit0) < 0) {
                long v = e0.w(a.EPOCH_DAY) - b0.w(a.EPOCH_DAY);
                switch(((ChronoUnit)temporalUnit0)) {
                    case 1: {
                        return j..time.b.b(j..time.b.g(v, 86400000000000L), k0.f(e0.b(), temporalUnit0));
                    }
                    case 2: {
                        return j..time.b.b(j..time.b.g(v, 86400000000L), k0.f(e0.b(), temporalUnit0));
                    }
                    case 3: {
                        return j..time.b.b(j..time.b.g(v, 86400000L), k0.f(e0.b(), temporalUnit0));
                    }
                    case 4: {
                        return j..time.b.b(j..time.b.g(v, 86400L), k0.f(e0.b(), temporalUnit0));
                    }
                    case 5: {
                        return j..time.b.b(j..time.b.g(v, 0x5A0L), k0.f(e0.b(), temporalUnit0));
                    }
                    case 6: {
                        return j..time.b.b(j..time.b.g(v, 24L), k0.f(e0.b(), temporalUnit0));
                    }
                    case 7: {
                        return j..time.b.b(j..time.b.g(v, 2L), k0.f(e0.b(), temporalUnit0));
                    }
                    default: {
                        return j..time.b.b(v, k0.f(e0.b(), temporalUnit0));
                    }
                }
            }
            b b1 = e0.c();
            if(e0.b().R(k0) < 0) {
                b1 = b1.M(1L, chronoUnit0);
            }
            return b0.f(b1, temporalUnit0);
        }
        Objects.requireNonNull(temporalUnit0, "unit");
        return temporalUnit0.between(this, e0);
    }

    // 去混淆评级： 中等(50)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? ((a)q0).D() || ((a)q0).T() : q0 != null && q0.t(this);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return g.R(this.a.a(), l.b(this, v, chronoUnit0));
    }

    @Override  // j$.time.chrono.e
    public final ChronoZonedDateTime p(ZoneId zoneId0) {
        return j..time.chrono.l.R(zoneId0, null, this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        if(q0 instanceof a) {
            return ((a)q0).T() ? this.b.q(q0) : this.a.q(q0);
        }
        return this.t(q0).a(this.w(q0), q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(j..time.g g0) {
        return this.Y(g0, this.b);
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

    final void writeExternal(ObjectOutput objectOutput0) {
        objectOutput0.writeObject(this.a);
        objectOutput0.writeObject(this.b);
    }

    private Object writeReplace() {
        return new F(2, this);
    }
}

