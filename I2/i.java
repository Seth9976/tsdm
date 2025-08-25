package I2;

import N2.e;
import java.util.Arrays;
import java.util.Collection;
import java.util.Set;
import l2.f;
import y1.b;

public final class i {
    public final f a;
    public final e b;
    public final Collection c;
    public final b d;
    public final I2.e[] e;

    public i(Collection collection0, I2.e[] arr_e, b b0) {
        z1.i.e(collection0, "nameList");
        this(null, null, collection0, b0, ((I2.e[])Arrays.copyOf(arr_e, arr_e.length)));
    }

    public i(Set set0, I2.e[] arr_e) {
        this(set0, arr_e, h.m);
    }

    public i(f f0, e e0, Collection collection0, b b0, I2.e[] arr_e) {
        this.a = f0;
        this.b = e0;
        this.c = collection0;
        this.d = b0;
        this.e = arr_e;
    }

    public i(f f0, I2.e[] arr_e) {
        this(f0, arr_e, h.k);
    }

    public i(f f0, I2.e[] arr_e, b b0) {
        z1.i.e(f0, "name");
        this(f0, null, null, b0, ((I2.e[])Arrays.copyOf(arr_e, arr_e.length)));
    }
}

