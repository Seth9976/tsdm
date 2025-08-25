package j$.time.chrono;

import j..time.b;
import j..time.c;
import j..time.temporal.ChronoUnit;
import j..time.temporal.Temporal;
import j..time.temporal.a;
import j..time.temporal.l;
import j..time.temporal.p;
import j..time.temporal.t;
import j..util.Objects;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutput;
import java.io.Serializable;

final class h implements p, Serializable {
    private final m a;
    final int b;
    final int c;
    final int d;
    public static final int e = 0;
    private static final long serialVersionUID = 0xD5C8C11B1L;

    static {
        b.d(new Object[]{ChronoUnit.YEARS, ChronoUnit.MONTHS, ChronoUnit.DAYS});
    }

    h(m m0, int v, int v1, int v2) {
        Objects.requireNonNull(m0, "chrono");
        this.a = m0;
        this.b = v;
        this.c = v1;
        this.d = v2;
    }

    // 去混淆评级： 低(30)
    @Override
    public final boolean equals(Object object0) {
        return this == object0 ? true : object0 instanceof h && this.b == ((h)object0).b && this.c == ((h)object0).c && this.d == ((h)object0).d && this.a.equals(((h)object0).a);
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode() ^ Integer.rotateLeft(this.d, 16) + (Integer.rotateLeft(this.c, 8) + this.b);
    }

    @Override  // j$.time.temporal.p
    public final Temporal o(Temporal temporal0) {
        Objects.requireNonNull(temporal0, "temporal");
        m m0 = (m)temporal0.B(l.e());
        m m1 = this.a;
        if(m0 != null && !m1.equals(m0)) {
            throw new c("Chronology mismatch, expected: " + m1.n() + ", actual: " + m0.n());  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        int v = this.b;
        int v1 = this.c;
        if(v1 != 0) {
            t t0 = m1.K(a.MONTH_OF_YEAR);
            long v2 = !t0.g() || !t0.h() ? -1L : t0.d() - t0.e() + 1L;
            if(v2 > 0L) {
                temporal0 = temporal0.e(((long)v) * v2 + ((long)v1), ChronoUnit.MONTHS);
                return this.d == 0 ? temporal0 : temporal0.e(((long)this.d), ChronoUnit.DAYS);
            }
            if(v != 0) {
                temporal0 = temporal0.e(((long)v), ChronoUnit.YEARS);
            }
            temporal0 = temporal0.e(((long)v1), ChronoUnit.MONTHS);
        }
        else if(v != 0) {
            temporal0 = temporal0.e(((long)v), ChronoUnit.YEARS);
            return this.d == 0 ? temporal0 : temporal0.e(((long)this.d), ChronoUnit.DAYS);
        }
        return this.d == 0 ? temporal0 : temporal0.e(((long)this.d), ChronoUnit.DAYS);
    }

    private void readObject(ObjectInputStream objectInputStream0) {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    @Override
    public final String toString() {
        m m0 = this.a;
        int v = this.d;
        int v1 = this.c;
        int v2 = this.b;
        if(v2 == 0 && v1 == 0 && v == 0) {
            return m0.toString() + " P0D";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(m0.toString());
        stringBuilder0.append(" P");
        if(v2 != 0) {
            stringBuilder0.append(v2);
            stringBuilder0.append('Y');
        }
        if(v1 != 0) {
            stringBuilder0.append(v1);
            stringBuilder0.append('M');
        }
        if(v != 0) {
            stringBuilder0.append(v);
            stringBuilder0.append('D');
        }
        return stringBuilder0.toString();
    }

    final void writeExternal(ObjectOutput objectOutput0) {
        objectOutput0.writeUTF(this.a.n());
        objectOutput0.writeInt(this.b);
        objectOutput0.writeInt(this.c);
        objectOutput0.writeInt(this.d);
    }

    protected Object writeReplace() {
        return new F(9, this);
    }
}

