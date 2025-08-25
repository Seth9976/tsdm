package j$.time.temporal;

import j..time.b;
import j..time.c;
import j..time.chrono.i;
import j..time.chrono.m;
import j..time.format.y;
import java.util.HashMap;

enum j implements q {
    JULIAN_DAY("JulianDay", ChronoUnit.DAYS, ChronoUnit.FOREVER, 2440588L),
    MODIFIED_JULIAN_DAY("ModifiedJulianDay", ChronoUnit.DAYS, ChronoUnit.FOREVER, 40587L),
    RATA_DIE("RataDie", ChronoUnit.DAYS, ChronoUnit.FOREVER, 0xAF93BL);

    private final transient String a;
    private final transient t b;
    private final transient long c;
    private static final long serialVersionUID = 0x97E4E0CA1057C02CL;

    private j(String s1, ChronoUnit chronoUnit0, ChronoUnit chronoUnit1, long v1) {
        this.a = s1;
        this.b = t.j(v1 - 0x550A313CDAL, v1 + 0x550A1B48F7L);
        this.c = v1;
    }

    @Override  // j$.time.temporal.q
    public final t B(TemporalAccessor temporalAccessor0) {
        if(!temporalAccessor0.g(a.EPOCH_DAY)) {
            throw new c("Unsupported field: " + this);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return this.b;
    }

    @Override  // j$.time.temporal.q
    public final boolean D() {
        return true;
    }

    @Override  // j$.time.temporal.q
    public final t o() {
        return this.b;
    }

    @Override  // j$.time.temporal.q
    public final TemporalAccessor q(HashMap hashMap0, TemporalAccessor temporalAccessor0, y y0) {
        long v = (long)(((Long)hashMap0.remove(this)));
        m m0 = i.q(temporalAccessor0);
        long v1 = this.c;
        if(y0 == y.LENIENT) {
            return m0.m(b.h(v, v1));
        }
        this.b.b(v, this);
        return m0.m(v - v1);
    }

    @Override  // j$.time.temporal.q
    public final long s(TemporalAccessor temporalAccessor0) {
        return temporalAccessor0.w(a.EPOCH_DAY) + this.c;
    }

    @Override  // j$.time.temporal.q
    public final boolean t(TemporalAccessor temporalAccessor0) {
        return temporalAccessor0.g(a.EPOCH_DAY);
    }

    @Override
    public final String toString() {
        return this.a;
    }

    @Override  // j$.time.temporal.q
    public final Temporal w(Temporal temporal0, long v) {
        if(!this.b.i(v)) {
            throw new c("Invalid value: " + this.a + " " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return temporal0.d(b.h(v, this.c), a.EPOCH_DAY);
    }
}

