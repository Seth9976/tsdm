package s;

import java.util.ConcurrentModificationException;
import t.a;
import z1.i;

public abstract class h {
    public static final Object a;
    public static final Object b;

    static {
        h.a = new Object();
        h.b = new Object();
    }

    public static final void a(f f0, int v) {
        i.e(f0, "<this>");
        f0.i = new int[v];
        f0.j = new Object[v];
    }

    public static final int b(f f0, Object object0, int v) {
        int v2;
        i.e(f0, "<this>");
        int v1 = f0.k;
        if(v1 == 0) {
            return -1;
        }
        try {
            v2 = a.a(f0.k, v, f0.i);
        }
        catch(IndexOutOfBoundsException unused_ex) {
            throw new ConcurrentModificationException();
        }
        if(v2 < 0 || i.a(object0, f0.j[v2])) {
            return v2;
        }
        int v3;
        for(v3 = v2 + 1; v3 < v1 && f0.i[v3] == v; ++v3) {
            if(i.a(object0, f0.j[v3])) {
                return v3;
            }
        }
        for(int v4 = v2 - 1; v4 >= 0 && f0.i[v4] == v; --v4) {
            if(i.a(object0, f0.j[v4])) {
                return v4;
            }
        }
        return ~v3;
    }
}

