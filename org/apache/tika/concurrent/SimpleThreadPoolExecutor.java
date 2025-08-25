package org.apache.tika.concurrent;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class SimpleThreadPoolExecutor extends ThreadPoolExecutor implements ConfigurableThreadPoolExecutor {
    public SimpleThreadPoolExecutor() {
        super(1, 2, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), (Runnable runnable0) -> new Thread(runnable0, "Tika Executor Thread"));
    }

    // 检测为 Lambda 实现
    private static Thread lambda$new$0(Runnable runnable0) [...]
}

