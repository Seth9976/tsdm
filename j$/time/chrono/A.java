package j$.time.chrono;

import j..time.DayOfWeek;
import j..time.Instant;
import j..time.ZoneId;
import j..time.c;
import j..time.format.y;
import j..time.k;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.n;
import j..time.temporal.o;
import j..util.Objects;
import j..util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;

public abstract class a implements m {
    private static final ConcurrentHashMap a;
    private static final ConcurrentHashMap b;
    public static final int c;

    static {
        a.a = new ConcurrentHashMap();
        a.b = new ConcurrentHashMap();
        new Locale("ja", "JP", "JP");
    }

    @Override  // j$.time.chrono.m
    public ChronoZonedDateTime A(Temporal temporal0) {
        try {
            ZoneId zoneId0 = ZoneId.R(temporal0);
            try {
                return this.L(Instant.S(temporal0), zoneId0);
            }
            catch(c unused_ex) {
                return l.R(zoneId0, null, g.R(this, this.C(temporal0)));
            }
        }
        catch(c c0) {
            throw new c("Unable to obtain ChronoZonedDateTime from TemporalAccessor: " + temporal0.getClass(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }

    void B(Map map0, y y0) {
        j..time.temporal.a a0 = j..time.temporal.a.PROLEPTIC_MONTH;
        Long long0 = (Long)map0.remove(a0);
        if(long0 != null) {
            if(y0 != y.LENIENT) {
                a0.S(((long)long0));
            }
            b b0 = this.q().d(1L, j..time.temporal.a.DAY_OF_MONTH).d(((long)long0), a0);
            long v = (long)b0.q(j..time.temporal.a.MONTH_OF_YEAR);
            a.o(map0, j..time.temporal.a.MONTH_OF_YEAR, v);
            long v1 = (long)b0.q(j..time.temporal.a.YEAR);
            a.o(map0, j..time.temporal.a.YEAR, v1);
        }
    }

    @Override  // j$.time.chrono.m
    public e C(Temporal temporal0) {
        try {
            return this.r(temporal0).z(k.T(temporal0));
        }
        catch(c c0) {
            throw new c("Unable to obtain ChronoLocalDateTime from TemporalAccessor: " + temporal0.getClass(), c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
    }

    b D(Map map0, y y0) {
        int v = this.K(j..time.temporal.a.YEAR).a(((long)(((Long)map0.remove(j..time.temporal.a.YEAR)))), j..time.temporal.a.YEAR);
        if(y0 == y.LENIENT) {
            long v1 = j..time.b.h(((long)(((Long)map0.remove(j..time.temporal.a.MONTH_OF_YEAR)))), 1L);
            long v2 = j..time.b.h(((long)(((Long)map0.remove(j..time.temporal.a.DAY_OF_MONTH)))), 1L);
            return this.H(v, 1, 1).e(v1, ChronoUnit.MONTHS).e(v2, ChronoUnit.DAYS);
        }
        int v3 = this.K(j..time.temporal.a.MONTH_OF_YEAR).a(((long)(((Long)map0.remove(j..time.temporal.a.MONTH_OF_YEAR)))), j..time.temporal.a.MONTH_OF_YEAR);
        int v4 = this.K(j..time.temporal.a.DAY_OF_MONTH).a(((long)(((Long)map0.remove(j..time.temporal.a.DAY_OF_MONTH)))), j..time.temporal.a.DAY_OF_MONTH);
        if(y0 == y.SMART) {
            try {
                return this.H(v, v3, v4);
            }
            catch(c unused_ex) {
                return this.H(v, v3, 1).l(new o(0));
            }
        }
        return this.H(v, v3, v4);
    }

    @Override  // j$.time.chrono.m
    public b J(Map map0, y y0) {
        j..time.temporal.a a0 = j..time.temporal.a.EPOCH_DAY;
        if(map0.containsKey(a0)) {
            return this.m(((long)(((Long)map0.remove(a0)))));
        }
        this.B(map0, y0);
        b b0 = this.R(map0, y0);
        if(b0 != null) {
            return b0;
        }
        j..time.temporal.a a1 = j..time.temporal.a.YEAR;
        if(map0.containsKey(a1)) {
            j..time.temporal.a a2 = j..time.temporal.a.MONTH_OF_YEAR;
            if(map0.containsKey(a2)) {
                if(map0.containsKey(j..time.temporal.a.DAY_OF_MONTH)) {
                    return this.D(map0, y0);
                }
                j..time.temporal.a a3 = j..time.temporal.a.ALIGNED_WEEK_OF_MONTH;
                if(map0.containsKey(a3)) {
                    j..time.temporal.a a4 = j..time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_MONTH;
                    if(map0.containsKey(a4)) {
                        int v = this.K(a1).a(((long)(((Long)map0.remove(a1)))), a1);
                        if(y0 == y.LENIENT) {
                            long v1 = j..time.b.h(((long)(((Long)map0.remove(a2)))), 1L);
                            long v2 = j..time.b.h(((long)(((Long)map0.remove(a3)))), 1L);
                            long v3 = j..time.b.h(((long)(((Long)map0.remove(a4)))), 1L);
                            return this.H(v, 1, 1).e(v1, ChronoUnit.MONTHS).e(v2, ChronoUnit.WEEKS).e(v3, ChronoUnit.DAYS);
                        }
                        int v4 = this.K(a2).a(((long)(((Long)map0.remove(a2)))), a2);
                        int v5 = this.K(a3).a(((long)(((Long)map0.remove(a3)))), a3);
                        int v6 = this.K(a4).a(((long)(((Long)map0.remove(a4)))), a4);
                        b b1 = this.H(v, v4, 1).e(((long)(v5 * 7 + v6 - 8)), ChronoUnit.DAYS);
                        if(y0 == y.STRICT && b1.q(a2) != v4) {
                            throw new c("Strict mode rejected resolved date as it is in a different month");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                        return b1;
                    }
                    j..time.temporal.a a5 = j..time.temporal.a.DAY_OF_WEEK;
                    if(map0.containsKey(a5)) {
                        int v7 = this.K(a1).a(((long)(((Long)map0.remove(a1)))), a1);
                        if(y0 == y.LENIENT) {
                            long v8 = j..time.b.h(((long)(((Long)map0.remove(a2)))), 1L);
                            long v9 = j..time.b.h(((long)(((Long)map0.remove(a3)))), 1L);
                            long v10 = j..time.b.h(((long)(((Long)map0.remove(a5)))), 1L);
                            return a.w(this.H(v7, 1, 1), v8, v9, v10);
                        }
                        int v11 = this.K(a2).a(((long)(((Long)map0.remove(a2)))), a2);
                        int v12 = this.K(a3).a(((long)(((Long)map0.remove(a3)))), a3);
                        int v13 = this.K(a5).a(((long)(((Long)map0.remove(a5)))), a5);
                        b b2 = this.H(v7, v11, 1).e(((long)((v12 - 1) * 7)), ChronoUnit.DAYS).l(new n(DayOfWeek.R(v13).getValue(), 0));
                        if(y0 == y.STRICT && b2.q(a2) != v11) {
                            throw new c("Strict mode rejected resolved date as it is in a different month");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                        return b2;
                    }
                }
            }
            j..time.temporal.a a6 = j..time.temporal.a.DAY_OF_YEAR;
            if(map0.containsKey(a6)) {
                int v14 = this.K(a1).a(((long)(((Long)map0.remove(a1)))), a1);
                if(y0 == y.LENIENT) {
                    long v15 = j..time.b.h(((long)(((Long)map0.remove(a6)))), 1L);
                    return this.y(v14, 1).e(v15, ChronoUnit.DAYS);
                }
                return this.y(v14, this.K(a6).a(((long)(((Long)map0.remove(a6)))), a6));
            }
            j..time.temporal.a a7 = j..time.temporal.a.ALIGNED_WEEK_OF_YEAR;
            if(map0.containsKey(a7)) {
                j..time.temporal.a a8 = j..time.temporal.a.ALIGNED_DAY_OF_WEEK_IN_YEAR;
                if(map0.containsKey(a8)) {
                    int v16 = this.K(a1).a(((long)(((Long)map0.remove(a1)))), a1);
                    if(y0 == y.LENIENT) {
                        long v17 = j..time.b.h(((long)(((Long)map0.remove(a7)))), 1L);
                        long v18 = j..time.b.h(((long)(((Long)map0.remove(a8)))), 1L);
                        return this.y(v16, 1).e(v17, ChronoUnit.WEEKS).e(v18, ChronoUnit.DAYS);
                    }
                    int v19 = this.K(a7).a(((long)(((Long)map0.remove(a7)))), a7);
                    int v20 = this.K(a8).a(((long)(((Long)map0.remove(a8)))), a8);
                    b b3 = this.y(v16, 1).e(((long)(v19 * 7 + v20 - 8)), ChronoUnit.DAYS);
                    if(y0 == y.STRICT && b3.q(a1) != v16) {
                        throw new c("Strict mode rejected resolved date as it is in a different year");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                    }
                    return b3;
                }
                j..time.temporal.a a9 = j..time.temporal.a.DAY_OF_WEEK;
                if(map0.containsKey(a9)) {
                    int v21 = this.K(a1).a(((long)(((Long)map0.remove(a1)))), a1);
                    if(y0 == y.LENIENT) {
                        long v22 = j..time.b.h(((long)(((Long)map0.remove(a7)))), 1L);
                        long v23 = j..time.b.h(((long)(((Long)map0.remove(a9)))), 1L);
                        return a.w(this.y(v21, 1), 0L, v22, v23);
                    }
                    int v24 = this.K(a7).a(((long)(((Long)map0.remove(a7)))), a7);
                    int v25 = this.K(a9).a(((long)(((Long)map0.remove(a9)))), a9);
                    b b4 = this.y(v21, 1).e(((long)((v24 - 1) * 7)), ChronoUnit.DAYS).l(new n(DayOfWeek.R(v25).getValue(), 0));
                    if(y0 == y.STRICT && b4.q(a1) != v21) {
                        throw new c("Strict mode rejected resolved date as it is in a different year");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                    }
                    return b4;
                }
            }
        }
        return null;
    }

    b R(Map map0, y y0) {
        int v;
        j..time.temporal.a a0 = j..time.temporal.a.YEAR_OF_ERA;
        Long long0 = (Long)map0.remove(a0);
        if(long0 != null) {
            j..time.temporal.a a1 = j..time.temporal.a.ERA;
            Long long1 = (Long)map0.remove(a1);
            if(y0 == y.LENIENT) {
                long v1 = (long)long0;
                if(v1 != ((long)(((int)v1)))) {
                    throw new ArithmeticException();
                }
                v = (int)v1;
            }
            else {
                v = this.K(a0).a(((long)long0), a0);
            }
            if(long1 != null) {
                long v2 = (long)this.h(this.P(this.K(a1).a(((long)long1), a1)), v);
                a.o(map0, j..time.temporal.a.YEAR, v2);
                return null;
            }
            j..time.temporal.a a2 = j..time.temporal.a.YEAR;
            if(map0.containsKey(a2)) {
                a.o(map0, a2, ((long)this.h(this.y(this.K(a2).a(((long)(((Long)map0.get(a2)))), a2), 1).E(), v)));
                return null;
            }
            if(y0 == y.STRICT) {
                map0.put(a0, long0);
                return null;
            }
            List list0 = this.N();
            if(list0.isEmpty()) {
                a.o(map0, a2, ((long)v));
                return null;
            }
            a.o(map0, a2, ((long)this.h(((j..time.chrono.n)list0.get(list0.size() - 1)), v)));
            return null;
        }
        j..time.temporal.a a3 = j..time.temporal.a.ERA;
        if(map0.containsKey(a3)) {
            this.K(a3).b(((long)(((Long)map0.get(a3)))), a3);
        }
        return null;
    }

    @Override
    public final int compareTo(Object object0) {
        return this.n().compareTo(((m)object0).n());
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.chrono.m
    public final boolean equals(Object object0) {
        return this == object0 || object0 instanceof a && this.n().compareTo(((a)object0).n()) == 0;
    }

    @Override  // j$.time.chrono.m
    public final int hashCode() {
        return this.getClass().hashCode() ^ this.n().hashCode();
    }

    static void o(Map map0, j..time.temporal.a a0, long v) {
        Long long0 = (Long)map0.get(a0);
        if(long0 != null && ((long)long0) != v) {
            throw new c("Conflict found: " + a0 + " " + long0 + " differs from " + a0 + " " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        map0.put(a0, v);
    }

    public abstract b q();

    static m s(String s) {
        Iterator iterator0;
        Objects.requireNonNull(s, "id");
        while(true) {
            ConcurrentHashMap concurrentHashMap0 = a.a;
            m m0 = (m)concurrentHashMap0.get(s);
            if(m0 == null) {
                m0 = (m)a.b.get(s);
            }
            if(m0 != null) {
                return m0;
            }
            if(concurrentHashMap0.get("ISO") != null) {
                break;
            }
            String s1 = p.m.n();
            a.t(p.m, s1);
            a.t(w.d, "Japanese");
            a.t(B.d, "Minguo");
            a.t(H.d, "ThaiBuddhist");
            try {
                iterator0 = Arrays.asList(new a[0]).iterator();
            }
            catch(Throwable throwable0) {
                throw new ServiceConfigurationError(throwable0.getMessage(), throwable0);
            }
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                a a0 = (a)object0;
                if(!a0.n().equals("ISO")) {
                    a.t(a0, a0.n());
                }
            }
            a.t(t.d, "ISO");
        }
        for(Object object1: ServiceLoader.load(m.class)) {
            m m1 = (m)object1;
            if(s.equals(m1.n()) || s.equals(m1.v())) {
                return m1;
            }
            if(false) {
                break;
            }
        }
        throw new c("Unknown chronology: " + s);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
    }

    static m t(a a0, String s) {
        m m0 = (m)a.a.putIfAbsent(s, a0);
        if(m0 == null) {
            String s1 = a0.v();
            if(s1 != null) {
                a.b.putIfAbsent(s1, a0);
            }
        }
        return m0;
    }

    @Override  // j$.time.chrono.m
    public final String toString() {
        return this.n();
    }

    static b w(b b0, long v, long v1, long v2) {
        b b1 = b0.e(v, ChronoUnit.MONTHS);
        ChronoUnit chronoUnit0 = ChronoUnit.WEEKS;
        b b2 = b1.e(v1, chronoUnit0);
        if(v2 > 7L) {
            return b2.e((v2 - 1L) / 7L, chronoUnit0).l(new n(DayOfWeek.R(((int)((v2 - 1L) % 7L + 1L))).getValue(), 0));
        }
        return v2 >= 1L ? b2.l(new n(DayOfWeek.R(((int)v2)).getValue(), 0)) : b2.e(j..time.b.h(v2, 7L) / 7L, chronoUnit0).l(new n(DayOfWeek.R(((int)((v2 + 6L) % 7L + 1L))).getValue(), 0));
    }
}

