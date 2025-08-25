package androidx.lifecycle;

import R2.q;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicReference;
import q.a;
import q.b;
import q.c;
import q.e;
import z1.i;

public final class t extends m {
    public final boolean a;
    public a b;
    public l c;
    public final WeakReference d;
    public int e;
    public boolean f;
    public boolean g;
    public final ArrayList h;
    public final q i;

    public t(r r0) {
        new AtomicReference(null);
        this.a = true;
        this.b = new a();
        this.c = l.j;
        this.h = new ArrayList();
        this.d = new WeakReference(r0);
        this.i = new q(l.j);
    }

    @Override  // androidx.lifecycle.m
    public final void a(androidx.lifecycle.q q0) {
        k k0;
        s s1;
        p p0;
        ArrayList arrayList0 = this.h;
        i.e(q0, "observer");
        this.d("addObserver");
        l l0 = this.c == l.i ? l.i : l.j;
        s s0 = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        boolean z = false;
        if(q0 instanceof p && q0 instanceof DefaultLifecycleObserver) {
            p0 = new f(((DefaultLifecycleObserver)q0), ((p)q0));
        }
        else if(q0 instanceof DefaultLifecycleObserver) {
            p0 = new f(((DefaultLifecycleObserver)q0), null);
        }
        else if(q0 instanceof p) {
            p0 = (p)q0;
        }
        else {
            Class class0 = q0.getClass();
            if(u.b(class0) == 2) {
                Object object0 = u.b.get(class0);
                i.b(object0);
                if(((List)object0).size() != 1) {
                    int v = ((List)object0).size();
                    h[] arr_h = new h[v];
                    if(v <= 0) {
                        p0 = new d(arr_h);
                        goto label_30;
                    }
                    u.a(((Constructor)((List)object0).get(0)), q0);
                    throw null;
                }
                u.a(((Constructor)((List)object0).get(0)), q0);
                throw null;
            }
            else {
                p0 = new f(q0);
            }
        }
    label_30:
        s0.b = p0;
        s0.a = l0;
        a a0 = this.b;
        c c0 = (c)a0.m.get(q0);
        if(c0 == null) {
            HashMap hashMap0 = a0.m;
            c c1 = new c(q0, s0);
            ++a0.l;
            c c2 = a0.j;
            if(c2 == null) {
                a0.i = c1;
            }
            else {
                c2.k = c1;
                c1.l = c2;
            }
            a0.j = c1;
            hashMap0.put(q0, c1);
            s1 = null;
        }
        else {
            s1 = c0.j;
        }
        if(s1 == null) {
            r r0 = (r)this.d.get();
            if(r0 != null) {
                if(this.e != 0 || this.f) {
                    z = true;
                }
                l l1 = this.c(q0);
                ++this.e;
                while(s0.a.compareTo(l1) < 0 && this.b.m.containsKey(q0)) {
                    arrayList0.add(s0.a);
                    l l2 = s0.a;
                    k.Companion.getClass();
                    i.e(l2, "state");
                    int v1 = l2.ordinal();
                    switch(v1) {
                        case 1: {
                            k0 = k.ON_CREATE;
                            break;
                        }
                        case 2: {
                            k0 = k.ON_START;
                            break;
                        }
                        default: {
                            k0 = v1 == 3 ? k.ON_RESUME : null;
                        }
                    }
                    if(k0 == null) {
                        throw new IllegalStateException("no event up from " + s0.a);
                    }
                    s0.a(r0, k0);
                    arrayList0.remove(arrayList0.size() - 1);
                    l1 = this.c(q0);
                }
                if(!z) {
                    this.f();
                }
                --this.e;
            }
        }
    }

    @Override  // androidx.lifecycle.m
    public final void b(androidx.lifecycle.q q0) {
        i.e(q0, "observer");
        this.d("removeObserver");
        a a0 = this.b;
        c c0 = (c)a0.m.get(q0);
        if(c0 != null) {
            --a0.l;
            WeakHashMap weakHashMap0 = a0.k;
            if(!weakHashMap0.isEmpty()) {
                for(Object object0: weakHashMap0.keySet()) {
                    ((e)object0).a(c0);
                }
            }
            c c1 = c0.l;
            if(c1 == null) {
                a0.i = c0.k;
            }
            else {
                c1.k = c0.k;
            }
            c c2 = c0.k;
            if(c2 == null) {
                a0.j = c1;
            }
            else {
                c2.l = c1;
            }
            c0.k = null;
            c0.l = null;
        }
        a0.m.remove(q0);
    }

    public final l c(androidx.lifecycle.q q0) {
        HashMap hashMap0 = this.b.m;
        l l0 = null;
        c c0 = hashMap0.containsKey(q0) ? ((c)hashMap0.get(q0)).l : null;
        l l1 = c0 == null ? null : c0.j.a;
        ArrayList arrayList0 = this.h;
        if(!arrayList0.isEmpty()) {
            l0 = (l)arrayList0.get(arrayList0.size() - 1);
        }
        l l2 = this.c;
        i.e(l2, "state1");
        if(l1 == null || l1.compareTo(l2) >= 0) {
            l1 = l2;
        }
        return l0 == null || l0.compareTo(l1) >= 0 ? l1 : l0;
    }

