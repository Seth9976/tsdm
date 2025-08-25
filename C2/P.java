package C2;

import O1.i;
import d2.b;

public final class p extends T {
    public final T b;
    public final T c;

    public p(T t0, T t1) {
        this.b = t0;
        this.c = t1;
    }

    // 去混淆评级： 低(20)
    @Override  // C2.T
    public final boolean a() {
        return this.b.a() || this.c.a();
    }

    // 去混淆评级： 低(20)
    @Override  // C2.T
    public final boolean b() {
        return this.b.b() || this.c.b();
    }

    @Override  // C2.T
    public final i c(i i0) {
        z1.i.e(i0, "annotations");
        i i1 = this.b.c(i0);
        return this.c.c(i1);
    }

    @Override  // C2.T
    public final O d(x x0) {
        O o0 = this.b.d(x0);
        return o0 == null ? this.c.d(x0) : o0;
    }

    @Override  // C2.T
    public final x f(int v, x x0) {
        z1.i.e(x0, "topLevelType");
        b.i(v, "position");
        x x1 = this.b.f(v, x0);
        return this.c.f(v, x1);
    }
}

