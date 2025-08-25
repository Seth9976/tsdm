package S2;

import O2.Q;
import O2.a0;
import O2.u;
import R2.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m1.h;
import n1.l;
import n1.o;
import q1.d;
import q1.i;
import q1.j;
import r1.a;
import s1.b;
import s1.c;

public final class n extends b implements e {
    public final e l;
    public final i m;
    public final int n;
    public i o;
    public d p;

    public n(e e0, i i0) {
        super(k.i, j.i);
        this.l = e0;
        this.m = i0;
        this.n = ((Number)i0.k(0, m.j)).intValue();
    }

    @Override  // R2.e
    public final Object a(Object object0, d d0) {
        try {
            Object object1 = this.p(d0, object0);
            return object1 == a.i ? object1 : m1.m.a;
        }
        catch(Throwable throwable0) {
            this.o = new S2.i(throwable0, d0.getContext());
            throw throwable0;
        }
    }

    @Override  // s1.b
    public final i getContext() {
        i i0 = this.o;
        return i0 == null ? j.i : i0;
    }

    // 去混淆评级： 低(20)
    @Override  // s1.b
    public final c h() {
        return this.p instanceof c ? ((c)this.p) : null;
    }

    @Override  // s1.b
    public final StackTraceElement i() {
        return null;
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        Throwable throwable0 = h.a(object0);
        if(throwable0 != null) {
            this.o = new S2.i(throwable0, this.getContext());
        }
        d d0 = this.p;
        if(d0 != null) {
            d0.resumeWith(object0);
        }
        return a.i;
    }

    public final Object p(d d0, Object object0) {
        String s2;
        Comparable comparable0;
        List list0;
        i i0 = d0.getContext();
        Q q0 = (Q)i0.e(u.j);
        if(q0 != null && !q0.c()) {
            throw ((a0)q0).x();
        }
        int v = 0;
        i i1 = this.o;
        if(i1 != i0) {
            if(i1 instanceof S2.i) {
                String s = "\n            Flow exception transparency is violated:\n                Previous \'emit\' call has thrown exception " + ((S2.i)i1).i + ", but then emission attempt of value \'" + object0 + "\' has been detected.\n                Emissions from \'catch\' blocks are prohibited in order to avoid unspecified behaviour, \'Flow.catch\' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ";
                z1.i.e(s, "<this>");
                N2.c c0 = new N2.c(s);
                if(c0.hasNext()) {
                    Object object1 = c0.next();
                    if(c0.hasNext()) {
                        ArrayList arrayList0 = new ArrayList();
                        arrayList0.add(object1);
                        while(c0.hasNext()) {
                            Object object2 = c0.next();
                            arrayList0.add(object2);
                        }
                        list0 = arrayList0;
                    }
                    else {
                        list0 = n1.m.j(object1);
                    }
                }
                else {
                    list0 = n1.u.i;
                }
                ArrayList arrayList1 = new ArrayList();
                for(Object object3: list0) {
                    if(!N2.m.U(((String)object3))) {
                        arrayList1.add(object3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(o.u(arrayList1));
                for(Object object4: arrayList1) {
                    String s1 = (String)object4;
                    int v1 = s1.length();
                    int v2 = 0;
                    while(true) {
                        if(v2 < v1) {
                            if(b.a.R(s1.charAt(v2))) {
                                ++v2;
                                continue;
                            }
                            else {
                                break;
                            }
                        }
                        v2 = -1;
                        break;
                    }
                    if(v2 == -1) {
                        v2 = s1.length();
                    }
                    arrayList2.add(v2);
                }
                Iterator iterator2 = arrayList2.iterator();
                if(iterator2.hasNext()) {
                    Object object5 = iterator2.next();
                    comparable0 = (Comparable)object5;
                    while(iterator2.hasNext()) {
                        Object object6 = iterator2.next();
                        Comparable comparable1 = (Comparable)object6;
                        if(comparable0.compareTo(comparable1) > 0) {
                            comparable0 = comparable1;
                        }
                    }
                }
                else {
                    comparable0 = null;
                }
                int v3 = ((Integer)comparable0) == null ? 0 : ((int)(((Integer)comparable0)));
                int v4 = s.length();
                int v5 = n1.n.p(list0);
                ArrayList arrayList3 = new ArrayList();
                for(Object object7: list0) {
                    if(v >= 0) {
                        if(v != 0 && v != v5 || !N2.m.U(((String)object7))) {
                            z1.i.e(((String)object7), "<this>");
                            if(v3 < 0) {
                                throw new IllegalArgumentException(("Requested character count " + v3 + " is less than zero.").toString());
                            }
                            int v6 = ((String)object7).length();
                            if(v3 <= v6) {
                                v6 = v3;
                            }
                            s2 = ((String)object7).substring(v6);
                            z1.i.d(s2, "substring(...)");
                        }
                        else {
                            s2 = null;
                        }
                        if(s2 != null) {
                            arrayList3.add(s2);
                        }
                        ++v;
                        continue;
                    }
                    n1.n.t();
                    throw null;
                }
                StringBuilder stringBuilder0 = new StringBuilder(v4);
                l.J(arrayList3, stringBuilder0, "\n", null, null, null, 0x7C);
                throw new IllegalStateException(stringBuilder0.toString().toString());
            }
            if(((Number)i0.k(0, new q(this))).intValue() != this.n) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.m + ",\n\t\tbut emission happened in " + i0 + ".\n\t\tPlease refer to \'flow\' documentation or use \'flowOn\' instead").toString());
            }
            this.o = i0;
        }
        this.p = d0;
        z1.i.c(this.l, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        p.a.getClass();
        Object object8 = this.l.a(object0, this);
        if(!z1.i.a(object8, a.i)) {
            this.p = null;
        }
        return object8;
    }
}

