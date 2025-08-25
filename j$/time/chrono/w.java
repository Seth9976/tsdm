package j$.time.chrono;

import j..time.Instant;
import j..time.ZoneId;
import j..time.c;
import j..time.g;
import j..time.temporal.ChronoUnit;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.o;
import j..time.temporal.s;
import j..time.temporal.t;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

public final class w extends a implements Serializable {
    public static final w d = null;
    private static final long serialVersionUID = 0x6623C4799CB0DDCL;

    static {
        w.d = new w();
    }

    @Override  // j$.time.chrono.m
    public final b H(int v, int v1, int v2) {
        return new y(g.g0(v, v1, v2));
    }

    @Override  // j$.time.chrono.a
    public final b J(Map map0, j..time.format.y y0) {
        return (y)super.J(map0, y0);
    }

    @Override  // j$.time.chrono.m
    public final t K(j..time.temporal.a a0) {
        switch(a0) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                throw new s("Unsupported field: " + a0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            case 5: {
                return t.k(15L, 0x3B9AC9FF - z.m().n().a0());
            }
            case 6: {
                return t.k(z.y(), j..time.temporal.a.DAY_OF_YEAR.o().d());
            }
            case 7: {
                return t.j(y.d.a0(), 0x3B9AC9FFL);
            }
            case 8: {
                return t.j(z.d.getValue(), z.m().getValue());
            }
            default: {
                return a0.o();
            }
        }
    }

    @Override  // j$.time.chrono.m
    public final ChronoZonedDateTime L(Instant instant0, ZoneId zoneId0) {
        return l.S(this, instant0, zoneId0);
    }

    @Override  // j$.time.chrono.m
    public final List N() {
        return j..time.b.d(z.C());
    }

    @Override  // j$.time.chrono.m
    public final n P(int v) {
        return z.v(v);
    }

    @Override  // j$.time.chrono.a
    final b R(Map map0, j..time.format.y y0) {
        b b0;
        j..time.temporal.a a0 = j..time.temporal.a.ERA;
        Long long0 = (Long)map0.get(a0);
        z z0 = long0 == null ? null : z.v(this.K(a0).a(((long)long0), a0));
        j..time.temporal.a a1 = j..time.temporal.a.YEAR_OF_ERA;
        Long long1 = (Long)map0.get(a1);
        int v = long1 == null ? 0 : this.K(a1).a(((long)long1), a1);
        if(z0 == null && long1 != null && !map0.containsKey(j..time.temporal.a.YEAR) && y0 != j..time.format.y.STRICT) {
            z[] arr_z = z.C();
            z0 = arr_z[z.C().length - 1];
        }
        if(long1 != null && z0 != null) {
            j..time.temporal.a a2 = j..time.temporal.a.MONTH_OF_YEAR;
            if(map0.containsKey(a2)) {
                j..time.temporal.a a3 = j..time.temporal.a.DAY_OF_MONTH;
                if(map0.containsKey(a3)) {
                    map0.remove(a0);
                    map0.remove(a1);
                    if(y0 == j..time.format.y.LENIENT) {
                        long v1 = j..time.b.h(((long)(((Long)map0.remove(a2)))), 1L);
                        long v2 = j..time.b.h(((long)(((Long)map0.remove(a3)))), 1L);
                        return new y(g.g0(z0.n().a0() + v - 1, 1, 1)).X(v1, ChronoUnit.MONTHS).X(v2, ChronoUnit.DAYS);
                    }
                    int v3 = this.K(a2).a(((long)(((Long)map0.remove(a2)))), a2);
                    int v4 = this.K(a3).a(((long)(((Long)map0.remove(a3)))), a3);
                    if(y0 == j..time.format.y.SMART) {
                        if(v < 1) {
                            throw new c("Invalid YearOfEra: " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                        int v5 = z0.n().a0() + v - 1;
                        try {
                            b0 = new y(g.g0(v5, v3, v4));
                        }
                        catch(c unused_ex) {
                            b0 = new y(g.g0(v5, v3, 1)).a0(new o(0));
                        }
                        if(((y)b0).W() != z0 && j..time.temporal.l.a(b0, j..time.temporal.a.YEAR_OF_ERA) > 1 && v > 1) {
                            throw new c("Invalid YearOfEra for Era: " + z0 + " " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                        }
                        return b0;
                    }
                    Objects.requireNonNull(z0, "era");
                    g g0 = g.g0(z0.n().a0() + v - 1, v3, v4);
                    if(g0.b0(z0.n()) || z0 != z.h(g0)) {
                        throw new c("year, month, and day not valid for Era");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                    }
                    return new y(z0, v, g0);
                }
            }
            j..time.temporal.a a4 = j..time.temporal.a.DAY_OF_YEAR;
            if(map0.containsKey(a4)) {
                map0.remove(a0);
                map0.remove(a1);
                if(y0 == j..time.format.y.LENIENT) {
                    long v6 = j..time.b.h(((long)(((Long)map0.remove(a4)))), 1L);
                    return new y(g.j0(z0.n().a0() + v - 1, 1)).X(v6, ChronoUnit.DAYS);
                }
                int v7 = this.K(a4).a(((long)(((Long)map0.remove(a4)))), a4);
                Objects.requireNonNull(z0, "era");
                g g1 = v == 1 ? g.j0(z0.n().a0(), z0.n().X() + v7 - 1) : g.j0(z0.n().a0() + v - 1, v7);
                if(g1.b0(z0.n()) || z0 != z.h(g1)) {
                    throw new c("Invalid parameters");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                return new y(z0, v, g1);
            }
        }
        return null;
    }

    @Override  // j$.time.chrono.m
    public final int h(n n0, int v) {
        if(!(n0 instanceof z)) {
            throw new ClassCastException("Era must be JapaneseEra");
        }
        int v1 = ((z)n0).n().a0() + v - 1;
        if(v != 1 && (v1 < 0xC4653601 || v1 > 0x3B9AC9FF || v1 < ((z)n0).n().a0() || n0 != z.h(g.g0(v1, 1, 1)))) {
            throw new c("Invalid yearOfEra value");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return v1;
    }

    @Override  // j$.time.chrono.m
    public final b m(long v) {
        return new y(g.i0(v));
    }

    @Override  // j$.time.chrono.m
    public final String n() {
        return "Japanese";
    }

    @Override  // j$.time.chrono.a
    public final b q() {
        return new y(g.T(g.f0(j..time.b.i())));
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.chrono.m
    public final b r(TemporalAccessor temporalAccessor0) {
        return temporalAccessor0 instanceof y ? ((y)temporalAccessor0) : new y(g.T(temporalAccessor0));
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.chrono.m
    public final String v() {
        return "japanese";
    }

    Object writeReplace() {
        return new F(1, this);
    }

    @Override  // j$.time.chrono.m
    public final b y(int v, int v1) {
        return new y(g.j0(v, v1));
    }
}

