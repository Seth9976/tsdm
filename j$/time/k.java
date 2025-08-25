package j$.time;

import j..time.chrono.i;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.TemporalUnit;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..time.temporal.t;
import j..util.Objects;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.Serializable;

public final class k implements Temporal, m, Serializable, Comparable {
    private final byte a;
    private final byte b;
    private final byte c;
    private final int d;
    public static final k e = null;
    public static final k f = null;
    public static final k g = null;
    private static final k[] h = null;
    private static final long serialVersionUID = 0x5904A8B626E1A4F1L;

    static {
        k[] arr_k;
        k.h = new k[24];
        for(int v = 0; true; ++v) {
            arr_k = k.h;
            if(v >= arr_k.length) {
                break;
            }
            arr_k[v] = new k(v, 0, 0, 0);
        }
        k k0 = arr_k[0];
        k.g = k0;
        k k1 = arr_k[12];
        k.e = k0;
        k.f = new k(23, 59, 59, 0x3B9AC9FF);
    }

    private k(int v, int v1, int v2, int v3) {
        this.a = (byte)v;
        this.b = (byte)v1;
        this.c = (byte)v2;
        this.d = v3;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        if(r0 != l.e() && r0 != l.k() && r0 != l.j() && r0 != l.h()) {
            if(r0 == l.g()) {
                return this;
            }
            if(r0 != l.f()) {
                return r0 == l.i() ? ChronoUnit.NANOS : r0.h(this);
            }
        }
        return null;
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(this.j0(), a.NANO_OF_DAY);
    }

    public final int R(k k0) {
        int v = Integer.compare(this.a, k0.a);
        if(v == 0) {
            v = Integer.compare(this.b, k0.b);
            if(v == 0) {
                v = Integer.compare(this.c, k0.c);
                return v == 0 ? Integer.compare(this.d, k0.d) : v;
            }
        }
        return v;
    }

    private static k S(int v, int v1, int v2, int v3) {
        return (v1 | v2 | v3) == 0 ? k.h[v] : new k(v, v1, v2, v3);
    }

