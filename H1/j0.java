package H1;

import N1.L;
import N1.j;
import O2.p;
import Q1.t;
import W1.w;
import g2.G;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import k2.d;
import k2.h;
import l2.b;
import l2.f;
import n1.l;
import o2.e;
import y1.a;
import z1.i;
import z1.k;

public final class j0 extends k implements a {
    public final int j;
    public final k0 k;

    public j0(k0 k00, int v) {
        this.j = v;
        this.k = k00;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        Class class0;
        boolean z1;
        k0 k00 = this.k;
        L0.a a0 = null;
        boolean z = true;
        if(this.j != 0) {
            t0 t00 = w0.b(k00.s());
            if(t00 instanceof n) {
                G g0 = ((n)t00).k;
                d d0 = h.b(g0, ((n)t00).m, ((n)t00).n, true);
                if(d0 != null) {
                    L l0 = ((n)t00).j;
                    if(l0.n0() == 2) {
                        z = false;
                    }
                    else {
                        j j0 = l0.l();
                        if(j0 == null) {
                            throw new IllegalArgumentException("Argument for @NotNull parameter \'companionObject\' of kotlin/reflect/jvm/internal/impl/load/java/DescriptorsJvmAbiUtil.isClassCompanionObjectWithBackingFieldsInOuter must not be null");
                        }
                        if(e.l(j0)) {
                            j j1 = j0.l();
                            if(!e.n(j1, 1) && !e.n(j1, 3)) {
                                goto label_26;
                            }
                            else {
                                if(e.l(((N1.e)j0))) {
                                    b b0 = s2.d.f(((N1.e)j0));
                                    b b1 = b0 == null ? null : b0.f();
                                    z1 = l.A(K1.d.a, b1);
                                }
                                else {
                                    z1 = false;
                                }
                                if(z1) {
                                    goto label_26;
                                }
                            }
                        }
                        else {
                        label_26:
                            if(e.l(l0.l())) {
                                t t0 = l0.t0();
                                if(!(t0 == null || !t0.s().h(w.a) ? l0.s().h(w.a) : true)) {
                                    z = false;
                                }
                            }
                            else {
                                z = false;
                            }
                        }
                    }
                    D d1 = k00.j;
                    if(z || h.d(g0)) {
                        class0 = d1.c().getEnclosingClass();
                    }
                    else {
                        j j2 = l0.l();
                        class0 = j2 instanceof N1.e ? y0.j(((N1.e)j2)) : d1.c();
                    }
                    if(class0 != null) {
                        try {
                            return class0.getDeclaredField(d0.n);
                        }
                        catch(NoSuchFieldException unused_ex) {
                        }
                    }
                }
            }
            else {
                if(t00 instanceof H1.l) {
                    return ((H1.l)t00).j;
                }
                if(!(t00 instanceof m) && !(t00 instanceof o)) {
                    throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            return null;
        }
        D d2 = k00.j;
        d2.getClass();
        String s = k00.k;
        i.e(s, "name");
        String s1 = k00.l;
        i.e(s1, "signature");
        D.i.getClass();
        Matcher matcher0 = D.i.i.matcher(s1);
        i.d(matcher0, "matcher(...)");
        if(matcher0.matches()) {
            a0 = new L0.a(matcher0, s1);
        }
        if(a0 != null) {
            if(((N2.d)a0.k) == null) {
                a0.k = new N2.d(a0);
            }
            N2.d d3 = (N2.d)a0.k;
            i.b(d3);
            String s2 = (String)d3.get(1);
            L l1 = d2.i(Integer.parseInt(s2));
            if(l1 == null) {
                StringBuilder stringBuilder0 = d2.b.h("Local property #", s2, " not found in ");
                stringBuilder0.append(d2.c());
                throw new p0(stringBuilder0.toString(), 0);
            }
            return l1;
        }
        Collection collection0 = d2.l(f.e(s));
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: collection0) {
            if(i.a(w0.b(((L)object0)).f(), s1)) {
                arrayList0.add(object0);
            }
        }
        if(arrayList0.isEmpty()) {
            throw new p0("Property \'" + s + "\' (JVM signature: " + s1 + ") not resolved in " + d2, 0);
        }
        if(arrayList0.size() != 1) {
            LinkedHashMap linkedHashMap0 = new LinkedHashMap();
            for(Object object1: arrayList0) {
                N1.n n0 = ((L)object1).c();
                ArrayList arrayList1 = linkedHashMap0.get(n0);
                if(arrayList1 == null) {
                    arrayList1 = new ArrayList();
                    linkedHashMap0.put(n0, arrayList1);
                }
                arrayList1.add(object1);
            }
            TreeMap treeMap0 = new TreeMap(new H1.f(2));
            treeMap0.putAll(linkedHashMap0);
            Collection collection1 = treeMap0.values();
            i.d(collection1, "properties\n             …\n                }.values");
            List list0 = (List)l.L(collection1);
            if(list0.size() == 1) {
                return (L)l.E(list0);
            }
            String s3 = l.K(d2.l(f.e(s)), "\n", null, null, H1.b.p, 30);
            throw new p0("Property \'" + s + "\' (JVM signature: " + s1 + ") not resolved in " + d2 + ':' + (s3.length() == 0 ? " no members found" : "\n" + s3), 0);
        }
        return (L)l.T(arrayList0);
    }
}

