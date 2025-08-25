package org.apache.tika.pipes.async;

import F0.j;
import java.io.Closeable;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.tika.pipes.FetchEmitTuple;
import org.apache.tika.pipes.PipesClient;
import org.apache.tika.pipes.PipesReporter;
import org.apache.tika.pipes.PipesResult.STATUS;
import org.apache.tika.pipes.PipesResult;
import org.apache.tika.pipes.emitter.EmitterManager;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.pipes.pipesiterator.TotalCountResult;
import org.apache.tika.pipes.pipesiterator.TotalCounter;
import q3.b;
import q3.d;

public class AsyncProcessor implements Closeable {
    class FetchEmitWorker implements Callable {
        private final AsyncConfig asyncConfig;
        private final ArrayBlockingQueue emitDataQueue;
        private final ArrayBlockingQueue fetchEmitTuples;

        private FetchEmitWorker(AsyncConfig asyncConfig0, ArrayBlockingQueue arrayBlockingQueue0, ArrayBlockingQueue arrayBlockingQueue1) {
            this.asyncConfig = asyncConfig0;
            this.fetchEmitTuples = arrayBlockingQueue0;
            this.emitDataQueue = arrayBlockingQueue1;
        }

        public FetchEmitWorker(AsyncConfig asyncConfig0, ArrayBlockingQueue arrayBlockingQueue0, ArrayBlockingQueue arrayBlockingQueue1, int v) {
            this(asyncConfig0, arrayBlockingQueue0, arrayBlockingQueue1);
        }

        public Integer call() {
            PipesResult pipesResult0;
            try(PipesClient pipesClient0 = new PipesClient(this.asyncConfig)) {
                while(true) {
                    FetchEmitTuple fetchEmitTuple0 = (FetchEmitTuple)this.fetchEmitTuples.poll(1L, TimeUnit.SECONDS);
                    if(fetchEmitTuple0 != null) {
                        if(fetchEmitTuple0 == PipesIterator.COMPLETED_SEMAPHORE) {
                            if(AsyncProcessor.LOG.k()) {
                                AsyncProcessor.LOG.v("hit completed semaphore");
                            }
                            return 1;
                        }
                        long v = System.currentTimeMillis();
                        try {
                            pipesResult0 = pipesClient0.process(fetchEmitTuple0);
                        }
                        catch(IOException iOException0) {
                            AsyncProcessor.LOG.i("pipesClient crash", iOException0);
                            pipesResult0 = PipesResult.UNSPECIFIED_CRASH;
                        }
                        if(AsyncProcessor.LOG.k()) {
                            AsyncProcessor.LOG.s("timer -- pipes client process: {} ms", ((long)(System.currentTimeMillis() - v)));
                        }
                        long v1 = System.currentTimeMillis();
                        if(this.shouldEmit(pipesResult0)) {
                            AsyncProcessor.LOG.v("adding result to emitter queue: " + pipesResult0.getEmitData());
                            if(!this.emitDataQueue.offer(pipesResult0.getEmitData(), 0L, TimeUnit.MILLISECONDS)) {
                                throw new RuntimeException("Couldn\'t offer emit data to queue within " + 0L + " ms");
                            }
                        }
                        if(AsyncProcessor.LOG.k()) {
                            AsyncProcessor.LOG.s("timer -- offered: {} ms", ((long)(System.currentTimeMillis() - v1)));
                        }
                        this.asyncConfig.getPipesReporter().report(fetchEmitTuple0, pipesResult0, System.currentTimeMillis() - v);
                        AsyncProcessor.this.totalProcessed.incrementAndGet();
                    }
                    else if(AsyncProcessor.LOG.k()) {
                        AsyncProcessor.LOG.v("null fetch emit tuple");
                    }
                }
            }
        }

        @Override
        public Object call() {
            return this.call();
        }

        // 去混淆评级： 低(30)
        private boolean shouldEmit(PipesResult pipesResult0) {
            return pipesResult0.getStatus() == STATUS.PARSE_SUCCESS || pipesResult0.getStatus() == STATUS.PARSE_SUCCESS_WITH_EXCEPTION || pipesResult0.isIntermediate() && this.asyncConfig.isEmitIntermediateResults();
        }
    }

    private static final b LOG = null;
    private static long MAX_OFFER_WAIT_MS = 0L;
    static final int PARSER_FUTURE_CODE = 1;
    static final int WATCHER_FUTURE_CODE = 3;
    private boolean addedEmitterSemaphores;
    private final AsyncConfig asyncConfig;
    private final ArrayBlockingQueue emitData;
    private final ExecutorCompletionService executorCompletionService;
    private final ExecutorService executorService;
    private final ArrayBlockingQueue fetchEmitTuples;
    boolean isShuttingDown;
    private volatile int numEmitterThreadsFinished;
    private volatile int numParserThreadsFinished;
    private final AtomicLong totalProcessed;

