package u;

import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import n1.j;

public abstract class g implements Future {
    public volatile Object i;
    public volatile c j;
    public volatile f k;
    public static final boolean l;
    public static final Logger m;
    public static final j n;
    public static final Object o;

    static {
        d d0;
        g.l = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
        g.m = Logger.getLogger("u.g");
        try {
            d0 = new d(AtomicReferenceFieldUpdater.newUpdater(f.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(f.class, f.class, "b"), AtomicReferenceFieldUpdater.newUpdater(g.class, f.class, "k"), AtomicReferenceFieldUpdater.newUpdater(g.class, c.class, "j"), AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "i"));
            throwable0 = null;
        }
        catch(Throwable throwable0) {
            d0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        g.n = d0;
        if(throwable0 != null) {
            g.m.log(Level.SEVERE, "SafeAtomicHelper is broken!", throwable0);
        }
        g.o = new Object();
    }

    public final void a(StringBuilder stringBuilder0) {
        try {
            Object object0 = g.d(this);
            stringBuilder0.append("SUCCESS, result=[");
            stringBuilder0.append((object0 == this ? "this future" : String.valueOf(object0)));
            stringBuilder0.append("]");
        }
        catch(ExecutionException executionException0) {
            stringBuilder0.append("FAILURE, cause=[");
            stringBuilder0.append(executionException0.getCause());
            stringBuilder0.append("]");
        }
        catch(CancellationException unused_ex) {
            stringBuilder0.append("CANCELLED");
        }
        catch(RuntimeException runtimeException0) {
            stringBuilder0.append("UNKNOWN, cause=[");
            stringBuilder0.append(runtimeException0.getClass());
            stringBuilder0.append(" thrown from get()]");
        }
    }

    public static void b(g g0) {
        c c0;
        f f0;
        do {
            f0 = g0.k;
        }
        while(!g.n.c(g0, f0, f.c));
        while(f0 != null) {
            Thread thread0 = f0.a;
            if(thread0 != null) {
                f0.a = null;
                LockSupport.unpark(thread0);
            }
            f0 = f0.b;
        }
        do {
            c0 = g0.j;
        }
        while(!g.n.a(g0, c0));
        c c1 = null;
        while(c0 != null) {
            c c2 = c0.a;
            c0.a = c1;
            c1 = c0;
            c0 = c2;
        }
        while(c1 != null) {
            try {
                c1 = c1.a;
                throw null;
            }
            catch(RuntimeException runtimeException0) {
                g.m.log(Level.SEVERE, "RuntimeException while executing runnable null with executor null", runtimeException0);
            }
        }
    }

    public static Object c(Object object0) {
        if(!(object0 instanceof a)) {
            if(!(object0 instanceof b)) {
                return object0 == g.o ? null : object0;
            }
            ((b)object0).getClass();
            throw new ExecutionException(null);
        }
        CancellationException cancellationException0 = new CancellationException("Task was cancelled.");
        cancellationException0.initCause(((a)object0).a);
        throw cancellationException0;
    }

    @Override
    public final boolean cancel(boolean z) {
        a a0;
        if(this.i == null) {
            if(g.l) {
                a0 = new a(z, new CancellationException("Future.cancel() was called."));
            }
            else {
                a0 = z ? a.b : a.c;
            }
            if(g.n.b(this, null, a0)) {
                g.b(this);
                return true;
            }
        }
        return false;
    }

    public static Object d(g g0) {
        Object object0;
        boolean z = false;
        while(true) {
            try {
                object0 = g0.get();
                break;
            }
            catch(InterruptedException unused_ex) {
                z = true;
            }
            catch(Throwable throwable0) {
                if(z) {
                    Thread.currentThread().interrupt();
                }
                throw throwable0;
            }
        }
        if(z) {
            Thread.currentThread().interrupt();
        }
        return object0;
    }

    public final void e(f f0) {
        f0.a = null;
    alab1:
        f f1;
        while((f1 = this.k) != f.c) {
            f f2 = null;
            while(true) {
                if(f1 == null) {
                    break alab1;
                }
                f f3 = f1.b;
                if(f1.a != null) {
                    f2 = f1;
                }
                else if(f2 == null) {
                    if(g.n.c(this, f1, f3)) {
                        f1 = f3;
                        continue;
                    }
                    break;
                }
                else {
                    f2.b = f3;
                    if(f2.a == null) {
                        break;
                    }
                }
                f1 = f3;
            }
        }
    }

    @Override
    public final Object get() {
        if(Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object object0 = this.i;
        if(object0 != null) {
            return g.c(object0);
        }
        f f0 = this.k;
        f f1 = f.c;
        if(f0 != f1) {
            f f2 = new f();
            while(true) {
                g.n.r(f2, f0);
                if(g.n.c(this, f0, f2)) {
                    while(true) {
                        LockSupport.park(this);
                        if(Thread.interrupted()) {
                            break;
                        }
                        Object object1 = this.i;
                        if(object1 != null) {
                            return g.c(object1);
                        }
                    }
                    this.e(f2);
                    throw new InterruptedException();
                }
                f0 = this.k;
                if(f0 == f1) {
                    break;
                }
            }
        }
        return g.c(this.i);
    }

    @Override
    public final Object get(long v, TimeUnit timeUnit0) {
        long v1 = timeUnit0.toNanos(v);
        if(Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object object0 = this.i;
        if(object0 != null) {
            return g.c(object0);
        }
        long v2 = v1 <= 0L ? 0L : System.nanoTime() + v1;
        if(v1 >= 1000L) {
            f f0 = this.k;
            f f1 = f.c;
            if(f0 != f1) {
                f f2 = new f();
                while(true) {
                    g.n.r(f2, f0);
                    if(g.n.c(this, f0, f2)) {
                        do {
                            LockSupport.parkNanos(this, v1);
                            if(Thread.interrupted()) {
                                this.e(f2);
                                throw new InterruptedException();
                            }
                            Object object1 = this.i;
                            if(object1 != null) {
                                return g.c(object1);
                            }
                            v1 = v2 - System.nanoTime();
                        }
                        while(v1 >= 1000L);
                        this.e(f2);
                        goto label_27;
                    }
                    f0 = this.k;
                    if(f0 == f1) {
                        break;
                    }
                }
            }
            return g.c(this.i);
        }
    label_27:
        while(v1 > 0L) {
            Object object2 = this.i;
            if(object2 != null) {
                return g.c(object2);
            }
            if(Thread.interrupted()) {
                throw new InterruptedException();
            }
            v1 = v2 - System.nanoTime();
        }
        String s = this.toString();
        Locale locale0 = Locale.ROOT;
        String s1 = timeUnit0.toString().toLowerCase(locale0);
        String s2 = "Waited " + v + " " + timeUnit0.toString().toLowerCase(locale0);
        if(v1 + 1000L < 0L) {
            String s3 = s2 + " (plus ";
            long v3 = timeUnit0.convert(-v1, TimeUnit.NANOSECONDS);
            long v4 = -v1 - timeUnit0.toNanos(v3);
            int v5 = Long.compare(v3, 0L);
            boolean z = v5 == 0 || v4 > 1000L;
            if(v5 > 0) {
                s3 = (z ? s3 + v3 + " " + s1 + "," : s3 + v3 + " " + s1) + " ";
            }
            if(z) {
                s3 = s3 + v4 + " nanoseconds ";
            }
            s2 = s3 + "delay)";
        }
        throw this.isDone() ? new TimeoutException(s2 + " but future completed as timeout expired") : new TimeoutException(s2 + " for " + s);
    }

    @Override
    public final boolean isCancelled() {
        return this.i instanceof a;
    }

    @Override
    public final boolean isDone() {
        return this.i != null;
    }

    @Override
    public final String toString() {
        String s;
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append("[status=");
        if(this.i instanceof a) {
            stringBuilder0.append("CANCELLED");
        }
        else if(this.isDone()) {
            this.a(stringBuilder0);
        }
        else {
            try {
                s = this instanceof ScheduledFuture ? "remaining delay=[" + ((ScheduledFuture)this).getDelay(TimeUnit.MILLISECONDS) + " ms]" : null;
            }
            catch(RuntimeException runtimeException0) {
                s = "Exception thrown from implementation: " + runtimeException0.getClass();
            }
            if(s != null && !s.isEmpty()) {
                stringBuilder0.append("PENDING, info=[");
                stringBuilder0.append(s);
                stringBuilder0.append("]");
            }
            else if(this.isDone()) {
                this.a(stringBuilder0);
            }
            else {
                stringBuilder0.append("PENDING");
            }
        }
        stringBuilder0.append("]");
        return stringBuilder0.toString();
    }
}

