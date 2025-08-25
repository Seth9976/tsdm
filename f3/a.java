package f3;

import java.util.concurrent.ThreadFactory;
import org.apache.tika.concurrent.SimpleThreadPoolExecutor;

public final class a implements ThreadFactory {
    @Override
    public final Thread newThread(Runnable runnable0) {
        return SimpleThreadPoolExecutor.lambda$new$0(runnable0);
    }
}

