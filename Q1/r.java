package Q1;

import B2.f;
import B2.j;
import B2.n;
import C2.x;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import o2.l;
import v2.o;
import y1.b;

public final class r extends o {
    public final f b;
    public final f c;
    public final j d;
    public final s e;

    public r(s s0, n n0) {
        if(n0 != null) {
            super();
            this.e = s0;
            this.b = n0.b(new q(this, 0));
            this.c = n0.b(new q(this, 1));
            this.d = new j(n0, new g(this, 1));  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
            return;
        }
        r.h(0);
        throw null;
    }

    @Override  // v2.o
    public final Set a() {
        Set set0 = (Set)this.e.q.d();
        if(set0 != null) {
            return set0;
        }
        r.h(17);
        throw null;
    }

    @Override  // v2.o
    public final Collection b(v2.f f0, b b0) {
        if(f0 != null) {
            Collection collection0 = (Collection)this.d.d();
            if(collection0 != null) {
                return collection0;
            }
            r.h(15);
            throw null;
        }
        r.h(13);
        throw null;
    }

    @Override  // v2.o
    public final Set c() {
        Set set0 = (Set)this.e.q.d();
        if(set0 != null) {
            return set0;
        }
        r.h(19);
        throw null;
    }

    @Override  // v2.o
    public final Set e() {
        Set set0 = Collections.EMPTY_SET;
        if(set0 != null) {
            return set0;
        }
        r.h(18);
        throw null;
    }

    @Override  // v2.o
    public final Collection f(l2.f f0, V1.b b0) {
        if(f0 != null) {
            return (Collection)this.b.l(f0);
        }
        r.h(5);
        throw null;
    }

    @Override  // v2.o
    public final Collection g(l2.f f0, V1.b b0) {
        if(f0 != null) {
            return (Collection)this.c.l(f0);
        }
        r.h(1);
        throw null;
    }

    public static void h(int v) {
        Object[] arr_object = new Object[(v == 3 || v == 7 || v == 9 || v == 12 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? 2 : 3)];
        switch(v) {
            case 2: 
            case 6: {
                arr_object[0] = "location";
                break;
            }
            case 1: 
            case 4: 
            case 5: 
            case 8: 
            case 10: {
                arr_object[0] = "name";
                break;
            }
            case 11: {
                arr_object[0] = "fromSupertypes";
                break;
            }
            case 13: {
                arr_object[0] = "kindFilter";
                break;
            }
            case 14: {
                arr_object[0] = "nameFilter";
                break;
            }
            case 3: 
            case 7: 
            case 9: 
            case 12: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
                break;
            }
            case 20: {
                arr_object[0] = "p";
                break;
            }
            default: {
                arr_object[0] = "storageManager";
            }
        }
        switch(v) {
            case 3: {
                arr_object[1] = "getContributedVariables";
                break;
            }
            case 7: {
                arr_object[1] = "getContributedFunctions";
                break;
            }
            case 9: {
                arr_object[1] = "getSupertypeScope";
                break;
            }
            case 12: {
                arr_object[1] = "resolveFakeOverrides";
                break;
            }
            case 15: {
                arr_object[1] = "getContributedDescriptors";
                break;
            }
            case 16: {
                arr_object[1] = "computeAllDeclarations";
                break;
            }
            case 17: {
                arr_object[1] = "getFunctionNames";
                break;
            }
            case 18: {
                arr_object[1] = "getClassifierNames";
                break;
            }
            case 19: {
                arr_object[1] = "getVariableNames";
                break;
            }
            default: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/EnumEntrySyntheticClassDescriptor$EnumEntryScope";
            }
        }
        switch(v) {
            case 1: 
            case 2: {
                arr_object[2] = "getContributedVariables";
                break;
            }
            case 4: {
                arr_object[2] = "computeProperties";
                break;
            }
            case 5: 
            case 6: {
                arr_object[2] = "getContributedFunctions";
                break;
            }
            case 8: {
                arr_object[2] = "computeFunctions";
                break;
            }
            case 10: 
            case 11: {
                arr_object[2] = "resolveFakeOverrides";
                break;
            }
            case 13: 
            case 14: {
                arr_object[2] = "getContributedDescriptors";
                break;
            }
            case 3: 
            case 7: 
            case 9: 
            case 12: 
            case 15: 
            case 16: 
            case 17: 
            case 18: 
            case 19: {
                break;
            }
            case 20: {
                arr_object[2] = "printScopeStructure";
                break;
            }
            default: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 3 || v == 7 || v == 9 || v == 12 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 3 || v == 7 || v == 9 || v == 12 || (v == 15 || v == 16 || v == 17 || v == 18 || v == 19) ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public final v2.n i() {
        Object object0 = ((C2.g)this.e.H()).e().iterator().next();
        v2.n n0 = ((x)object0).s0();
        if(n0 != null) {
            return n0;
        }
        r.h(9);
        throw null;
    }

    public final LinkedHashSet j(l2.f f0, Collection collection0) {
        if(f0 != null) {
            if(collection0 != null) {
                LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                Set set0 = Collections.EMPTY_SET;
                A2.f f1 = new A2.f(linkedHashSet0, 1);
                l.c.h(f0, collection0, set0, this.e, f1);
                return linkedHashSet0;
            }
            r.h(11);
            throw null;
        }
        r.h(10);
        throw null;
    }
}

