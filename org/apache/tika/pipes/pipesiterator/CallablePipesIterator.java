package org.apache.tika.pipes.pipesiterator;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.tika.pipes.FetchEmitTuple;

public class CallablePipesIterator implements Callable {
    private final int numConsumers;
    private final PipesIterator pipesIterator;
    private final ArrayBlockingQueue queue;
    private final long timeoutMillis;

    public CallablePipesIterator(PipesIterator pipesIterator0, ArrayBlockingQueue arrayBlockingQueue0) {
        this(pipesIterator0, arrayBlockingQueue0, -1L);
    }

    public CallablePipesIterator(PipesIterator pipesIterator0, ArrayBlockingQueue arrayBlockingQueue0, long v) {
        this(pipesIterator0, arrayBlockingQueue0, v, 1);
    }

    public CallablePipesIterator(PipesIterator pipesIterator0, ArrayBlockingQueue arrayBlockingQueue0, long v, int v1) {
        this.pipesIterator = pipesIterator0;
        this.queue = arrayBlockingQueue0;
        this.timeoutMillis = v;
        this.numConsumers = v1;
    }

    public Long call() {
        int v = 0;
        long v1 = 0L;
        if(this.timeoutMillis > 0L) {
            for(Object object0: this.pipesIterator) {
                if(!this.queue.offer(((FetchEmitTuple)object0), this.timeoutMillis, TimeUnit.MILLISECONDS)) {
                    throw new TimeoutException("timed out trying to offer tuple");
                }
                ++v1;
            }
            while(v < this.numConsumers) {
                if(!this.queue.offer(PipesIterator.COMPLETED_SEMAPHORE, this.timeoutMillis, TimeUnit.MILLISECONDS)) {
                    throw new TimeoutException("timed out trying to offer the completed semaphore");
                }
                ++v;
            }
        }
        else {
            for(Object object1: this.pipesIterator) {
                this.queue.put(((FetchEmitTuple)object1));
                ++v1;
            }
            while(v < this.numConsumers) {
                this.queue.put(PipesIterator.COMPLETED_SEMAPHORE);
                ++v;
            }
        }
        return v1;
    }

    @Override
    public Object call() {
        return this.call();
    }
}

