package org.chromium.net.urlconnection;

import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

class MessageLoop implements Executor {
    static final boolean $assertionsDisabled = false;
    private static final long INVALID_THREAD_ID = -1L;
    private boolean mLoopFailed;
    private boolean mLoopRunning;
    private InterruptedIOException mPriorInterruptedIOException;
    private RuntimeException mPriorRuntimeException;
    private final BlockingQueue mQueue;
    private long mThreadId;

    public MessageLoop() {
        this.mThreadId = -1L;
        this.mQueue = new LinkedBlockingQueue();
    }

    private boolean calledOnValidThread() {
        long v = this.mThreadId;
        if(v == -1L) {
            this.mThreadId = Thread.currentThread().getId();
            return true;
        }
        return v == Thread.currentThread().getId();
    }

    @Override
    public void execute(Runnable runnable0) {
        if(runnable0 != null) {
            try {
                this.mQueue.put(runnable0);
                return;
            }
            catch(InterruptedException interruptedException0) {
                throw new RejectedExecutionException(interruptedException0);
            }
        }
        throw new IllegalArgumentException();
    }

    public boolean hasLoopFailed() {
        return this.mLoopFailed;
    }

    public boolean isRunning() {
        return this.mLoopRunning;
    }

    public void loop() {
        this.loop(0);
    }

    public void loop(int v) {
        long v1 = System.nanoTime();
        long v2 = TimeUnit.NANOSECONDS.convert(((long)v), TimeUnit.MILLISECONDS);
        if(this.mLoopFailed) {
            InterruptedIOException interruptedIOException0 = this.mPriorInterruptedIOException;
            if(interruptedIOException0 == null) {
                throw this.mPriorRuntimeException;
            }
            throw interruptedIOException0;
        }
        if(this.mLoopRunning) {
            throw new IllegalStateException("Cannot run loop when it is already running.");
        }
        this.mLoopRunning = true;
        while(this.mLoopRunning) {
            try {
                if(v == 0) {
                    this.take(false, 0L).run();
                    continue;
                }
                this.take(true, v2 - System.nanoTime() + v1).run();
                continue;
            label_16:
                goto label_22;
            }
            catch(InterruptedIOException interruptedIOException1) {
            }
            catch(RuntimeException runtimeException0) {
                goto label_16;
            }
            this.mLoopRunning = false;
            this.mLoopFailed = true;
            this.mPriorInterruptedIOException = interruptedIOException1;
            throw interruptedIOException1;
        label_22:
            this.mLoopRunning = false;
            this.mLoopFailed = true;
            this.mPriorRuntimeException = runtimeException0;
            throw runtimeException0;
        }
        return;
    }

    public void quit() {
        this.mLoopRunning = false;
    }

    private Runnable take(boolean z, long v) {
        Runnable runnable0;
        try {
            runnable0 = z ? ((Runnable)this.mQueue.poll(v, TimeUnit.NANOSECONDS)) : ((Runnable)this.mQueue.take());
        }
        catch(InterruptedException interruptedException0) {
            InterruptedIOException interruptedIOException0 = new InterruptedIOException();
            interruptedIOException0.initCause(interruptedException0);
            throw interruptedIOException0;
        }
        if(runnable0 == null) {
            throw new SocketTimeoutException();
        }
        return runnable0;
    }
}

