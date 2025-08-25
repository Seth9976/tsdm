package O2;

import E1.C;
import N1.y;
import T2.k;
import T2.p;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import n1.B;
import q1.g;
import q1.h;
import y1.b;

public class a0 implements Q, e0 {
    private volatile Object _parentHandle;
    private volatile Object _state;
    public static final AtomicReferenceFieldUpdater i;
    public static final AtomicReferenceFieldUpdater j;

    static {
        a0.i = AtomicReferenceFieldUpdater.newUpdater(a0.class, Object.class, "_state");
        a0.j = AtomicReferenceFieldUpdater.newUpdater(a0.class, Object.class, "_parentHandle");
    }

    public a0(boolean z) {
        this._state = z ? w.i : w.h;
    }

    public final b0 A(M m0) {
        b0 b00 = m0.h();
        if(b00 == null) {
            if(m0 instanceof F) {
                return new b0();  // 初始化器: LT2/k;-><init>()V
            }
            if(!(m0 instanceof V)) {
                throw new IllegalStateException(("State should have list: " + m0).toString());
            }
            this.N(((V)m0));
            return null;
        }
        return b00;
    }

    public final Object B() {
        Object object0;
        while(true) {
            object0 = a0.i.get(this);
            if(!(object0 instanceof p)) {
                break;
            }
            ((p)object0).a(this);
        }
        return object0;
    }

    public boolean C(Throwable throwable0) {
        return false;
    }

    public void D(O2.p p0) {
        throw p0;
    }

    public final void E(Q q0) {
        c0 c00 = c0.i;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = a0.j;
        if(q0 == null) {
            atomicReferenceFieldUpdater0.set(this, c00);
            return;
        }
    alab1:
        while(true) {
            switch(((a0)q0).O(((a0)q0).B())) {
                case 0: 
                case 1: {
                    break alab1;
                }
            }
        }
        i i0 = (i)w.f(((a0)q0), new j(this), 2);
        atomicReferenceFieldUpdater0.set(this, i0);
        if(!(this.B() instanceof M)) {
            i0.a();
            atomicReferenceFieldUpdater0.set(this, c00);
        }
    }

