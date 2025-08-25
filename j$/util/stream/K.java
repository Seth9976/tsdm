package j$.util.stream;

import java.util.Collections;
import java.util.EnumSet;

public abstract class k {
    public static final int a;

    static {
        Collections.unmodifiableSet(EnumSet.of(i.CONCURRENT, i.UNORDERED, i.IDENTITY_FINISH));
        Collections.unmodifiableSet(EnumSet.of(i.CONCURRENT, i.UNORDERED));
        Collections.unmodifiableSet(EnumSet.of(i.IDENTITY_FINISH));
        Collections.unmodifiableSet(EnumSet.of(i.UNORDERED, i.IDENTITY_FINISH));
        Collections.unmodifiableSet(EnumSet.of(i.UNORDERED));
    }

    static void a(double[] arr_f, double f) {
        double f1 = f - arr_f[1];
        double f2 = arr_f[0] + f1;
        arr_f[1] = f2 - arr_f[0] - f1;
        arr_f[0] = f2;
    }
}

