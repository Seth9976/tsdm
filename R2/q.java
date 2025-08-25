package R2;

import N1.y;
import O2.Q;
import O2.a0;
import O2.f;
import O2.u;
import S2.b;
import S2.c;
import S2.h;
import S2.j;
import S2.l;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import m1.m;
import r1.a;
import z1.i;

public final class q extends b implements d, e, j {
    private volatile Object _state;
    public int l;
    public static final AtomicReferenceFieldUpdater m;

    static {
        q.m = AtomicReferenceFieldUpdater.newUpdater(q.class, Object.class, "_state");
    }

    public q(Object object0) {
        this._state = object0;
    }

    @Override  // R2.d
    public final Object U(e e0, q1.d d0) {
        s s0;
        q q0;
        m m0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0;
        c c0;
        a a0;
        Object object0;
        p p0;
        if(d0 instanceof p) {
            p0 = (p)d0;
            int v = p0.s;
            if((v & 0x80000000) == 0) {
                p0 = new p(this, d0);
            }
            else {
                p0.s = v ^ 0x80000000;
            }
        }
        else {
            p0 = new p(this, d0);
        }
        try {
            object0 = p0.q;
            a0 = a.i;
            switch(p0.s) {
                case 0: {
                    goto label_13;
                }
                case 1: {
                    goto label_45;
                }
                case 2: {
                    goto label_54;
                }
                case 3: {
                    goto label_61;
                }
            }
        }
        catch(Throwable throwable0) {
            q0.b(s0);
            throw throwable0;
        }
        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
    label_13:
        b.a.i0(object0);
        synchronized(this) {
            c[] arr_c = this.i;
            if(arr_c == null) {
                arr_c = new s[2];
                this.i = arr_c;
            }
            else if(this.j >= arr_c.length) {
                Object[] arr_object = Arrays.copyOf(arr_c, arr_c.length * 2);
                i.d(arr_object, "copyOf(this, newSize)");
                this.i = (c[])arr_object;
                arr_c = (c[])arr_object;
            }
            int v2 = this.k;
            do {
                c0 = arr_c[v2];
                if(c0 == null) {
                    c0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
                    arr_c[v2] = c0;
                }
                ++v2;
                v2 = v2 < arr_c.length ? v2 + 1 : 0;
                atomicReferenceFieldUpdater0 = s.a;
            }
            while(atomicReferenceFieldUpdater0.get(((s)c0)) != null);
            atomicReferenceFieldUpdater0.set(((s)c0), r.a);
            this.k = v2;
            ++this.j;
        }
        e e1 = e0;
        q0 = this;
        s0 = (s)c0;
        goto label_49;
        try {
        label_45:
            s0 = p0.n;
            e1 = p0.m;
            q0 = p0.l;
            b.a.i0(object0);
        label_49:
            i.b(p0.j);
            Q q1 = (Q)p0.j.e(u.j);
            e e2 = e1;
            Object object1 = null;
            goto label_68;
        label_54:
            Object object2 = p0.p;
            q1 = p0.o;
            s0 = p0.n;
            e2 = p0.m;
            q0 = p0.l;
            b.a.i0(object0);
            goto label_79;
        label_61:
            Object object3 = p0.p;
            q1 = p0.o;
            s0 = p0.n;
            e2 = p0.m;
            q0 = p0.l;
            b.a.i0(object0);
            object1 = object3;
        alab1:
            while(true) {
                while(true) {
                label_68:
                    object2 = q.m.get(q0);
                    if(q1 != null && !q1.c()) {
                        throw ((a0)q1).x();
                    }
                    if(object1 == null || !object1.equals(object2)) {
                        p0.l = q0;
                        p0.m = e2;
                        p0.n = s0;
                        p0.o = q1;
                        p0.p = object2;
                        p0.s = 2;
                        if(e2.a((object2 == l.a ? null : object2), p0) == a0) {
                            break alab1;
                        }
                    label_79:
                        object1 = object2;
                    }
                    s0.getClass();
                    y y0 = r.a;
                    Object object4 = s.a.getAndSet(s0, y0);
                    i.b(object4);
                    if(object4 == r.b) {
                        break;
                    }
                    p0.l = q0;
                    p0.m = e2;
                    p0.n = s0;
                    p0.o = q1;
                    p0.p = object1;
                    p0.s = 3;
                    f f0 = new f(1, n1.j.q(p0));
                    f0.s();
                    while(true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = s.a;
                        boolean z = atomicReferenceFieldUpdater1.compareAndSet(s0, y0, f0);
                        m0 = m.a;
                        if(z) {
                            break;
                        }
                        if(atomicReferenceFieldUpdater1.get(s0) != y0) {
                            f0.resumeWith(m0);
                            break;
                        }
                    }
                    Object object5 = f0.r();
                    if(object5 == a.i) {
                        m0 = object5;
                    }
                    if(m0 != a0) {
                        break;
                    }
                    break alab1;
                }
            }
            return a0;
        }
        catch(Throwable throwable0) {
            q0.b(s0);
            throw throwable0;
        }
    }

