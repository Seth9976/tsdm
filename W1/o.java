package W1;

import N1.E;
import N1.O;
import N1.j;
import N1.m;
import N1.n;
import R1.a;
import R1.b;
import R1.c;
import java.util.HashMap;
import o2.e;

public abstract class o {
    public static final n a;
    public static final n b;
    public static final n c;
    public static final HashMap d;

    static {
        n n0 = new n(a.c, 9);
        o.a = n0;
        n n1 = new n(c.c, 10);
        o.b = n1;
        n n2 = new n(b.c, 11);
        o.c = n2;
        HashMap hashMap0 = new HashMap();
        o.d = hashMap0;
        hashMap0.put(a.c, n0);
        hashMap0.put(c.c, n1);
        hashMap0.put(b.c, n2);
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 5 || v == 6 ? 2 : 3)];
        switch(v) {
            case 1: {
                arr_object[0] = "from";
                break;
            }
            case 2: {
                arr_object[0] = "first";
                break;
            }
            case 3: {
                arr_object[0] = "second";
                break;
            }
            case 4: {
                arr_object[0] = "visibility";
                break;
            }
            case 5: 
            case 6: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
                break;
            }
            default: {
                arr_object[0] = "what";
            }
        }
        arr_object[1] = v == 5 || v == 6 ? "toDescriptorVisibility" : "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities";
        if(v == 2 || v == 3) {
            arr_object[2] = "areInSamePackage";
        }
        else {
            switch(v) {
                case 4: {
                    arr_object[2] = "toDescriptorVisibility";
                    break;
                }
                case 5: 
                case 6: {
                    break;
                }
                default: {
                    arr_object[2] = "isVisibleForProtectedAndPackage";
                }
            }
        }
        String s = String.format((v == 5 || v == 6 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 5 || v == 6 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static boolean b(O o0, m m0, j j0) {
        if(j0 != null) {
            if(m0 instanceof N1.c) {
                return o.c(e.t(((N1.c)m0)), j0) ? true : N1.o.c.a(o0, m0, j0);
            }
            return o.c(m0, j0) ? true : N1.o.c.a(o0, m0, j0);
        }
        o.a(1);
        throw null;
    }

    public static boolean c(m m0, j j0) {
        if(m0 != null) {
            if(j0 != null) {
                E e0 = (E)e.i(m0, E.class, false);
                E e1 = (E)e.i(j0, E.class, false);
                return e1 != null && e0 != null && ((Q1.E)e0).m.equals(((Q1.E)e1).m);
            }
            o.a(3);
            throw null;
        }
        o.a(2);
        throw null;
    }
}

