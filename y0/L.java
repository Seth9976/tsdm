package y0;

import C0.a;
import C2.X;
import e2.c;
import j..util.concurrent.ConcurrentHashMap;
import java.lang.annotation.Annotation;
import v0.e;
import v0.g;
import v0.s;
import v0.t;
import x0.d;

public final class l implements t {
    public final c i;
    public final ConcurrentHashMap j;
    public static final k k;
    public static final k l;

    static {
        l.k = new k(0);
        l.l = new k(0);
    }

    public l(c c0) {
        this.i = c0;
        this.j = new ConcurrentHashMap();
    }

    public final s a(c c0, e e0, a a0, w0.a a1, boolean z) {
        s s0;
        Object object0 = c0.D0(new a(a1.value())).b();
        boolean z1 = a1.nullSafe();
        if(object0 instanceof s) {
            s0 = (s)object0;
        }
        else if(object0 instanceof t) {
            t t0 = (t)object0;
            if(z) {
                t t1 = (t)this.j.putIfAbsent(a0.a, t0);
                if(t1 != null) {
                    t0 = t1;
                }
            }
            s0 = t0.create(e0, a0);
        }
        else if(object0 instanceof g) {
            D d0 = new D((X.l(object0) ? ((g)object0) : null), e0, a0, (z ? l.k : l.l), z1);
            z1 = false;
            s0 = d0;
        }
        else {
            throw new IllegalArgumentException("Invalid attempt to bind an instance of " + object0.getClass().getName() + " as a @JsonAdapter for " + d.l(a0.b) + ". @JsonAdapter value must be a TypeAdapter, TypeAdapterFactory, JsonSerializer or JsonDeserializer.");
        }
        return s0 != null && z1 ? s0.a() : s0;
    }

    @Override  // v0.t
    public final s create(e e0, a a0) {
        Annotation annotation0 = a0.a.getAnnotation(w0.a.class);
        return ((w0.a)annotation0) == null ? null : this.a(this.i, e0, a0, ((w0.a)annotation0), true);
    }
}

