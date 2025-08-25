package j$.time.format;

import j..time.ZoneId;
import j..time.c;
import j..time.chrono.b;
import j..time.chrono.m;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.q;
import j..util.Objects;
import java.util.Locale;

final class t {
    private TemporalAccessor a;
    private DateTimeFormatter b;
    private int c;

    t(TemporalAccessor temporalAccessor0, DateTimeFormatter dateTimeFormatter0) {
        m m0 = dateTimeFormatter0.a();
        if(m0 != null) {
            m m1 = (m)temporalAccessor0.B(l.e());
            ZoneId zoneId0 = (ZoneId)temporalAccessor0.B(l.k());
            b b0 = null;
            if(Objects.equals(m0, m1)) {
                m0 = null;
            }
            Objects.equals(null, zoneId0);
            if(m0 != null) {
                if(temporalAccessor0.g(a.EPOCH_DAY)) {
                    b0 = m0.r(temporalAccessor0);
                }
                else if(m0 != j..time.chrono.t.d || m1 != null) {
                    a[] arr_a = a.values();
                    for(int v = 0; v < arr_a.length; ++v) {
                        a a0 = arr_a[v];
                        if(a0.D() && temporalAccessor0.g(a0)) {
                            throw new c("Unable to apply override chronology \'" + m0 + "\' because the temporal object being formatted contains date fields but does not represent a whole date: " + temporalAccessor0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                    }
                }
                temporalAccessor0 = new s(b0, temporalAccessor0, m0, zoneId0);
            }
        }
        this.a = temporalAccessor0;
        this.b = dateTimeFormatter0;
    }

    final void a() {
        --this.c;
    }

    final w b() {
        return this.b.b();
    }

    final Locale c() {
        return this.b.c();
    }

    final TemporalAccessor d() {
        return this.a;
    }

    final Long e(q q0) {
        TemporalAccessor temporalAccessor0 = this.a;
        return this.c <= 0 || temporalAccessor0.g(q0) ? temporalAccessor0.w(q0) : null;
    }

    final Object f(j..time.format.a a0) {
        TemporalAccessor temporalAccessor0 = this.a;
        Object object0 = temporalAccessor0.B(a0);
        if(object0 == null && this.c == 0) {
            throw new c("Unable to extract " + a0 + " from temporal " + temporalAccessor0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return object0;
    }

    final void g() {
        ++this.c;
    }

    @Override
    public final String toString() {
        return this.a.toString();
    }
}