    static {
        AsyncProcessor.LOG = d.b(AsyncProcessor.class);
        AsyncProcessor.MAX_OFFER_WAIT_MS = 120000L;
    }

    public AsyncProcessor(Path path0) {
        this(path0, null);
    }

    public AsyncProcessor(Path path0, PipesIterator pipesIterator0) {
        Exception exception2;
        this.totalProcessed = new AtomicLong(0L);
        this.numParserThreadsFinished = 0;
        this.numEmitterThreadsFinished = 0;
        this.addedEmitterSemaphores = false;
        this.isShuttingDown = false;
        AsyncConfig asyncConfig0 = AsyncConfig.load(path0);
        this.asyncConfig = asyncConfig0;
        this.fetchEmitTuples = new ArrayBlockingQueue(asyncConfig0.getQueueSize());
        this.emitData = new ArrayBlockingQueue(100);
        ExecutorService executorService0 = Executors.newFixedThreadPool(asyncConfig0.getNumEmitters() + asyncConfig0.getNumClients() + 1);
        this.executorService = executorService0;
        ExecutorCompletionService executorCompletionService0 = new ExecutorCompletionService(executorService0);
        this.executorCompletionService = executorCompletionService0;
        try {
            if(!path0.toAbsolutePath().equals(asyncConfig0.getTikaConfig().toAbsolutePath())) {
                goto label_16;
            }
            goto label_19;
        }
        catch(Exception exception0) {
            goto label_42;
        }
        try {
        label_16:
            Path path1 = path0.toAbsolutePath();
            Path path2 = asyncConfig0.getTikaConfig().toAbsolutePath();
            AsyncProcessor.LOG.z(path1, path2, "TikaConfig for AsyncProcessor ({}) is different from TikaConfig for workers ({}). If this is intended, please ignore this warning.");
        }
        catch(Exception exception1) {
            exception2 = exception1;
            AsyncProcessor.LOG.p("problem initializing AsyncProcessor", exception2);
            this.executorService.shutdownNow();
            this.asyncConfig.getPipesReporter().error(exception2);
            throw exception2;
        }
        try {
        label_19:
            executorCompletionService0.submit(() -> try {
                while(true) {
                    Thread.sleep(500L);
                    this.checkActive();
                }
            }
            catch(InterruptedException unused_ex) {
                return 3;
            });
            if(pipesIterator0 != null) {
                goto label_21;
            }
            goto label_24;
        }
        catch(Exception exception0) {
            goto label_42;
        }
        try {
        label_21:
            if(pipesIterator0 instanceof TotalCounter) {
                AsyncProcessor.LOG.j("going to total counts");
                this.startCounter(((TotalCounter)pipesIterator0));
            }
        }
        catch(Exception exception1) {
            exception2 = exception1;
            AsyncProcessor.LOG.p("problem initializing AsyncProcessor", exception2);
            this.executorService.shutdownNow();
            this.asyncConfig.getPipesReporter().error(exception2);
            throw exception2;
        }
    label_24:
        try {
            for(int v1 = 0; v1 < this.asyncConfig.getNumClients(); ++v1) {
                FetchEmitWorker asyncProcessor$FetchEmitWorker0 = new FetchEmitWorker(this, this.asyncConfig, this.fetchEmitTuples, this.emitData, 0);
                this.executorCompletionService.submit(asyncProcessor$FetchEmitWorker0);
            }
            EmitterManager emitterManager0 = EmitterManager.load(this.asyncConfig.getTikaConfig());
            for(int v = 0; v < this.asyncConfig.getNumEmitters(); ++v) {
                AsyncEmitter asyncEmitter0 = new AsyncEmitter(this.asyncConfig, this.emitData, emitterManager0);
                this.executorCompletionService.submit(asyncEmitter0);
            }
            return;
        }
        catch(Exception exception0) {
        label_42:
            exception2 = exception0;
        }
        AsyncProcessor.LOG.p("problem initializing AsyncProcessor", exception2);
        this.executorService.shutdownNow();
        this.asyncConfig.getPipesReporter().error(exception2);
        throw exception2;
    }