    @Override  // R2.e
    public final Object a(Object object0, q1.d d0) {
        if(object0 == null) {
            object0 = l.a;
        }
        this.d(null, object0);
        return m.a;
    }

    public final Object c() {
        Object object0 = q.m.get(this);
        return object0 == l.a ? null : object0;
    }

    public final boolean d(Object object0, Object object1) {
        int v4;
        c[] arr_c;
        int v1;
        int v;
        synchronized(this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = q.m;
            Object object2 = atomicReferenceFieldUpdater0.get(this);
            if(object0 == null || i.a(object2, object0)) {
                if(!i.a(object2, object1)) {
                    atomicReferenceFieldUpdater0.set(this, object1);
                    v = this.l;
                    if((v & 1) == 0) {
                        v1 = v + 1;
                        this.l = v1;
                        arr_c = this.i;
                        goto label_11;
                    }
                    this.l = v + 2;
                    return true;
                }
                return true;
            }
            return false;
        }
    label_11:
        while(true) {
            s[] arr_s = (s[])arr_c;
            if(arr_s != null) {
                int v2 = arr_s.length;
                int v3 = 0;
                while(v3 < v2) {
                    s s0 = arr_s[v3];
                    if(s0 != null) {
                    alab1:
                        while(true) {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = s.a;
                            Object object3 = atomicReferenceFieldUpdater1.get(s0);
                            if(object3 == null) {
                                break;
                            }
                            y y0 = r.b;
                            if(object3 == y0) {
                                break;
                            }
                            y y1 = r.a;
                            if(object3 == y1) {
                                while(true) {
                                    if(atomicReferenceFieldUpdater1.compareAndSet(s0, object3, y0)) {
                                        break alab1;
                                    }
                                    if(atomicReferenceFieldUpdater1.get(s0) == object3) {
                                        continue;
                                    }
                                    continue alab1;
                                }
                            }
                        label_29:
                            if(atomicReferenceFieldUpdater1.compareAndSet(s0, object3, y1)) {
                                ((f)object3).resumeWith(m.a);
                            }
                            else {
                                if(atomicReferenceFieldUpdater1.get(s0) != object3) {
                                    continue;
                                }
                                if(false) {
                                    break;
                                }
                                goto label_29;
                            }
                            break;
                        }
                    }
                    ++v3;
                }
            }
            synchronized(this) {
                v4 = this.l;
                if(v4 == v1) {
                    break;
                }
            }
            arr_c = this.i;
            v1 = v4;
        }
        this.l = v1 + 1;
        return true;
    }

    @Override  // S2.j
    public final d o(q1.i i0, int v, int v1) {
        return (v >= 0 && v < 2 || v == -2) && v1 == 2 || (v == -3 || v == 0) && v1 == 1 ? this : new h(this, i0, v, v1);
    }
}

