package z1;

import E1.c;
import E1.e;
import E1.f;
import E1.i;
import E1.p;
import E1.r;
import T2.j;

public class u {
    public f a(g g0) {
        return g0;
    }

    public c b(Class class0) {
        return new d(class0);
    }

    public e c(Class class0, String s) {
        return new m(class0, s);
    }

    public i d(l l0) {
        return l0;
    }

    public p e(j j0) {
        return j0;
    }

    public r f(n n0) {
        return n0;
    }

    public String g(z1.f f0) {
        String s = f0.getClass().getGenericInterfaces()[0].toString();
        return s.startsWith("kotlin.jvm.functions.") ? s.substring(21) : s;
    }

    public String h(k k0) {
        return this.g(k0);
    }
}

