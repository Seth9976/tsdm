package j$.time.format;

import j..time.temporal.q;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

final class g extends i {
    private final boolean g;

    g(q q0, int v, int v1, boolean z, int v2) {
        super(q0, v, v1, z.NOT_NEGATIVE, v2);
        this.g = z;
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.format.i
    final boolean b(j..time.format.q q0) {
        return q0.k() && this.b == this.c && !this.g;
    }

    @Override  // j$.time.format.i
    final i c() {
        return this.e == -1 ? this : new g(((q)this.a), this.b, this.c, this.g, -1);
    }

    @Override  // j$.time.format.i
    final i d(int v) {
        return new g(((q)this.a), this.b, this.c, this.g, this.e + v);
    }

    @Override  // j$.time.format.i
    public final boolean o(t t0, StringBuilder stringBuilder0) {
        Enum enum0 = this.a;
        Long long0 = t0.e(((q)enum0));
        if(long0 == null) {
            return false;
        }
        w w0 = t0.b();
        long v1 = (long)long0;
        j..time.temporal.t t1 = ((q)enum0).o();
        t1.b(v1, ((q)enum0));
        BigDecimal bigDecimal0 = BigDecimal.valueOf(t1.e());
        BigDecimal bigDecimal1 = BigDecimal.valueOf(t1.d()).subtract(bigDecimal0).add(BigDecimal.ONE);
        BigDecimal bigDecimal2 = BigDecimal.valueOf(v1).subtract(bigDecimal0);
        RoundingMode roundingMode0 = RoundingMode.FLOOR;
        BigDecimal bigDecimal3 = bigDecimal2.divide(bigDecimal1, 9, roundingMode0);
        BigDecimal bigDecimal4 = BigDecimal.ZERO;
        if(bigDecimal3.compareTo(bigDecimal4) != 0) {
            bigDecimal4 = bigDecimal3.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : bigDecimal3.stripTrailingZeros();
        }
        int v2 = bigDecimal4.scale();
        boolean z = this.g;
        int v3 = this.b;
        if(v2 != 0) {
            String s = bigDecimal4.setScale(Math.min(Math.max(bigDecimal4.scale(), v3), this.c), roundingMode0).toPlainString().substring(2);
            w0.getClass();
            if(z) {
                stringBuilder0.append('.');
            }
            stringBuilder0.append(s);
        }
        else if(v3 > 0) {
            if(z) {
                w0.getClass();
                stringBuilder0.append('.');
            }
            for(int v = 0; v < v3; ++v) {
                w0.getClass();
                stringBuilder0.append('0');
            }
            return true;
        }
        return true;
    }

    @Override  // j$.time.format.i
    public final int q(j..time.format.q q0, CharSequence charSequence0, int v) {
        int v1 = q0.k() || this.b(q0) ? this.b : 0;
        int v2 = q0.k() || this.b(q0) ? this.c : 9;
        int v3 = charSequence0.length();
        if(v == v3) {
            return v1 <= 0 ? v : ~v;
        }
        if(this.g) {
            int v4 = charSequence0.charAt(v);
            q0.f().getClass();
            if(v4 != 46) {
                return v1 <= 0 ? v : ~v;
            }
            ++v;
        }
        int v5 = v1 + v;
        if(v5 > v3) {
            return ~v;
        }
        int v6 = Math.min(v2 + v, v3);
        int v7 = v;
        int v8 = 0;
        while(v7 < v6) {
            int v9 = q0.f().a(charSequence0.charAt(v7));
            if(v9 < 0) {
                if(v7 + 1 >= v5) {
                    break;
                }
                return ~v;
            }
            v8 = v8 * 10 + v9;
            ++v7;
        }
        BigDecimal bigDecimal0 = new BigDecimal(v8).movePointLeft(v7 - v);
        j..time.temporal.t t0 = ((q)this.a).o();
        BigDecimal bigDecimal1 = BigDecimal.valueOf(t0.e());
        long v10 = bigDecimal0.multiply(BigDecimal.valueOf(t0.d()).subtract(bigDecimal1).add(BigDecimal.ONE)).setScale(0, RoundingMode.FLOOR).add(bigDecimal1).longValueExact();
        return q0.n(((q)this.a), v10, v, v7);
    }

    // 去混淆评级： 低(20)
    @Override  // j$.time.format.i
    public final String toString() {
        return this.g ? "Fraction(" + this.a + "," + this.b + "," + this.c + ",DecimalPoint" + ")" : "Fraction(" + this.a + "," + this.b + "," + this.c + "" + ")";
    }
}