    public boolean checkActive() {
        synchronized(this) {
            boolean z = true;
            Future future0 = this.executorCompletionService.poll();
            if(future0 != null) {
                try {
                    Integer integer0 = (Integer)future0.get();
                    switch(((int)integer0)) {
                        case 1: {
                            ++this.numParserThreadsFinished;
                            AsyncProcessor.LOG.a(this.numParserThreadsFinished, "fetchEmitWorker finished, total {}");
                            goto label_22;
                        }
                        case 2: {
                            ++this.numEmitterThreadsFinished;
                            AsyncProcessor.LOG.a(this.numEmitterThreadsFinished, "emitter thread finished, total {}");
                            goto label_22;
                        }
                        case 3: {
                            AsyncProcessor.LOG.j("watcher thread finished");
                            goto label_22;
                        }
                        default: {
                            throw new IllegalArgumentException("Don\'t recognize this future code: " + integer0);
                        }
                    }
                }
                catch(ExecutionException executionException0) {
                }
                AsyncProcessor.LOG.p("execution exception", executionException0);
                this.asyncConfig.getPipesReporter().error(executionException0);
                throw new RuntimeException(executionException0);
            }
        label_22:
            if(this.numParserThreadsFinished == this.asyncConfig.getNumClients() && !this.addedEmitterSemaphores) {
                for(int v1 = 0; v1 < this.asyncConfig.getNumEmitters(); ++v1) {
                    try {
                        if(!this.emitData.offer(AsyncEmitter.EMIT_DATA_STOP_SEMAPHORE, AsyncProcessor.MAX_OFFER_WAIT_MS, TimeUnit.MILLISECONDS)) {
                            throw new RuntimeException("Couldn\'t offer emit data stop semaphore within " + AsyncProcessor.MAX_OFFER_WAIT_MS + " ms");
                        }
                    }
                    catch(InterruptedException interruptedException0) {
                        throw new RuntimeException(interruptedException0);
                    }
                }
                this.addedEmitterSemaphores = true;
            }
            if(this.numParserThreadsFinished == this.asyncConfig.getNumClients() && this.numEmitterThreadsFinished == this.asyncConfig.getNumEmitters()) {
                z = false;
            }
            return z;
        }
    }

    @Override
    public void close() {
        this.executorService.shutdownNow();
        this.asyncConfig.getPipesReporter().close();
    }

    public static long f() [...] // 潜在的解密器

    public void finished() {
        for(int v = 0; v < this.asyncConfig.getNumClients(); ++v) {
            if(!this.fetchEmitTuples.offer(PipesIterator.COMPLETED_SEMAPHORE, AsyncProcessor.MAX_OFFER_WAIT_MS, TimeUnit.MILLISECONDS)) {
                throw new RuntimeException("Couldn\'t offer completed semaphore within " + AsyncProcessor.MAX_OFFER_WAIT_MS + " ms");
            }
        }
    }

    public int getCapacity() {
        return this.fetchEmitTuples.remainingCapacity();
    }

    public long getTotalProcessed() {
        return this.totalProcessed.get();
    }

    // 检测为 Lambda 实现
    private Integer lambda$new$0() [...]

    private void lambda$startCounter$1(TotalCounter totalCounter0) {
        totalCounter0.startTotalCount();
        PipesReporter pipesReporter0 = this.asyncConfig.getPipesReporter();
        org.apache.tika.pipes.pipesiterator.TotalCountResult.STATUS totalCountResult$STATUS0 = totalCounter0.getTotalCount().getStatus();
        while(totalCountResult$STATUS0 == org.apache.tika.pipes.pipesiterator.TotalCountResult.STATUS.NOT_COMPLETED) {
            try {
                Thread.sleep(500L);
                TotalCountResult totalCountResult0 = totalCounter0.getTotalCount();
                AsyncProcessor.LOG.o("counter total  {} {} ", totalCountResult0.getStatus(), totalCountResult0.getTotalCount());
                pipesReporter0.report(totalCountResult0);
                totalCountResult$STATUS0 = totalCountResult0.getStatus();
                continue;
            }
            catch(InterruptedException unused_ex) {
            }
            break;
        }
    }

    public boolean offer(List list0, long v) {
        synchronized(this) {
            if(!this.isShuttingDown) {
                if(list0.size() > this.asyncConfig.getQueueSize()) {
                    throw new OfferLargerThanQueueSize(list0.size(), this.asyncConfig.getQueueSize());
                }
                long v2 = System.currentTimeMillis();
                for(long v3 = System.currentTimeMillis(); v3 - v2 < v; v3 = System.currentTimeMillis()) {
                    if(this.fetchEmitTuples.remainingCapacity() > list0.size()) {
                        try {
                            this.fetchEmitTuples.addAll(list0);
                            return true;
                        }
                        catch(IllegalStateException illegalStateException0) {
                            AsyncProcessor.LOG.n("couldn\'t add full list", illegalStateException0);
                        }
                    }
                    Thread.sleep(100L);
                }
                return false;
            }
        }
        throw new IllegalStateException("Can\'t call offer after calling close() or shutdownNow()");
    }

    public boolean offer(FetchEmitTuple fetchEmitTuple0, long v) {
        synchronized(this) {
            if(this.fetchEmitTuples != null) {
                if(this.isShuttingDown) {
                    throw new IllegalStateException("Can\'t call offer after calling close() or shutdownNow()");
                }
                this.checkActive();
                return this.fetchEmitTuples.offer(fetchEmitTuple0, v, TimeUnit.MILLISECONDS);
            }
        }
        throw new IllegalStateException("queue hasn\'t been initialized yet.");
    }

    private void startCounter(TotalCounter totalCounter0) {
        Thread thread0 = new Thread(new j(this, totalCounter0, 6));
        thread0.setDaemon(true);
        thread0.start();
    }
}

