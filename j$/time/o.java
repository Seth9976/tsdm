package j$.time;

import j..time.chrono.i;
import j..time.chrono.t;
import j..time.format.p;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;

public final class o implements TemporalAccessor, m, Serializable, Comparable {
    private final int a;
    private final int b;
    private static final long serialVersionUID = 0xF2F77766E4C53F88L;

    static {
        p p0 = new p();
        p0.f("--");
        p0.k(a.MONTH_OF_YEAR, 2);
        p0.e('-');
        p0.k(a.DAY_OF_MONTH, 2);
        p0.t();
    }

    private o(int v, int v1) {
        this.a = v;
        this.b = v1;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return r0 == l.e() ? t.d : l.c(this, r0);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        if(!i.q(temporal0).equals(t.d)) {
            throw new c("Adjustment only supported on ISO date-time");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        Temporal temporal1 = temporal0.d(((long)this.a), a.MONTH_OF_YEAR);
        return temporal1.d(Math.min(temporal1.t(a.DAY_OF_MONTH).d(), this.b), a.DAY_OF_MONTH);
    }

    static o R(ObjectInput objectInput0) {
        int v = objectInput0.readByte();
        int v1 = objectInput0.readByte();
        j..time.m m0 = j..time.m.U(v);
        Objects.requireNonNull(m0, "month");
        a.DAY_OF_MONTH.S(((long)v1));
        if(v1 > m0.T()) {
            throw new c("Illegal value for DayOfMonth field, value " + v1 + " is not valid for month " + m0.name());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return new o(m0.getValue(), v1);
    }

    final void S(DataOutput dataOutput0) {
        dataOutput0.writeByte(this.a);
        dataOutput0.writeByte(this.b);
    }

    @Override
    public final int compareTo(Object object0) {
        int v = this.a - ((o)object0).a;
        return v == 0 ? this.b - ((o)object0).b : v;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof o && this.a == ((o)object0).a && this.b == ((o)object0).b;
    }

    // 去混淆评级： 低(40)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? q0 == a.MONTH_OF_YEAR || q0 == a.DAY_OF_MONTH : q0 != null && q0.t(this);
    }

    @Override
    public final int hashCode() {
        return (this.a << 6) + this.b;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return this.t(q0).a(this.w(q0), q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final j..time.temporal.t t(q q0) {
        if(q0 == a.MONTH_OF_YEAR) {
            return q0.o();
        }
        if(q0 == a.DAY_OF_MONTH) {
            int v = this.a;
            j..time.m m0 = j..time.m.U(v);
            m0.getClass();
            switch(j..time.l.a[m0.ordinal()]) {
                case 1: {
                    return j..time.temporal.t.k(28L, j..time.m.U(v).T());
                }
                case 2: 
                case 3: 
                case 4: 
                case 5: {
                    return j..time.temporal.t.k(30L, j..time.m.U(v).T());
                }
                default: {
                    return j..time.temporal.t.k(0x1FL, j..time.m.U(v).T());
                }
            }
        }
        return l.d(this, q0);
    }

    @Override
    public final String toString() {
        return "--" + (this.a >= 10 ? "" : "0") + this.a + (this.b >= 10 ? "-" : "-0") + this.b;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            switch(((a)q0)) {
                case 1: {
                    return (long)this.b;
                }
                case 2: {
                    return (long)this.a;
                }
                default: {
                    throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new u(13, this);
    }
}

