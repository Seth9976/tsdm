package j$.time.temporal;

import j..time.c;
import j..util.Objects;

public abstract class l {
    static final r a;
    static final r b;
    static final r c;
    static final r d;
    static final r e;
    static final r f;
    static final r g;

    static {
        l.a = new o(1);
        l.b = new o(2);
        l.c = new o(3);
        l.d = new o(4);
        l.e = new o(5);
        l.f = new o(6);
        l.g = new o(7);
    }

    public static int a(TemporalAccessor temporalAccessor0, q q0) {
        t t0 = temporalAccessor0.t(q0);
        if(!t0.h()) {
            throw new s("Invalid field " + q0 + " for get() method, use getLong() instead");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        long v = temporalAccessor0.w(q0);
        if(!t0.i(v)) {
            throw new c("Invalid value for " + q0 + " (valid values " + t0 + "): " + v);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return (int)v;
    }

    public static Temporal b(Temporal temporal0, long v, TemporalUnit temporalUnit0) {
        return v == 0x8000000000000000L ? temporal0.e(0x7FFFFFFFFFFFFFFFL, temporalUnit0).e(1L, temporalUnit0) : temporal0.e(-v, temporalUnit0);
    }

    public static Object c(TemporalAccessor temporalAccessor0, r r0) {
        return r0 == l.a || r0 == l.b || r0 == l.c ? null : r0.h(temporalAccessor0);
    }

    public static t d(TemporalAccessor temporalAccessor0, q q0) {
        if(q0 instanceof a) {
            if(!temporalAccessor0.g(q0)) {
                throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            return ((a)q0).o();
        }
        Objects.requireNonNull(q0, "field");
        return q0.B(temporalAccessor0);
    }

    public static r e() {
        return l.b;
    }

    public static r f() {
        return l.f;
    }

    public static r g() {
        return l.g;
    }

    public static r h() {
        return l.d;
    }

    public static r i() {
        return l.c;
    }

    public static r j() {
        return l.e;
    }

    public static r k() {
        return l.a;
    }
}

