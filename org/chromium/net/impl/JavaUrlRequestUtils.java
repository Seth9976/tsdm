package org.chromium.net.impl;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.concurrent.Executor;
import org.chromium.net.InlineExecutionProhibitedException;

public final class JavaUrlRequestUtils {
    public interface CheckedRunnable {
        void run();
    }

    public static final class DirectPreventingExecutor implements Executor {
        static final class InlineCheckingRunnable implements Runnable {
            private Thread mCallingThread;
            private final Runnable mCommand;
            private InlineExecutionProhibitedException mExecutedInline;

            private InlineCheckingRunnable(Runnable runnable0, Thread thread0) {
                this.mCommand = runnable0;
                this.mCallingThread = thread0;
            }

            public InlineCheckingRunnable(Runnable runnable0, Thread thread0, int v) {
                this(runnable0, thread0);
            }

            public static void b(InlineCheckingRunnable javaUrlRequestUtils$DirectPreventingExecutor$InlineCheckingRunnable0) {
                javaUrlRequestUtils$DirectPreventingExecutor$InlineCheckingRunnable0.mCallingThread = null;
            }

            @Override
            public void run() {
                if(Thread.currentThread() == this.mCallingThread) {
                    this.mExecutedInline = new InlineExecutionProhibitedException();
                    return;
                }
                this.mCommand.run();
            }
        }

        private final Executor mDelegate;

        public DirectPreventingExecutor(Executor executor0) {
            this.mDelegate = executor0;
        }

        @Override
        public void execute(Runnable runnable0) {
            InlineCheckingRunnable javaUrlRequestUtils$DirectPreventingExecutor$InlineCheckingRunnable0 = new InlineCheckingRunnable(runnable0, Thread.currentThread(), 0);
            this.mDelegate.execute(javaUrlRequestUtils$DirectPreventingExecutor$InlineCheckingRunnable0);
            if(javaUrlRequestUtils$DirectPreventingExecutor$InlineCheckingRunnable0.mExecutedInline != null) {
                throw javaUrlRequestUtils$DirectPreventingExecutor$InlineCheckingRunnable0.mExecutedInline;
            }
            InlineCheckingRunnable.b(javaUrlRequestUtils$DirectPreventingExecutor$InlineCheckingRunnable0);
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface State {
        public static final int AWAITING_FOLLOW_REDIRECT = 3;
        public static final int AWAITING_READ = 4;
        public static final int CANCELLED = 8;
        public static final int COMPLETE = 7;
        public static final int ERROR = 6;
        public static final int NOT_STARTED = 0;
        public static final int READING = 5;
        public static final int REDIRECT_RECEIVED = 2;
        public static final int STARTED = 1;

    }

}

