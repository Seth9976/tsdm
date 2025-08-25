package j$.time.format;

import j..time.Instant;
import j..time.ZoneId;
import j..time.c;
import j..time.chrono.ChronoZonedDateTime;
import j..time.chrono.b;
import j..time.chrono.e;
import j..time.chrono.m;
import j..time.g;
import j..time.k;
import j..time.t;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..time.z;
import j..util.Objects;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map.Entry;

final class x implements TemporalAccessor {
    final HashMap a;
    ZoneId b;
    m c;
    boolean d;
    private y e;
    private b f;
    private k g;
    t h;

    x() {
        this.a = new HashMap();
        this.h = t.d;
    }

    private void A(k k0, t t0) {
        k k1 = this.g;
        if(k1 != null) {
            if(!k1.equals(k0)) {
                throw new c("Conflict found: Fields resolved to different times: " + this.g + " " + k0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            t t1 = this.h;
            t1.getClass();
            if(t1 != t.d && t0 != t.d && !this.h.equals(t0)) {
                throw new c("Conflict found: Fields resolved to different excess periods: " + this.h + " " + t0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            this.h = t0;
            return;
        }
        this.g = k0;
        this.h = t0;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        if(r0 == l.k()) {
            return this.b;
        }
        if(r0 == l.e()) {
            return this.c;
        }
        if(r0 == l.f()) {
            b b0 = this.f;
            return b0 != null ? g.T(b0) : null;
        }
        if(r0 == l.g()) {
            return this.g;
        }
        if(r0 == l.h()) {
            Long long0 = (Long)this.a.get(a.OFFSET_SECONDS);
            if(long0 != null) {
                return z.c0(long0.intValue());
            }
            ZoneId zoneId0 = this.b;
            return zoneId0 instanceof z ? zoneId0 : r0.h(this);
        }
        if(r0 == l.j()) {
            return r0.h(this);
        }
        return r0 == l.i() ? null : r0.h(this);
    }

    private void C(b b0) {
        b b1 = this.f;
        if(b1 != null) {
            if(b0 != null && !b1.equals(b0)) {
                throw new c("Conflict found: Fields resolved to two different dates: " + this.f + " " + b0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
        else if(b0 != null) {
            if(!this.c.equals(b0.a())) {
                throw new c("ChronoLocalDate must use the effective parsed chronology: " + this.c);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            this.f = b0;
        }
    }

    private void D(q q0, a a0, Long long0) {
        Long long1 = (Long)this.a.put(a0, long0);
        if(long1 != null && ((long)long1) != ((long)long0)) {
            throw new c("Conflict found: " + a0 + " " + long1 + " differs from " + a0 + " " + long0 + " while resolving  " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
    }

    // 去混淆评级： 中等(70)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return this.a.containsKey(q0) || this.f != null && this.f.g(q0) || (this.g != null && this.g.g(q0) || q0 != null && !(q0 instanceof a) && q0.t(this));
    }

    private void h(TemporalAccessor temporalAccessor0) {
        long v;
        Iterator iterator0 = this.a.entrySet().iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Map.Entry map$Entry0 = (Map.Entry)object0;
            q q0 = (q)map$Entry0.getKey();
            if(temporalAccessor0.g(q0)) {
                try {
                    v = temporalAccessor0.w(q0);
                }
                catch(RuntimeException unused_ex) {
                    continue;
                }
                long v1 = (long)(((Long)map$Entry0.getValue()));
                if(v != v1) {
                    throw new c("Conflict found: Field " + q0 + " " + v + " differs from " + q0 + " " + v1 + " derived from " + temporalAccessor0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                iterator0.remove();
            }
        }
    }

    final void m(y y0) {
        HashMap hashMap0 = this.a;
        this.e = y0;
        this.n();
        this.C(this.c.J(hashMap0, this.e));
        this.y();
        if(hashMap0.size() > 0) {
            int v = 0;
            while(v < 50) {
                Iterator iterator0 = hashMap0.entrySet().iterator();
            label_9:
                if(!iterator0.hasNext()) {
                    break;
                }
                Object object0 = iterator0.next();
                q q0 = (q)((Map.Entry)object0).getKey();
                TemporalAccessor temporalAccessor0 = q0.q(hashMap0, this, this.e);
                if(temporalAccessor0 == null) {
                    if(!hashMap0.containsKey(q0)) {
                        ++v;
                        continue;
                    }
                    goto label_38;
                }
                else {
                    if(temporalAccessor0 instanceof ChronoZonedDateTime) {
                        ZoneId zoneId0 = this.b;
                        if(zoneId0 == null) {
                            this.b = ((ChronoZonedDateTime)temporalAccessor0).u();
                        }
                        else if(!zoneId0.equals(((ChronoZonedDateTime)temporalAccessor0).u())) {
                            throw new c("ChronoZonedDateTime must use the effective parsed zone: " + this.b);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                        temporalAccessor0 = ((ChronoZonedDateTime)temporalAccessor0).G();
                    }
                    if(temporalAccessor0 instanceof e) {
                        this.A(((e)temporalAccessor0).b(), t.d);
                        this.C(((e)temporalAccessor0).c());
                    }
                    else if(temporalAccessor0 instanceof b) {
                        this.C(((b)temporalAccessor0));
                    }
                    else {
                        if(!(temporalAccessor0 instanceof k)) {
                            throw new c("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                        this.A(((k)temporalAccessor0), t.d);
                    }
                }
                ++v;
                continue;
            label_38:
                if(false) {
                    break;
                }
                goto label_9;
            }
            if(v == 50) {
                throw new c("One of the parsed fields has an incorrectly implemented resolve method");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            if(v > 0) {
                this.n();
                this.C(this.c.J(hashMap0, this.e));
                this.y();
            }
        }
        if(this.g == null) {
            a a0 = a.MILLI_OF_SECOND;
            if(hashMap0.containsKey(a0)) {
                long v1 = (long)(((Long)hashMap0.remove(a0)));
                a a1 = a.MICRO_OF_SECOND;
                if(hashMap0.containsKey(a1)) {
                    long v2 = ((long)(((Long)hashMap0.get(a1)))) % 1000L + v1 * 1000L;
                    this.D(a0, a1, v2);
                    hashMap0.remove(a1);
                    hashMap0.put(a.NANO_OF_SECOND, ((long)(v2 * 1000L)));
                }
                else {
                    hashMap0.put(a.NANO_OF_SECOND, ((long)(v1 * 1000000L)));
                }
            }
            else {
                a a2 = a.MICRO_OF_SECOND;
                if(hashMap0.containsKey(a2)) {
                    Long long0 = (long)(((long)(((Long)hashMap0.remove(a2)))) * 1000L);
                    hashMap0.put(a.NANO_OF_SECOND, long0);
                }
            }
            a a3 = a.HOUR_OF_DAY;
            Long long1 = (Long)hashMap0.get(a3);
            if(long1 == null) {
                goto label_78;
            }
            else {
                a a4 = a.MINUTE_OF_HOUR;
                Long long2 = (Long)hashMap0.get(a4);
                a a5 = a.SECOND_OF_MINUTE;
                Long long3 = (Long)hashMap0.get(a5);
                a a6 = a.NANO_OF_SECOND;
                Long long4 = (Long)hashMap0.get(a6);
                if((long2 != null || long3 == null && long4 == null) && (long2 == null || long3 != null || long4 == null)) {
                    this.v(((long)long1), (long2 == null ? 0L : ((long)long2)), (long3 == null ? 0L : ((long)long3)), (long4 == null ? 0L : ((long)long4)));
                    hashMap0.remove(a3);
                    hashMap0.remove(a4);
                    hashMap0.remove(a5);
                    hashMap0.remove(a6);
                    goto label_78;
                }
            }
        }
        else {
        label_78:
            if(this.e != y.LENIENT && hashMap0.size() > 0) {
                for(Object object1: hashMap0.entrySet()) {
                    Map.Entry map$Entry0 = (Map.Entry)object1;
                    q q1 = (q)map$Entry0.getKey();
                    if(q1 instanceof a && ((a)q1).T()) {
                        ((a)q1).S(((long)(((Long)map$Entry0.getValue()))));
                    }
                }
            }
        }
        b b0 = this.f;
        if(b0 != null) {
            this.h(b0);
        }
        k k0 = this.g;
        if(k0 != null) {
            this.h(k0);
            if(this.f != null && hashMap0.size() > 0) {
                this.h(this.f.z(this.g));
            }
        }
        if(this.f != null && this.g != null) {
            t t0 = this.h;
            t0.getClass();
            t t1 = t.d;
            if(t0 != t1) {
                this.f = this.f.I(this.h);
                this.h = t1;
            }
        }
        if(this.g == null && (hashMap0.containsKey(a.INSTANT_SECONDS) || hashMap0.containsKey(a.SECOND_OF_DAY) || hashMap0.containsKey(a.SECOND_OF_MINUTE))) {
            a a7 = a.NANO_OF_SECOND;
            if(hashMap0.containsKey(a7)) {
                long v3 = (long)(((Long)hashMap0.get(a7)));
                hashMap0.put(a.MICRO_OF_SECOND, ((long)(v3 / 1000L)));
                hashMap0.put(a.MILLI_OF_SECOND, ((long)(v3 / 1000000L)));
            }
            else {
                hashMap0.put(a7, 0L);
                hashMap0.put(a.MICRO_OF_SECOND, 0L);
                hashMap0.put(a.MILLI_OF_SECOND, 0L);
            }
        }
        if(this.f != null && this.g != null) {
            Long long5 = (Long)hashMap0.get(a.OFFSET_SECONDS);
            if(long5 != null) {
                z z0 = z.c0(long5.intValue());
                Long long6 = this.f.z(this.g).p(z0).Q();
                hashMap0.put(a.INSTANT_SECONDS, long6);
                return;
            }
            if(this.b != null) {
                Long long7 = this.f.z(this.g).p(this.b).Q();
                hashMap0.put(a.INSTANT_SECONDS, long7);
            }
        }
    }

    private void n() {
        HashMap hashMap0 = this.a;
        if(hashMap0.containsKey(a.INSTANT_SECONDS)) {
            ZoneId zoneId0 = this.b;
            if(zoneId0 != null) {
                this.r(zoneId0);
                return;
            }
            Long long0 = (Long)hashMap0.get(a.OFFSET_SECONDS);
            if(long0 != null) {
                this.r(z.c0(long0.intValue()));
            }
        }
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return l.a(this, q0);
    }

    private void r(ZoneId zoneId0) {
        Instant instant0 = Instant.W(((long)(((Long)this.a.remove(a.INSTANT_SECONDS)))));
        ChronoZonedDateTime chronoZonedDateTime0 = this.c.L(instant0, zoneId0);
        this.C(chronoZonedDateTime0.c());
        Long long0 = (long)chronoZonedDateTime0.b().k0();
        this.D(a.INSTANT_SECONDS, a.SECOND_OF_DAY, long0);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final j..time.temporal.t t(q q0) {
        return l.d(this, q0);
    }

    @Override
    public final String toString() [...] // 潜在的解密器

    private void v(long v, long v1, long v2, long v3) {
        if(this.e == y.LENIENT) {
            long v4 = j..time.b.b(j..time.b.b(j..time.b.b(j..time.b.g(v, 3600000000000L), j..time.b.g(v1, 60000000000L)), j..time.b.g(v2, 1000000000L)), v3);
            int v5 = (int)j..time.b.f(v4, 86400000000000L);
            this.A(k.b0(j..time.b.e(v4, 86400000000000L)), t.b(v5));
            return;
        }
        int v6 = a.MINUTE_OF_HOUR.R(v1);
        int v7 = a.NANO_OF_SECOND.R(v3);
        if(this.e == y.SMART && v == 24L && v6 == 0 && v2 == 0L && v7 == 0) {
            t t0 = t.b(1);
            this.A(k.g, t0);
            return;
        }
        this.A(k.a0(a.HOUR_OF_DAY.R(v), v6, a.SECOND_OF_MINUTE.R(v2), v7), t.d);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        Objects.requireNonNull(q0, "field");
        Long long0 = (Long)this.a.get(q0);
        if(long0 != null) {
            return (long)long0;
        }
        if(this.f != null && this.f.g(q0)) {
            return this.f.w(q0);
        }
        if(this.g != null && this.g.g(q0)) {
            return this.g.w(q0);
        }
        if(q0 instanceof a) {
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return q0.s(this);
    }

    private void y() {
        HashMap hashMap0 = this.a;
        a a0 = a.CLOCK_HOUR_OF_DAY;
        long v = 0L;
        if(hashMap0.containsKey(a0)) {
            long v1 = (long)(((Long)hashMap0.remove(a0)));
            if(this.e == y.STRICT || this.e == y.SMART && v1 != 0L) {
                a0.S(v1);
            }
            a a1 = a.HOUR_OF_DAY;
            if(v1 == 24L) {
                v1 = 0L;
            }
            this.D(a0, a1, v1);
        }
        a a2 = a.CLOCK_HOUR_OF_AMPM;
        if(hashMap0.containsKey(a2)) {
            long v2 = (long)(((Long)hashMap0.remove(a2)));
            if(this.e == y.STRICT || this.e == y.SMART && v2 != 0L) {
                a2.S(v2);
            }
            a a3 = a.HOUR_OF_AMPM;
            if(v2 != 12L) {
                v = v2;
            }
            this.D(a2, a3, v);
        }
        a a4 = a.AMPM_OF_DAY;
        if(hashMap0.containsKey(a4)) {
            a a5 = a.HOUR_OF_AMPM;
            if(hashMap0.containsKey(a5)) {
                long v3 = (long)(((Long)hashMap0.remove(a4)));
                long v4 = (long)(((Long)hashMap0.remove(a5)));
                if(this.e == y.LENIENT) {
                    Long long0 = j..time.b.b(j..time.b.g(v3, 12L), v4);
                    this.D(a4, a.HOUR_OF_DAY, long0);
                }
                else {
                    a4.S(v3);
                    a5.S(v3);
                    this.D(a4, a.HOUR_OF_DAY, ((long)(v3 * 12L + v4)));
                }
            }
        }
        a a6 = a.NANO_OF_DAY;
        if(hashMap0.containsKey(a6)) {
            long v5 = (long)(((Long)hashMap0.remove(a6)));
            if(this.e != y.LENIENT) {
                a6.S(v5);
            }
            this.D(a6, a.HOUR_OF_DAY, ((long)(v5 / 3600000000000L)));
            this.D(a6, a.MINUTE_OF_HOUR, ((long)(v5 / 60000000000L % 60L)));
            this.D(a6, a.SECOND_OF_MINUTE, ((long)(v5 / 1000000000L % 60L)));
            this.D(a6, a.NANO_OF_SECOND, ((long)(v5 % 1000000000L)));
        }
        a a7 = a.MICRO_OF_DAY;
        if(hashMap0.containsKey(a7)) {
            long v6 = (long)(((Long)hashMap0.remove(a7)));
            if(this.e != y.LENIENT) {
                a7.S(v6);
            }
            this.D(a7, a.SECOND_OF_DAY, ((long)(v6 / 1000000L)));
            this.D(a7, a.MICRO_OF_SECOND, ((long)(v6 % 1000000L)));
        }
        a a8 = a.MILLI_OF_DAY;
        if(hashMap0.containsKey(a8)) {
            long v7 = (long)(((Long)hashMap0.remove(a8)));
            if(this.e != y.LENIENT) {
                a8.S(v7);
            }
            this.D(a8, a.SECOND_OF_DAY, ((long)(v7 / 1000L)));
            this.D(a8, a.MILLI_OF_SECOND, ((long)(v7 % 1000L)));
        }
        a a9 = a.SECOND_OF_DAY;
        if(hashMap0.containsKey(a9)) {
            long v8 = (long)(((Long)hashMap0.remove(a9)));
            if(this.e != y.LENIENT) {
                a9.S(v8);
            }
            this.D(a9, a.HOUR_OF_DAY, ((long)(v8 / 3600L)));
            this.D(a9, a.MINUTE_OF_HOUR, ((long)(v8 / 60L % 60L)));
            this.D(a9, a.SECOND_OF_MINUTE, ((long)(v8 % 60L)));
        }
        a a10 = a.MINUTE_OF_DAY;
        if(hashMap0.containsKey(a10)) {
            long v9 = (long)(((Long)hashMap0.remove(a10)));
            if(this.e != y.LENIENT) {
                a10.S(v9);
            }
            this.D(a10, a.HOUR_OF_DAY, ((long)(v9 / 60L)));
            this.D(a10, a.MINUTE_OF_HOUR, ((long)(v9 % 60L)));
        }
        a a11 = a.NANO_OF_SECOND;
        if(hashMap0.containsKey(a11)) {
            long v10 = (long)(((Long)hashMap0.get(a11)));
            y y0 = y.LENIENT;
            if(this.e != y0) {
                a11.S(v10);
            }
            a a12 = a.MICRO_OF_SECOND;
            if(hashMap0.containsKey(a12)) {
                long v11 = (long)(((Long)hashMap0.remove(a12)));
                if(this.e != y0) {
                    a12.S(v11);
                }
                v10 = v10 % 1000L + v11 * 1000L;
                this.D(a12, a11, v10);
            }
            a a13 = a.MILLI_OF_SECOND;
            if(hashMap0.containsKey(a13)) {
                long v12 = (long)(((Long)hashMap0.remove(a13)));
                if(this.e != y0) {
                    a13.S(v12);
                }
                this.D(a13, a11, ((long)(v10 % 1000000L + v12 * 1000000L)));
            }
        }
        a a14 = a.HOUR_OF_DAY;
        if(hashMap0.containsKey(a14)) {
            a a15 = a.MINUTE_OF_HOUR;
            if(hashMap0.containsKey(a15)) {
                a a16 = a.SECOND_OF_MINUTE;
                if(hashMap0.containsKey(a16) && hashMap0.containsKey(a11)) {
                    this.v(((long)(((Long)hashMap0.remove(a14)))), ((long)(((Long)hashMap0.remove(a15)))), ((long)(((Long)hashMap0.remove(a16)))), ((long)(((Long)hashMap0.remove(a11)))));
                }
            }
        }
    }
}

