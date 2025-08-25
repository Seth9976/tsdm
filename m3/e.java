package m3;

import org.chromium.base.JavaHandlerThread;

public final class e implements Thread.UncaughtExceptionHandler {
    public final JavaHandlerThread a;

    public e(JavaHandlerThread javaHandlerThread0) {
        this.a = javaHandlerThread0;
    }

    @Override
    public final void uncaughtException(Thread thread0, Throwable throwable0) {
        this.a.b = throwable0;
    }
}