    public final D F(boolean z, boolean z1, b b0) {
        Throwable throwable2;
        Object object0;
        D d0;
        Throwable throwable0 = null;
        if(z) {
            d0 = b0 instanceof T ? ((T)b0) : null;
            if(d0 == null) {
                d0 = new O(b0);
            }
        }
        else {
            d0 = b0 instanceof V ? ((V)b0) : null;
            if(d0 == null) {
                d0 = new P(b0, 0);
            }
        }
        d0.l = this;
        while(true) {
        alab1:
            while(true) {
            label_16:
                object0 = this.B();
                if(!(object0 instanceof F)) {
                    goto label_31;
                }
                F f0 = (F)object0;
                if(f0.i) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = a0.i;
                    while(true) {
                        if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, d0)) {
                            return d0;
                        }
                        if(atomicReferenceFieldUpdater0.get(this) == object0) {
                            continue;
                        }
                        continue alab1;
                    }
                }
                b0 b00 = new b0();  // 初始化器: LT2/k;-><init>()V
                b0 b01 = f0.i ? b00 : new L(b00);
            label_29:
                if(!a0.i.compareAndSet(this, f0, b01) && a0.i.get(this) == f0) {
                    break;
                }
            }
            goto label_29;
        label_31:
            if(object0 instanceof M) {
                b0 b02 = ((M)object0).h();
                if(b02 == null) {
                    z1.i.c(object0, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    this.N(((V)object0));
                }
                else {
                    D d1 = c0.i;
                    if(!z || !(object0 instanceof Y)) {
                        throwable2 = null;
                    }
                    else {
                        __monitor_enter(object0);
                        try {
                            throwable2 = ((Y)object0).b();
                            if(throwable2 == null || b0 instanceof j && !((Y)object0).e()) {
                                if(this.l(((M)object0), b02, ((V)d0))) {
                                    goto label_49;
                                }
                                else {
                                    goto label_47;
                                }
                            }
                            goto label_53;
                        }
                        catch(Throwable throwable1) {
                        }
                        __monitor_exit(object0);
                        throw throwable1;
                    label_47:
                        __monitor_exit(object0);
                        goto label_16;
                    label_49:
                        if(throwable2 == null) {
                            __monitor_exit(object0);
                            return d0;
                        }
                        d1 = d0;
                    label_53:
                        __monitor_exit(object0);
                    }
                    if(throwable2 != null) {
                        if(z1) {
                            b0.l(throwable2);
                        }
                        return d1;
                    }
                    if(this.l(((M)object0), b02, ((V)d0))) {
                        return d0;
                    }
                }
                goto label_16;
            }
            break;
        }
        if(z1) {
            n n0 = object0 instanceof n ? ((n)object0) : null;
            if(n0 != null) {
                throwable0 = n0.a;
            }
            b0.l(throwable0);
        }
        return c0.i;
    }

    public boolean G() {
        return this instanceof c;
    }

    public final boolean H(Object object0) {
        Object object1;
        do {
            object1 = this.Q(this.B(), object0);
            if(object1 == w.c) {
                return false;
            }
            if(object1 == w.d) {
                return true;
            }
        }
        while(object1 == w.e);
        this.n(object1);
        return true;
    }

    public final Object I(Object object0) {
        Object object1;
        do {
            Throwable throwable0 = null;
            object1 = this.Q(this.B(), object0);
            if(object1 == w.c) {
                n n0 = object0 instanceof n ? ((n)object0) : null;
                if(n0 != null) {
                    throwable0 = n0.a;
                }
                throw new IllegalStateException("Job " + this + " is already complete or completing, but is being completed with " + object0, throwable0);
            }
        }
        while(object1 == w.e);
        return object1;
    }

    public static j J(k k0) {
        while(k0.p()) {
            k k1 = k0.i();
            if(k1 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = k.j;
                for(k0 = (k)atomicReferenceFieldUpdater0.get(k0); k0.p(); k0 = (k)atomicReferenceFieldUpdater0.get(k0)) {
                }
            }
            else {
                k0 = k1;
            }
        }
        do {
            do {
                k0 = k0.o();
            }
            while(k0.p());
            if(k0 instanceof j) {
                return (j)k0;
            }
        }
        while(!(k0 instanceof b0));
        return null;
    }

    public final void K(b0 b00, Throwable throwable0) {
        Object object0 = b00.n();
        z1.i.c(object0, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        k k0 = (k)object0;
        O2.p p0 = null;
        while(!k0.equals(b00)) {
            if(k0 instanceof T) {
                V v0 = (V)k0;
                try {
                    v0.r(throwable0);
                }
                catch(Throwable throwable1) {
                    if(p0 == null) {
                        p0 = new O2.p("Exception in completion handler " + v0 + " for " + this, throwable1);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
                    }
                    else {
                        C.g(p0, throwable1);
                    }
                }
            }
            k0 = k0.o();
        }
        if(p0 != null) {
            this.D(p0);
        }
        this.r(throwable0);
    }

    public void L(Object object0) {
    }

    public void M() {
    }

    public final void N(V v0) {
        b0 b00 = new b0();  // 初始化器: LT2/k;-><init>()V
        v0.getClass();
        k.j.lazySet(b00, v0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = k.i;
        atomicReferenceFieldUpdater0.lazySet(b00, v0);
        while(v0.n() == v0) {
        label_6:
            if(atomicReferenceFieldUpdater0.compareAndSet(v0, v0, b00)) {
                b00.m(v0);
                break;
            }
            if(atomicReferenceFieldUpdater0.get(v0) != v0) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_6;
        }
        k k0 = v0.o();
        do {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = a0.i;
            if(atomicReferenceFieldUpdater1.compareAndSet(this, v0, k0)) {
                return;
            }
        }
        while(atomicReferenceFieldUpdater1.get(this) == v0);
    }

    public final int O(Object object0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = a0.i;
        if(object0 instanceof F) {
            if(!((F)object0).i) {
                F f0 = w.i;
                do {
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, f0)) {
                        return 1;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == object0);
                return -1;
            }
        }
        else if(object0 instanceof L) {
            b0 b00 = ((L)object0).i;
            do {
                if(atomicReferenceFieldUpdater0.compareAndSet(this, object0, b00)) {
                    return 1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == object0);
            return -1;
        }
        return 0;
    }

    public static String P(Object object0) {
        if(object0 instanceof Y) {
            if(((Y)object0).d()) {
                return "Cancelling";
            }
            return ((Y)object0).e() ? "Completing" : "Active";
        }
        if(object0 instanceof M) {
            return ((M)object0).c() ? "Active" : "New";
        }
        return object0 instanceof n ? "Cancelled" : "Completed";
    }

    public final Object Q(Object object0, Object object1) {
        Throwable throwable0;
        if(!(object0 instanceof M)) {
            return w.c;
        }
        if((object0 instanceof F || object0 instanceof V) && !(object0 instanceof j) && !(object1 instanceof n)) {
            N n0 = object1 instanceof M ? new N(((M)object1)) : object1;
            do {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = a0.i;
                if(atomicReferenceFieldUpdater0.compareAndSet(this, ((M)object0), n0)) {
                    this.L(object1);
                    this.u(((M)object0), object1);
                    return object1;
                }
            }
            while(atomicReferenceFieldUpdater0.get(this) == ((M)object0));
            return w.e;
        }
        j j0 = null;
        b0 b00 = this.A(((M)object0));
        if(b00 == null) {
            return w.e;
        }
        Y y0 = ((M)object0) instanceof Y ? ((Y)(((M)object0))) : null;
        if(y0 == null) {
            y0 = new Y(b00, null);
        }
        synchronized(y0) {
            if(y0.e()) {
                return w.c;
            }
            Y.j.set(y0, 1);
            if(y0 != ((M)object0)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = a0.i;
                while(!atomicReferenceFieldUpdater1.compareAndSet(this, ((M)object0), y0)) {
                    if(atomicReferenceFieldUpdater1.get(this) != ((M)object0)) {
                        return w.e;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            boolean z = y0.d();
            n n1 = object1 instanceof n ? ((n)object1) : null;
            if(n1 != null) {
                y0.a(n1.a);
            }
            throwable0 = y0.b();
            if(z) {
                throwable0 = null;
            }
        }
        if(throwable0 != null) {
            this.K(b00, throwable0);
        }
        j j1 = ((M)object0) instanceof j ? ((j)(((M)object0))) : null;
        if(j1 == null) {
            b0 b01 = ((M)object0).h();
            if(b01 != null) {
                j0 = a0.J(b01);
            }
        }
        else {
            j0 = j1;
        }
        if(j0 != null) {
            while(true) {
                X x0 = new X(this, y0, j0, object1);
                if(w.f(j0.m, x0, 1) != c0.i) {
                    return w.d;
                }
                j0 = a0.J(j0);
                if(j0 == null) {
                    break;
                }
            }
        }
        return this.w(y0, object1);
    }

    @Override  // O2.Q
    public void a(CancellationException cancellationException0) {
        if(cancellationException0 == null) {
            cancellationException0 = new S("Job was cancelled", null, this);
        }
        this.q(cancellationException0);
    }

    @Override  // q1.i
    public final q1.i b(q1.i i0) {
        z1.i.e(i0, "context");
        return i0 == q1.j.i ? this : ((q1.i)i0.k(this, new q1.b(1)));
    }

    @Override  // O2.Q
    public boolean c() {
        Object object0 = this.B();
        return object0 instanceof M && ((M)object0).c();
    }

    @Override  // q1.i
    public final g e(h h0) {
        return B.i(this, h0);
    }

    @Override  // q1.i
    public final q1.i g(h h0) {
        return B.k(this, h0);
    }

    @Override  // q1.g
    public final h getKey() {
        return u.j;
    }

    @Override  // q1.i
    public final Object k(Object object0, y1.c c0) {
        return c0.k(object0, this);
    }

    // This method was un-flattened
    public final boolean l(M m0, b0 b00, V v0) {
        k k0;
        Z z0 = new Z(v0, this, m0);
        while(true) {
            k0 = b00.i();
            if(k0 == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = k.j;
                for(k0 = (k)atomicReferenceFieldUpdater0.get(b00); k0.p(); k0 = (k)atomicReferenceFieldUpdater0.get(k0)) {
                }
            }
            k.j.lazySet(v0, k0);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater1 = k.i;
            atomicReferenceFieldUpdater1.lazySet(v0, b00);
            z0.c = b00;
        label_12:
            if(atomicReferenceFieldUpdater1.compareAndSet(k0, b00, z0)) {
                break;
            }
            if(atomicReferenceFieldUpdater1.get(k0) != b00) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_12;
        }
        return z0.a(k0) == null;
    }

    public void n(Object object0) {
    }

    public void o(Object object0) {
        this.n(object0);
    }

    public final boolean p(Object object0) {
        Object object3;
        b0 b00;
        y y2;
        Throwable throwable3;
        Object object2;
        y y1;
        y y0 = w.c;
        if(this.z()) {
            do {
                Object object1 = this.B();
                if(!(object1 instanceof M) || object1 instanceof Y && ((Y)object1).e()) {
                    goto label_8;
                }
                y1 = this.Q(object1, new n(false, this.v(object0)));
            }
            while(y1 == w.e);
            y0 = y1;
            goto label_9;
        label_8:
            y0 = w.c;
        label_9:
            if(y0 != w.d) {
                goto label_10;
            }
            return true;
        }
    label_10:
        if(y0 == w.c) {
            Throwable throwable0 = null;
            Throwable throwable1 = null;
            while(true) {
                do {
                label_13:
                    object2 = this.B();
                    if(object2 instanceof Y) {
                        synchronized(object2) {
                            ((Y)object2).getClass();
                            if(Y.l.get(((Y)object2)) != w.g) {
                                boolean z = ((Y)object2).d();
                                if(throwable1 == null) {
                                    throwable1 = this.v(object0);
                                }
                                ((Y)object2).a(throwable1);
                                throwable3 = ((Y)object2).b();
                                if(!z) {
                                    goto label_24;
                                }
                                goto label_25;
                            }
                            y2 = w.f;
                            goto label_59;
                        }
                    label_24:
                        throwable0 = throwable3;
                    label_25:
                        if(throwable0 != null) {
                            this.K(((Y)object2).i, throwable0);
                        }
                        y2 = w.c;
                        goto label_59;
                    }
                    if(!(object2 instanceof M)) {
                        goto label_58;
                    }
                    if(throwable1 == null) {
                        throwable1 = this.v(object0);
                    }
                    M m0 = (M)object2;
                    if(!m0.c()) {
                        goto label_52;
                    }
                    b00 = this.A(m0);
                }
                while(b00 == null);
                Y y3 = new Y(b00, throwable1);
                do {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = a0.i;
                    if(atomicReferenceFieldUpdater0.compareAndSet(this, m0, y3)) {
                        this.K(b00, throwable1);
                        y2 = w.c;
                        goto label_59;
                    }
                }
                while(atomicReferenceFieldUpdater0.get(this) == m0);
                goto label_13;
            label_52:
                object3 = this.Q(object2, new n(false, throwable1));
                if(object3 == w.c) {
                    throw new IllegalStateException(("Cannot happen in " + object2).toString());
                }
                if(object3 == w.e) {
                    goto label_13;
                }
                break;
            }
            y0 = object3;
            goto label_60;
        label_58:
            y2 = w.f;
        label_59:
            y0 = y2;
        }
    label_60:
        if(y0 == w.c || y0 == w.d) {
            return true;
        }
        if(y0 == w.f) {
            return false;
        }
        this.n(y0);
        return true;
    }

    public void q(CancellationException cancellationException0) {
        this.p(cancellationException0);
    }

    public final boolean r(Throwable throwable0) {
        if(!this.G()) {
            i i0 = (i)a0.j.get(this);
            return i0 == null || i0 == c0.i ? throwable0 instanceof CancellationException : i0.f(throwable0) || throwable0 instanceof CancellationException;
        }
        return true;
    }

    public String s() [...] // 潜在的解密器

    // 去混淆评级： 低(30)
    public boolean t(Throwable throwable0) {
        return throwable0 instanceof CancellationException || this.p(throwable0) && this.y();
    }

    @Override
    public final String toString() {
        return this.getClass().getSimpleName() + '{' + a0.P(this.B()) + '}' + '@' + w.c(this);
    }

    public final void u(M m0, Object object0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = a0.j;
        i i0 = (i)atomicReferenceFieldUpdater0.get(this);
        if(i0 != null) {
            i0.a();
            atomicReferenceFieldUpdater0.set(this, c0.i);
        }
        O2.p p0 = null;
        n n0 = object0 instanceof n ? ((n)object0) : null;
        Throwable throwable0 = n0 == null ? null : n0.a;
        if(m0 instanceof V) {
            try {
                ((V)m0).r(throwable0);
            }
            catch(Throwable throwable1) {
                this.D(new O2.p("Exception in completion handler " + m0 + " for " + this, throwable1));  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            }
            return;
        }
        b0 b00 = m0.h();
        if(b00 != null) {
            Object object1 = b00.n();
            z1.i.c(object1, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for(k k0 = (k)object1; !k0.equals(b00); k0 = k0.o()) {
                if(k0 instanceof V) {
                    V v0 = (V)k0;
                    try {
                        v0.r(throwable0);
                    }
                    catch(Throwable throwable2) {
                        if(p0 == null) {
                            p0 = new O2.p("Exception in completion handler " + v0 + " for " + this, throwable2);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
                        }
                        else {
                            C.g(p0, throwable2);
                        }
                    }
                }
            }
            if(p0 != null) {
                this.D(p0);
            }
        }
    }

    public final Throwable v(Object object0) {
        Throwable throwable1;
        if(object0 instanceof Throwable) {
            return (Throwable)object0;
        }
        Object object1 = ((a0)(((e0)object0))).B();
        Throwable throwable0 = null;
        if(object1 instanceof Y) {
            throwable1 = ((Y)object1).b();
        }
        else if(object1 instanceof n) {
            throwable1 = ((n)object1).a;
        }
        else if(!(object1 instanceof M)) {
            throwable1 = null;
        }
        else {
            throw new IllegalStateException(("Cannot be cancelling child in this state: " + object1).toString());
        }
        if(throwable1 instanceof CancellationException) {
            throwable0 = (CancellationException)throwable1;
        }
        return throwable0 == null ? new S("Parent job is " + a0.P(object1), throwable1, ((a0)(((e0)object0)))) : throwable0;
    }

    public final Object w(Y y0, Object object0) {
        Throwable throwable0 = null;
        n n0 = object0 instanceof n ? ((n)object0) : null;
        Throwable throwable1 = n0 == null ? null : n0.a;
        synchronized(y0) {
            y0.d();
            ArrayList arrayList0 = y0.f(throwable1);
            if(!arrayList0.isEmpty()) {
                for(Object object1: arrayList0) {
                    if(!(((Throwable)object1) instanceof CancellationException)) {
                        throwable0 = object1;
                        break;
                    }
                    if(false) {
                        break;
                    }
                }
                if(throwable0 == null) {
                    throwable0 = (Throwable)arrayList0.get(0);
                }
            }
            else if(y0.d()) {
                throwable0 = new S("Job was cancelled", null, this);
            }
            if(throwable0 != null && arrayList0.size() > 1) {
                Set set0 = Collections.newSetFromMap(new IdentityHashMap(arrayList0.size()));
                for(Object object2: arrayList0) {
                    Throwable throwable2 = (Throwable)object2;
                    if(throwable2 != throwable0 && !(throwable2 instanceof CancellationException) && set0.add(throwable2)) {
                        C.g(throwable0, throwable2);
                    }
                }
            }
        }
        if(throwable0 != null && throwable0 != throwable1) {
            object0 = new n(false, throwable0);
        }
        if(throwable0 != null && (this.r(throwable0) || this.C(throwable0))) {
            z1.i.c(object0, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            n.b.compareAndSet(((n)object0), 0, 1);
        }
        this.L(object0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater0 = a0.i;
        N n1 = object0 instanceof M ? new N(((M)object0)) : object0;
        while(!atomicReferenceFieldUpdater0.compareAndSet(this, y0, n1) && atomicReferenceFieldUpdater0.get(this) == y0) {
        }
        this.u(y0, object0);
        return object0;
    }

    public final CancellationException x() {
        Object object0 = this.B();
        CancellationException cancellationException0 = null;
        if(object0 instanceof Y) {
            Throwable throwable0 = ((Y)object0).b();
            if(throwable0 == null) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            String s = this.getClass().getSimpleName() + " is cancelling";
            if(throwable0 instanceof CancellationException) {
                cancellationException0 = (CancellationException)throwable0;
            }
            if(cancellationException0 == null) {
                if(s == null) {
                    s = "Job was cancelled";
                }
                return new S(s, throwable0, this);
            }
            return cancellationException0;
        }
        if(object0 instanceof M) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        if(object0 instanceof n) {
            Throwable throwable1 = ((n)object0).a;
            if(throwable1 instanceof CancellationException) {
                cancellationException0 = (CancellationException)throwable1;
            }
            return cancellationException0 == null ? new S("Job was cancelled", throwable1, this) : cancellationException0;
        }
        return new S(this.getClass().getSimpleName() + " has completed normally", null, this);
    }

    public boolean y() {
        return true;
    }

    public boolean z() {
        return this instanceof l;
    }
}

