package org.chromium.base.task;

import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import o.m;
import org.chromium.base.annotations.CalledByNative;
import p3.b;
import p3.d;
import p3.f;

public class PostTask {
    public static final Object a;
    public static ArrayList b;
    public static volatile boolean c;
    public static final b d;
    public static final m e;

    static {
        PostTask.a = new Object();
        PostTask.b = new ArrayList();
        b b0 = new b(b.i, b.j, 30L, TimeUnit.SECONDS, b.l, b.k);  // 初始化器: Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V
        b0.allowCoreThreadTimeOut(true);
        PostTask.d = b0;
        m m0 = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
        m0.i = new d[6];
        for(int v = 0; v < 6; ++v) {
            d[] arr_d = (d[])m0.i;
            f f0 = new f("TaskRunnerImpl", v, 0);
            f.a();
            arr_d[v] = f0;
        }
        PostTask.e = m0;
    }

    @CalledByNative
    public static void onNativeSchedulerReady() {
        if(!PostTask.c) {
            PostTask.c = true;
            synchronized(PostTask.a) {
                ArrayList arrayList0 = PostTask.b;
                PostTask.b = null;
            }
            for(Object object0: arrayList0) {
                ((f)object0).b();
            }
        }
    }
}

