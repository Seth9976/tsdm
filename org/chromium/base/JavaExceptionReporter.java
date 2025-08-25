package org.chromium.base;

import J.N;
import org.chromium.base.annotations.CalledByNative;

public class JavaExceptionReporter implements Thread.UncaughtExceptionHandler {
    public final Thread.UncaughtExceptionHandler a;
    public final boolean b;
    public boolean c;

    public JavaExceptionReporter(Thread.UncaughtExceptionHandler thread$UncaughtExceptionHandler0, boolean z) {
        this.a = thread$UncaughtExceptionHandler0;
        this.b = z;
    }

    @CalledByNative
    public static void installHandler(boolean z) {
        Thread.setDefaultUncaughtExceptionHandler(new JavaExceptionReporter(Thread.getDefaultUncaughtExceptionHandler(), z));
    }

    @Override
    public final void uncaughtException(Thread thread0, Throwable throwable0) {
        if(!this.c) {
            this.c = true;
            N.MLlibBXh(this.b, throwable0);
        }
        Thread.UncaughtExceptionHandler thread$UncaughtExceptionHandler0 = this.a;
        if(thread$UncaughtExceptionHandler0 != null) {
            thread$UncaughtExceptionHandler0.uncaughtException(thread0, throwable0);
        }
    }
}

