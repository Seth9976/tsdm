package org.chromium.base;

import android.os.Handler;
import android.os.HandlerThread;
import io.flutter.embedding.engine.renderer.h;
import m3.d;
import m3.e;
import org.chromium.base.annotations.CalledByNative;

public class JavaHandlerThread {
    public final HandlerThread a;
    public Throwable b;

    public JavaHandlerThread(String s, int v) {
        this.a = new HandlerThread(s, v);
    }

    @CalledByNative
    public static JavaHandlerThread create(String s, int v) {
        return new JavaHandlerThread(s, v);
    }

    @CalledByNative
    public final Throwable getUncaughtExceptionIfAny() {
        return this.b;
    }

    @CalledByNative
    public final boolean isAlive() {
        return this.a.isAlive();
    }

    @CalledByNative
    public final void joinThread() {
        for(boolean z = false; !z; z = true) {
            try {
                this.a.join();
            }
            catch(InterruptedException unused_ex) {
            }
        }
    }

    @CalledByNative
    public final void listenForUncaughtExceptionsForTesting() {
        e e0 = new e(this);
        this.a.setUncaughtExceptionHandler(e0);
    }

    @CalledByNative
    public final void quitThreadSafely(long v) {
        new Handler(this.a.getLooper()).post(new h(this, v));
        this.a.getLooper().quitSafely();
    }

    @CalledByNative
    public final void startAndInitialize(long v, long v1) {
        HandlerThread handlerThread0 = this.a;
        if(handlerThread0.getState() == Thread.State.NEW) {
            handlerThread0.start();
        }
        new Handler(handlerThread0.getLooper()).post(new d(v, v1));
    }
}

