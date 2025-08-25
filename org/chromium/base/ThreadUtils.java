package org.chromium.base;

import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import m3.p;
import org.chromium.base.annotations.CalledByNative;
import p3.c;

public class ThreadUtils {
    public static final Object a;
    public static Handler b;

    static {
        ThreadUtils.a = new Object();
    }

    public static Handler a() {
        boolean z;
        synchronized(ThreadUtils.a) {
            if(ThreadUtils.b == null) {
                ThreadUtils.b = new Handler(Looper.getMainLooper());
                Handler handler0 = ThreadUtils.a();
                new c(handler0, 6);
                new c(handler0, 7);
                new c(handler0, 8);
                z = true;
            }
            else {
                z = false;
            }
        }
        if(z) {
            TraceEvent.k.set(true);
            if(TraceEvent.j) {
                p.a();
            }
        }
        return ThreadUtils.b;
    }

    @CalledByNative
    public static boolean isThreadPriorityAudio(int v) {
        return Process.getThreadPriority(v) == -16;
    }

    @CalledByNative
    public static void setThreadPriorityAudio(int v) {
        Process.setThreadPriority(v, -16);
    }
}

