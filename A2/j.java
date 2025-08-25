package a2;

import C2.x;
import N1.e;
import N1.g;
import Q1.N;
import T1.w;
import java.lang.reflect.Modifier;
import v2.n;
import y1.b;
import z1.i;
import z1.k;

public final class j extends k implements b {
    public final int j;
    public static final j k;
    public static final j l;
    public static final j m;
    public static final j n;
    public static final j o;

    static {
        j.k = new j(1, 0);
        j.l = new j(1, 1);
        j.m = new j(1, 2);
        j.n = new j(1, 3);
        j.o = new j(1, 4);
    }

    public j(int v, int v1) {
        this.j = v1;
        super(v);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        switch(this.j) {
            case 0: {
                i.e(((w)object0), "it");
                return Boolean.valueOf(!Modifier.isStatic(((w)object0).b().getModifiers()));
            }
            case 1: {
                i.e(((N)object0), "$this$selectMostSpecificInEachOverridableGroup");
                return (N)object0;
            }
            case 2: {
                i.e(((w)object0), "it");
                return Boolean.valueOf(Modifier.isStatic(((w)object0).b().getModifiers()));
            }
            case 3: {
                i.e(((n)object0), "it");
                return ((n)object0).c();
            }
            default: {
                g g0 = ((x)object0).I0().i();
                return g0 instanceof e ? ((e)g0) : null;
            }
        }
    }
}

