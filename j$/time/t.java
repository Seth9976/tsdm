package j$.time;

import j..time.chrono.m;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.l;
import j..time.temporal.p;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;
import java.util.regex.Pattern;

public final class t implements p, Serializable {
    private final int a;
    private final int b;
    private final int c;
    public static final t d = null;
    private static final long serialVersionUID = 0xFFF3416852FC6044L;

    static {
        t.d = new t(0, 0, 0);
        Pattern.compile("([-+]?)P(?:([-+]?[0-9]+)Y)?(?:([-+]?[0-9]+)M)?(?:([-+]?[0-9]+)W)?(?:([-+]?[0-9]+)D)?", 2);
        b.d(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    private t(int v, int v1, int v2) {
        this.a = v;
        this.b = v1;
        this.c = v2;
    }

    public final int a() {
        return this.c;
    }

    public static t b(int v) {
        return v == 0 ? t.d : new t(0, 0, v);
    }

    static t c(ObjectInput objectInput0) {
        int v = objectInput0.readInt();
        int v1 = objectInput0.readInt();
        int v2 = objectInput0.readInt();
        return (v | v1 | v2) == 0 ? t.d : new t(v, v1, v2);
    }

    public final long d() {
        return ((long)this.a) * 12L + ((long)this.b);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof t && this.a == ((t)object0).a && this.b == ((t)object0).b && this.c == ((t)object0).c;
    }

    @Override
    public final int hashCode() {
        return Integer.rotateLeft(this.c, 16) + (Integer.rotateLeft(this.b, 8) + this.a);
    }

    @Override  // j$.time.temporal.p
    public final Temporal o(Temporal temporal0) {
        Objects.requireNonNull(temporal0, "temporal");
        m m0 = (m)temporal0.B(l.e());
        if(m0 != null && !j..time.chrono.t.d.equals(m0)) {
            throw new c("Chronology mismatch, expected: ISO, actual: " + m0.n());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        if(this.b == 0) {
            int v = this.a;
            if(v != 0) {
                temporal0 = temporal0.e(((long)v), ChronoUnit.YEARS);
                return this.c == 0 ? temporal0 : temporal0.e(((long)this.c), ChronoUnit.DAYS);
            }
        }
        else {
            long v1 = this.d();
            if(v1 != 0L) {
                temporal0 = temporal0.e(v1, ChronoUnit.MONTHS);
            }
        }
        return this.c == 0 ? temporal0 : temporal0.e(((long)this.c), ChronoUnit.DAYS);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override
    public final String toString() {
        if(this == t.d) {
            return "P0D";
        }
        StringBuilder stringBuilder0 = new StringBuilder("P");
        int v = this.a;
        if(v != 0) {
            stringBuilder0.append(v);
            stringBuilder0.append('Y');
        }
        int v1 = this.b;
        if(v1 != 0) {
            stringBuilder0.append(v1);
            stringBuilder0.append('M');
        }
        int v2 = this.c;
        if(v2 != 0) {
            stringBuilder0.append(v2);
            stringBuilder0.append('D');
        }
        return stringBuilder0.toString();
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        objectOutput0.writeInt(this.a);
        objectOutput0.writeInt(this.b);
        objectOutput0.writeInt(this.c);
    }

    private Object writeReplace() {
        return new u(14, this);
    }
}

