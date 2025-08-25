package j$.time.format;

import j..time.c;
import j..time.temporal.q;
import java.math.BigInteger;

class i implements f {
    final Enum a;
    final int b;
    final int c;
    private final z d;
    final int e;
    static final long[] f;

    static {
        i.f = new long[]{0L, 10L, 100L, 1000L, 10000L, 100000L, 1000000L, 10000000L, 100000000L, 1000000000L, 10000000000L};
    }

    i(q q0, int v, int v1, z z0) {
        this.a = (Enum)q0;
        this.b = v;
        this.c = v1;
        this.d = z0;
        this.e = 0;
    }

    protected i(q q0, int v, int v1, z z0, int v2) {
        this.a = (Enum)q0;
        this.b = v;
        this.c = v1;
        this.d = z0;
        this.e = v2;
    }

    boolean b(j..time.format.q q0) {
        return this.e == -1 || this.e > 0 && this.b == this.c && this.d == z.NOT_NEGATIVE;
    }

    i c() {
        return this.e == -1 ? this : new i(((q)this.a), this.b, this.c, this.d, -1);
    }

    i d(int v) {
        return new i(((q)this.a), this.b, this.c, this.d, this.e + v);
    }

    @Override  // j$.time.format.f
    public boolean o(t t0, StringBuilder stringBuilder0) {
        Enum enum0 = this.a;
        Long long0 = t0.e(((q)enum0));
        if(long0 == null) {
            return false;
        }
        long v1 = (long)long0;
        w w0 = t0.b();
        String s = v1 == 0x8000000000000000L ? "9223372036854775808" : Long.toString(Math.abs(v1));
        int v2 = this.c;
        if(s.length() > v2) {
            throw new c("Field " + enum0 + " cannot be printed as the value " + v1 + " exceeds the maximum print width of " + v2);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        w0.getClass();
        int v3 = this.b;
        z z0 = this.d;
        if(v1 >= 0L) {
            switch(j..time.format.c.a[z0.ordinal()]) {
                case 1: {
                    if(v3 < 19 && v1 >= i.f[v3]) {
                        stringBuilder0.append('+');
                    }
                    break;
                }
                case 2: {
                    stringBuilder0.append('+');
                }
            }
        }
        else {
            int v4 = j..time.format.c.a[z0.ordinal()];
            if(v4 == 1 || v4 == 2) {
                stringBuilder0.append('-');
            }
            else {
                switch(v4) {
                    case 3: {
                        stringBuilder0.append('-');
                        break;
                    }
                    case 4: {
                        throw new c("Field " + enum0 + " cannot be printed as the value " + v1 + " cannot be negative according to the SignStyle");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                    }
                }
            }
        }
        for(int v = 0; v < v3 - s.length(); ++v) {
            stringBuilder0.append('0');
        }
        stringBuilder0.append(s);
        return true;
    }

    // This method was un-flattened
    @Override  // j$.time.format.f
    public int q(j..time.format.q q0, CharSequence charSequence0, int v) {
        long v12;
        int v11;
        BigInteger bigInteger0;
        int v9;
        int v8;
        boolean z5;
        boolean z3;
        boolean z2;
        int v5;
        int v1 = charSequence0.length();
        if(v == v1) {
            return ~v;
        }
        int v2 = charSequence0.charAt(v);
        q0.f().getClass();
        int v3 = this.c;
        z z0 = this.d;
        int v4 = this.b;
        if(v2 == 43) {
            boolean z1 = q0.k();
            switch(z0.ordinal()) {
                case 0: {
                    if(z1) {
                        return ~v;
                    }
                    break;
                }
                case 1: 
                case 4: {
                    break;
                }
                default: {
                    if(z1 || v4 == v3) {
                        return ~v;
                    }
                }
            }
            v5 = v + 1;
            z2 = false;
            z3 = true;
        }
        else {
            q0.f().getClass();
            if(v2 == 45) {
                boolean z4 = q0.k();
                switch(z0.ordinal()) {
                    case 0: 
                    case 1: 
                    case 4: {
                        break;
                    }
                    default: {
                        if(z4 || v4 == v3) {
                            return ~v;
                        }
                    }
                }
                v5 = v + 1;
                z2 = true;
            }
            else {
                if(z0 == z.ALWAYS && q0.k()) {
                    return ~v;
                }
                v5 = v;
                z2 = false;
            }
            z3 = false;
        }
        int v6 = q0.k() || this.b(q0) ? v4 : 1;
        int v7 = v5 + v6;
        if(v7 > v1) {
            return ~v5;
        }
        if(q0.k() || this.b(q0)) {
            z5 = false;
            v8 = this.e;
            v9 = Math.max(v8, 0) + v3;
        }
        else {
            z5 = false;
            v8 = this.e;
            v9 = Math.max(v8, 0) + 9;
        }
        for(bigInteger0 = null; true; bigInteger0 = null) {
            int v10 = Math.min(v9 + v5, v1);
            v11 = v5;
            v12 = 0L;
            while(v11 < v10) {
                int v13 = q0.f().a(charSequence0.charAt(v11));
                if(v13 < 0) {
                    if(v11 >= v7) {
                        break;
                    }
                    return ~v5;
                }
                if(v11 + 1 - v5 > 18) {
                    if(bigInteger0 == null) {
                        bigInteger0 = BigInteger.valueOf(v12);
                    }
                    bigInteger0 = bigInteger0.multiply(BigInteger.TEN).add(BigInteger.valueOf(v13));
                }
                else {
                    v12 = v12 * 10L + ((long)v13);
                }
                ++v11;
            }
            if(v8 <= 0 || z5) {
                break;
            }
            v9 = Math.max(v6, v11 - v5 - v8);
            z5 = true;
        }
        int v14 = v11;
        long v15 = v12;
        BigInteger bigInteger1 = bigInteger0;
        if(!z2) {
            if(z0 == z.EXCEEDS_PAD && q0.k()) {
                int v16 = v14 - v5;
                if(z3) {
                    if(v16 <= v4) {
                        return ~(v5 - 1);
                    }
                }
                else if(v16 > v4) {
                    return ~v5;
                }
            }
        }
        else if(bigInteger1 != null) {
            if(bigInteger1.equals(BigInteger.ZERO) && q0.k()) {
                return ~(v5 - 1);
            }
            bigInteger1 = bigInteger1.negate();
        }
        else {
            if(v15 == 0L && q0.k()) {
                return ~(v5 - 1);
            }
            v15 = -v15;
        }
        Enum enum0 = this.a;
        if(bigInteger1 != null) {
            if(bigInteger1.bitLength() > 0x3F) {
                bigInteger1 = bigInteger1.divide(BigInteger.TEN);
                --v14;
            }
            return q0.n(((q)enum0), bigInteger1.longValue(), v5, v14);
        }
        return q0.n(((q)enum0), v15, v5, v14);
    }

    @Override
    public String toString() {
        Enum enum0 = this.a;
        int v = this.c;
        z z0 = this.d;
        int v1 = this.b;
        if(v1 == 1 && v == 19 && z0 == z.NORMAL) {
            return "Value(" + enum0 + ")";
        }
        return v1 != v || z0 != z.NOT_NEGATIVE ? "Value(" + enum0 + "," + v1 + "," + v + "," + z0 + ")" : "Value(" + enum0 + "," + v1 + ")";
    }
}

