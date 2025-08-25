package p;

import F0.k;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public final class b implements ThreadFactory {
    public final int a;
    public final AtomicInteger b;

    public b(int v) {
        this.a = v;
        if(v != 1) {
            super();
            this.b = new AtomicInteger(0);
            return;
        }
        super();
        this.b = new AtomicInteger(1);
    }

    @Override
    public final Thread newThread(Runnable runnable0) {
        if(this.a != 0) {
            return new Thread(new k(runnable0, 8), d2.b.c(this.b.getAndIncrement(), "CrAsyncTask #"));
        }
        Thread thread0 = new Thread(runnable0);
        thread0.setName("arch_disk_io_" + this.b.getAndIncrement());
        return thread0;
    }
}

