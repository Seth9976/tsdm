package j$.time.chrono;

import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..time.z;
import j..util.Objects;

public abstract class i {
    public static Temporal a(b b0, Temporal temporal0) {
        return temporal0.d(b0.x(), a.EPOCH_DAY);
    }

    public static int b(b b0, b b1) {
        int v = Long.compare(b0.x(), b1.x());
        if(v == 0) {
            m m0 = b0.a();
            m m1 = b1.a();
            return ((j..time.chrono.a)m0).n().compareTo(m1.n());
        }
        return v;
    }

    public static int c(e e0, e e1) {
        int v = e0.c().O(e1.c());
        if(v == 0) {
            v = e0.b().R(e1.b());
            if(v == 0) {
                m m0 = e0.a();
                m m1 = e1.a();
                return ((j..time.chrono.a)m0).n().compareTo(m1.n());
            }
        }
        return v;
    }

    public static int d(ChronoZonedDateTime chronoZonedDateTime0, ChronoZonedDateTime chronoZonedDateTime1) {
        int v = Long.compare(chronoZonedDateTime0.Q(), chronoZonedDateTime1.Q());
        if(v == 0) {
            v = chronoZonedDateTime0.b().X() - chronoZonedDateTime1.b().X();
            if(v == 0) {
                v = chronoZonedDateTime0.G().F(chronoZonedDateTime1.G());
                if(v == 0) {
                    v = chronoZonedDateTime0.u().n().compareTo(chronoZonedDateTime1.u().n());
                    if(v == 0) {
                        m m0 = chronoZonedDateTime0.a();
                        m m1 = chronoZonedDateTime1.a();
                        return ((j..time.chrono.a)m0).n().compareTo(m1.n());
                    }
                }
            }
        }
        return v;
    }

    public static int e(ChronoZonedDateTime chronoZonedDateTime0, q q0) {
        if(q0 instanceof a) {
            switch(((a)q0)) {
                case 1: {
                    throw new s("Invalid field \'InstantSeconds\' for get() method, use getLong() instead");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                case 2: {
                    return chronoZonedDateTime0.i().Z();
                }
                default: {
                    return chronoZonedDateTime0.G().q(q0);
                }
            }
        }
        return l.a(chronoZonedDateTime0, q0);
    }

    public static int f(n n0, a a0) {
        return a0 == a.ERA ? n0.getValue() : l.a(n0, a0);
    }

    public static long g(n n0, q q0) {
        if(q0 == a.ERA) {
            return (long)n0.getValue();
        }
        if(q0 instanceof a) {
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return q0.s(n0);
    }

    public static boolean h(ChronoZonedDateTime chronoZonedDateTime0, ChronoZonedDateTime chronoZonedDateTime1) {
        int v = Long.compare(chronoZonedDateTime0.Q(), chronoZonedDateTime1.Q());
        return v < 0 || v == 0 && chronoZonedDateTime0.b().X() < chronoZonedDateTime1.b().X();
    }

    // 去混淆评级： 低(30)
    public static boolean i(b b0, q q0) {
        return q0 instanceof a ? ((a)q0).D() : q0 != null && q0.t(b0);
    }

    // 去混淆评级： 低(30)
    public static boolean j(n n0, q q0) {
        return q0 instanceof a ? q0 == a.ERA : q0 != null && q0.t(n0);
    }

    public static Object k(b b0, r r0) {
        if(r0 != l.k() && r0 != l.j() && r0 != l.h() && r0 != l.g()) {
            if(r0 == l.e()) {
                return b0.a();
            }
            return r0 == l.i() ? ChronoUnit.DAYS : r0.h(b0);
        }
        return null;
    }

    public static Object l(e e0, r r0) {
        if(r0 != l.k() && r0 != l.j() && r0 != l.h()) {
            if(r0 == l.g()) {
                return e0.b();
            }
            if(r0 == l.e()) {
                return e0.a();
            }
            return r0 == l.i() ? ChronoUnit.NANOS : r0.h(e0);
        }
        return null;
    }

    public static Object m(ChronoZonedDateTime chronoZonedDateTime0, r r0) {
        if(r0 != l.j() && r0 != l.k()) {
            if(r0 == l.h()) {
                return chronoZonedDateTime0.i();
            }
            if(r0 == l.g()) {
                return chronoZonedDateTime0.b();
            }
            if(r0 == l.e()) {
                return chronoZonedDateTime0.a();
            }
            return r0 == l.i() ? ChronoUnit.NANOS : r0.h(chronoZonedDateTime0);
        }
        return chronoZonedDateTime0.u();
    }

    public static Object n(n n0, r r0) {
        return r0 == l.i() ? ChronoUnit.ERAS : l.c(n0, r0);
    }

    public static long o(e e0, z z0) {
        Objects.requireNonNull(z0, "offset");
        return e0.c().x() * 86400L + ((long)e0.b().k0()) - ((long)z0.Z());
    }

    public static long p(ChronoZonedDateTime chronoZonedDateTime0) {
        return chronoZonedDateTime0.c().x() * 86400L + ((long)chronoZonedDateTime0.b().k0()) - ((long)chronoZonedDateTime0.i().Z());
    }

    public static m q(TemporalAccessor temporalAccessor0) {
        Objects.requireNonNull(temporalAccessor0, "temporal");
        m m0 = (m)temporalAccessor0.B(l.e());
        t t0 = t.d;
        return m0 == null ? Objects.requireNonNull(t0, "defaultObj") : m0;
    }
}

