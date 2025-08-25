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

public final class y implements Temporal, m, Serializable, Comparable {
    private final int a;
    private final int b;
    public static final int c = 0;
    private static final long serialVersionUID = 4183400860270640070L;

    static {
        p p0 = new p();
        p0.l(a.YEAR, 4, 10, z.EXCEEDS_PAD);
        p0.e('-');
        p0.k(a.MONTH_OF_YEAR, 2);
        p0.t();
    }

    private y(int v, int v1) {
        this.a = v;
        this.b = v1;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        if(r0 == l.e()) {
            return t.d;
        }
        return r0 == l.i() ? ChronoUnit.MONTHS : l.c(this, r0);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        if(!i.q(temporal0).equals(t.d)) {
            throw new c("Adjustment only supported on ISO date-time");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return temporal0.d(this.R(), a.PROLEPTIC_MONTH);
    }

    private long R() {
        return ((long)this.a) * 12L + ((long)this.b) - 1L;
    }

    public static y S(int v, int v1) {
        a.YEAR.S(((long)v));
        a.MONTH_OF_YEAR.S(((long)v1));
        return new y(v, v1);
    }

    public final y T(long v, TemporalUnit temporalUnit0) {
        if(temporalUnit0 instanceof ChronoUnit) {
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return this.U(v);
                }
                case 2: {
                    return this.V(v);
                }
                case 3: {
                    return this.V(b.g(v, 10L));
                }
                case 4: {
                    return this.V(b.g(v, 100L));
                }
                case 5: {
                    return this.V(b.g(v, 1000L));
                }
                case 6: {
                    return this.X(b.b(this.w(a.ERA), v), a.ERA);
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (y)temporalUnit0.o(this, v);
    }

    public final y U(long v) {
        if(v == 0L) {
            return this;
        }
        long v1 = ((long)this.a) * 12L + ((long)(this.b - 1)) + v;
        long v2 = b.f(v1, 12L);
        return this.W(a.YEAR.R(v2), ((int)b.e(v1, 12L)) + 1);
    }

    public final y V(long v) {
        return v == 0L ? this : this.W(a.YEAR.R(((long)this.a) + v), this.b);
    }

    private y W(int v, int v1) {
        return this.a != v || this.b != v1 ? new y(v, v1) : this;
    }

    public final y X(long v, q q0) {
        if(q0 instanceof a) {
            ((a)q0).S(v);
            int v1 = x.a[((a)q0).ordinal()];
            int v2 = this.a;
            switch(v1) {
                case 1: {
                    a.MONTH_OF_YEAR.S(((long)(((int)v))));
                    return this.W(v2, ((int)v));
                }
                case 2: {
                    return this.U(v - this.R());
                }
                default: {
                    int v3 = this.b;
                    switch(v1) {
                        case 3: {
                            if(v2 < 1) {
                                v = 1L - v;
                            }
                            a.YEAR.S(((long)(((int)v))));
                            return this.W(((int)v), v3);
                        }
                        case 4: {
                            a.YEAR.S(((long)(((int)v))));
                            return this.W(((int)v), v3);
                        }
                        case 5: {
                            if(this.w(a.ERA) == v) {
                                return this;
                            }
                            a.YEAR.S(((long)(1 - v2)));
                            return this.W(1 - v2, v3);
                        }
                        default: {
                            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                    }
                }
            }
        }
        return (y)q0.w(this, v);
    }

    final void Y(DataOutput dataOutput0) {
        dataOutput0.writeInt(this.a);
        dataOutput0.writeByte(this.b);
    }

    @Override
    public final int compareTo(Object object0) {
        int v = this.a - ((y)object0).a;
        return v == 0 ? this.b - ((y)object0).b : v;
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
        return this == object0 ? true : object0 instanceof y && this.a == ((y)object0).a && this.b == ((y)object0).b;
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        y y0;
        if(temporal0 instanceof y) {
            y0 = (y)temporal0;
        }
        else {
            Objects.requireNonNull(temporal0, "temporal");
            try {
                j..time.chrono.m m0 = i.q(temporal0);
                if(!t.d.equals(m0)) {
                    temporal0 = g.T(temporal0);
                }
                y0 = y.S(temporal0.q(a.YEAR), temporal0.q(a.MONTH_OF_YEAR));
                goto label_11;
            }
            catch(c c0) {
            }
            throw new c("Unable to obtain YearMonth from TemporalAccessor: " + temporal0 + " of type " + temporal0.getClass().getName(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    label_11:
        if(temporalUnit0 instanceof ChronoUnit) {
            long v = y0.R() - this.R();
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return v;
                }
                case 2: {
                    return v / 12L;
                }
                case 3: {
                    return v / 120L;
                }
                case 4: {
                    return v / 1200L;
                }
                case 5: {
                    return v / 12000L;
                }
                case 6: {
                    return y0.w(a.ERA) - this.w(a.ERA);
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return temporalUnit0.between(this, y0);
    }

    // 去混淆评级： 低(40)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? q0 == a.YEAR || q0 == a.MONTH_OF_YEAR || q0 == a.PROLEPTIC_MONTH || q0 == a.YEAR_OF_ERA || q0 == a.ERA : q0 != null && q0.t(this);
    }

    @Override
    public final int hashCode() {
        return this.b << 27 ^ this.a;
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.T(0x7FFFFFFFFFFFFFFFL, chronoUnit0).T(1L, chronoUnit0) : this.T(-v, chronoUnit0);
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
        return (y)i.a(g0, this);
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
        int v = this.a;
        StringBuilder stringBuilder0 = new StringBuilder(9);
        if(Math.abs(v) >= 1000) {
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
        stringBuilder0.append((this.b >= 10 ? "-" : "-0"));
        stringBuilder0.append(this.b);
        return stringBuilder0.toString();
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            int v = x.a[((a)q0).ordinal()];
            int v1 = 1;
            switch(v) {
                case 1: {
                    return (long)this.b;
                }
                case 2: {
                    return this.R();
                }
                default: {
                    int v2 = this.a;
                    switch(v) {
                        case 3: {
                            if(v2 < 1) {
                                v2 = 1 - v2;
                            }
                            return (long)v2;
                        }
                        case 4: {
                            return (long)v2;
                        }
                        case 5: {
                            if(v2 < 1) {
                                v1 = 0;
                            }
                            return (long)v1;
                        }
                        default: {
                            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                    }
                }
            }
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new u(12, this);
    }
}

