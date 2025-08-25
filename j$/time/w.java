package j$.time;

import j..time.chrono.i;
import j..time.chrono.t;
import j..time.format.p;
import j..time.format.z;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

public final class w implements Temporal, m, Serializable, Comparable {
    private final int a;
    public static final int b = 0;
    private static final long serialVersionUID = 0xFFAE26B64BB10611L;

    static {
        p p0 = new p();
        p0.l(a.YEAR, 4, 10, z.EXCEEDS_PAD);
        p0.t();
    }

    private w(int v) {
        this.a = v;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        if(r0 == l.e()) {
            return t.d;
        }
        return r0 == l.i() ? ChronoUnit.YEARS : l.c(this, r0);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        if(!i.q(temporal0).equals(t.d)) {
            throw new c("Adjustment only supported on ISO date-time");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return temporal0.d(((long)this.a), a.YEAR);
    }

    public static w R(int v) {
        a.YEAR.S(((long)v));
        return new w(v);
    }

    public final w S(long v, TemporalUnit temporalUnit0) {
        if(temporalUnit0 instanceof ChronoUnit) {
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return this.T(v);
                }
                case 2: {
                    return this.T(b.g(v, 10L));
                }
                case 3: {
                    return this.T(b.g(v, 100L));
                }
                case 4: {
                    return this.T(b.g(v, 1000L));
                }
                case 5: {
                    return this.U(b.b(this.w(a.ERA), v), a.ERA);
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (w)temporalUnit0.o(this, v);
    }

    public final w T(long v) {
        return v == 0L ? this : w.R(a.YEAR.R(((long)this.a) + v));
    }

    public final w U(long v, q q0) {
        if(q0 instanceof a) {
            ((a)q0).S(v);
            int v1 = this.a;
            switch(((a)q0)) {
                case 1: {
                    if(v1 < 1) {
                        v = 1L - v;
                    }
                    return w.R(((int)v));
                }
                case 2: {
                    return w.R(((int)v));
                }
                case 3: {
                    return this.w(a.ERA) == v ? this : w.R(1 - v1);
                }
                default: {
                    throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (w)q0.w(this, v);
    }

    final void V(DataOutput dataOutput0) {
        dataOutput0.writeInt(this.a);
    }

    @Override
    public final int compareTo(Object object0) {
        return this.a - ((w)object0).a;
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        return this.U(v, q0);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.S(v, temporalUnit0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof w && this.a == ((w)object0).a;
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        w w0;
        if(temporal0 instanceof w) {
            w0 = (w)temporal0;
        }
        else {
            Objects.requireNonNull(temporal0, "temporal");
            try {
                j..time.chrono.m m0 = i.q(temporal0);
                if(!t.d.equals(m0)) {
                    temporal0 = g.T(temporal0);
                }
                w0 = w.R(temporal0.q(a.YEAR));
                goto label_11;
            }
            catch(c c0) {
            }
            throw new c("Unable to obtain Year from TemporalAccessor: " + temporal0 + " of type " + temporal0.getClass().getName(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    label_11:
        if(temporalUnit0 instanceof ChronoUnit) {
            long v = ((long)w0.a) - ((long)this.a);
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return v;
                }
                case 2: {
                    return v / 10L;
                }
                case 3: {
                    return v / 100L;
                }
                case 4: {
                    return v / 1000L;
                }
                case 5: {
                    return w0.w(a.ERA) - this.w(a.ERA);
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return temporalUnit0.between(this, w0);
    }

    // 去混淆评级： 低(40)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? q0 == a.YEAR || q0 == a.YEAR_OF_ERA || q0 == a.ERA : q0 != null && q0.t(this);
    }

    @Override
    public final int hashCode() {
        return this.a;
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.S(0x7FFFFFFFFFFFFFFFL, chronoUnit0).S(1L, chronoUnit0) : this.S(-v, chronoUnit0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return this.t(q0).a(this.w(q0), q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(g g0) {
        return (w)i.a(g0, this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final j..time.temporal.t t(q q0) {
        if(q0 == a.YEAR_OF_ERA) {
            return this.a > 0 ? j..time.temporal.t.j(1L, 0x3B9AC9FFL) : j..time.temporal.t.j(1L, 1000000000L);
        }
        return l.d(this, q0);
    }

    @Override
    public final String toString() {
        return Integer.toString(this.a);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            int v = this.a;
            int v1 = 1;
            switch(((a)q0)) {
                case 1: {
                    if(v < 1) {
                        v = 1 - v;
                    }
                    return (long)v;
                }
                case 2: {
                    return (long)v;
                }
                case 3: {
                    if(v < 1) {
                        v1 = 0;
                    }
                    return (long)v1;
                }
                default: {
                    throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new u(11, this);
    }
}

