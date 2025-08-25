package L1;

import K1.o;
import l2.c;
import l2.f;
import z2.d;

public enum e {
    Function(o.j, "Function"),
    SuspendFunction(o.e, "SuspendFunction"),
    KFunction(o.h, "KFunction"),
    KSuspendFunction(o.h, "KSuspendFunction");

    public final c i;
    public final String j;
    public static final d k;

    static {
        e.k = new d(6);
    }

    public e(c c0, String s1) {
        this.i = c0;
        this.j = s1;
    }

    public final f a(int v) {
        return f.e((this.j + v));
    }
}

