package v2;

import M2.q;
import N1.g;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import n1.s;
import n1.u;
import n1.w;
import n1.y;
import s3.h;
import y1.b;
import z1.i;

public final class a implements n {
    public final String b;
    public final n[] c;

    public a(String s, n[] arr_n) {
        this.b = s;
        this.c = arr_n;
    }

    @Override  // v2.n
    public final Set a() {
        Set set0 = new LinkedHashSet();
        n[] arr_n = this.c;
        for(int v = 0; v < arr_n.length; ++v) {
            s.w(arr_n[v].a(), set0);
        }
        return set0;
    }

    @Override  // v2.p
    public final Collection b(f f0, b b0) {
        i.e(f0, "kindFilter");
        n[] arr_n = this.c;
        switch(arr_n.length) {
            case 0: {
                return u.i;
            }
            case 1: {
                return arr_n[0].b(f0, b0);
            }
            default: {
                Collection collection0 = null;
                for(int v = 0; v < arr_n.length; ++v) {
                    collection0 = h.j(collection0, arr_n[v].b(f0, b0));
                }
                return collection0 == null ? w.i : collection0;
            }
        }
    }

    @Override  // v2.n
    public final Set c() {
        Set set0 = new LinkedHashSet();
        n[] arr_n = this.c;
        for(int v = 0; v < arr_n.length; ++v) {
            s.w(arr_n[v].c(), set0);
        }
        return set0;
    }

    @Override  // v2.p
    public final g d(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        i.e(b0, "location");
        n[] arr_n = this.c;
        g g0 = null;
        for(int v = 0; v < arr_n.length; ++v) {
            g g1 = arr_n[v].d(f0, b0);
            if(g1 != null) {
                if(!(g1 instanceof N1.h) || !((N1.h)g1).z()) {
                    return g1;
                }
                if(g0 == null) {
                    g0 = g1;
                }
            }
        }
        return g0;
    }

    @Override  // v2.n
    public final Set e() {
        i.e(this.c, "<this>");
        return this.c.length == 0 ? y.h(u.i) : y.h(new q(this.c, 1));
    }

    @Override  // v2.n
    public final Collection f(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        n[] arr_n = this.c;
        switch(arr_n.length) {
            case 0: {
                return u.i;
            }
            case 1: {
                return arr_n[0].f(f0, b0);
            }
            default: {
                Collection collection0 = null;
                for(int v = 0; v < arr_n.length; ++v) {
                    collection0 = h.j(collection0, arr_n[v].f(f0, b0));
                }
                return collection0 == null ? w.i : collection0;
            }
        }
    }

    @Override  // v2.n
    public final Collection g(l2.f f0, V1.b b0) {
        i.e(f0, "name");
        n[] arr_n = this.c;
        switch(arr_n.length) {
            case 0: {
                return u.i;
            }
            case 1: {
                return arr_n[0].g(f0, b0);
            }
            default: {
                Collection collection0 = null;
                for(int v = 0; v < arr_n.length; ++v) {
                    collection0 = h.j(collection0, arr_n[v].g(f0, b0));
                }
                return collection0 == null ? w.i : collection0;
            }
        }
    }

    @Override
    public final String toString() {
        return this.b;
    }
}

