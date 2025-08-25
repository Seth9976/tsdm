package j$.time;

import j..time.chrono.i;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.t;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

public final class s implements Temporal, m, Serializable, Comparable {
    private final k a;
    private final z b;
    private static final long serialVersionUID = 0x64D0AFFDFEC1386CL;

    static {
        k.e.getClass();
        s.R(k.e, z.h);
        k.f.getClass();
        s.R(k.f, z.g);
    }

    private s(k k0, z z0) {
        this.a = (k)Objects.requireNonNull(k0, "time");
        this.b = (z)Objects.requireNonNull(z0, "offset");
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        int v = 0;
        if(r0 != l.h() && r0 != l.j()) {
            int v1 = r0 == l.k() ? 1 : 0;
            if(r0 == l.e()) {
                v = 1;
            }
            if((v1 | v) == 0 && r0 != l.f()) {
                if(r0 == l.g()) {
                    return this.a;
                }
                return r0 == l.i() ? ChronoUnit.NANOS : r0.h(this);
            }
            return null;
        }
        return this.b;
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(this.a.j0(), a.NANO_OF_DAY).d(((long)this.b.Z()), a.OFFSET_SECONDS);
    }

    public static s R(k k0, z z0) {
        return new s(k0, z0);
    }

    // 去混淆评级： 低(20)
    public final s S(long v, TemporalUnit temporalUnit0) {
        return temporalUnit0 instanceof ChronoUnit ? this.V(this.a.d0(v, temporalUnit0), this.b) : ((s)temporalUnit0.o(this, v));
    }

    static s T(ObjectInput objectInput0) {
        return new s(k.i0(objectInput0), z.e0(objectInput0));
    }

    private long U() {
        return this.a.j0() - ((long)this.b.Z()) * 1000000000L;
    }

    private s V(k k0, z z0) {
        return this.a != k0 || !this.b.equals(z0) ? new s(k0, z0) : this;
    }

    @Override
    public final int compareTo(Object object0) {
        boolean z = this.b.equals(((s)object0).b);
        k k0 = this.a;
        k k1 = ((s)object0).a;
        if(z) {
            return k0.R(k1);
        }
        int v = Long.compare(this.U(), ((s)object0).U());
        return v == 0 ? k0.R(k1) : v;
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        if(q0 instanceof a) {
            return q0 == a.OFFSET_SECONDS ? this.V(this.a, z.c0(((a)q0).R(v))) : this.V(this.a.l0(v, q0), this.b);
        }
        return (s)q0.w(this, v);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.S(v, temporalUnit0);
    }

    // 去混淆评级： 低(40)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof s && this.a.equals(((s)object0).a) && this.b.equals(((s)object0).b);
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        s s0;
        if(temporal0 instanceof s) {
            s0 = (s)temporal0;
        }
        else {
            try {
                s0 = new s(k.T(temporal0), z.Y(temporal0));
            }
            catch(c c0) {
                throw new c("Unable to obtain OffsetTime from TemporalAccessor: " + temporal0 + " of type " + temporal0.getClass().getName(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            }
        }
        if(temporalUnit0 instanceof ChronoUnit) {
            long v = s0.U() - this.U();
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return v;
                }
                case 2: {
                    return v / 1000L;
                }
                case 3: {
                    return v / 1000000L;
                }
                case 4: {
                    return v / 1000000000L;
                }
                case 5: {
                    return v / 60000000000L;
                }
                case 6: {
                    return v / 3600000000000L;
                }
                case 7: {
                    return v / 43200000000000L;
                }
                default: {
                    throw new j..time.temporal.s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return temporalUnit0.between(this, s0);
    }

    // 去混淆评级： 低(40)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? ((a)q0).T() || q0 == a.OFFSET_SECONDS : q0 != null && q0.t(this);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode() ^ this.b.hashCode();
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.S(0x7FFFFFFFFFFFFFFFL, chronoUnit0).S(1L, chronoUnit0) : this.S(-v, chronoUnit0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return l.a(this, q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(g g0) {
        return (s)i.a(g0, this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        if(q0 instanceof a) {
            if(q0 == a.OFFSET_SECONDS) {
                return ((a)q0).o();
            }
            this.a.getClass();
            return l.d(this.a, q0);
        }
        return q0.B(this);
    }

    @Override
    public final String toString() {
        return this.a.toString() + this.b.toString();
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            return q0 == a.OFFSET_SECONDS ? ((long)this.b.Z()) : this.a.w(q0);
        }
        return q0.s(this);
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        this.a.n0(objectOutput0);
        this.b.f0(objectOutput0);
    }

    private Object writeReplace() {
        return new u(9, this);
    }
}

