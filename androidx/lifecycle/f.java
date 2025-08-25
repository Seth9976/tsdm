package androidx.lifecycle;

import java.util.List;
import z1.i;

public final class f implements p {
    public final int a;
    public final q b;
    public final Object c;

    public f(DefaultLifecycleObserver defaultLifecycleObserver0, p p0) {
        this.a = 0;
        i.e(defaultLifecycleObserver0, "defaultLifecycleObserver");
        super();
        this.b = defaultLifecycleObserver0;
        this.c = p0;
    }

    public f(q q0) {
        this.a = 1;
        super();
        this.b = q0;
        c c0 = c.c;
        Class class0 = q0.getClass();
        a a0 = (a)c0.a.get(class0);
        if(a0 == null) {
            a0 = c0.a(class0, null);
        }
        this.c = a0;
    }

    @Override  // androidx.lifecycle.p
    public final void d(r r0, k k0) {
        if(this.a != 0) {
            a.a(((List)((a)this.c).a.get(k0)), r0, k0, this.b);
            a.a(((List)((a)this.c).a.get(k.ON_ANY)), r0, k0, this.b);
            return;
        }
        int v = e.a[k0.ordinal()];
        DefaultLifecycleObserver defaultLifecycleObserver0 = (DefaultLifecycleObserver)this.b;
        switch(v) {
            case 1: {
                defaultLifecycleObserver0.c(r0);
                break;
            }
            case 2: {
                defaultLifecycleObserver0.g(r0);
                break;
            }
            case 3: {
                defaultLifecycleObserver0.a(r0);
                break;
            }
            case 4: {
                defaultLifecycleObserver0.e(r0);
                break;
            }
            case 5: {
                defaultLifecycleObserver0.f(r0);
                break;
            }
            case 6: {
                defaultLifecycleObserver0.b(r0);
                break;
            }
            case 7: {
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            }
        }
        p p0 = (p)this.c;
        if(p0 != null) {
            p0.d(r0, k0);
        }
    }
}