    public final void d(String s) {
        p.a a0;
        if(this.a) {
            if(p.a.b == null) {
                Class class0 = p.a.class;
                synchronized(class0) {
                    if(p.a.b == null) {
                        p.a.b = new p.a();
                    }
                }
            }
            a0 = p.a.b;
            a0.a.getClass();
            if(Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(("Method " + s + " must be called on the main thread").toString());
            }
        }
    }

    public final void e(k k0) {
        i.e(k0, "event");
        this.d("handleLifecycleEvent");
        l l0 = k0.a();
        l l1 = this.c;
        if(l1 != l0) {
            l l2 = l.i;
            if(l1 == l.j && l0 == l2) {
                throw new IllegalStateException(("State must be at least CREATED to move to " + l0 + ", but was " + this.c + " in component " + this.d.get()).toString());
            }
            this.c = l0;
            if(this.f || this.e != 0) {
                this.g = true;
                return;
            }
            this.f = true;
            this.f();
            this.f = false;
            if(this.c == l2) {
                this.b = new a();
            }
        }
    }

    public final void f() {
        q q2;
        l l6;
        k k1;
        q.d d0;
        k k0;
        r r0 = (r)this.d.get();
        if(r0 == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
    alab1:
        while(true) {
            while(true) {
                a a0 = this.b;
                if(a0.l == 0) {
                    break alab1;
                }
                c c0 = a0.i;
                i.b(c0);
                l l0 = c0.j.a;
                c c1 = this.b.j;
                i.b(c1);
                l l1 = c1.j.a;
                if(l0 == l1 && this.c == l1) {
                    break alab1;
                }
                this.g = false;
                l l2 = this.c;
                c c2 = this.b.i;
                i.b(c2);
                if(l2.compareTo(c2.j.a) < 0) {
                    a a1 = this.b;
                    b b0 = new b(a1.j, a1.i, 1);
                    a1.k.put(b0, Boolean.FALSE);
                    while(b0.hasNext() && !this.g) {
                        Map.Entry map$Entry0 = (Map.Entry)b0.next();
                        i.d(map$Entry0, "next()");
                        androidx.lifecycle.q q0 = (androidx.lifecycle.q)map$Entry0.getKey();
                        s s0 = (s)map$Entry0.getValue();
                        while(s0.a.compareTo(this.c) > 0 && !this.g && this.b.m.containsKey(q0)) {
                            l l3 = s0.a;
                            k.Companion.getClass();
                            i.e(l3, "state");
                            int v = l3.ordinal();
                            switch(v) {
                                case 2: {
                                    k0 = k.ON_DESTROY;
                                    break;
                                }
                                case 3: {
                                    k0 = k.ON_STOP;
                                    break;
                                }
                                default: {
                                    k0 = v == 4 ? k.ON_PAUSE : null;
                                }
                            }
                            if(k0 == null) {
                                throw new IllegalStateException("no event down from " + s0.a);
                            }
                            l l4 = k0.a();
                            this.h.add(l4);
                            s0.a(r0, k0);
                            this.h.remove(this.h.size() - 1);
                        }
                    }
                }
                c c3 = this.b.j;
                if(this.g || c3 == null || this.c.compareTo(c3.j.a) <= 0) {
                    continue alab1;
                }
                else {
                    a a2 = this.b;
                    a2.getClass();
                    d0 = new q.d(a2);
                    a2.k.put(d0, Boolean.FALSE);
                label_52:
                    if(!d0.hasNext() || this.g) {
                        continue;
                    }
                    break;
                }
                q2.d(null, l6);
                return;
            }
            Map.Entry map$Entry1 = (Map.Entry)d0.next();
            androidx.lifecycle.q q1 = (androidx.lifecycle.q)map$Entry1.getKey();
            s s1 = (s)map$Entry1.getValue();
            while(true) {
                if(s1.a.compareTo(this.c) >= 0 || this.g || !this.b.m.containsKey(q1)) {
                    goto label_52;
                }
                this.h.add(s1.a);
                l l5 = s1.a;
                k.Companion.getClass();
                i.e(l5, "state");
                switch(l5.ordinal()) {
                    case 1: {
                        k1 = k.ON_CREATE;
                        break;
                    }
                    case 2: {
                        k1 = k.ON_START;
                        break;
                    }
                    case 3: {
                        k1 = k.ON_RESUME;
                        break;
                    }
                    default: {
                        k1 = null;
                    }
                }
                if(k1 == null) {
                    break;
                }
                s1.a(r0, k1);
                this.h.remove(this.h.size() - 1);
            }
            throw new IllegalStateException("no event up from " + s1.a);
        }
        this.g = false;
        l6 = this.c;
        q2 = this.i;
        q2.getClass();
        if(l6 == null) {
            l6 = S2.l.a;
        }
        q2.d(null, l6);
    }
}

