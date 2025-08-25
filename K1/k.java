package K1;

import android.support.v4.media.session.a;
import java.util.LinkedHashSet;
import java.util.Set;
import l2.f;
import m1.e;
import z1.i;

public enum k {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");

    public final f i;
    public final f j;
    public final Object k;
    public final Object l;
    public static final Set m;

    static {
        Object[] arr_object = {k.o, k.p, k.q, k.r, k.s, k.t, k.u};
        i.e(arr_object, "<this>");
        Set set0 = new LinkedHashSet(10);
        for(int v = 0; v < 7; ++v) {
            set0.add(arr_object[v]);
        }
        k.m = set0;
    }

    public k(String s1) {
        this.i = f.e(s1);
        this.j = f.e((s1 + "Array"));
        j j0 = new j(this, 1);
        this.k = a.K(e.i, j0);
        j j1 = new j(this, 0);
        this.l = a.K(e.i, j1);
    }
}

