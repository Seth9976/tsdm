package j$.time.temporal;

import j..time.DayOfWeek;
import j..time.b;
import j..time.c;
import j..time.chrono.i;
import j..time.format.y;
import java.util.HashMap;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
abstract class g extends Enum implements q {
    public static final enum g DAY_OF_QUARTER;
    public static final enum g QUARTER_OF_YEAR;
    public static final enum g WEEK_BASED_YEAR;
    public static final enum g WEEK_OF_WEEK_BASED_YEAR;
    private static final int[] a;
    private static final g[] b;

    static {
        j..time.temporal.g.c c0 = new g() {
            @Override  // j$.time.temporal.q
            public final t B(TemporalAccessor temporalAccessor0) {
                if(!this.t(temporalAccessor0)) {
                    throw new s("Unsupported field: DayOfQuarter");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                long v = temporalAccessor0.w(g.QUARTER_OF_YEAR);
                if(v == 1L) {
                    long v1 = temporalAccessor0.w(a.YEAR);
                    j..time.chrono.t.d.getClass();
                    return j..time.chrono.t.S(v1) ? t.j(1L, 91L) : t.j(1L, 90L);
                }
                if(v == 2L) {
                    return t.j(1L, 91L);
                }
                return v == 3L || v == 4L ? t.j(1L, 92L) : this.o();
            }

            @Override  // j$.time.temporal.q
            public final t o() {
                return t.k(90L, 92L);
            }

            @Override  // j$.time.temporal.g
            public final TemporalAccessor q(HashMap hashMap0, TemporalAccessor temporalAccessor0, y y0) {
                long v2;
                j..time.g g1;
                a a0 = a.YEAR;
                Long long0 = (Long)hashMap0.get(a0);
                g g0 = g.QUARTER_OF_YEAR;
                Long long1 = (Long)hashMap0.get(g0);
                if(long0 != null && long1 != null) {
                    int v = a0.R(((long)long0));
                    long v1 = (long)(((Long)hashMap0.get(g.DAY_OF_QUARTER)));
                    if(!i.q(temporalAccessor0).equals(j..time.chrono.t.d)) {
                        throw new c("Resolve requires IsoChronology");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                    }
                    if(y0 == y.LENIENT) {
                        g1 = j..time.g.g0(v, 1, 1).m0(b.g(b.h(((long)long1), 1L), 3L));
                        v2 = b.h(v1, 1L);
                    }
                    else {
                        j..time.g g2 = j..time.g.g0(v, (g0.o().a(((long)long1), g0) - 1) * 3 + 1, 1);
                        if(v1 < 1L || v1 > 90L) {
                            if(y0 == y.STRICT) {
                                this.B(g2).b(v1, this);
                            }
                            else {
                                this.o().b(v1, this);
                            }
                        }
                        g1 = g2;
                        v2 = v1 - 1L;
                    }
                    hashMap0.remove(this);
                    hashMap0.remove(a0);
                    hashMap0.remove(g0);
                    return g1.l0(v2);
                }
                return null;
            }

            @Override  // j$.time.temporal.q
            public final long s(TemporalAccessor temporalAccessor0) {
                if(!this.t(temporalAccessor0)) {
                    throw new s("Unsupported field: DayOfQuarter");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                int v = temporalAccessor0.q(a.DAY_OF_YEAR);
                int v1 = temporalAccessor0.q(a.MONTH_OF_YEAR);
                long v2 = temporalAccessor0.w(a.YEAR);
                int[] arr_v = g.a;
                j..time.chrono.t.d.getClass();
                return j..time.chrono.t.S(v2) ? ((long)(v - arr_v[(v1 - 1) / 3 + 4])) : ((long)(v - arr_v[(v1 - 1) / 3]));
            }

            // 去混淆评级： 低(40)
            @Override  // j$.time.temporal.q
            public final boolean t(TemporalAccessor temporalAccessor0) {
                return temporalAccessor0.g(a.DAY_OF_YEAR) && temporalAccessor0.g(a.MONTH_OF_YEAR) && temporalAccessor0.g(a.YEAR) && i.q(temporalAccessor0).equals(j..time.chrono.t.d);
            }

            @Override
            public final String toString() {
                return "DayOfQuarter";
            }

            @Override  // j$.time.temporal.q
            public final Temporal w(Temporal temporal0, long v) {
                long v1 = this.s(temporal0);
                this.o().b(v, this);
                return temporal0.d(v - v1 + temporal0.w(a.DAY_OF_YEAR), a.DAY_OF_YEAR);
            }
        };
        g.DAY_OF_QUARTER = c0;
        j..time.temporal.g.d d0 = new g() {
            @Override  // j$.time.temporal.q
            public final t B(TemporalAccessor temporalAccessor0) {
                if(!this.t(temporalAccessor0)) {
                    throw new s("Unsupported field: QuarterOfYear");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                return this.o();
            }

            @Override  // j$.time.temporal.q
            public final t o() {
                return t.j(1L, 4L);
            }

            @Override  // j$.time.temporal.q
            public final long s(TemporalAccessor temporalAccessor0) {
                if(!this.t(temporalAccessor0)) {
                    throw new s("Unsupported field: QuarterOfYear");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                return (temporalAccessor0.w(a.MONTH_OF_YEAR) + 2L) / 3L;
            }

            // 去混淆评级： 低(20)
            @Override  // j$.time.temporal.q
            public final boolean t(TemporalAccessor temporalAccessor0) {
                return temporalAccessor0.g(a.MONTH_OF_YEAR) && i.q(temporalAccessor0).equals(j..time.chrono.t.d);
            }

            @Override
            public final String toString() {
                return "QuarterOfYear";
            }

            @Override  // j$.time.temporal.q
            public final Temporal w(Temporal temporal0, long v) {
                long v1 = this.s(temporal0);
                this.o().b(v, this);
                return temporal0.d((v - v1) * 3L + temporal0.w(a.MONTH_OF_YEAR), a.MONTH_OF_YEAR);
            }
        };
        g.QUARTER_OF_YEAR = d0;
        j..time.temporal.g.e e0 = new g() {
            @Override  // j$.time.temporal.q
            public final t B(TemporalAccessor temporalAccessor0) {
                if(!this.t(temporalAccessor0)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                return g.V(j..time.g.T(temporalAccessor0));
            }

            @Override  // j$.time.temporal.q
            public final t o() {
                return t.k(52L, 53L);
            }

            @Override  // j$.time.temporal.g
            public final TemporalAccessor q(HashMap hashMap0, TemporalAccessor temporalAccessor0, y y0) {
                TemporalAccessor temporalAccessor1;
                g g0 = g.WEEK_BASED_YEAR;
                Long long0 = (Long)hashMap0.get(g0);
                a a0 = a.DAY_OF_WEEK;
                Long long1 = (Long)hashMap0.get(a0);
                if(long0 != null && long1 != null) {
                    int v = g0.o().a(((long)long0), g0);
                    long v1 = (long)(((Long)hashMap0.get(g.WEEK_OF_WEEK_BASED_YEAR)));
                    if(!i.q(temporalAccessor0).equals(j..time.chrono.t.d)) {
                        throw new c("Resolve requires IsoChronology");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                    }
                    j..time.g g1 = j..time.g.g0(v, 1, 4);
                    if(y0 == y.LENIENT) {
                        long v2 = (long)long1;
                        if(v2 > 7L) {
                            g1 = g1.n0((v2 - 1L) / 7L);
                            v2 = (v2 - 1L) % 7L + 1L;
                        }
                        else if(v2 < 1L) {
                            g1 = g1.n0(b.h(v2, 7L) / 7L);
                            v2 = (v2 + 6L) % 7L + 1L;
                        }
                        temporalAccessor1 = g1.n0(b.h(v1, 1L)).q0(v2, a0);
                    }
                    else {
                        int v3 = a0.R(((long)long1));
                        if(v1 < 1L || v1 > 52L) {
                            if(y0 == y.STRICT) {
                                g.V(g1).b(v1, this);
                            }
                            else {
                                this.o().b(v1, this);
                            }
                        }
                        temporalAccessor1 = g1.n0(v1 - 1L).q0(((long)v3), a0);
                    }
                    hashMap0.remove(this);
                    hashMap0.remove(g0);
                    hashMap0.remove(a0);
                    return temporalAccessor1;
                }
                return null;
            }

            @Override  // j$.time.temporal.q
            public final long s(TemporalAccessor temporalAccessor0) {
                if(!this.t(temporalAccessor0)) {
                    throw new s("Unsupported field: WeekOfWeekBasedYear");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                return (long)g.S(j..time.g.T(temporalAccessor0));
            }

            // 去混淆评级： 低(20)
            @Override  // j$.time.temporal.q
            public final boolean t(TemporalAccessor temporalAccessor0) {
                return temporalAccessor0.g(a.EPOCH_DAY) && i.q(temporalAccessor0).equals(j..time.chrono.t.d);
            }

            @Override
            public final String toString() {
                return "WeekOfWeekBasedYear";
            }

            @Override  // j$.time.temporal.q
            public final Temporal w(Temporal temporal0, long v) {
                this.o().b(v, this);
                return temporal0.e(b.h(v, this.s(temporal0)), ChronoUnit.WEEKS);
            }
        };
        g.WEEK_OF_WEEK_BASED_YEAR = e0;
        j..time.temporal.g.f f0 = new g() {
            @Override  // j$.time.temporal.q
            public final t B(TemporalAccessor temporalAccessor0) {
                if(!this.t(temporalAccessor0)) {
                    throw new s("Unsupported field: WeekBasedYear");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                return this.o();
            }

            @Override  // j$.time.temporal.q
            public final t o() {
                return a.YEAR.o();
            }

            @Override  // j$.time.temporal.q
            public final long s(TemporalAccessor temporalAccessor0) {
                if(!this.t(temporalAccessor0)) {
                    throw new s("Unsupported field: WeekBasedYear");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                return (long)g.W(j..time.g.T(temporalAccessor0));
            }

            // 去混淆评级： 低(20)
            @Override  // j$.time.temporal.q
            public final boolean t(TemporalAccessor temporalAccessor0) {
                return temporalAccessor0.g(a.EPOCH_DAY) && i.q(temporalAccessor0).equals(j..time.chrono.t.d);
            }

            @Override
            public final String toString() {
                return "WeekBasedYear";
            }

            @Override  // j$.time.temporal.q
            public final Temporal w(Temporal temporal0, long v) {
                if(!this.t(temporal0)) {
                    throw new s("Unsupported field: WeekBasedYear");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                int v1 = a.YEAR.o().a(v, g.WEEK_BASED_YEAR);
                j..time.g g0 = j..time.g.T(temporal0);
                a a0 = a.DAY_OF_WEEK;
                int v2 = g0.q(a0);
                int v3 = g.S(g0);
                if(v3 == 53 && g.X(v1) == 52) {
                    v3 = 52;
                }
                j..time.g g1 = j..time.g.g0(v1, 1, 4);
                return temporal0.s(g1.l0(((long)((v3 - 1) * 7 + (v2 - g1.q(a0))))));
            }
        };
        g.WEEK_BASED_YEAR = f0;
        g.b = new g[]{c0, d0, e0, f0};
        g.a = new int[]{0, 90, 0xB5, 273, 0, 91, 0xB6, 274};
    }

    @Override  // j$.time.temporal.q
    public final boolean D() {
        return true;
    }

    static int S(j..time.g g0) {
        int v = g0.W().ordinal();
        int v1 = g0.X();
        int v2 = v1 - v + 2;
        int v3 = v2 - v2 / 7 * 7;
        int v4 = v3 - 3 >= -3 ? v3 - 3 : v3 + 4;
        if(v1 - 1 < v4) {
            return (int)t.j(1L, g.X(g.W(g0.s0(180).o0(-1L)))).d();
        }
        int v5 = (v1 - 1 - v4) / 7 + 1;
        return v5 != 53 || v4 == -3 || v4 == -2 && g0.c0() ? v5 : 1;
    }

    static t V(j..time.g g0) {
        return t.j(1L, g.X(g.W(g0)));
    }

    private static int W(j..time.g g0) {
        int v = g0.a0();
        int v1 = g0.X();
        if(v1 <= 3) {
            return v1 - g0.W().ordinal() >= -2 ? v : v - 1;
        }
        if(v1 >= 363) {
            int v2 = g0.W().ordinal();
            return v1 - 363 - g0.c0() - v2 < 0 ? v : v + 1;
        }
        return v;
    }

    private static int X(int v) {
        j..time.g g0 = j..time.g.g0(v, 1, 1);
        return g0.W() == DayOfWeek.THURSDAY || g0.W() == DayOfWeek.WEDNESDAY && g0.c0() ? 53 : 52;
    }

    @Override  // j$.time.temporal.q
    public TemporalAccessor q(HashMap hashMap0, TemporalAccessor temporalAccessor0, y y0) {
        return null;
    }

    public static g valueOf(String s) {
        return (g)Enum.valueOf(g.class, s);
    }

    public static g[] values() {
        return (g[])g.b.clone();
    }
}

