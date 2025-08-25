package j$.time;

import j..time.chrono.i;
import j..time.chrono.t;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;

public enum m implements TemporalAccessor, j..time.temporal.m {
    JANUARY,
    FEBRUARY,
    MARCH,
    APRIL,
    MAY,
    JUNE,
    JULY,
    AUGUST,
    SEPTEMBER,
    OCTOBER,
    NOVEMBER,
    DECEMBER;

    private static final m[] a;

    static {
        m.a = (m[])m.b.clone();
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
        return temporal0.d(((long)this.getValue()), a.MONTH_OF_YEAR);
    }

    public final int R(boolean z) {
        switch(j..time.l.a[this.ordinal()]) {
            case 1: {
                return 0x20;
            }
            case 2: {
                return ((int)z) + 91;
            }
            case 3: {
                return ((int)z) + 0x98;
            }
            case 4: {
                return ((int)z) + 0xF4;
            }
            case 5: {
                return ((int)z) + 305;
            }
            case 6: {
                return 1;
            }
            case 7: {
                return ((int)z) + 60;
            }
            case 8: {
                return ((int)z) + 0x79;
            }
            case 9: {
                return ((int)z) + 0xB6;
            }
            case 10: {
                return ((int)z) + 0xD5;
            }
            case 11: {
                return ((int)z) + 274;
            }
            default: {
                return ((int)z) + 0x14F;
            }
        }
    }

    public final int S(boolean z) {
        switch(j..time.l.a[this.ordinal()]) {
            case 1: {
                return z ? 29 : 28;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                return 30;
            }
            default: {
                return 0x1F;
            }
        }
    }

    public final int T() {
        switch(j..time.l.a[this.ordinal()]) {
            case 1: {
                return 29;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                return 30;
            }
            default: {
                return 0x1F;
            }
        }
    }

    public static m U(int v) {
        if(v < 1 || v > 12) {
            throw new c("Invalid value for MonthOfYear: " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return m.a[v - 1];
    }

    public final m V() {
        return m.a[(this.ordinal() + 13) % 12];
    }

    // 去混淆评级： 低(30)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? q0 == a.MONTH_OF_YEAR : q0 != null && q0.t(this);
    }

    public final int getValue() {
        return this.ordinal() + 1;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return q0 == a.MONTH_OF_YEAR ? this.getValue() : l.a(this, q0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final j..time.temporal.t t(q q0) {
        return q0 == a.MONTH_OF_YEAR ? q0.o() : l.d(this, q0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 == a.MONTH_OF_YEAR) {
            return (long)this.getValue();
        }
        if(q0 instanceof a) {
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return q0.s(this);
    }
}

