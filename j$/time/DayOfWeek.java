package j$.time;

import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..time.temporal.t;

public enum DayOfWeek implements TemporalAccessor, m {
    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    private static final DayOfWeek[] a;

    static {
        DayOfWeek.a = (DayOfWeek[])DayOfWeek.b.clone();
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return r0 == l.i() ? ChronoUnit.DAYS : l.c(this, r0);
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(((long)this.getValue()), a.DAY_OF_WEEK);
    }

    public static DayOfWeek R(int v) {
        if(v < 1 || v > 7) {
            throw new c("Invalid value for DayOfWeek: " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return DayOfWeek.a[v - 1];
    }

    // 去混淆评级： 低(30)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? q0 == a.DAY_OF_WEEK : q0 != null && q0.t(this);
    }

    public final int getValue() {
        return this.ordinal() + 1;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return q0 == a.DAY_OF_WEEK ? this.getValue() : l.a(this, q0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        return q0 == a.DAY_OF_WEEK ? q0.o() : l.d(this, q0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 == a.DAY_OF_WEEK) {
            return (long)this.getValue();
        }
        if(q0 instanceof a) {
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return q0.s(this);
    }
}

