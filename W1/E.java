package W1;

import C2.f;
import E1.C;
import N1.c;
import N1.t;
import Q1.N;
import Q1.U;
import n1.l;
import n1.y;
import s2.d;
import s3.h;
import y1.b;
import z1.i;
import z1.k;

public final class e extends k implements b {
    public final int j;
    public static final e k;
    public static final e l;
    public static final e m;
    public static final e n;
    public static final e o;
    public static final e p;
    public static final e q;

    static {
        e.k = new e(1, 0);
        e.l = new e(1, 1);
        e.m = new e(1, 2);
        e.n = new e(1, 3);
        e.o = new e(1, 4);
        e.p = new e(1, 5);
        e.q = new e(1, 6);
    }

    public e(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        boolean z = false;
        switch(this.j) {
            case 0: {
                i.e(((c)object0), "it");
                String s1 = h.g(((c)object0));
                return Boolean.valueOf(l.A(F.f, s1));
            }
            case 1: {
                i.e(((c)object0), "it");
                if(((c)object0) instanceof t) {
                    String s2 = h.g(((c)object0));
                    if(l.A(F.f, s2)) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            }
            case 2: {
                i.e(((c)object0), "it");
                return Boolean.valueOf(C.O(((c)object0)));
            }
            case 3: {
                return ((U)object0).d();
            }
            case 4: {
                i.e(((c)object0), "it");
                return Boolean.valueOf(C.O(d.k(((c)object0))));
            }
            case 5: {
                i.e(((c)object0), "it");
                if(K1.i.z(((N)(((c)object0)))) && d.b(((N)(((c)object0))), new f(((N)(((c)object0))), 11)) != null) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            default: {
                i.e(((c)object0), "it");
                if(K1.i.z(((c)object0))) {
                    l2.f f0 = ((c)object0).getName();
                    if(F.e.contains(f0)) {
                        c c0 = d.b(((c)object0), e.l);
                        if(c0 != null) {
                            String s = h.g(c0);
                            if(s != null) {
                                if(!F.b.contains(s)) {
                                    E e0 = (E)y.k(F.d, s);
                                }
                                z = true;
                            }
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
        }
    }
}

