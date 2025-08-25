package j$.time.chrono;

import j..time.Instant;
import j..time.LocalDateTime;
import j..time.ZoneId;
import j..time.ZonedDateTime;
import j..time.b;
import j..time.c;
import j..time.format.y;
import j..time.g;
import j..time.m;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

public final class t extends a implements Serializable {
    public static final t d = null;
    private static final long serialVersionUID = 0xEC02A84FB92610D9L;

    static {
        t.d = new t();
    }

    @Override  // j$.time.chrono.a
    public final ChronoZonedDateTime A(Temporal temporal0) {
        return ZonedDateTime.R(temporal0);
    }

    @Override  // j$.time.chrono.a
    final void B(Map map0, y y0) {
        j..time.temporal.a a0 = j..time.temporal.a.PROLEPTIC_MONTH;
        Long long0 = (Long)map0.remove(a0);
        if(long0 != null) {
            if(y0 != y.LENIENT) {
                a0.S(((long)long0));
            }
            long v = (long)(((int)b.e(((long)long0), 12L)) + 1);
            a.o(map0, j..time.temporal.a.MONTH_OF_YEAR, v);
            long v1 = b.f(((long)long0), 12L);
            a.o(map0, j..time.temporal.a.YEAR, v1);
        }
    }

    @Override  // j$.time.chrono.a
    public final e C(Temporal temporal0) {
        return LocalDateTime.S(temporal0);
    }

    @Override  // j$.time.chrono.a
    final j..time.chrono.b D(Map map0, y y0) {
        long v = (long)(((Long)map0.remove(j..time.temporal.a.YEAR)));
        int v1 = j..time.temporal.a.YEAR.R(v);
        boolean z = true;
        if(y0 == y.LENIENT) {
            long v2 = b.h(((long)(((Long)map0.remove(j..time.temporal.a.MONTH_OF_YEAR)))), 1L);
            long v3 = b.h(((long)(((Long)map0.remove(j..time.temporal.a.DAY_OF_MONTH)))), 1L);
            return g.g0(v1, 1, 1).m0(v2).l0(v3);
        }
        long v4 = (long)(((Long)map0.remove(j..time.temporal.a.MONTH_OF_YEAR)));
        int v5 = j..time.temporal.a.MONTH_OF_YEAR.R(v4);
        long v6 = (long)(((Long)map0.remove(j..time.temporal.a.DAY_OF_MONTH)));
        int v7 = j..time.temporal.a.DAY_OF_MONTH.R(v6);
        if(y0 == y.SMART) {
            switch(v5) {
                case 2: {
                    m m0 = m.FEBRUARY;
                    if((3L & ((long)v1)) != 0L || ((long)v1) % 100L == 0L && ((long)v1) % 400L != 0L) {
                        z = false;
                    }
                    return g.g0(v1, 2, Math.min(v7, m0.S(z)));
                }
                case 4: 
                case 6: 
                case 9: 
                case 11: {
                    v7 = Math.min(v7, 30);
                    break;
                }
                default: {
                    return g.g0(v1, v5, v7);
                }
            }
        }
        return g.g0(v1, v5, v7);
    }

    @Override  // j$.time.chrono.m
    public final j..time.chrono.b H(int v, int v1, int v2) {
        return g.g0(v, v1, v2);
    }

    @Override  // j$.time.chrono.a
    public final j..time.chrono.b J(Map map0, y y0) {
        return (g)super.J(map0, y0);
    }

    @Override  // j$.time.chrono.m
    public final j..time.temporal.t K(j..time.temporal.a a0) {
        return a0.o();
    }

    @Override  // j$.time.chrono.m
    public final ChronoZonedDateTime L(Instant instant0, ZoneId zoneId0) {
        return ZonedDateTime.S(instant0, zoneId0);
    }

    @Override  // j$.time.chrono.m
    public final List N() {
        return b.d(u.values());
    }

    @Override  // j$.time.chrono.m
    public final n P(int v) {
        switch(v) {
            case 0: {
                return u.BCE;
            }
            case 1: {
                return u.CE;
            }
            default: {
                throw new c("Invalid era: " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
    }

    @Override  // j$.time.chrono.a
    final j..time.chrono.b R(Map map0, y y0) {
        j..time.temporal.a a0 = j..time.temporal.a.YEAR_OF_ERA;
        Long long0 = (Long)map0.remove(a0);
        if(long0 != null) {
            if(y0 != y.LENIENT) {
                a0.S(((long)long0));
            }
            Long long1 = (Long)map0.remove(j..time.temporal.a.ERA);
            if(long1 == null) {
                j..time.temporal.a a1 = j..time.temporal.a.YEAR;
                Long long2 = (Long)map0.get(a1);
                if(y0 == y.STRICT) {
                    if(long2 != null) {
                        long v = (long)long0;
                        if(Long.compare(((long)long2), 0L) <= 0) {
                            v = b.h(1L, v);
                        }
                        a.o(map0, a1, v);
                        return null;
                    }
                    map0.put(a0, long0);
                    return null;
                }
                a.o(map0, a1, (long2 == null || ((long)long2) > 0L ? ((long)long0) : b.h(1L, ((long)long0))));
                return null;
            }
            if(((long)long1) == 1L) {
                a.o(map0, j..time.temporal.a.YEAR, ((long)long0));
                return null;
            }
            if(((long)long1) != 0L) {
                throw new c("Invalid value for era: " + long1);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            long v1 = b.h(1L, ((long)long0));
            a.o(map0, j..time.temporal.a.YEAR, v1);
            return null;
        }
        j..time.temporal.a a2 = j..time.temporal.a.ERA;
        if(map0.containsKey(a2)) {
            a2.S(((long)(((Long)map0.get(a2)))));
        }
        return null;
    }

    public static boolean S(long v) {
        return (3L & v) == 0L && (v % 100L != 0L || v % 400L == 0L);
    }

    @Override  // j$.time.chrono.m
    public final int h(n n0, int v) {
        if(!(n0 instanceof u)) {
            throw new ClassCastException("Era must be IsoEra");
        }
        return n0 == u.CE ? v : 1 - v;
    }

    @Override  // j$.time.chrono.m
    public final j..time.chrono.b m(long v) {
        return g.i0(v);
    }

    @Override  // j$.time.chrono.m
    public final String n() {
        return "ISO";
    }

    @Override  // j$.time.chrono.a
    public final j..time.chrono.b q() {
        b b0 = b.i();
        Objects.requireNonNull(b0, "clock");
        return g.T(g.f0(b0));
    }

    @Override  // j$.time.chrono.m
    public final j..time.chrono.b r(TemporalAccessor temporalAccessor0) {
        return g.T(temporalAccessor0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.chrono.m
    public final String v() {
        return "iso8601";
    }

    Object writeReplace() {
        return new F(1, this);
    }

    @Override  // j$.time.chrono.m
    public final j..time.chrono.b y(int v, int v1) {
        return g.j0(v, v1);
    }
}

