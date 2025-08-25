package X1;

import K1.g;
import N1.c;
import java.util.Collection;
import java.util.LinkedHashSet;
import o2.m;
import y2.l;

public final class a extends m {
    public final l b;
    public final LinkedHashSet c;
    public final boolean d;

    public a(l l0, LinkedHashSet linkedHashSet0, boolean z) {
        this.b = l0;
        this.c = linkedHashSet0;
        this.d = z;
    }

    @Override  // o2.m
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        switch(v) {
            case 1: {
                arr_object[0] = "fromSuper";
                break;
            }
            case 2: {
                arr_object[0] = "fromCurrent";
                break;
            }
            case 3: {
                arr_object[0] = "member";
                break;
            }
            case 4: {
                arr_object[0] = "overridden";
                break;
            }
            default: {
                arr_object[0] = "fakeOverride";
            }
        }
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils$1";
        switch(v) {
            case 1: 
            case 2: {
                arr_object[2] = "conflict";
                break;
            }
            case 3: 
            case 4: {
                arr_object[2] = "setOverriddenDescriptors";
                break;
            }
            default: {
                arr_object[2] = "addFakeOverride";
            }
        }
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // o2.m
    public final void b(c c0) {
        if(c0 != null) {
            o2.l.r(c0, new g(this, 2));
            this.c.add(c0);
            return;
        }
        a.a(0);
        throw null;
    }

    @Override  // o2.m
    public final void d(c c0, c c1) {
        if(c1 != null) {
            return;
        }
        a.a(2);
        throw null;
    }

    @Override  // o2.m
    public final void p(c c0, Collection collection0) {
        if(c0 != null) {
            if(this.d && c0.n0() != 2) {
                return;
            }
            c0.M(collection0);
            return;
        }
        a.a(3);
        throw null;
    }
}

