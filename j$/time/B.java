package j$.time;

import j..util.Objects;
import j..util.TimeZoneRetargetClass;
import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.TimeZone;

public abstract class b {
    public abstract ZoneId a();

    public static long b(long v, long v1) {
        long v2 = v + v1;
        if((((v1 ^ v) >= 0L ? 0 : 1) | ((v ^ v2) < 0L ? 0 : 1)) == 0) {
            throw new ArithmeticException();
        }
        return v2;
    }

    public static AbstractMap.SimpleImmutableEntry c(String s, String s1) {
        return new AbstractMap.SimpleImmutableEntry(Objects.requireNonNull(s), Objects.requireNonNull(s1));
    }

    public static List d(Object[] arr_object) {
        ArrayList arrayList0 = new ArrayList(arr_object.length);
        for(int v = 0; v < arr_object.length; ++v) {
            arrayList0.add(Objects.requireNonNull(arr_object[v]));
        }
        return Collections.unmodifiableList(arrayList0);
    }

    public static long e(long v, long v1) {
        long v2 = v % v1;
        if(v2 == 0L) {
            return 0L;
        }
        return ((v ^ v1) >> 0x3F | 1L) <= 0L ? v2 + v1 : v2;
    }

    public static long f(long v, long v1) {
        long v2 = v / v1;
        return v - v1 * v2 == 0L || ((v ^ v1) >> 0x3F | 1L) >= 0L ? v2 : v2 - 1L;
    }

    public static long g(long v, long v1) {
        int v2 = Long.numberOfLeadingZeros(~v1) + (Long.numberOfLeadingZeros(v1) + (Long.numberOfLeadingZeros(~v) + Long.numberOfLeadingZeros(v)));
        if(v2 > 65) {
            return v * v1;
        }
        if(v2 >= 0x40) {
            int v3 = 0;
            int v4 = Long.compare(v, 0L);
            if(v1 != 0x8000000000000000L) {
                v3 = 1;
            }
            if(((v4 < 0 ? 0 : 1) | v3) != 0) {
                long v5 = v * v1;
                if(v4 == 0 || v5 / v == v1) {
                    return v5;
                }
            }
        }
        throw new ArithmeticException();
    }

    public static long h(long v, long v1) {
        long v2 = v - v1;
        if((((v1 ^ v) < 0L ? 0 : 1) | ((v ^ v2) < 0L ? 0 : 1)) == 0) {
            throw new ArithmeticException();
        }
        return v2;
    }

    public static b i() {
        return new a(TimeZoneRetargetClass.toZoneId(TimeZone.getDefault()));
    }
}

