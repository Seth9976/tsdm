package T2;

import O2.w;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import z1.i;

public class k {
    private volatile Object _next;
    private volatile Object _prev;
    private volatile Object _removedRef;
    public static final AtomicReferenceFieldUpdater i;
    public static final AtomicReferenceFieldUpdater j;
    public static final AtomicReferenceFieldUpdater k;

    static {
        k.i = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_next");
        k.j = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_prev");
        k.k = AtomicReferenceFieldUpdater.newUpdater(k.class, Object.class, "_removedRef");
    }

    public k() {
        this._next = this;
        this._prev = this;
    }

    public final k i() {
        k k1;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0;
    alab2:
        while(true) {
            atomicReferenceFieldUpdater0 = k.j;
            k k0 = (k)atomicReferenceFieldUpdater0.get(this);
            k1 = k0;
        alab1:
            while(true) {
                k k2 = null;
            label_4:
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = k.i;
                Object object0 = atomicReferenceFieldUpdater1.get(k1);
                if(object0 != this) {
                    if(this.p()) {
                        return null;
                    }
                    if(object0 == null) {
                        return k1;
                    }
                    goto label_15;
                }
                else if(k0 != k1) {
                    while(!atomicReferenceFieldUpdater0.compareAndSet(this, k0, k1)) {
                        if(atomicReferenceFieldUpdater0.get(this) == k0) {
                            continue;
                        }
                        break alab1;
                    }
                }
                return k1;
            label_15:
                if(object0 instanceof p) {
                    ((p)object0).a(k1);
                    break;
                }
                if(!(object0 instanceof q)) {
                    i.c(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    k2 = k1;
                    k1 = (k)object0;
                    goto label_4;
                }
                if(k2 == null) {
                    break alab2;
                }
                k k3 = ((q)object0).a;
            label_25:
                if(!atomicReferenceFieldUpdater1.compareAndSet(k2, k1, k3)) {
                    if(atomicReferenceFieldUpdater1.get(k2) == k1) {
                        goto label_25;
                    }
                    break;
                }
                k1 = k2;
            }
        }
        k1 = (k)atomicReferenceFieldUpdater0.get(k1);
        goto label_4;
    }

    public final void m(k k0) {
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = k.j;
            k k1 = (k)atomicReferenceFieldUpdater0.get(k0);
            if(this.n() != k0) {
                break;
            }
        label_3:
            if(atomicReferenceFieldUpdater0.compareAndSet(k0, k1, this)) {
                if(!this.p()) {
                    break;
                }
                k0.i();
                return;
            }
            if(atomicReferenceFieldUpdater0.get(k0) != k1) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_3;
        }
    }

    public final Object n() {
        Object object0;
        while(true) {
            object0 = k.i.get(this);
            if(!(object0 instanceof p)) {
                break;
            }
            ((p)object0).a(this);
        }
        return object0;
    }

    public final k o() {
        Object object0 = this.n();
        q q0 = object0 instanceof q ? ((q)object0) : null;
        if(q0 != null) {
            k k0 = q0.a;
            if(k0 != null) {
                return k0;
            }
        }
        i.c(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (k)object0;
    }

    public boolean p() {
        return this.n() instanceof q;
    }

    @Override
    public String toString() {
        return new j(this, w.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + w.c(this);  // 初始化器: Lz1/o;-><init>(Ljava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V
    }
}

