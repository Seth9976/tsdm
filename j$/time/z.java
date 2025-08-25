package j$.time;

import j..time.temporal.Temporal;
import j..time.temporal.TemporalAccessor;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.m;
import j..time.temporal.q;
import j..time.temporal.r;
import j..time.temporal.s;
import j..time.temporal.t;
import j..time.zone.f;
import j..util.Objects;
import j..util.concurrent.ConcurrentHashMap;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;

public final class z extends ZoneId implements TemporalAccessor, m, Comparable {
    private final int b;
    private final transient String c;
    private static final ConcurrentHashMap d = null;
    private static final ConcurrentHashMap e = null;
    public static final z f = null;
    public static final z g = null;
    public static final z h = null;
    private static final long serialVersionUID = 0x20B8141D7A029C21L;

    static {
        z.d = new ConcurrentHashMap(16, 0.75f, 4);
        z.e = new ConcurrentHashMap(16, 0.75f, 4);
        z.f = z.c0(0);
        z.g = z.c0(0xFFFF02E0);
        z.h = z.c0(0xFD20);
    }

    private z(int v) {
        String s;
        this.b = v;
        if(v == 0) {
            s = "Z";
        }
        else {
            int v1 = Math.abs(v);
            StringBuilder stringBuilder0 = new StringBuilder();
            int v2 = v1 / 60 % 60;
            stringBuilder0.append((v >= 0 ? "+" : "-"));
            stringBuilder0.append((v1 / 3600 >= 10 ? "" : "0"));
            stringBuilder0.append(v1 / 3600);
            String s1 = ":";
            stringBuilder0.append((v2 >= 10 ? ":" : ":0"));
            stringBuilder0.append(v2);
            if(v1 % 60 != 0) {
                if(v1 % 60 < 10) {
                    s1 = ":0";
                }
                stringBuilder0.append(s1);
                stringBuilder0.append(v1 % 60);
            }
            s = stringBuilder0.toString();
        }
        this.c = s;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final Object B(r r0) {
        return r0 != l.h() && r0 != l.j() ? l.c(this, r0) : this;
    }

    @Override  // j$.time.temporal.m
    public final Temporal D(Temporal temporal0) {
        return temporal0.d(((long)this.b), a.OFFSET_SECONDS);
    }

    @Override  // j$.time.ZoneId
    public final f S() {
        return f.h(this);
    }

    @Override  // j$.time.ZoneId
    final void W(ObjectOutput objectOutput0) {
        objectOutput0.writeByte(8);
        this.f0(objectOutput0);
    }

    public final int X(z z0) {
        return z0.b - this.b;
    }

    public static z Y(Temporal temporal0) {
        Objects.requireNonNull(temporal0, "temporal");
        z z0 = (z)temporal0.B(l.h());
        if(z0 == null) {
            throw new c("Unable to obtain ZoneOffset from TemporalAccessor: " + temporal0 + " of type " + temporal0.getClass().getName());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return z0;
    }

    public final int Z() {
        return this.b;
    }

    public static z a0(String s) {
        int v2;
        int v1;
        int v;
        Objects.requireNonNull(s, "offsetId");
        z z0 = (z)z.e.get(s);
        if(z0 != null) {
            return z0;
        }
        switch(s.length()) {
            case 2: {
                s = s.charAt(0) + "0" + s.charAt(1);
                v = z.d0(s, 1, false);
                v1 = 0;
                v2 = 0;
                break;
            }
            case 3: {
                v = z.d0(s, 1, false);
                v1 = 0;
                v2 = 0;
                break;
            }
            case 5: {
                v = z.d0(s, 1, false);
                v1 = z.d0(s, 3, false);
                v2 = 0;
                break;
            }
            case 6: {
                v = z.d0(s, 1, false);
                v1 = z.d0(s, 4, true);
                v2 = 0;
                break;
            }
            case 7: {
                v = z.d0(s, 1, false);
                v1 = z.d0(s, 3, false);
                v2 = z.d0(s, 5, false);
                break;
            }
            case 9: {
                v = z.d0(s, 1, false);
                v1 = z.d0(s, 4, true);
                v2 = z.d0(s, 7, true);
                break;
            }
            default: {
                throw new c("Invalid ID for ZoneOffset, invalid format: " + s);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
        int v3 = s.charAt(0);
        if(v3 != 43 && v3 != 45) {
            throw new c("Invalid ID for ZoneOffset, plus/minus not found when expected: " + s);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return v3 == 45 ? z.b0(-v, -v1, -v2) : z.b0(v, v1, v2);
    }

    public static z b0(int v, int v1, int v2) {
        if(v < -18 || v > 18) {
            throw new c("Zone offset hours not in valid range: value " + v + " is not in the range -18 to 18");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        if(v > 0) {
            if(v1 < 0 || v2 < 0) {
                throw new c("Zone offset minutes and seconds must be positive because hours is positive");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
        else if(v < 0) {
            if(v1 > 0 || v2 > 0) {
                throw new c("Zone offset minutes and seconds must be negative because hours is negative");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
        }
        else if(v1 > 0 && v2 < 0 || v1 < 0 && v2 > 0) {
            throw new c("Zone offset minutes and seconds must have the same sign");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        if(v1 < -59 || v1 > 59) {
            throw new c("Zone offset minutes not in valid range: value " + v1 + " is not in the range -59 to 59");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        if(v2 < -59 || v2 > 59) {
            throw new c("Zone offset seconds not in valid range: value " + v2 + " is not in the range -59 to 59");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        if(Math.abs(v) == 18 && (v1 | v2) != 0) {
            throw new c("Zone offset not in valid range: -18:00 to +18:00");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return z.c0(v1 * 60 + v * 3600 + v2);
    }

    public static z c0(int v) {
        if(v < 0xFFFF02E0 || v > 0xFD20) {
            throw new c("Zone offset not in valid range: -18:00 to +18:00");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        if(v % 900 == 0) {
            Integer integer0 = v;
            ConcurrentHashMap concurrentHashMap0 = z.d;
            z z0 = (z)concurrentHashMap0.get(integer0);
            if(z0 == null) {
                concurrentHashMap0.putIfAbsent(integer0, new z(v));
                z z1 = (z)concurrentHashMap0.get(integer0);
                z.e.putIfAbsent(z1.c, z1);
                return z1;
            }
            return z0;
        }
        return new z(v);
    }

    @Override
    public final int compareTo(Object object0) {
        return this.X(((z)object0));
    }

    private static int d0(String s, int v, boolean z) {
        if(z && s.charAt(v - 1) != 58) {
            throw new c("Invalid ID for ZoneOffset, colon not found when expected: " + s);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        int v1 = s.charAt(v);
        int v2 = s.charAt(v + 1);
        if(v1 < 0x30 || v1 > 57 || v2 < 0x30 || v2 > 57) {
            throw new c("Invalid ID for ZoneOffset, non numeric characters found: " + s);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return v1 * 10 + v2 - 0x210;
    }

    static z e0(ObjectInput objectInput0) {
        int v = objectInput0.readByte();
        return v == 0x7F ? z.c0(objectInput0.readInt()) : z.c0(v * 900);
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.ZoneId
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof z && this.b == ((z)object0).b;
    }

    final void f0(DataOutput dataOutput0) {
        int v = this.b;
        int v1 = v % 900 == 0 ? v / 900 : 0x7F;
        dataOutput0.writeByte(v1);
        if(v1 == 0x7F) {
            dataOutput0.writeInt(v);
        }
    }

    // 去混淆评级： 低(30)
    @Override  // j$.time.temporal.TemporalAccessor
    public final boolean g(q q0) {
        return q0 instanceof a ? q0 == a.OFFSET_SECONDS : q0 != null && q0.t(this);
    }

    @Override  // j$.time.ZoneId
    public final int hashCode() {
        return this.b;
    }

    @Override  // j$.time.ZoneId
    public final String n() {
        return this.c;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final int q(q q0) {
        if(q0 == a.OFFSET_SECONDS) {
            return this.b;
        }
        if(d.b(q0)) {
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return l.d(this, q0).a(this.w(q0), q0);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final t t(q q0) {
        return l.d(this, q0);
    }

    @Override  // j$.time.ZoneId
    public final String toString() {
        return this.c;
    }

    @Override  // j$.time.temporal.TemporalAccessor
    public final long w(q q0) {
        if(q0 == a.OFFSET_SECONDS) {
            return (long)this.b;
        }
        if(q0 instanceof a) {
            throw new s("Unsupported field: " + q0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        return q0.s(this);
    }

    private Object writeReplace() {
        return new u(8, this);
    }
}

