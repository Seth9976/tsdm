package j$.time.format;

import j..time.LocalDateTime;
import j..time.b;
import j..time.chrono.i;
import j..time.temporal.a;
import j..time.z;

final class h implements f {
    @Override  // j$.time.format.f
    public final boolean o(t t0, StringBuilder stringBuilder0) {
        Long long0 = t0.e(a.INSTANT_SECONDS);
        a a0 = a.NANO_OF_SECOND;
        Long long1 = t0.d().g(a0) ? t0.d().w(a0) : null;
        if(long0 == null) {
            return false;
        }
        long v1 = (long)long0;
        int v2 = a0.R((long1 == null ? 0L : ((long)long1)));
        if(v1 >= 0xFFFFFFF1868B8400L) {
            long v3 = b.f(v1 - 253402300800L, 315569520000L);
            LocalDateTime localDateTime0 = LocalDateTime.g0(b.e(v1 - 253402300800L, 315569520000L) - 0xE79747C00L, 0, z.f);
            if(v3 + 1L > 0L) {
                stringBuilder0.append('+');
                stringBuilder0.append(v3 + 1L);
            }
            stringBuilder0.append(localDateTime0);
            if(localDateTime0.Z() == 0) {
                stringBuilder0.append(":00");
            }
        }
        else {
            long v4 = (v1 + 0xE79747C00L) / 315569520000L;
            long v5 = (v1 + 0xE79747C00L) % 315569520000L;
            LocalDateTime localDateTime1 = LocalDateTime.g0(v5 - 0xE79747C00L, 0, z.f);
            int v6 = stringBuilder0.length();
            stringBuilder0.append(localDateTime1);
            if(localDateTime1.Z() == 0) {
                stringBuilder0.append(":00");
            }
            if(v4 < 0L) {
                if(localDateTime1.a0() == -10000) {
                    stringBuilder0.replace(v6, v6 + 2, Long.toString(v4 - 1L));
                }
                else if(v5 == 0L) {
                    stringBuilder0.insert(v6, v4);
                }
                else {
                    stringBuilder0.insert(v6 + 1, Math.abs(v4));
                }
            }
        }
        if(v2 > 0) {
            stringBuilder0.append('.');
            int v7 = 100000000;
            for(int v = 0; v2 > 0 || v % 3 != 0 || v < -2; ++v) {
                int v8 = v2 / v7;
                stringBuilder0.append(((char)(v8 + 0x30)));
                v2 -= v8 * v7;
                v7 /= 10;
            }
        }
        stringBuilder0.append('Z');
        return true;
    }

    @Override  // j$.time.format.f
    public final int q(q q0, CharSequence charSequence0, int v) {
        int v11;
        int v10;
        p p0 = new p();
        p0.a(DateTimeFormatter.f);
        p0.e('T');
        a a0 = a.HOUR_OF_DAY;
        p0.k(a0, 2);
        p0.e(':');
        a a1 = a.MINUTE_OF_HOUR;
        p0.k(a1, 2);
        p0.e(':');
        a a2 = a.SECOND_OF_MINUTE;
        p0.k(a2, 2);
        a a3 = a.NANO_OF_SECOND;
        p0.b(a3);
        p0.e('Z');
        e e0 = p0.t().f();
        q q1 = q0.c();
        int v1 = e0.q(q1, charSequence0, v);
        if(v1 < 0) {
            return v1;
        }
        long v2 = (long)q1.i(a.YEAR);
        int v3 = q1.i(a.MONTH_OF_YEAR).intValue();
        int v4 = q1.i(a.DAY_OF_MONTH).intValue();
        int v5 = q1.i(a0).intValue();
        int v6 = q1.i(a1).intValue();
        Long long0 = q1.i(a2);
        Long long1 = q1.i(a3);
        int v7 = 0;
        int v8 = long0 == null ? 0 : long0.intValue();
        int v9 = long1 == null ? 0 : long1.intValue();
        if(v5 == 24 && v6 == 0 && v8 == 0 && v9 == 0) {
            v10 = 0;
            v7 = 1;
            v11 = 0;
        }
        else if(v5 != 23 || v6 != 59 || v8 != 60) {
            v11 = v5;
            v10 = v8;
        }
        else {
            q0.o();
            v11 = 23;
            v10 = 59;
        }
        try {
            LocalDateTime localDateTime0 = LocalDateTime.e0(((int)v2) % 10000, v3, v4, v11, v6, v10, 0).plusDays(((long)v7));
            localDateTime0.getClass();
            long v12 = i.o(localDateTime0, z.f);
            long v13 = b.g(v2 / 10000L, 315569520000L);
            return q0.n(a3, ((long)v9), v, q0.n(a.INSTANT_SECONDS, v12 + v13, v, v1));
        }
        catch(RuntimeException unused_ex) {
            return ~v;
        }
    }

    @Override
    public final String toString() {
        return "Instant()";
    }
}

