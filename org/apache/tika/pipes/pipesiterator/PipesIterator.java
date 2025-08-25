package org.apache.tika.pipes.pipesiterator;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.apache.tika.config.ConfigBase;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.exception.TikaTimeoutException;
import org.apache.tika.pipes.FetchEmitTuple.ON_PARSE_EXCEPTION;
import org.apache.tika.pipes.FetchEmitTuple;
import org.apache.tika.pipes.HandlerConfig.PARSE_MODE;
import org.apache.tika.pipes.HandlerConfig;
import org.apache.tika.sax.BasicContentHandlerFactory.HANDLER_TYPE;
import org.apache.tika.sax.BasicContentHandlerFactory;
import q3.b;
import q3.d;

public abstract class PipesIterator extends ConfigBase implements Iterable, Callable, Initializable {
    class TupleIterator implements Iterator {
        FetchEmitTuple next;

        private TupleIterator() {
            this.next = null;
        }

        public TupleIterator(int v) {
        }

        private void checkThreadOk() {
            if(PipesIterator.this.futureTask.isDone()) {
                try {
                    PipesIterator.this.futureTask.get();
                }
                catch(ExecutionException executionException0) {
                    throw new RuntimeException(executionException0.getCause());
                }
            }
        }

        @Override
        public boolean hasNext() {
            if(this.next == null) {
                this.next = this.pollNext();
            }
            return this.next != PipesIterator.COMPLETED_SEMAPHORE;
        }

        @Override
        public Object next() {
            return this.next();
        }

        public FetchEmitTuple next() {
            FetchEmitTuple fetchEmitTuple0 = this.next;
            if(fetchEmitTuple0 == PipesIterator.COMPLETED_SEMAPHORE) {
                throw new IllegalStateException("don\'t call next() after hasNext() has returned false!");
            }
            this.next = this.pollNext();
            return fetchEmitTuple0;
        }

        private FetchEmitTuple pollNext() {
            FetchEmitTuple fetchEmitTuple0;
            try {
                long v = System.currentTimeMillis();
                long v1 = System.currentTimeMillis() - v;
                fetchEmitTuple0 = null;
                while(fetchEmitTuple0 == null && v1 < PipesIterator.this.maxWaitMs) {
                    this.checkThreadOk();
                    fetchEmitTuple0 = (FetchEmitTuple)PipesIterator.this.queue.poll(100L, TimeUnit.MILLISECONDS);
                    v1 = System.currentTimeMillis() - v;
                }
            }
            catch(InterruptedException unused_ex) {
                PipesIterator.LOGGER.t("interrupted");
                return PipesIterator.COMPLETED_SEMAPHORE;
            }
            if(fetchEmitTuple0 == null) {
                throw new TikaTimeoutException("waited longer than " + PipesIterator.this.maxWaitMs + "ms for the next tuple");
            }
            return fetchEmitTuple0;
        }
    }

    public static final FetchEmitTuple COMPLETED_SEMAPHORE = null;
    public static final long DEFAULT_MAX_WAIT_MS = 300000L;
    public static final int DEFAULT_QUEUE_SIZE = 1000;
    private static final b LOGGER;
    private int added;
    private String emitterName;
    private String fetcherName;
    private FutureTask futureTask;
    private HANDLER_TYPE handlerType;
    private int maxEmbeddedResources;
    private long maxWaitMs;
    private ON_PARSE_EXCEPTION onParseException;
    private PARSE_MODE parseMode;
    private ArrayBlockingQueue queue;
    private int queueSize;
    private boolean throwOnWriteLimitReached;
    private int writeLimit;

    static {
        PipesIterator.COMPLETED_SEMAPHORE = new FetchEmitTuple(null, null, null, null, null, null);
        PipesIterator.LOGGER = d.b(PipesIterator.class);
    }

