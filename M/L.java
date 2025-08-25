package M;

import A2.m;
import W2.a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import q1.d;
import s1.f;
import y1.b;
import z1.p;
import z1.s;

public final class l extends f implements b {
    public Object m;
    public Serializable n;
    public Object o;
    public Object p;
    public Iterator q;
    public int r;
    public int s;
    public final N t;
    public final m u;

    public l(N n0, m m0, d d0) {
        this.t = n0;
        this.u = m0;
        super(1, d0);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        return new l(this.t, this.u, ((d)object0)).n(m1.m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        Object object1;
        p p0;
        s s0;
        a a1;
        a a2;
        p p1;
        s s1;
        k k0;
        Iterator iterator0;
        a a3;
        p p2;
        s s3;
        s s2;
        r1.a a0 = r1.a.i;
        m m0 = this.u;
        N n0 = this.t;
        switch(this.s) {
            case 0: {
                b.a.i0(object0);
                a3 = new W2.d();
                p2 = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
                s2 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
                this.m = a3;
                this.n = p2;
                this.o = s2;
                this.p = s2;
                this.s = 1;
                object0 = N.e(n0, true, this);
                if(object0 != a0) {
                    s3 = s2;
                label_39:
                    s2.i = ((c)object0).b;
                    k k1 = new k(a3, p2, s3, n0);
                    List list0 = (List)m0.l;
                    if(list0 != null) {
                        a2 = a3;
                        p1 = p2;
                        s1 = s3;
                        k0 = k1;
                        iterator0 = list0.iterator();
                    label_48:
                        while(iterator0.hasNext()) {
                            Object object2 = iterator0.next();
                            this.m = a2;
                            this.n = p1;
                            this.o = s1;
                            this.p = k0;
                            this.q = iterator0;
                            this.s = 2;
                            if(((y1.c)object2).k(k0, this) == a0) {
                                return a0;
                            }
                            if(false) {
                                break;
                            }
                        }
                        s3 = s1;
                        p2 = p1;
                        a3 = a2;
                    }
                    m0.l = null;
                    this.m = p2;
                    this.n = s3;
                    this.o = a3;
                    this.p = null;
                    this.q = null;
                    this.s = 3;
                    a1 = (W2.d)a3;
                    if(((W2.d)a1).c(this) != a0) {
                        s0 = s3;
                        p0 = p2;
                    label_73:
                        p0.i = true;
                        ((W2.d)a1).e(null);
                        object1 = s0.i;
                        int v1 = object1 == null ? 0 : object1.hashCode();
                        X x0 = n0.f();
                        this.m = object1;
                        this.n = null;
                        this.o = null;
                        this.r = v1;
                        this.s = 4;
                        Integer integer0 = x0.a();
                        if(integer0 != a0) {
                            return new c(v1, integer0.intValue(), object1);
                        }
                    }
                }
                break;
            }
            case 1: {
                s2 = (s)this.p;
                s3 = (s)this.o;
                p2 = (p)this.n;
                a3 = (a)this.m;
                b.a.i0(object0);
                goto label_39;
            }
            case 2: {
                iterator0 = this.q;
                k0 = (k)this.p;
                s1 = (s)this.o;
                p1 = (p)this.n;
                a2 = (a)this.m;
                b.a.i0(object0);
                goto label_48;
            }
            case 3: {
                a1 = (a)this.o;
                s0 = (s)this.n;
                p0 = (p)this.m;
                b.a.i0(object0);
                goto label_73;
            }
            case 4: {
                int v = this.r;
                object1 = this.m;
                b.a.i0(object0);
                return new c(v, ((Number)object0).intValue(), object1);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return a0;
    }
}

