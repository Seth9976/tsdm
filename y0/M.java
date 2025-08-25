package y0;

import C2.X;
import D0.a;
import D0.b;
import P.i;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;
import v0.f;
import v0.h;
import v0.k;
import v0.l;
import v0.s;
import x0.j;

public class m extends s {
    public static final m a;

    static {
        m.a = new m();
    }

    @Override  // v0.s
    public final Object b(a a0) {
        h h1;
        Object object0;
        if(a0 instanceof o) {
            int v = ((o)a0).y();
            if(v == 2 || v == 5 || (v == 4 || v == 10)) {
                throw new IllegalStateException("Unexpected " + X.n(v) + " when reading a JsonElement.");
            }
            h h0 = (h)((o)a0).L();
            ((o)a0).E();
            return h0;
        }
        int v1 = a0.y();
        switch(i.b(v1)) {
            case 0: {
                a0.a();
                object0 = new f();
                break;
            }
            case 2: {
                a0.b();
                object0 = new k();
                break;
            }
            default: {
                object0 = null;
            }
        }
        if(object0 == null) {
            return m.d(a0, v1);
        }
        ArrayDeque arrayDeque0 = new ArrayDeque();
        while(true) {
            if(a0.l()) {
                String s = object0 instanceof k ? a0.s() : null;
                int v2 = a0.y();
                switch(i.b(v2)) {
                    case 0: {
                        a0.a();
                        h1 = new f();
                        break;
                    }
                    case 2: {
                        a0.b();
                        h1 = new k();
                        break;
                    }
                    default: {
                        h1 = null;
                    }
                }
                boolean z = h1 != null;
                if(h1 == null) {
                    h1 = m.d(a0, v2);
                }
                if(object0 instanceof f) {
                    ((f)object0).i.add(h1);
                }
                else {
                    ((k)object0).getClass();
                    ((k)object0).i.put(s, h1);
                }
                if(!z) {
                    continue;
                }
                arrayDeque0.addLast(object0);
                object0 = h1;
            }
            else {
                if(object0 instanceof f) {
                    a0.f();
                }
                else {
                    a0.g();
                }
                if(arrayDeque0.isEmpty()) {
                    break;
                }
                object0 = (h)arrayDeque0.removeLast();
            }
        }
        return object0;
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        m.e(b0, ((h)object0));
    }

    public static h d(a a0, int v) {
        switch(i.b(v)) {
            case 5: {
                return new l(a0.w());
            }
            case 6: {
                return new l(new j(a0.w()));
            }
            case 7: {
                return new l(Boolean.valueOf(a0.o()));
            }
            case 8: {
                a0.u();
                return v0.j.i;
            }
            default: {
                throw new IllegalStateException("Unexpected token: " + X.n(v));
            }
        }
    }

    public static void e(b b0, h h0) {
        if(h0 != null && !(h0 instanceof v0.j)) {
            if(h0 instanceof l) {
                Serializable serializable0 = ((l)h0).i;
                if(serializable0 instanceof Number) {
                    b0.r(((l)h0).o());
                    return;
                }
                if(serializable0 instanceof Boolean) {
                    b0.t(((l)h0).d());
                    return;
                }
                b0.s(((l)h0).l());
                return;
            }
            if(h0 instanceof f) {
                b0.b();
                if(!(h0 instanceof f)) {
                    throw new IllegalStateException("Not a JSON Array: " + h0);
                }
                for(Object object0: ((f)h0).i) {
                    m.e(b0, ((h)object0));
                }
                b0.f();
                return;
            }
            if(!(h0 instanceof k)) {
                throw new IllegalArgumentException("Couldn\'t write " + h0.getClass());
            }
            b0.c();
            Iterator iterator1 = ((x0.l)h0.k().i.entrySet()).iterator();
            while(((x0.k)iterator1).hasNext()) {
                x0.m m0 = ((x0.k)iterator1).b();
                b0.h(((String)m0.getKey()));
                m.e(b0, ((h)m0.getValue()));
            }
            b0.g();
            return;
        }
        b0.j();
    }
}

