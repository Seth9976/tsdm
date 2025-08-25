package i0;

import j0.a;

public final class b implements h {
    public final int i;
    public final Object j;
    public static final b k;
    public static final b l;
    public static final b m;
    public static final b n;
    public static final b o;
    public static final b p;

    static {
        b.k = new b("NONE", 0);
        b.l = new b("FULL", 0);
        b.m = new b("FLAT", 1);
        b.n = new b("HALF_OPENED", 1);
        b.o = new b("FOLD", 2);
        b.p = new b("HINGE", 2);
    }

    public b(a a0) {
        this.i = 3;
        super();
        this.j = a0;
    }

    public b(String s, int v) {
        this.i = v;
        this.j = s;
        super();
    }

    @Override
    public String toString() {
        switch(this.i) {
            case 0: {
                return (String)this.j;
            }
            case 1: {
                return (String)this.j;
            }
            case 2: {
                return (String)this.j;
            }
            default: {
                return super.toString();
            }
        }
    }
}

