package y0;

import D0.b;
import j..util.Objects;
import java.io.IOException;
import java.util.ArrayList;
import v0.f;
import v0.h;
import v0.j;
import v0.k;
import v0.l;

public final class q extends b {
    public static final l A;
    public final ArrayList w;
    public String x;
    public h y;
    public static final p z;

    static {
        q.z = new p();
        q.A = new l("closed");
    }

    public q() {
        super(q.z);
        this.w = new ArrayList();
        this.y = j.i;
    }

    @Override  // D0.b
    public final void b() {
        f f0 = new f();
        this.w(f0);
        this.w.add(f0);
    }

    @Override  // D0.b
    public final void c() {
        k k0 = new k();
        this.w(k0);
        this.w.add(k0);
    }

    @Override  // D0.b
    public final void close() {
        ArrayList arrayList0 = this.w;
        if(!arrayList0.isEmpty()) {
            throw new IOException("Incomplete document");
        }
        arrayList0.add(q.A);
    }

    @Override  // D0.b
    public final void f() {
        ArrayList arrayList0 = this.w;
        if(arrayList0.isEmpty() || this.x != null || !(this.v() instanceof f)) {
            throw new IllegalStateException();
        }
        arrayList0.remove(arrayList0.size() - 1);
    }

    @Override  // D0.b
    public final void flush() {
    }

    @Override  // D0.b
    public final void g() {
        ArrayList arrayList0 = this.w;
        if(arrayList0.isEmpty() || this.x != null || !(this.v() instanceof k)) {
            throw new IllegalStateException();
        }
        arrayList0.remove(arrayList0.size() - 1);
    }

    @Override  // D0.b
    public final void h(String s) {
        Objects.requireNonNull(s, "name == null");
        if(this.w.isEmpty() || this.x != null) {
            throw new IllegalStateException("Did not expect a name");
        }
        if(!(this.v() instanceof k)) {
            throw new IllegalStateException("Please begin an object before writing a name.");
        }
        this.x = s;
    }

    @Override  // D0.b
    public final b j() {
        this.w(j.i);
        return this;
    }

    @Override  // D0.b
    public final void o(double f) {
        if(this.p != 1 && (Double.isNaN(f) || Double.isInfinite(f))) {
            throw new IllegalArgumentException("JSON forbids NaN and infinities: " + f);
        }
        this.w(new l(f));
    }

    @Override  // D0.b
    public final void p(long v) {
        this.w(new l(v));
    }

    @Override  // D0.b
    public final void q(Boolean boolean0) {
        if(boolean0 == null) {
            this.w(j.i);
            return;
        }
        this.w(new l(boolean0));
    }

    @Override  // D0.b
    public final void r(Number number0) {
        if(number0 == null) {
            this.w(j.i);
            return;
        }
        if(this.p != 1) {
            double f = number0.doubleValue();
            if(Double.isNaN(f) || Double.isInfinite(f)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number0);
            }
        }
        this.w(new l(number0));
    }

    @Override  // D0.b
    public final void s(String s) {
        if(s == null) {
            this.w(j.i);
            return;
        }
        this.w(new l(s));
    }

    @Override  // D0.b
    public final void t(boolean z) {
        this.w(new l(Boolean.valueOf(z)));
    }

    public final h v() {
        return (h)this.w.get(this.w.size() - 1);
    }

    public final void w(h h0) {
        if(this.x != null) {
            if(!(h0 instanceof j) || this.s) {
                k k0 = (k)this.v();
                String s = this.x;
                k0.getClass();
                k0.i.put(s, h0);
            }
            this.x = null;
            return;
        }
        if(this.w.isEmpty()) {
            this.y = h0;
            return;
        }
        h h1 = this.v();
        if(!(h1 instanceof f)) {
            throw new IllegalStateException();
        }
        ((f)h1).i.add(h0);
    }
}

