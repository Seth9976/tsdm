package D;

import java.util.concurrent.ThreadFactory;

public final class o implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable0) {
        return new n(runnable0);
    }
}

