package o2;

import C2.K;
import C2.b0;
import C2.d;
import C2.x;
import D2.c;
import D2.g;
import N1.L;
import N1.Q;
import N1.b;
import N1.e;
import N1.j;
import N1.n;
import N1.o;
import N1.t;
import P.i;
import Q1.I;
import Q1.M;
import Q1.U;
import Q1.v;
import Q1.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;
import java.util.ServiceLoader;

public final class l {
    public final c a;
    public static final List b;
    public static final l c;
    public static final o2.c d;

    static {
        l.b = n1.l.Z(ServiceLoader.load(f.class, f.class.getClassLoader()));
        o2.c c0 = new o2.c();  // 初始化器: Ljava/lang/Object;-><init>()V
        l.d = c0;
        l.c = new l(c0);
    }

    public l(c c0) {
        if(c0 != null) {
            super();
            this.a = c0;
            return;
        }
        l.a(5);
        throw null;
    }

    public static void a(int v) {
        IllegalStateException illegalStateException0;
        int v1;
        String s;
        switch(v) {
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 0x5F: 
            case 98: 
            case 103: {
                s = "@NotNull method %s.%s must not return null";
                break;
            }
            default: {
                s = v == 80 || v == 81 || v == 82 || v == 83 || v == 84 || (v == 90 || v == 91 || v == 92) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null";
            }
        }
        switch(v) {
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 0x5F: 
            case 98: 
            case 103: {
                v1 = 2;
                break;
            }
            default: {
                v1 = v == 80 || v == 81 || v == 82 || v == 83 || v == 84 || (v == 90 || v == 91 || v == 92) ? 2 : 3;
            }
        }
        Object[] arr_object = new Object[v1];
        switch(v) {
            case 2: {
                arr_object[0] = "customSubtype";
                break;
            }
            case 4: {
                arr_object[0] = "equalityAxioms";
                break;
            }
            case 5: {
                arr_object[0] = "axioms";
                break;
            }
            case 1: 
            case 7: {
                arr_object[0] = "kotlinTypePreparator";
                break;
            }
            case 8: 
            case 9: {
                arr_object[0] = "candidateSet";
                break;
            }
            case 10: {
                arr_object[0] = "transformFirst";
                break;
            }
            case 13: {
                arr_object[0] = "f";
                break;
            }
            case 14: {
                arr_object[0] = "g";
                break;
            }
            case 15: 
            case 17: {
                arr_object[0] = "descriptor";
                break;
            }
            case 18: {
                arr_object[0] = "result";
                break;
            }
            case 19: 
            case 22: 
            case 30: 
            case 40: {
                arr_object[0] = "superDescriptor";
                break;
            }
            case 20: 
            case 23: 
            case 0x1F: 
            case 41: {
                arr_object[0] = "subDescriptor";
                break;
            }
            case 42: {
                arr_object[0] = "firstParameters";
                break;
            }
            case 43: {
                arr_object[0] = "secondParameters";
                break;
            }
            case 46: {
                arr_object[0] = "typeInSuper";
                break;
            }
            case 0x2F: {
                arr_object[0] = "typeInSub";
                break;
            }
            case 49: {
                arr_object[0] = "superTypeParameter";
                break;
            }
            case 50: {
                arr_object[0] = "subTypeParameter";
                break;
            }
            case 52: {
                arr_object[0] = "name";
                break;
            }
            case 53: {
                arr_object[0] = "membersFromSupertypes";
                break;
            }
            case 54: {
                arr_object[0] = "membersFromCurrent";
                break;
            }
            case 57: {
                arr_object[0] = "overriding";
                break;
            }
            case 58: {
                arr_object[0] = "fromSuper";
                break;
            }
            case 59: {
                arr_object[0] = "fromCurrent";
                break;
            }
            case 60: {
                arr_object[0] = "descriptorsFromSuper";
                break;
            }
            case 0x3F: 
            case 65: {
                arr_object[0] = "notOverridden";
                break;
            }
            case 71: {
                arr_object[0] = "candidate";
                break;
            }
            case 67: 
            case 69: 
            case 73: {
                arr_object[0] = "a";
                break;
            }
            case 74: {
                arr_object[0] = "aReturnType";
                break;
            }
            case 68: 
            case 70: 
            case 75: {
                arr_object[0] = "b";
                break;
            }
            case 76: {
                arr_object[0] = "bReturnType";
                break;
            }
            case 0x30: 
            case 51: 
            case 77: {
                arr_object[0] = "typeCheckerState";
                break;
            }
            case 78: 
            case 85: {
                arr_object[0] = "overridables";
                break;
            }
            case 94: {
                arr_object[0] = "classModality";
                break;
            }
            case 55: 
            case 61: 
            case 0x40: 
            case 86: 
            case 89: 
            case 0x60: {
                arr_object[0] = "current";
                break;
            }
            case 97: {
                arr_object[0] = "toFilter";
                break;
            }
            case 0x4F: 
            case 101: {
                arr_object[0] = "descriptorByHandle";
                break;
            }
            case 102: {
                arr_object[0] = "onConflict";
                break;
            }
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 80: 
            case 81: 
            case 82: 
            case 83: 
            case 84: 
            case 90: 
            case 91: 
            case 92: 
            case 0x5F: 
            case 98: 
            case 103: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                break;
            }
            case 99: 
            case 104: {
                arr_object[0] = "overrider";
                break;
            }
            case 100: 
            case 105: {
                arr_object[0] = "extractFrom";
                break;
            }
            case 56: 
            case 62: 
            case 66: 
            case 87: 
            case 106: {
                arr_object[0] = "strategy";
                break;
            }
            case 107: 
            case 108: {
                arr_object[0] = "memberDescriptor";
                break;
            }
            case 72: 
            case 88: 
            case 93: 
            case 109: {
                arr_object[0] = "descriptors";
                break;
            }
            default: {
                arr_object[0] = "kotlinTypeRefiner";
            }
        }
        switch(v) {
            case 11: 
            case 12: {
                arr_object[1] = "filterOverrides";
                break;
            }
            case 16: {
                arr_object[1] = "getOverriddenDeclarations";
                break;
            }
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: {
                arr_object[1] = "isOverridableBy";
                break;
            }
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: {
                arr_object[1] = "isOverridableByWithoutExternalConditions";
                break;
            }
            case 44: 
            case 45: {
                arr_object[1] = "createTypeCheckerState";
                break;
            }
            case 0x5F: {
                arr_object[1] = "getMinimalModality";
                break;
            }
            case 98: {
                arr_object[1] = "filterVisibleFakeOverrides";
                break;
            }
            case 103: {
                arr_object[1] = "extractMembersOverridableInBothWays";
                break;
            }
            default: {
                if(v == 80 || v == 81 || v == 82 || v == 83 || v == 84) {
                    arr_object[1] = "selectMostSpecificMember";
                }
                else if(v != 90 && v != 91 && v != 92) {
                    arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil";
                }
                else {
                    arr_object[1] = "determineModalityForFakeOverride";
                }
            }
        }
        switch(v) {
            case 1: 
            case 2: {
                arr_object[2] = "createWithTypePreparatorAndCustomSubtype";
                break;
            }
            case 3: 
            case 4: {
                arr_object[2] = "create";
                break;
            }
            case 5: 
            case 6: 
            case 7: {
                arr_object[2] = "<init>";
                break;
            }
            case 8: {
                arr_object[2] = "filterOutOverridden";
                break;
            }
            case 9: 
            case 10: {
                arr_object[2] = "filterOverrides";
                break;
            }
            case 13: 
            case 14: {
                arr_object[2] = "overrides";
                break;
            }
            case 15: {
                arr_object[2] = "getOverriddenDeclarations";
                break;
            }
            case 17: 
            case 18: {
                arr_object[2] = "collectOverriddenDeclarations";
                break;
            }
            case 19: 
            case 20: 
            case 22: 
            case 23: {
                arr_object[2] = "isOverridableBy";
                break;
            }
            case 30: 
            case 0x1F: {
                arr_object[2] = "isOverridableByWithoutExternalConditions";
                break;
            }
            case 40: 
            case 41: {
                arr_object[2] = "getBasicOverridabilityProblem";
                break;
            }
            case 42: 
            case 43: {
                arr_object[2] = "createTypeCheckerState";
                break;
            }
            case 46: 
            case 0x2F: 
            case 0x30: {
                arr_object[2] = "areTypesEquivalent";
                break;
            }
            case 49: 
            case 50: 
            case 51: {
                arr_object[2] = "areTypeParametersEquivalent";
                break;
            }
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: {
                arr_object[2] = "generateOverridesInFunctionGroup";
                break;
            }
            case 57: 
            case 58: {
                arr_object[2] = "isVisibleForOverride";
                break;
            }
            case 59: 
            case 60: 
            case 61: 
            case 62: {
                arr_object[2] = "extractAndBindOverridesForMember";
                break;
            }
            case 0x3F: {
                arr_object[2] = "allHasSameContainingDeclaration";
                break;
            }
            case 0x40: 
            case 65: 
            case 66: {
                arr_object[2] = "createAndBindFakeOverrides";
                break;
            }
            case 67: 
            case 68: {
                arr_object[2] = "isMoreSpecific";
                break;
            }
            case 69: 
            case 70: {
                arr_object[2] = "isVisibilityMoreSpecific";
                break;
            }
            case 71: 
            case 72: {
                arr_object[2] = "isMoreSpecificThenAllOf";
                break;
            }
            case 73: 
            case 74: 
            case 75: 
            case 76: 
            case 77: {
                arr_object[2] = "isReturnTypeMoreSpecific";
                break;
            }
            case 78: 
            case 0x4F: {
                arr_object[2] = "selectMostSpecificMember";
                break;
            }
            case 85: 
            case 86: 
            case 87: {
                arr_object[2] = "createAndBindFakeOverride";
                break;
            }
            case 88: 
            case 89: {
                arr_object[2] = "determineModalityForFakeOverride";
                break;
            }
            case 93: 
            case 94: {
                arr_object[2] = "getMinimalModality";
                break;
            }
            case 0x60: 
            case 97: {
                arr_object[2] = "filterVisibleFakeOverrides";
                break;
            }
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 80: 
            case 81: 
            case 82: 
            case 83: 
            case 84: 
            case 90: 
            case 91: 
            case 92: 
            case 0x5F: 
            case 98: 
            case 103: {
                break;
            }
            case 99: 
            case 100: 
            case 101: 
            case 102: 
            case 104: 
            case 105: 
            case 106: {
                arr_object[2] = "extractMembersOverridableInBothWays";
                break;
            }
            case 107: {
                arr_object[2] = "resolveUnknownVisibilityForMember";
                break;
            }
            case 108: {
                arr_object[2] = "computeVisibilityToInherit";
                break;
            }
            case 109: {
                arr_object[2] = "findMaxVisibility";
                break;
            }
            default: {
                arr_object[2] = "createWithTypeRefiner";
            }
        }
        String s1 = String.format(s, arr_object);
        switch(v) {
            case 11: 
            case 12: 
            case 16: 
            case 21: 
            case 24: 
            case 25: 
            case 26: 
            case 27: 
            case 28: 
            case 29: 
            case 0x20: 
            case 33: 
            case 34: 
            case 35: 
            case 36: 
            case 37: 
            case 38: 
            case 39: 
            case 44: 
            case 45: 
            case 0x5F: 
            case 98: 
            case 103: {
                illegalStateException0 = new IllegalStateException(s1);
                break;
            }
            default: {
                illegalStateException0 = v == 80 || v == 81 || v == 82 || v == 83 || v == 84 || (v == 90 || v == 91 || v == 92) ? new IllegalStateException(s1) : new IllegalArgumentException(s1);
            }
        }
        throw illegalStateException0;
    }

    public static boolean b(x x0, x x1, K k0) {
        if(x0 != null) {
            if(x1 != null) {
                return !C2.c.i(x0) || !C2.c.i(x1) ? d.g(k0, x0.L0(), x1.L0()) : true;
            }
            l.a(0x2F);
            throw null;
        }
        l.a(46);
        throw null;
    }

    public static void c(N1.c c0, LinkedHashSet linkedHashSet0) {
        if(c0 != null) {
            if(c0.n0() != 2) {
                linkedHashSet0.add(c0);
                return;
            }
            if(c0.p().isEmpty()) {
                throw new IllegalStateException("No overridden descriptors found for (fake override) " + c0);
            }
            for(Object object0: c0.p()) {
                l.c(((N1.c)object0), linkedHashSet0);
            }
            return;
        }
        l.a(17);
        throw null;
    }

    public static ArrayList d(b b0) {
        w w0 = b0.g0();
        ArrayList arrayList0 = new ArrayList();
        if(w0 != null) {
            arrayList0.add(w0.d());
        }
        for(Object object0: b0.y0()) {
            arrayList0.add(((U)object0).d());
        }
        return arrayList0;
    }

    // This method was un-flattened
    public static void e(Collection collection0, e e0, m m0) {
        int v;
        boolean z;
        if(collection0 != null) {
            if(e0 != null) {
                ArrayList arrayList0 = new ArrayList();
                Iterator iterator0 = collection0.iterator();
                while(true) {
                    z = false;
                    v = 1;
                    if(!iterator0.hasNext()) {
                        break;
                    }
                    Object object0 = iterator0.next();
                    N1.c c0 = (N1.c)object0;
                    if(o.e(c0.c())) {
                        continue;
                    }
                    if(e0 != null) {
                        if(o.c(o.l, c0, e0) != null) {
                            continue;
                        }
                        arrayList0.add(object0);
                        continue;
                    }
                    o.a(3);
                    throw null;
                }
                boolean z1 = arrayList0.isEmpty();
                if(!z1) {
                    collection0 = arrayList0;
                }
                boolean z2 = false;
                boolean z3 = false;
                for(Object object1: collection0) {
                    N1.c c1 = (N1.c)object1;
                    switch(i.b(c1.j())) {
                        case 0: {
                            goto label_89;
                        }
                        case 1: {
                            throw new IllegalStateException("Member cannot have SEALED modality: " + c1);
                        }
                        case 2: {
                            z2 = true;
                            goto label_33;
                        }
                        case 3: {
                            z3 = true;
                        label_33:
                        }
                    }
                }
                if(e0.z()) {
                    switch(e0.j()) {
                        case 2: 
                        case 4: {
                            break;
                        }
                        default: {
                            z = true;
                        }
                    }
                }
                if(z2 && !z3) {
                    v = 3;
                    goto label_89;
                }
                if(!z2 && z3) {
                    v = z ? e0.j() : 4;
                    if(v != 0) {
                        goto label_89;
                    }
                    l.a(92);
                    throw null;
                }
                HashSet hashSet0 = new HashSet();
                for(Object object2: collection0) {
                    if(((N1.c)object2) != null) {
                        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                        l.c(((N1.c)object2), linkedHashSet0);
                        hashSet0.addAll(linkedHashSet0);
                        continue;
                    }
                    l.a(15);
                    throw null;
                }
                if(!hashSet0.isEmpty()) {
                    Object object3 = hashSet0.iterator().next();
                    if(s2.d.j(((j)object3)).x(g.a) != null) {
                        throw new ClassCastException();
                    }
                }
                if(hashSet0.size() > 1) {
                    LinkedHashSet linkedHashSet1 = new LinkedHashSet();
                    Iterator iterator3 = hashSet0.iterator();
                label_63:
                    while(iterator3.hasNext()) {
                        Object object4 = iterator3.next();
                        Iterator iterator4 = linkedHashSet1.iterator();
                        while(iterator4.hasNext()) {
                            Object object5 = iterator4.next();
                            b b0 = (b)object5;
                            if(l.q(((b)object4), b0)) {
                                iterator4.remove();
                            }
                            else {
                                if(l.q(b0, ((b)object4))) {
                                    continue label_63;
                                }
                                if(false) {
                                    break;
                                }
                            }
                        }
                        linkedHashSet1.add(object4);
                    }
                    hashSet0 = linkedHashSet1;
                }
                int v1 = e0.j();
                if(v1 != 0) {
                    v = 4;
                    for(Object object6: hashSet0) {
                        N1.c c2 = (N1.c)object6;
                        int v2 = !z || c2.j() != 4 ? c2.j() : v1;
                        if(i.a(v2, v) < 0) {
                            v = v2;
                        }
                    }
                    if(v != 0) {
                    label_89:
                        N1.c c3 = ((N1.c)l.s(collection0, new o2.i(0))).W(e0, v, (z1 ? o.h : o.g));
                        m0.p(c3, collection0);
                        m0.b(c3);
                        return;
                    }
                    l.a(0x5F);
                    throw null;
                }
                l.a(94);
                throw null;
            }
            l.a(86);
            throw null;
        }
        l.a(85);
        throw null;
    }

    public final K f(List list0, List list1) {
        if(list0 != null) {
            if(list1 != null) {
                D2.e e0 = D2.e.i;
                D2.f f0 = D2.f.a;
                c c0 = this.a;
                if(list0.isEmpty()) {
                    return new K(true, true, new e2.c(null, c0), e0, f0);
                }
                HashMap hashMap0 = new HashMap();
                for(int v = 0; v < list0.size(); ++v) {
                    hashMap0.put(((Q)list0.get(v)).H(), ((Q)list1.get(v)).H());
                }
                return new K(true, true, new e2.c(hashMap0, c0), e0, f0);
            }
            l.a(43);
            throw null;
        }
        l.a(42);
        throw null;
    }

    public static ArrayList g(Object object0, LinkedList linkedList0, y1.b b0, y1.b b1) {
        if(object0 != null) {
            ArrayList arrayList0 = new ArrayList();
            arrayList0.add(object0);
            b b2 = (b)b0.l(object0);
            Iterator iterator0 = linkedList0.iterator();
            while(iterator0.hasNext()) {
                Object object1 = iterator0.next();
                b b3 = (b)b0.l(object1);
                if(object0 == object1) {
                    iterator0.remove();
                }
                else {
                    int v = l.j(b2, b3);
                    if(v == 1) {
                        arrayList0.add(object1);
                        iterator0.remove();
                    }
                    else if(v == 3) {
                        b1.l(object1);
                        iterator0.remove();
                    }
                }
            }
            return arrayList0;
        }
        l.a(99);
        throw null;
    }

    public final void h(l2.f f0, Collection collection0, Collection collection1, e e0, m m0) {
        if(f0 != null) {
            if(collection0 != null) {
                if(collection1 != null) {
                    if(e0 != null) {
                        LinkedHashSet linkedHashSet0 = new LinkedHashSet(collection0);
                        for(Object object0: collection1) {
                            N1.c c0 = (N1.c)object0;
                            if(c0 != null) {
                                ArrayList arrayList0 = new ArrayList(collection0.size());
                                L2.i i0 = new L2.i();
                                for(Object object1: collection0) {
                                    N1.c c1 = (N1.c)object1;
                                    int v = this.l(c1, c0, e0).c();
                                    boolean z = !o.e(c1.c()) && o.c(o.l, c1, c0) == null;
                                    switch(i.b(v)) {
                                        case 0: {
                                            if(z) {
                                                i0.add(c1);
                                            }
                                            arrayList0.add(c1);
                                            continue;
                                        }
                                        case 2: {
                                            if(z) {
                                                m0.d(c1, c0);
                                            }
                                            break;
                                        }
                                        default: {
                                            continue;
                                        }
                                    }
                                    arrayList0.add(c1);
                                }
                                m0.p(c0, i0);
                                linkedHashSet0.removeAll(arrayList0);
                                continue;
                            }
                            l.a(59);
                            throw null;
                        }
                        if(linkedHashSet0.size() >= 2) {
                            Object object2 = linkedHashSet0.iterator().next();
                            j j0 = ((N1.c)object2).l();
                            if(!linkedHashSet0.isEmpty()) {
                                for(Object object3: linkedHashSet0) {
                                    if(((N1.c)object3).l() == j0) {
                                        continue;
                                    }
                                    LinkedList linkedList0 = new LinkedList(linkedHashSet0);
                                    while(!linkedList0.isEmpty()) {
                                        N1.c c2 = null;
                                        for(Object object4: linkedList0) {
                                            N1.c c3 = (N1.c)object4;
                                            if(c2 == null) {
                                                c2 = c3;
                                            }
                                            else {
                                                Integer integer0 = o.b(c2.c(), c3.c());
                                                if(integer0 != null && ((int)integer0) < 0) {
                                                    c2 = c3;
                                                }
                                            }
                                        }
                                        z1.i.b(c2);
                                        l.e(l.g(c2, linkedList0, new o2.i(1), new o2.j(m0, c2)), e0, m0);
                                    }
                                    return;
                                }
                            }
                        }
                        for(Object object5: linkedHashSet0) {
                            l.e(Collections.singleton(((N1.c)object5)), e0, m0);
                        }
                        return;
                    }
                    l.a(55);
                    throw null;
                }
                l.a(54);
                throw null;
            }
            l.a(53);
            throw null;
        }
        l.a(52);
        throw null;
    }

    public static k i(b b0, b b1) {
        k k0;
        int v = 0;
        if(b0 != null) {
            if(b1 != null) {
                if(b0 instanceof t && !(b1 instanceof t) || b0 instanceof L && !(b1 instanceof L)) {
                    return k.d("Member kind mismatch");
                }
                if(!(b0 instanceof t) && !(b0 instanceof L)) {
                    throw new IllegalArgumentException("This type of CallableDescriptor cannot be checked for overridability: " + b0);
                }
                if(!b0.getName().equals(b1.getName())) {
                    return k.d("Name mismatch");
                }
                int v1 = b0.g0() == null ? 1 : 0;
                if(b1.g0() == null) {
                    v = 1;
                }
                if(v1 != v) {
                    k0 = k.d("Receiver presence mismatch");
                    return k0 == null ? null : k0;
                }
                k0 = b0.y0().size() == b1.y0().size() ? null : k.d("Value parameter number mismatch");
                return k0 == null ? null : k0;
            }
            l.a(41);
            throw null;
        }
        l.a(40);
        throw null;
    }

    public static int j(b b0, b b1) {
        int v = l.c.l(b1, b0, null).c();
        int v1 = l.c.m(b0, b1, null, false).c();
        if(v == 1 && v1 == 1) {
            return 1;
        }
        return v == 3 || v1 == 3 ? 3 : 2;
    }

    public static boolean k(b b0, b b1) {
        if(b0 != null) {
            if(b1 != null) {
                x x0 = b0.o();
                x x1 = b1.o();
                if(l.p(b0, b1)) {
                    List list0 = b0.t();
                    List list1 = b1.t();
                    K k0 = l.c.f(list0, list1);
                    if(b0 instanceof t) {
                        return l.o(b0, x0, b1, x1, k0);
                    }
                    if(!(b0 instanceof L)) {
                        throw new IllegalArgumentException("Unexpected callable: " + b0.getClass());
                    }
                    M m0 = ((L)b0).e();
                    M m1 = ((L)b1).e();
                    if((m0 == null || m1 == null ? true : l.p(m0, m1))) {
                        return !((L)b0).Y() || !((L)b1).Y() ? (((L)b0).Y() || !((L)b1).Y()) && l.o(b0, x0, b1, x1, k0) : d.g(k0, x0.L0(), x1.L0());
                    }
                }
                return false;
            }
            l.a(68);
            throw null;
        }
        l.a(67);
        throw null;
    }

    public final k l(b b0, b b1, e e0) {
        if(b0 != null) {
            if(b1 != null) {
                return this.m(b0, b1, e0, false);
            }
            l.a(20);
            throw null;
        }
        l.a(19);
        throw null;
    }

    public final k m(b b0, b b1, e e0, boolean z) {
        if(b0 != null) {
            if(b1 != null) {
                k k0 = this.n(b0, b1, z);
                boolean z1 = k0.c() == 1;
                List list0 = l.b;
                for(Object object0: list0) {
                    f f0 = (f)object0;
                    if(f0.b() != 1 && (!z1 || f0.b() != 2)) {
                        switch(i.b(f0.a(b0, b1, e0))) {
                            case 0: {
                                z1 = true;
                                break;
                            }
                            case 1: {
                                return k.b("External condition failed");
                            }
                            case 2: {
                                return k.d("External condition");
                            }
                        }
                    }
                }
                if(!z1) {
                    return k0;
                }
                for(Object object1: list0) {
                    f f1 = (f)object1;
                    if(f1.b() != 1) {
                        continue;
                    }
                    switch(i.b(f1.a(b0, b1, e0))) {
                        case 0: {
                            throw new IllegalStateException("Contract violation in " + f1.getClass().getName() + " condition. It\'s not supposed to end with success");
                        }
                        case 1: {
                            return k.b("External condition failed");
                        }
                        case 2: {
                            break;
                        }
                        default: {
                            continue;
                        }
                    }
                    return k.d("External condition");
                }
                k k1 = k.b;
                if(k1 != null) {
                    return k1;
                }
                k.a(0);
                throw null;
            }
            l.a(23);
            throw null;
        }
        l.a(22);
        throw null;
    }

    public final k n(b b0, b b1, boolean z) {
        if(b0 != null) {
            if(b1 != null) {
                k k0 = l.i(b0, b1);
                if(k0 != null) {
                    return k0;
                }
                ArrayList arrayList0 = l.d(b0);
                ArrayList arrayList1 = l.d(b1);
                List list0 = b0.t();
                List list1 = b1.t();
                if(list0.size() != list1.size()) {
                    for(int v = 0; v < arrayList0.size(); ++v) {
                        x x0 = (x)arrayList0.get(v);
                        x x1 = (x)arrayList1.get(v);
                        if(!D2.d.a.a(x0, x1)) {
                            return k.d("Type parameter number mismatch");
                        }
                    }
                    return k.b("Type parameter number mismatch");
                }
                K k1 = this.f(list0, list1);
                int v1 = 0;
                while(v1 < list0.size()) {
                    Q q0 = (Q)list0.get(v1);
                    Q q1 = (Q)list1.get(v1);
                    if(q0 != null) {
                        if(q1 != null) {
                            List list2 = q0.getUpperBounds();
                            ArrayList arrayList2 = new ArrayList(q1.getUpperBounds());
                            if(list2.size() == arrayList2.size()) {
                                Iterator iterator0 = list2.iterator();
                            label_30:
                                while(iterator0.hasNext()) {
                                    Object object0 = iterator0.next();
                                    ListIterator listIterator0 = arrayList2.listIterator();
                                    while(true) {
                                        if(!listIterator0.hasNext()) {
                                            return k.d("Type parameter bounds mismatch");
                                        }
                                        if(!l.b(((x)object0), ((x)listIterator0.next()), k1)) {
                                            continue;
                                        }
                                        listIterator0.remove();
                                        continue label_30;
                                    }
                                }
                                ++v1;
                                continue;
                            }
                            return k.d("Type parameter bounds mismatch");
                        }
                        l.a(50);
                        throw null;
                    }
                    l.a(49);
                    throw null;
                }
                for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
                    if(!l.b(((x)arrayList0.get(v2)), ((x)arrayList1.get(v2)), k1)) {
                        return k.d("Value parameter type mismatch");
                    }
                }
                if(b0 instanceof t && b1 instanceof t && ((t)b0).i() != ((t)b1).i()) {
                    return k.b("Incompatible suspendability");
                }
                if(z) {
                    x x2 = b0.o();
                    x x3 = b1.o();
                    if(x2 != null && x3 != null && (!C2.c.i(x3) || !C2.c.i(x2))) {
                        b0 b00 = x3.L0();
                        b0 b01 = x2.L0();
                        if(!d.n(d.a, k1, b00, b01)) {
                            return k.b("Return type mismatch");
                        }
                    }
                }
                k k2 = k.b;
                if(k2 != null) {
                    return k2;
                }
                k.a(0);
                throw null;
            }
            l.a(0x1F);
            throw null;
        }
        l.a(30);
        throw null;
    }

    public static boolean o(b b0, x x0, b b1, x x1, K k0) {
        if(b0 != null) {
            if(x0 != null) {
                if(b1 != null) {
                    if(x1 != null) {
                        b0 b00 = x0.L0();
                        b0 b01 = x1.L0();
                        return d.n(d.a, k0, b00, b01);
                    }
                    l.a(76);
                    throw null;
                }
                l.a(75);
                throw null;
            }
            l.a(74);
            throw null;
        }
        l.a(73);
        throw null;
    }

    public static boolean p(b b0, b b1) {
        if(b0 != null) {
            if(b1 != null) {
                Integer integer0 = o.b(b0.c(), b1.c());
                return integer0 == null || ((int)integer0) >= 0;
            }
            l.a(70);
            throw null;
        }
        l.a(69);
        throw null;
    }

    public static boolean q(b b0, b b1) {
        if(b0 != null) {
            if(b1 != null) {
                boolean z = b0.equals(b1);
                o2.c c0 = o2.c.a;
                if(z || !c0.c(b0.a(), b1.a(), false)) {
                    b b2 = b1.a();
                    LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                    o2.e.b(b0.a(), linkedHashSet0);
                    for(Object object0: linkedHashSet0) {
                        if(!c0.c(b2, ((b)object0), false)) {
                            continue;
                        }
                        return true;
                    }
                    return false;
                }
                return true;
            }
            l.a(14);
            throw null;
        }
        l.a(13);
        throw null;
    }

    public static void r(N1.c c0, K1.g g0) {
        n n3;
        n n2;
        n n1;
        n n0;
        if(c0 != null) {
            for(Object object0: c0.p()) {
                N1.c c1 = (N1.c)object0;
                if(c1.c() == o.g) {
                    l.r(c1, g0);
                }
            }
            if(c0.c() == o.g) {
                Collection collection0 = c0.p();
                if(collection0 == null) {
                    l.a(109);
                    throw null;
                }
                if(collection0.isEmpty()) {
                    n0 = o.j;
                }
                else {
                    Iterator iterator1 = collection0.iterator();
                    do {
                        n1 = null;
                    label_16:
                        if(!iterator1.hasNext()) {
                            goto label_25;
                        }
                        Object object1 = iterator1.next();
                        n2 = ((N1.c)object1).c();
                        if(n1 == null) {
                            n1 = n2;
                            goto label_16;
                        }
                        Integer integer0 = o.b(n2, n1);
                    }
                    while(integer0 == null);
                    if(((int)integer0) <= 0) {
                        goto label_16;
                    }
                    n1 = n2;
                    goto label_16;
                label_25:
                    if(n1 != null) {
                        for(Object object2: collection0) {
                            Integer integer1 = o.b(n1, ((N1.c)object2).c());
                            if(integer1 != null && ((int)integer1) >= 0) {
                                continue;
                            }
                            goto label_34;
                        }
                        n0 = n1;
                        goto label_35;
                    }
                label_34:
                    n0 = null;
                }
            label_35:
                if(n0 == null) {
                    n0 = null;
                }
                else if(c0.n0() == 2) {
                    for(Object object3: collection0) {
                        if(((N1.c)object3).j() != 4 && !((N1.c)object3).c().equals(n0)) {
                            n0 = null;
                            break;
                        }
                    }
                }
                else {
                    n0 = o.f(n0.a.c());
                }
                if(n0 == null) {
                    if(g0 != null) {
                        g0.l(c0);
                    }
                    n3 = o.e;
                }
                else {
                    n3 = n0;
                }
                if(c0 instanceof Q1.K) {
                    if(n3 != null) {
                        ((Q1.K)c0).r = n3;
                        for(Object object4: ((L)c0).v()) {
                            l.r(((N1.K)object4), (n0 == null ? null : g0));
                        }
                        return;
                    }
                    Q1.K.H0(20);
                    throw null;
                }
                if(c0 instanceof v) {
                    if(n3 != null) {
                        ((v)c0).t = n3;
                        return;
                    }
                    v.H0(10);
                    throw null;
                }
                ((I)c0).s = n3;
                if(n3 != ((I)c0).S0().c()) {
                    ((I)c0).m = false;
                    return;
                }
            }
            return;
        }
        l.a(107);
        throw null;
    }

    public static Object s(Collection collection0, y1.b b0) {
        if(collection0.size() == 1) {
            Object object0 = n1.l.D(collection0);
            if(object0 != null) {
                return object0;
            }
            l.a(80);
            throw null;
        }
        ArrayList arrayList0 = new ArrayList(2);
        ArrayList arrayList1 = new ArrayList(n1.o.u(collection0));
        for(Object object1: collection0) {
            arrayList1.add(b0.l(object1));
        }
        Object object2 = n1.l.D(collection0);
        b b1 = (b)b0.l(object2);
        for(Object object3: collection0) {
            b b2 = (b)b0.l(object3);
            if(b2 != null) {
                for(Object object4: arrayList1) {
                    if(l.k(b2, ((b)object4))) {
                        continue;
                    }
                    goto label_26;
                }
                arrayList0.add(object3);
            label_26:
                if(!l.k(b2, b1) || l.k(b1, b2)) {
                    continue;
                }
                object2 = object3;
                continue;
            }
            l.a(71);
            throw null;
        }
        if(arrayList0.isEmpty()) {
            if(object2 != null) {
                return object2;
            }
            l.a(81);
            throw null;
        }
        if(arrayList0.size() == 1) {
            Object object5 = n1.l.D(arrayList0);
            if(object5 != null) {
                return object5;
            }
            l.a(82);
            throw null;
        }
        Object object6 = null;
        for(Object object7: arrayList0) {
            if(!C2.c.j(((b)b0.l(object7)).o())) {
                object6 = object7;
                break;
            }
        }
        if(object6 != null) {
            return object6;
        }
        Object object8 = n1.l.D(arrayList0);
        if(object8 != null) {
            return object8;
        }
        l.a(84);
        throw null;
    }
}

