package org.apache.tika.utils;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import org.apache.tika.parser.ParseContext;

public class ConcurrentUtils {
    public static Future execute(ParseContext parseContext0, Runnable runnable0) {
        ExecutorService executorService0 = (ExecutorService)parseContext0.get(ExecutorService.class);
        if(executorService0 == null) {
            Future future0 = new FutureTask(runnable0, null);
            new Thread(((Runnable)future0), "Tika Thread").start();
            return future0;
        }
        return executorService0.submit(runnable0);
    }
}

