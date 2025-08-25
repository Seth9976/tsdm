package org.chromium.base;

import m3.c;
import org.chromium.base.annotations.CalledByNative;

public class EarlyTraceEvent {
    public static final Object a;

    static {
        EarlyTraceEvent.a = new Object();
    }

    @CalledByNative
    public static boolean getBackgroundStartupTracingFlag() {
        return false;
    }

    @CalledByNative
    public static void setBackgroundStartupTracingFlag(boolean z) {
        c.a.edit().putBoolean("bg_startup_tracing", z).apply();
    }
}

