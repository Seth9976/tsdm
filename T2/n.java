package T2;

import N1.y;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class n {
    private volatile Object _next;
    private volatile long _state;
    public final int a;
    public final boolean b;
    public final int c;
    public final AtomicReferenceArray d;
    public static final AtomicReferenceFieldUpdater e;
    public static final AtomicLongFieldUpdater f;
    public static final y g;

    static {
        n.e = AtomicReferenceFieldUpdater.newUpdater(n.class, Object.class, "_next");
        n.f = AtomicLongFieldUpdater.newUpdater(n.class, "_state");
        n.g = new y("REMOVE_FROZEN", 2);
    }

    public n(int v, boolean z) {
        this.a = v;
        this.b = z;
        this.c = v - 1;
        this.d = new AtomicReferenceArray(v);
        if(v - 1 > 0x3FFFFFFF || (v & v - 1) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Runnable runnable0) {
        AtomicReferenceArray atomicReferenceArray0;
        int v2;
        int v1;
    alab1:
        while(true) {
            do {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = n.f;
                long v = atomicLongFieldUpdater0.get(this);
                if((0x3000000000000000L & v) != 0L) {
                    return (0x2000000000000000L & v) == 0L ? 1 : 2;
                }
                v1 = (int)((0xFFFFFFFC0000000L & v) >> 30);
                v2 = this.c;
                if((v1 + 2 & v2) == (((int)(0x3FFFFFFFL & v)) & v2)) {
                    break alab1;
                }
                atomicReferenceArray0 = this.d;
                if(this.b || atomicReferenceArray0.get(v1 & v2) == null) {
                    goto label_11;
                }
            }
            while(this.a >= 0x400 && (v1 - ((int)(0x3FFFFFFFL & v)) & 0x3FFFFFFF) <= this.a >> 1);
            return 1;
        label_11:
            if(atomicLongFieldUpdater0.compareAndSet(this, v, 0xF00000003FFFFFFFL & v | ((long)(v1 + 1 & 0x3FFFFFFF)) << 30)) {
                atomicReferenceArray0.set(v1 & v2, runnable0);
                n n0 = this;
                while((atomicLongFieldUpdater0.get(n0) & 0x1000000000000000L) != 0L) {
                    n0 = n0.c();
                    AtomicReferenceArray atomicReferenceArray1 = n0.d;
                    int v3 = n0.c & v1;
                    Object object0 = atomicReferenceArray1.get(v3);
                    if(!(object0 instanceof m) || ((m)object0).a != v1) {
                        n0 = null;
                    }
                    else {
                        atomicReferenceArray1.set(v3, runnable0);
                    }
                    if(n0 == null) {
                        break;
                    }
                }
                return 0;
            }
        }
        return 1;
    }

    public final boolean b() {
        do {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = n.f;
            long v = atomicLongFieldUpdater0.get(this);
            if((v & 0x2000000000000000L) != 0L) {
                return true;
            }
            if((0x1000000000000000L & v) != 0L) {
                return false;
            }
        }
        while(!atomicLongFieldUpdater0.compareAndSet(this, v, 0x2000000000000000L | v));
        return true;
    }

    public final n c() {
        n n0;
        long v;
        AtomicLongFieldUpdater atomicLongFieldUpdater0;
        while(true) {
            atomicLongFieldUpdater0 = n.f;
            v = atomicLongFieldUpdater0.get(this);
            if((v & 0x1000000000000000L) != 0L) {
                break;
            }
            if(atomicLongFieldUpdater0.compareAndSet(this, v, 0x1000000000000000L | v)) {
                v |= 0x1000000000000000L;
                break;
            }
        }
        while(true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = n.e;
            n0 = (n)atomicReferenceFieldUpdater0.get(this);
            if(n0 != null) {
                break;
            }
            n n1 = new n(this.a * 2, this.b);
            int v1 = (int)(0x3FFFFFFFL & v);
            int v2;
            while((v2 = v1 & this.c) != (this.c & ((int)((0xFFFFFFFC0000000L & v) >> 30)))) {
                m m0 = this.d.get(v2);
                if(m0 == null) {
                    m0 = new m(v1);
                }
                n1.d.set(n1.c & v1, m0);
                ++v1;
            }
            atomicLongFieldUpdater0.set(n1, 0xEFFFFFFFFFFFFFFFL & v);
            while(!atomicReferenceFieldUpdater0.compareAndSet(this, null, n1) && atomicReferenceFieldUpdater0.get(this) == null) {
            }
        }
        return n0;
    }

    public final Object d() {
        Object object0;
        AtomicReferenceArray atomicReferenceArray0;
        int v1;
        long v;
        n n0 = this;
    alab1:
        while(true) {
            do {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = n.f;
                v = atomicLongFieldUpdater0.get(n0);
                if((v & 0x1000000000000000L) != 0L) {
                    return n.g;
                }
                v1 = n0.c & ((int)(v & 0x3FFFFFFFL));
                if((((int)((0xFFFFFFFC0000000L & v) >> 30)) & n0.c) == v1) {
                    break alab1;
                }
                atomicReferenceArray0 = n0.d;
                object0 = atomicReferenceArray0.get(v1);
                boolean z = n0.b;
                if(object0 != null) {
                    goto label_13;
                }
            }
            while(!z);
            return null;
        label_13:
            if(object0 instanceof m) {
                break;
            }
            long v2 = (long)(((int)(v & 0x3FFFFFFFL)) + 1 & 0x3FFFFFFF);
            if(atomicLongFieldUpdater0.compareAndSet(n0, v, v & 0xFFFFFFFFC0000000L | v2)) {
                atomicReferenceArray0.set(v1, null);
                return object0;
            }
            n0 = this;
            if(z) {
                do {
                    while(true) {
                        AtomicLongFieldUpdater atomicLongFieldUpdater1 = n.f;
                        long v3 = atomicLongFieldUpdater1.get(n0);
                        int v4 = (int)(v3 & 0x3FFFFFFFL);
                        if((v3 & 0x1000000000000000L) != 0L) {
                            n0 = n0.c();
                            break;
                        }
                        if(atomicLongFieldUpdater1.compareAndSet(n0, v3, v3 & 0xFFFFFFFFC0000000L | v2)) {
                            n0.d.set(n0.c & v4, null);
                            n0 = null;
                            break;
                        }
                    }
                }
                while(n0 != null);
                return object0;
            }
        }
        return null;
    }
}

