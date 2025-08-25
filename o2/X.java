package O2;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

public final class x extends H implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final x r;
    public static final long s;

    static {
        x x0 = new x();  // 初始化器: LO2/H;-><init>()V
        x.r = x0;
        x0.l(false);
        x.s = TimeUnit.MILLISECONDS.toNanos(1000L);
    }

    @Override  // O2.I
    public final Thread j() {
        Thread thread0 = x._thread;
        if(thread0 == null) {
            synchronized(this) {
                Thread thread1 = x._thread;
                if(thread1 == null) {
                    thread1 = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    x._thread = thread1;
                    thread1.setDaemon(true);
                    thread1.start();
                }
                return thread1;
            }
        }
        return thread0;
    }

    @Override  // O2.H
    public final void o(Runnable runnable0) {
        if(x.debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.o(runnable0);
    }

    public final void r() {
        __monitor_enter(this);
        boolean z = x.debugStatus == 2 || x.debugStatus == 3;
        try {
            if(!z) {
                return;
            }
            x.debugStatus = 3;
            H.o.set(this, null);
            H.p.set(this, null);
            this.notifyAll();
        }
        finally {
            __monitor_exit(this);
        }
    }

    @Override
    public final void run() {
        long v2;
        long v1;
        i0.a.set(this);
        try {
            __monitor_enter(this);
            boolean z = x.debugStatus == 2 || x.debugStatus == 3;
            if(z) {
                goto label_40;
            }
            else {
                try {
                    x.debugStatus = 1;
                    this.notifyAll();
                }
                finally {
                    __monitor_exit(this);
                }
                v1 = 0x7FFFFFFFFFFFFFFFL;
                while(true) {
                label_14:
                    Thread.interrupted();
                    v2 = this.m();
                    if(v2 != 0x7FFFFFFFFFFFFFFFL) {
                        v1 = 0x7FFFFFFFFFFFFFFFL;
                        goto label_31;
                    }
                    goto label_19;
                }
            }
            return;
        }
        catch(Throwable throwable0) {
            goto label_43;
        }
    label_19:
        long v3 = System.nanoTime();
        if(v1 == 0x7FFFFFFFFFFFFFFFL) {
            v1 = x.s + v3;
        }
        long v4 = v1 - v3;
        if(v4 <= 0L) {
            x._thread = null;
            this.r();
            if(this.q()) {
                return;
            }
            this.j();
            return;
        }
        if(0x7FFFFFFFFFFFFFFFL > v4) {
            v2 = v4;
        }
    label_31:
        if(v2 <= 0L) {
            goto label_14;
        }
        if(x.debugStatus == 2 || x.debugStatus == 3) {
            x._thread = null;
            this.r();
            if(this.q()) {
                return;
            }
            this.j();
            return;
        }
        try {
            LockSupport.parkNanos(this, v2);
            goto label_14;
        label_40:
            __monitor_exit(this);
        }
        catch(Throwable throwable0) {
        label_43:
            x._thread = null;
            this.r();
            if(!this.q()) {
                this.j();
            }
            throw throwable0;
        }
        x._thread = null;
        this.r();
        if(!this.q()) {
            this.j();
        }
    }

    @Override  // O2.H
    public final void shutdown() {
        x.debugStatus = 4;
        super.shutdown();
    }
}

