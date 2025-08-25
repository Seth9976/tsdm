package o2;

import C2.L;
import N1.E;
import N1.N;
import N1.Q;
import N1.e;
import N1.j;
import N1.x;
import java.util.Collection;
import z1.i;

public final class c implements D2.c {
    public static final c a;

    static {
        c.a = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // D2.c
    public boolean a(L l0, L l1) {
        if(l0 != null) {
            if(l1 != null) {
                return l0.equals(l1);
            }
            c.b(1);
            throw null;
        }
        c.b(0);
        throw null;
    }

    public static void b(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "b" : "a";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        arr_object[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    public boolean c(j j0, j j1, boolean z) {
        if(j0 instanceof e && j1 instanceof e) {
            return i.a(((e)j0).H(), ((e)j1).H());
        }
        if(j0 instanceof Q && j1 instanceof Q) {
            return this.d(((Q)j0), ((Q)j1), z, b.j);
        }
        if(j0 instanceof N1.b && j1 instanceof N1.b) {
            i.e(((N1.b)j0), "a");
            i.e(((N1.b)j1), "b");
            if(!((N1.b)j0).equals(((N1.b)j1))) {
                if(i.a(((N1.b)j0).getName(), ((N1.b)j1).getName()) && (!(((N1.b)j0) instanceof x) || !(((N1.b)j1) instanceof x) || ((x)(((N1.b)j0))).z() == ((x)(((N1.b)j1))).z()) && (!i.a(((N1.b)j0).l(), ((N1.b)j1).l()) || z && i.a(c.e(((N1.b)j0)), c.e(((N1.b)j1)))) && !o2.e.o(((N1.b)j0)) && !o2.e.o(((N1.b)j1))) {
                    j j2 = ((N1.b)j0).l();
                    j j3 = ((N1.b)j1).l();
                    if((j2 instanceof N1.c || j3 instanceof N1.c ? false : this.c(j2, j3, z))) {
                        l l0 = new l(new io.flutter.plugin.editing.i(z, ((N1.b)j0), ((N1.b)j1)));
                        return l0.m(((N1.b)j0), ((N1.b)j1), null, true).c() == 1 && l0.m(((N1.b)j1), ((N1.b)j0), null, true).c() == 1;
                    }
                }
                return false;
            }
            return true;
        }
        return !(j0 instanceof E) || !(j1 instanceof E) ? i.a(j0, j1) : i.a(((Q1.E)(((E)j0))).m, ((Q1.E)(((E)j1))).m);
    }

    public boolean d(Q q0, Q q1, boolean z, y1.c c0) {
        i.e(q0, "a");
        i.e(q1, "b");
        if(!q0.equals(q1)) {
            if(!i.a(q0.l(), q1.l())) {
                j j0 = q0.l();
                j j1 = q1.l();
                return (j0 instanceof N1.c || j1 instanceof N1.c ? ((Boolean)c0.k(j0, j1)).booleanValue() : this.c(j0, j1, z)) && q0.A0() == q1.A0();
            }
            return false;
        }
        return true;
    }

    public static N e(N1.b b0) {
        while(b0 instanceof N1.c && ((N1.c)b0).n0() == 2) {
            Collection collection0 = ((N1.c)b0).p();
            i.d(collection0, "overriddenDescriptors");
            b0 = (N1.c)n1.l.U(collection0);
            if(b0 == null) {
                return null;
            }
            if(false) {
                break;
            }
        }
        return b0.n();
    }
}