    public PipesIterator() {
        this.maxWaitMs = 300000L;
        this.queue = null;
        this.queueSize = 1000;
        this.onParseException = ON_PARSE_EXCEPTION.EMIT;
        this.handlerType = HANDLER_TYPE.TEXT;
        this.parseMode = PARSE_MODE.RMETA;
        this.throwOnWriteLimitReached = false;
        this.writeLimit = -1;
        this.maxEmbeddedResources = -1;
        this.added = 0;
    }

    public static PipesIterator build(Path path0) {
        try(InputStream inputStream0 = Files.newInputStream(path0, new OpenOption[0])) {
            return (PipesIterator)ConfigBase.buildSingle("pipesIterator", PipesIterator.class, inputStream0);
        }
    }

    public Integer call() {
        this.enqueue();
        this.tryToAdd(PipesIterator.COMPLETED_SEMAPHORE);
        return this.added;
    }

    @Override
    public Object call() {
        return this.call();
    }

    @Override  // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
    }

    public abstract void enqueue();

    public String getEmitterName() {
        return this.emitterName;
    }

    public String getFetcherName() {
        return this.fetcherName;
    }

    public HandlerConfig getHandlerConfig() {
        return new HandlerConfig(this.handlerType, this.parseMode, this.writeLimit, this.maxEmbeddedResources, this.throwOnWriteLimitReached);
    }

    public ON_PARSE_EXCEPTION getOnParseException() {
        return this.onParseException;
    }

    @Override  // org.apache.tika.config.Initializable
    public void initialize(Map map0) {
    }

    @Override
    public Iterator iterator() {
        if(this.futureTask != null) {
            throw new IllegalStateException("Can\'t call iterator more than once!");
        }
        this.futureTask = new FutureTask(this);
        this.queue = new ArrayBlockingQueue(this.queueSize);
        new Thread(this.futureTask).start();
        return new TupleIterator(this, 0);
    }

    @Field
    public void setEmitterName(String s) {
        this.emitterName = s;
    }

    @Field
    public void setFetcherName(String s) {
        this.fetcherName = s;
    }

    @Field
    public void setHandlerType(String s) {
        this.handlerType = BasicContentHandlerFactory.parseHandlerType(s, HANDLER_TYPE.TEXT);
    }

    @Field
    public void setMaxEmbeddedResources(int v) {
        this.maxEmbeddedResources = v;
    }

    @Field
    public void setMaxWaitMs(long v) {
        this.maxWaitMs = v;
    }

    @Field
    public void setOnParseException(String s) {
        if("skip".equalsIgnoreCase(s)) {
            this.setOnParseException(ON_PARSE_EXCEPTION.SKIP);
            return;
        }
        if(!"emit".equalsIgnoreCase(s)) {
            throw new TikaConfigException("must be either \'skip\' or \'emit\': " + s);
        }
        this.setOnParseException(ON_PARSE_EXCEPTION.EMIT);
    }

    public void setOnParseException(ON_PARSE_EXCEPTION fetchEmitTuple$ON_PARSE_EXCEPTION0) {
        this.onParseException = fetchEmitTuple$ON_PARSE_EXCEPTION0;
    }

    @Field
    public void setParseMode(String s) {
        this.setParseMode(PARSE_MODE.parseMode(s));
    }

    public void setParseMode(PARSE_MODE handlerConfig$PARSE_MODE0) {
        this.parseMode = handlerConfig$PARSE_MODE0;
    }

    @Field
    public void setQueueSize(int v) {
        this.queueSize = v;
    }

    @Field
    public void setThrowOnWriteLimitReached(boolean z) {
        this.throwOnWriteLimitReached = z;
    }

    @Field
    public void setWriteLimit(int v) {
        this.writeLimit = v;
    }

    public void tryToAdd(FetchEmitTuple fetchEmitTuple0) {
        ++this.added;
        if(!this.queue.offer(fetchEmitTuple0, this.maxWaitMs, TimeUnit.MILLISECONDS)) {
            throw new TimeoutException("timed out while offering");
        }
    }
}

