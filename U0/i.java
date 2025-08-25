package U0;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

public final class i implements e {
    public final ExecutorService a;
    public final ConcurrentLinkedQueue b;
    public final AtomicBoolean c;

    public i(ExecutorService executorService0) {
        this.a = executorService0;
        this.b = new ConcurrentLinkedQueue();
        this.c = new AtomicBoolean(false);
    }

    @Override  // U0.e
    public final void a(c c0) {
        this.b.add(c0);
        h h0 = new h(this, 0);
        this.a.execute(h0);
    }

    public final void b() {
        ExecutorService executorService0 = this.a;
        ConcurrentLinkedQueue concurrentLinkedQueue0 = this.b;
        AtomicBoolean atomicBoolean0 = this.c;
        if(atomicBoolean0.compareAndSet(false, true)) {
            try {
                Runnable runnable0 = (Runnable)concurrentLinkedQueue0.poll();
                if(runnable0 != null) {
                    runnable0.run();
                }
            }
            catch(Throwable throwable0) {
                atomicBoolean0.set(false);
                if(!concurrentLinkedQueue0.isEmpty()) {
                    executorService0.execute(new h(this, 1));
                }
                throw throwable0;
            }
            atomicBoolean0.set(false);
            if(!concurrentLinkedQueue0.isEmpty()) {
                executorService0.execute(new h(this, 1));
            }
        }
    }
}

