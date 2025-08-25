package h2;

import java.util.Arrays;
import z1.i;

public final class a extends i2.a {
    public static final a f;

    static {
        a.f = new a(new int[]{1, 0, 7});
        new a(new int[0]);
    }

    public a(int[] arr_v) {
        i.e(arr_v, "numbers");
        super(Arrays.copyOf(arr_v, arr_v.length));
    }
}

