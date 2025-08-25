package j$.time;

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
import j..time.temporal.s;
import j..time.temporal.t;
import j..util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public final class Instant implements Temporal, m, Serializable, Comparable {
    private final long a;
    private final int b;
    public static final Instant c = null;
    private static final long serialVersionUID = 0xF6C2E8F0233A231CL;

    static {
        Instant.c = new Instant(0L, 0);
        Instant.X(0xFF8FE31014641400L, 0L);
        Instant.X(0x701CD2FA9578FFL, 0x3B9AC9FFL);
    }

    private Instant(long v, int v1) {
        this.a = v;
        this.b = v1;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        if(r0 == l.i()) {
            return ChronoUnit.NANOS;
        }
        return r0 == l.e() || r0 == l.k() || r0 == l.j() || r0 == l.h() || r0 == l.f() || r0 == l.g() ? null : r0.h(this);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(this.a, a.INSTANT_SECONDS).d(((long)this.b), a.NANO_OF_SECOND);
    }

    private static Instant R(long v, int v1) {
        if((((long)v1) | v) == 0L) {
            return Instant.c;
        }
        if(v < 0xFF8FE31014641400L || v > 0x701CD2FA9578FFL) {
            throw new c("Instant exceeds minimum or maximum instant");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return new Instant(v, v1);
    }

    public static Instant S(TemporalAccessor temporalAccessor0) {
        if(temporalAccessor0 instanceof Instant) {
            return (Instant)temporalAccessor0;
        }
        Objects.requireNonNull(temporalAccessor0, "temporal");
        try {
            return Instant.X(temporalAccessor0.w(a.INSTANT_SECONDS), temporalAccessor0.q(a.NANO_OF_SECOND));
        }
        catch(c c0) {
            throw new c("Unable to obtain Instant from TemporalAccessor: " + temporalAccessor0 + " of type " + temporalAccessor0.getClass().getName(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }

    public final long T() {
        return this.a;
    }

    public final int U() {
        return this.b;
    }

    public static Instant V(long v) {
        return Instant.R(b.f(v, 1000L), ((int)b.e(v, 1000L)) * 1000000);
    }

    public static Instant W(long v) {
        return Instant.R(v, 0);
    }

    public static Instant X(long v, long v1) {
        return Instant.R(b.b(v, b.f(v1, 1000000000L)), ((int)b.e(v1, 1000000000L)));
    }

    private Instant Y(long v, long v1) {
        return (v | v1) == 0L ? this : Instant.X(b.b(b.b(this.a, v), v1 / 1000000000L), ((long)this.b) + v1 % 1000000000L);
    }

    public final Instant Z(long v, TemporalUnit temporalUnit0) {
        if(temporalUnit0 instanceof ChronoUnit) {
            switch(e.b[((ChronoUnit)temporalUnit0).ordinal()]) {
                case 1: {
                    return this.Y(0L, v);
                }
                case 2: {
                    return this.Y(v / 1000000L, v % 1000000L * 1000L);
                }
                case 3: {
                    return this.Y(v / 1000L, v % 1000L * 1000000L);
                }
                case 4: {
                    return this.Y(v, 0L);
                }
                case 5: {
                    return this.Y(b.g(v, 60L), 0L);
                }
                case 6: {
                    return this.Y(b.g(v, 3600L), 0L);
                }
                case 7: {
                    return this.Y(b.g(v, 43200L), 0L);
                }
                case 8: {
                    return this.Y(b.g(v, 86400L), 0L);
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (Instant)temporalUnit0.o(this, v);
    }

    private long a0(Instant instant0) {
        long v = b.h(instant0.a, this.a);
        long v1 = (long)(instant0.b - this.b);
        int v2 = Long.compare(v, 0L);
        if(v2 > 0 && v1 < 0L) {
            return v - 1L;
        }
        return v2 >= 0 || v1 <= 0L ? v : v + 1L;
    }

    final void b0(DataOutput dataOutput0) {
        dataOutput0.writeLong(this.a);
        dataOutput0.writeInt(this.b);
    }

    @Override
    public final int compareTo(Object object0) {
        int v = Long.compare(this.a, ((Instant)object0).a);
        return v == 0 ? this.b - ((Instant)object0).b : v;
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        if(q0 instanceof a) {
            ((a)q0).S(v);
            int v1 = this.b;
            long v2 = this.a;
            switch(e.a[((a)q0).ordinal()]) {
                case 1: {
                    return v == ((long)v1) ? this : Instant.R(v2, ((int)v));
                }
                case 2: {
                    return ((int)v) * 1000 == v1 ? this : Instant.R(v2, ((int)v) * 1000);
                }
                case 3: {
                    return ((int)v) * 1000000 == v1 ? this : Instant.R(v2, ((int)v) * 1000000);
                }
                case 4: {
                    return v == v2 ? this : Instant.R(v, v1);
                }
                default: {
                    throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (Instant)q0.w(this, v);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.Z(v, temporalUnit0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof Instant && this.a == ((Instant)object0).a && this.b == ((Instant)object0).b;
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        Instant instant0 = Instant.S(temporal0);
        if(temporalUnit0 instanceof ChronoUnit) {
            int v = this.b;
            long v1 = this.a;
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return b.b(b.g(b.h(instant0.a, v1), 1000000000L), instant0.b - v);
                }
                case 2: {
                    return b.b(b.g(b.h(instant0.a, v1), 1000000000L), instant0.b - v) / 1000L;
                }
                case 3: {
                    return b.h(instant0.toEpochMilli(), this.toEpochMilli());
                }
                case 4: {
                    return this.a0(instant0);
                }
                case 5: {
                    return this.a0(instant0) / 60L;
                }
                case 6: {
                    return this.a0(instant0) / 3600L;
                }
                case 7: {
                    return this.a0(instant0) / 43200L;
                }
                case 8: {
                    return this.a0(instant0) / 86400L;
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return temporalUnit0.between(this, instant0);
    }

    // 去混淆评级： 低(40)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? q0 == a.INSTANT_SECONDS || q0 == a.NANO_OF_SECOND || q0 == a.MICRO_OF_SECOND || q0 == a.MILLI_OF_SECOND : q0 != null && q0.t(this);
    }

    @Override
    public final int hashCode() {
        return this.b * 51 + ((int)(this.a ^ this.a >>> 0x20));
    }

    public static Instant now() {
        j..time.a.b.getClass();
        return Instant.V(System.currentTimeMillis());
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.Z(0x7FFFFFFFFFFFFFFFL, chronoUnit0).Z(1L, chronoUnit0) : this.Z(-v, chronoUnit0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        if(q0 instanceof a) {
            int v = this.b;
            switch(e.a[((a)q0).ordinal()]) {
                case 1: {
                    return v;
                }
                case 2: {
                    return v / 1000;
                }
                case 3: {
                    return v / 1000000;
                }
                case 4: {
                    a.INSTANT_SECONDS.R(this.a);
                }
            }
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return l.d(this, q0).a(q0.s(this), q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(g g0) {
        return (Instant)i.a(g0, this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        return l.d(this, q0);
    }

    public long toEpochMilli() {
        return this.a >= 0L || this.b <= 0 ? b.b(b.g(this.a, 1000L), this.b / 1000000) : b.b(b.g(this.a + 1L, 1000L), this.b / 1000000 - 1000);
    }

    @Override
    public String toString() {
        return DateTimeFormatter.g.format(this);
    }

    public Instant truncatedTo(TemporalUnit temporalUnit0) {
        if(temporalUnit0 == ChronoUnit.NANOS) {
            return this;
        }
        Duration duration0 = temporalUnit0.q();
        if(duration0.s() > 86400L) {
            throw new s("Unit is too large to be used for truncation");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        long v = duration0.B();
        if(86400000000000L % v != 0L) {
            throw new s("Unit must divide into a standard day without remainder");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        long v1 = this.a % 86400L * 1000000000L + ((long)this.b);
        return this.Y(0L, b.f(v1, v) * v - v1);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            int v = this.b;
            switch(e.a[((a)q0).ordinal()]) {
                case 1: {
                    return (long)v;
                }
                case 2: {
                    return (long)(v / 1000);
                }
                case 3: {
                    return (long)(v / 1000000);
                }
                case 4: {
                    return this.a;
                }
                default: {
                    throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new u(2, this);
    }
}

