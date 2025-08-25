package y0;

import C2.X;
import D0.a;
import D0.b;
import P.i;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import v0.e;
import v0.q;
import v0.s;
import x0.n;

public final class u extends s {
    public final e a;
    public final q b;
    public static final y0.s c;

    static {
        u.c = new y0.s(q.i, 1);
    }

    public u(e e0, q q0) {
        this.a = e0;
        this.b = q0;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        Serializable serializable0;
        Object object0;
        int v = a0.y();
        switch(i.b(v)) {
            case 0: {
                a0.a();
                object0 = new ArrayList();
                break;
            }
            case 2: {
                a0.b();
                object0 = new n(true);
                break;
            }
            default: {
                object0 = null;
            }
        }
        if(object0 == null) {
            return this.d(a0, v);
        }
        ArrayDeque arrayDeque0 = new ArrayDeque();
        while(true) {
            if(a0.l()) {
                String s = object0 instanceof Map ? a0.s() : null;
                int v1 = a0.y();
                switch(i.b(v1)) {
                    case 0: {
                        a0.a();
                        serializable0 = new ArrayList();
                        break;
                    }
                    case 2: {
                        a0.b();
                        serializable0 = new n(true);
                        break;
                    }
                    default: {
                        serializable0 = null;
                    }
                }
                boolean z = serializable0 != null;
                if(serializable0 == null) {
                    serializable0 = this.d(a0, v1);
                }
                if(object0 instanceof List) {
                    ((List)object0).add(serializable0);
                }
                else {
                    ((Map)object0).put(s, serializable0);
                }
                if(!z) {
                    continue;
                }
                arrayDeque0.addLast(object0);
                object0 = serializable0;
            }
            else {
                if(object0 instanceof List) {
                    a0.f();
                }
                else {
                    a0.g();
                }
                if(arrayDeque0.isEmpty()) {
                    break;
                }
                object0 = arrayDeque0.removeLast();
            }
        }
        return object0;
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        if(object0 == null) {
            b0.j();
            return;
        }
        Class class0 = object0.getClass();
        this.a.getClass();
        C0.a a0 = new C0.a(class0);
        s s0 = this.a.c(a0);
        if(s0 instanceof u) {
            b0.c();
            b0.g();
            return;
        }
        s0.c(b0, object0);
    }

    public final Serializable d(a a0, int v) {
        switch(i.b(v)) {
            case 5: {
                return a0.w();
            }
            case 6: {
                return this.b.a(a0);
            }
            case 7: {
                return Boolean.valueOf(a0.o());
            }
            case 8: {
                a0.u();
                return null;
            }
            default: {
                throw new IllegalStateException("Unexpected token: " + X.n(v));
            }
        }
    }
}

