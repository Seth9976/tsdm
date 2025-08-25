package org.chromium.base;

import R.o;
import Z.n;
import android.os.Looper;
import j..util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;
import m3.i;
import org.chromium.base.annotations.CalledByNative;

public class ApplicationStatus {
    public static final Map a;
    public static n b;
    public static i c;

    static {
        ApplicationStatus.a = DesugarCollections.synchronizedMap(new HashMap());
    }

    public static void a() {
        synchronized(ApplicationStatus.a) {
        }
    }

    @CalledByNative
    public static int getStateForApplication() {
        synchronized(ApplicationStatus.a) {
        }
        return 0;
    }

    @CalledByNative
    public static boolean hasVisibleActivities() {
        switch(ApplicationStatus.getStateForApplication()) {
            case 1: 
            case 2: {
                return true;
            }
            default: {
                return false;
            }
        }
    }

    @CalledByNative
    public static void registerThreadSafeNativeApplicationStateListener() {
        o o0 = new o(1);
        if(ThreadUtils.a().getLooper() == Looper.myLooper()) {
            o0.run();
            return;
        }
        ThreadUtils.a().post(o0);
    }
}

