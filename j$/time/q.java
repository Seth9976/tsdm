package j$.time;

import j..time.chrono.i;
import j..time.chrono.t;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.r;
import j..time.temporal.s;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

public final class q implements Temporal, m, Serializable, Comparable {
    private final LocalDateTime a;
    private final z b;
    private static final long serialVersionUID = 0x1FBFBC5D57D80062L;

    static {
        LocalDateTime.c.getClass();
        q.R(LocalDateTime.c, z.h);
        LocalDateTime.d.getClass();
        q.R(LocalDateTime.d, z.g);
    }

    private q(LocalDateTime localDateTime0, z z0) {
        this.a = (LocalDateTime)Objects.requireNonNull(localDateTime0, "dateTime");
        this.b = (z)Objects.requireNonNull(z0, "offset");
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        if(r0 != l.h() && r0 != l.j()) {
            if(r0 == l.k()) {
                return null;
            }
            LocalDateTime localDateTime0 = this.a;
            if(r0 == l.f()) {
                return localDateTime0.k0();
            }
            if(r0 == l.g()) {
                return localDateTime0.b();
            }
            if(r0 == l.e()) {
                return t.d;
            }
            return r0 == l.i() ? ChronoUnit.NANOS : r0.h(this);
        }
        return this.b;
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(this.a.k0().x(), a.EPOCH_DAY).d(this.a.b().j0(), a.NANO_OF_DAY).d(((long)this.b.Z()), a.OFFSET_SECONDS);
    }

    public static q R(LocalDateTime localDateTime0, z z0) {
        return new q(localDateTime0, z0);
    }

    public static q S(Instant instant0, ZoneId zoneId0) {
        Objects.requireNonNull(instant0, "instant");
        Objects.requireNonNull(zoneId0, "zone");
        z z0 = zoneId0.S().d(instant0);
        return new q(LocalDateTime.g0(instant0.T(), instant0.U(), z0), z0);
    }

    // 去混淆评级： 低(20)
    public final q T(long v, TemporalUnit temporalUnit0) {
        return temporalUnit0 instanceof ChronoUnit ? this.W(this.a.h0(v, temporalUnit0), this.b) : ((q)temporalUnit0.o(this, v));
    }

    static q U(ObjectInput objectInput0) {
        return new q(LocalDateTime.f0(g.g0(objectInput0.readInt(), objectInput0.readByte(), objectInput0.readByte()), k.i0(objectInput0)), z.e0(objectInput0));
    }

    public final LocalDateTime V() {
        return this.a;
    }

    private q W(LocalDateTime localDateTime0, z z0) {
        return this.a != localDateTime0 || !this.b.equals(z0) ? new q(localDateTime0, z0) : this;
    }

    @Override
    public final int compareTo(Object object0) {
        int v;
        z z0 = this.b;
        boolean z1 = z0.equals(((q)object0).b);
        LocalDateTime localDateTime0 = ((q)object0).a;
        LocalDateTime localDateTime1 = this.a;
        if(z1) {
            v = localDateTime1.F(localDateTime0);
            return v == 0 ? localDateTime1.F(localDateTime0) : v;
        }
        localDateTime1.getClass();
        long v1 = i.o(localDateTime1, z0);
        localDateTime0.getClass();
        v = Long.compare(v1, i.o(localDateTime0, ((q)object0).b));
        if(v == 0) {
            v = localDateTime1.b().X() - localDateTime0.b().X();
        }
        return v == 0 ? localDateTime1.F(localDateTime0) : v;
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, j..time.temporal.q q0) {
        if(q0 instanceof a) {
            z z0 = this.b;
            LocalDateTime localDateTime0 = this.a;
            switch(((a)q0)) {
                case 1: {
                    return q.S(Instant.X(v, localDateTime0.Y()), z0);
                }
                case 2: {
                    return this.W(localDateTime0, z.c0(((a)q0).R(v)));
                }
                default: {
                    return this.W(localDateTime0.l0(v, q0), z0);
                }
            }
        }
        return (q)q0.w(this, v);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.T(v, temporalUnit0);
    }

    // 去混淆评级： 低(40)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof q && this.a.equals(((q)object0).a) && this.b.equals(((q)object0).b);
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        q q0;
        if(temporal0 instanceof q) {
            q0 = (q)temporal0;
        }
        else {
            try {
                z z0 = z.Y(temporal0);
                g g0 = (g)temporal0.B(l.f());
                k k0 = (k)temporal0.B(l.g());
                q0 = g0 == null || k0 == null ? q.S(Instant.S(temporal0), z0) : new q(LocalDateTime.f0(g0, k0), z0);
            }
            catch(c c0) {
                throw new c("Unable to obtain OffsetDateTime from TemporalAccessor: " + temporal0 + " of type " + temporal0.getClass().getName(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            }
        }
        if(temporalUnit0 instanceof ChronoUnit) {
            z z1 = q0.b;
            z z2 = this.b;
            if(!z2.equals(z1)) {
                q0 = new q(q0.a.i0(((long)(z2.Z() - z1.Z()))), z2);
            }
            return this.a.f(q0.a, temporalUnit0);
        }
        return temporalUnit0.between(this, q0);
    }

    // 去混淆评级： 低(30)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(j..time.temporal.q q0) {
        return q0 instanceof a || q0 != null && q0.t(this);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.T(0x7FFFFFFFFFFFFFFFL, chronoUnit0).T(1L, chronoUnit0) : this.T(-v, chronoUnit0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(j..time.temporal.q q0) {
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
        return l.a(this, q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(g g0) {
        return this.W(this.a.m0(g0), this.b);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final j..time.temporal.t t(j..time.temporal.q q0) {
        if(q0 instanceof a) {
            return q0 == a.INSTANT_SECONDS || q0 == a.OFFSET_SECONDS ? ((a)q0).o() : this.a.t(q0);
        }
        return q0.B(this);
    }

    @Override
    public final String toString() {
        return this.a.toString() + this.b.toString();
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(j..time.temporal.q q0) {
        if(q0 instanceof a) {
            z z0 = this.b;
            LocalDateTime localDateTime0 = this.a;
            switch(((a)q0)) {
                case 1: {
                    localDateTime0.getClass();
                    return i.o(localDateTime0, z0);
                }
                case 2: {
                    return (long)z0.Z();
                }
                default: {
                    return localDateTime0.w(q0);
                }
            }
        }
        return q0.s(this);
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        this.a.o0(objectOutput0);
        this.b.f0(objectOutput0);
    }

    private Object writeReplace() {
        return new u(10, this);
    }
}

