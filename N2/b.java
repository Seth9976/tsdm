package n2;

import N1.E;
import N1.Q;
import N1.g;
import java.util.ArrayList;
import l2.e;
import l2.f;
import n1.A;
import n1.j;
import z1.i;

public final class b implements c {
    public final int a;
    public static final b b;
    public static final b c;
    public static final b d;

    static {
        b.b = new b(0);
        b.c = new b(1);
        b.d = new b(2);
    }

    public b(int v) {
        this.a = v;
        super();
    }

    @Override  // n2.c
    public final String a(g g0, n2.g g1) {
        switch(this.a) {
            case 0: {
                i.e(g1, "renderer");
                if(g0 instanceof Q) {
                    f f0 = ((Q)g0).getName();
                    i.d(f0, "classifier.name");
                    return g1.O(f0, false);
                }
                e e0 = o2.e.g(g0);
                i.d(e0, "getFqName(classifier)");
                return g1.o(j.u(e0.e()));
            }
            case 1: {
                i.e(g1, "renderer");
                if(g0 instanceof Q) {
                    f f1 = ((Q)g0).getName();
                    i.d(f1, "classifier.name");
                    return g1.O(f1, false);
                }
                ArrayList arrayList0 = new ArrayList();
                do {
                    arrayList0.add(g0.getName());
                    g0 = g0.l();
                }
                while(g0 instanceof N1.e);
                return j.u(new A(arrayList0));
            }
            default: {
                i.e(g1, "renderer");
                return b.b(g0);
            }
        }
    }

    public static String b(g g0) {
        String s1;
        f f0 = g0.getName();
        i.d(f0, "descriptor.name");
        String s = j.t(f0);
        if(!(g0 instanceof Q)) {
            N1.j j0 = g0.l();
            i.d(j0, "descriptor.containingDeclaration");
            if(j0 instanceof N1.e) {
                s1 = b.b(((g)j0));
                return s1 == null || s1.equals("") ? s : s1 + '.' + s;
            }
            if(!(j0 instanceof E)) {
                throw new NullPointerException();
            }
            e e0 = ((Q1.E)(((E)j0))).m.i();
            i.d(e0, "descriptor.fqName.toUnsafe()");
            s1 = j.u(e0.e());
            return s1 == null || s1.equals("") ? s : s1 + '.' + s;
        }
        return s;
    }
}