    public static k T(TemporalAccessor temporalAccessor0) {
        Objects.requireNonNull(temporalAccessor0, "temporal");
        k k0 = (k)temporalAccessor0.B(l.g());
        if(k0 == null) {
            throw new c("Unable to obtain LocalTime from TemporalAccessor: " + temporalAccessor0 + " of type " + temporalAccessor0.getClass().getName());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return k0;
    }

    private int U(q q0) {
        int v = this.b;
        int v1 = this.d;
        int v2 = this.a;
        switch(((a)q0)) {
            case 1: {
                return v1;
            }
            case 2: {
                throw new s("Invalid field \'NanoOfDay\' for get() method, use getLong() instead");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            case 3: {
                return v1 / 1000;
            }
            case 4: {
                throw new s("Invalid field \'MicroOfDay\' for get() method, use getLong() instead");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            case 5: {
                return v1 / 1000000;
            }
            case 6: {
                return (int)(this.j0() / 1000000L);
            }
            case 7: {
                return this.c;
            }
            case 8: {
                return this.k0();
            }
            case 9: {
                return v;
            }
            case 10: {
                return v2 * 60 + v;
            }
            case 11: {
                return v2 % 12;
            }
            case 12: {
                return v2 % 12 % 12 == 0 ? 12 : v2 % 12;
            }
            case 13: {
                return v2;
            }
            case 14: {
                return v2 == 0 ? 24 : v2;
            }
            case 15: {
                return v2 / 12;
            }
            default: {
                throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
    }

    public final int V() {
        return this.a;
    }

    public final int W() {
        return this.b;
    }

    public final int X() {
        return this.d;
    }

    public final int Y() {
        return this.c;
    }

    public static k Z(int v) {
        a.HOUR_OF_DAY.S(((long)v));
        return k.h[v];
    }

    public static k a0(int v, int v1, int v2, int v3) {
        a.HOUR_OF_DAY.S(((long)v));
        a.MINUTE_OF_HOUR.S(((long)v1));
        a.SECOND_OF_MINUTE.S(((long)v2));
        a.NANO_OF_SECOND.S(((long)v3));
        return k.S(v, v1, v2, v3);
    }

    public static k b0(long v) {
        a.NANO_OF_DAY.S(v);
        long v1 = v - ((long)(((int)(v / 3600000000000L)))) * 3600000000000L;
        long v2 = v1 - ((long)(((int)(v1 / 60000000000L)))) * 60000000000L;
        return k.S(((int)(v / 3600000000000L)), ((int)(v1 / 60000000000L)), ((int)(v2 / 1000000000L)), ((int)(v2 - ((long)(((int)(v2 / 1000000000L)))) * 1000000000L)));
    }

    public static k c0(long v) {
        a.SECOND_OF_DAY.S(v);
        long v1 = v - ((long)(((int)(v / 3600L)) * 3600));
        return k.S(((int)(v / 3600L)), ((int)(v1 / 60L)), ((int)(v1 - ((long)(((int)(v1 / 60L)) * 60)))), 0);
    }

    @Override
    public final int compareTo(Object object0) {
        return this.R(((k)object0));
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal d(long v, q q0) {
        return this.l0(v, q0);
    }

    public final k d0(long v, TemporalUnit temporalUnit0) {
        if(temporalUnit0 instanceof ChronoUnit) {
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return this.g0(v);
                }
                case 2: {
                    return this.g0(v % 86400000000L * 1000L);
                }
                case 3: {
                    return this.g0(v % 86400000L * 1000000L);
                }
                case 4: {
                    return this.h0(v);
                }
                case 5: {
                    return this.f0(v);
                }
                case 6: {
                    return this.e0(v);
                }
                case 7: {
                    return this.e0(v % 2L * 12L);
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return (k)temporalUnit0.o(this, v);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal e(long v, TemporalUnit temporalUnit0) {
        return this.d0(v, temporalUnit0);
    }

    public final k e0(long v) {
        return v == 0L ? this : k.S((((int)(v % 24L)) + this.a + 24) % 24, this.b, this.c, this.d);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof k && this.a == ((k)object0).a && this.b == ((k)object0).b && this.c == ((k)object0).c && this.d == ((k)object0).d;
    }

    @Override  // j$.time.temporal.Temporal
    public final long f(Temporal temporal0, TemporalUnit temporalUnit0) {
        k k0 = k.T(temporal0);
        if(temporalUnit0 instanceof ChronoUnit) {
            long v = k0.j0() - this.j0();
            switch(((ChronoUnit)temporalUnit0)) {
                case 1: {
                    return v;
                }
                case 2: {
                    return v / 1000L;
                }
                case 3: {
                    return v / 1000000L;
                }
                case 4: {
                    return v / 1000000000L;
                }
                case 5: {
                    return v / 60000000000L;
                }
                case 6: {
                    return v / 3600000000000L;
                }
                case 7: {
                    return v / 43200000000000L;
                }
                default: {
                    throw new s("Unsupported unit: " + temporalUnit0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
        }
        return temporalUnit0.between(this, k0);
    }

    public final k f0(long v) {
        if(v != 0L) {
            int v1 = this.a * 60 + this.b;
            int v2 = (((int)(v % 0x5A0L)) + v1 + 0x5A0) % 0x5A0;
            return v1 == v2 ? this : k.S(v2 / 60, v2 % 60, this.c, this.d);
        }
        return this;
    }

    // 去混淆评级： 低(30)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? ((a)q0).T() : q0 != null && q0.t(this);
    }

    public final k g0(long v) {
        if(v != 0L) {
            long v1 = this.j0();
            long v2 = (v % 86400000000000L + v1 + 86400000000000L) % 86400000000000L;
            return v1 == v2 ? this : k.S(((int)(v2 / 3600000000000L)), ((int)(v2 / 60000000000L % 60L)), ((int)(v2 / 1000000000L % 60L)), ((int)(v2 % 1000000000L)));
        }
        return this;
    }

    public final k h0(long v) {
        if(v != 0L) {
            int v1 = this.b * 60 + this.a * 3600 + this.c;
            int v2 = (((int)(v % 86400L)) + v1 + 86400) % 86400;
            return v1 == v2 ? this : k.S(v2 / 3600, v2 / 60 % 60, v2 % 60, this.d);
        }
        return this;
    }

    @Override
    public final int hashCode() {
        long v = this.j0();
        return (int)(v ^ v >>> 0x20);
    }

    static k i0(ObjectInput objectInput0) {
        int v = objectInput0.readByte();
        if(v < 0) {
            return k.a0(~v, 0, 0, 0);
        }
        int v1 = objectInput0.readByte();
        if(v1 < 0) {
            return k.a0(v, ~v1, 0, 0);
        }
        int v2 = objectInput0.readByte();
        return v2 >= 0 ? k.a0(v, v1, v2, objectInput0.readInt()) : k.a0(v, v1, ~v2, 0);
    }

    public final long j0() {
        return ((long)this.c) * 1000000000L + (((long)this.b) * 60000000000L + ((long)this.a) * 3600000000000L) + ((long)this.d);
    }

    public final int k0() {
        return this.b * 60 + this.a * 3600 + this.c;
    }

    public final k l0(long v, q q0) {
        if(q0 instanceof a) {
            ((a)q0).S(v);
            int v1 = this.b;
            int v2 = this.c;
            int v3 = this.d;
            int v4 = this.a;
            switch(((a)q0)) {
                case 1: {
                    return this.m0(((int)v));
                }
                case 2: {
                    return k.b0(v);
                }
                case 3: {
                    return this.m0(((int)v) * 1000);
                }
                case 4: {
                    return k.b0(v * 1000L);
                }
                case 5: {
                    return this.m0(((int)v) * 1000000);
                }
                case 6: {
                    return k.b0(v * 1000000L);
                }
                case 7: {
                    if(v2 != ((int)v)) {
                        a.SECOND_OF_MINUTE.S(((long)(((int)v))));
                        return k.S(v4, v1, ((int)v), v3);
                    }
                    break;
                }
                case 8: {
                    return this.h0(v - ((long)this.k0()));
                }
                case 9: {
                    if(v1 != ((int)v)) {
                        a.MINUTE_OF_HOUR.S(((long)(((int)v))));
                        return k.S(v4, ((int)v), v2, v3);
                    }
                    break;
                }
                case 10: {
                    return this.f0(v - ((long)(v4 * 60 + v1)));
                }
                case 11: {
                    return this.e0(v - ((long)(v4 % 12)));
                }
                case 12: {
                    if(v == 12L) {
                        v = 0L;
                    }
                    return this.e0(v - ((long)(v4 % 12)));
                }
                case 13: {
                    if(v4 != ((int)v)) {
                        a.HOUR_OF_DAY.S(((long)(((int)v))));
                        return k.S(((int)v), v1, v2, v3);
                    }
                    break;
                }
                case 14: {
                    if(v == 24L) {
                        v = 0L;
                    }
                    if(v4 != ((int)v)) {
                        a.HOUR_OF_DAY.S(((long)(((int)v))));
                        return k.S(((int)v), v1, v2, v3);
                    }
                    break;
                }
                case 15: {
                    return this.e0((v - ((long)(v4 / 12))) * 12L);
                }
                default: {
                    throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
            }
            return this;
        }
        return (k)q0.w(this, v);
    }

    public final k m0(int v) {
        if(this.d == v) {
            return this;
        }
        a.NANO_OF_SECOND.S(((long)v));
        return k.S(this.a, this.b, this.c, v);
    }

    final void n0(DataOutput dataOutput0) {
        int v = this.c;
        int v1 = this.a;
        int v2 = this.b;
        int v3 = this.d;
        if(v3 == 0) {
            if(v == 0) {
                if(v2 == 0) {
                    dataOutput0.writeByte(~v1);
                    return;
                }
                dataOutput0.writeByte(v1);
                dataOutput0.writeByte(~v2);
                return;
            }
            dataOutput0.writeByte(v1);
            dataOutput0.writeByte(v2);
            dataOutput0.writeByte(~v);
            return;
        }
        dataOutput0.writeByte(v1);
        dataOutput0.writeByte(v2);
        dataOutput0.writeByte(v);
        dataOutput0.writeInt(v3);
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal o(long v, ChronoUnit chronoUnit0) {
        return v == 0x8000000000000000L ? this.d0(0x7FFFFFFFFFFFFFFFL, chronoUnit0).d0(1L, chronoUnit0) : this.d0(-v, chronoUnit0);
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        return q0 instanceof a ? this.U(q0) : l.a(this, q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.Temporal
    public final Temporal s(g g0) {
        return (k)i.a(g0, this);
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        return l.d(this, q0);
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder(18);
        stringBuilder0.append((this.a >= 10 ? "" : "0"));
        stringBuilder0.append(this.a);
        String s = ":";
        stringBuilder0.append((this.b >= 10 ? ":" : ":0"));
        stringBuilder0.append(this.b);
        int v = this.c;
        int v1 = this.d;
        if(v > 0 || v1 > 0) {
            if(v < 10) {
                s = ":0";
            }
            stringBuilder0.append(s);
            stringBuilder0.append(v);
            if(v1 > 0) {
                stringBuilder0.append('.');
                if(v1 % 1000000 == 0) {
                    stringBuilder0.append(Integer.toString(v1 / 1000000 + 1000).substring(1));
                    return stringBuilder0.toString();
                }
                if(v1 % 1000 == 0) {
                    stringBuilder0.append(Integer.toString(v1 / 1000 + 1000000).substring(1));
                    return stringBuilder0.toString();
                }
                stringBuilder0.append(Integer.toString(v1 + 1000000000).substring(1));
            }
        }
        return stringBuilder0.toString();
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 instanceof a) {
            if(q0 == a.NANO_OF_DAY) {
                return this.j0();
            }
            return q0 == a.MICRO_OF_DAY ? this.j0() / 1000L : ((long)this.U(q0));
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new u(4, this);
    }
}

