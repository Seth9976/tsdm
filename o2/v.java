package O2;

import T2.k;
import T2.q;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import y1.b;
import z1.i;

public abstract class V extends k implements D, M, b {
    public a0 l;

    @Override  // O2.D
    public final void a() {
        a0 a00 = this.q();
    alab1:
        while(true) {
            Object object0 = a00.B();
            if(!(object0 instanceof V)) {
                if(object0 instanceof M && ((M)object0).h() != null) {
                    while(true) {
                        Object object1 = this.n();
                        if(object1 instanceof q) {
                            q q0 = (q)object1;
                            return;
                        }
                        if(object1 == this) {
                            k k0 = (k)object1;
                            return;
                        }
                        i.c(object1, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = k.k;
                        q q1 = (q)atomicReferenceFieldUpdater1.get(((k)object1));
                        if(q1 == null) {
                            q1 = new q(((k)object1));
                            atomicReferenceFieldUpdater1.lazySet(((k)object1), q1);
                        }
                        do {
                            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = k.i;
                            if(atomicReferenceFieldUpdater2.compareAndSet(this, object1, q1)) {
                                ((k)object1).i();
                                return;
                            }
                        }
                        while(atomicReferenceFieldUpdater2.get(this) == object1);
                    }
                }
                break;
            }
            if(object0 != this) {
                break;
            }
            F f0 = w.i;
            do {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = a0.i;
                if(atomicReferenceFieldUpdater0.compareAndSet(a00, object0, f0)) {
                    break alab1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(a00) == object0);
        }
    }

    @Override  // O2.M
    public final boolean c() {
        return true;
    }

    public Q getParent() {
        return this.q();
    }

    @Override  // O2.M
    public final b0 h() {
        return null;
    }

    public final a0 q() {
        a0 a00 = this.l;
        if(a00 != null) {
            return a00;
        }
        i.h("job");
        throw null;
    }

    public abstract void r(Throwable arg1);

    @Override  // T2.k
    public final String toString() {
        return this.getClass().getSimpleName() + '@' + w.c(this) + "[job@" + w.c(this.q()) + ']';
    }
}

