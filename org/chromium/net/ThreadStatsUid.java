package org.chromium.net;

import android.net.TrafficStats;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class ThreadStatsUid {
    private static final Method sClearThreadStatsUid;
    private static final Method sSetThreadStatsUid;

    static {
        try {
            ThreadStatsUid.sSetThreadStatsUid = TrafficStats.class.getMethod("setThreadStatsUid", Integer.TYPE);
            ThreadStatsUid.sClearThreadStatsUid = TrafficStats.class.getMethod("clearThreadStatsUid");
        }
        catch(NoSuchMethodException | SecurityException exception0) {
            throw new RuntimeException("Unable to get TrafficStats methods", exception0);
        }
    }

    public static void clear() {
        try {
            ThreadStatsUid.sClearThreadStatsUid.invoke(null);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException("TrafficStats.clearThreadStatsUid failed", invocationTargetException0);
        }
    }

    public static void set(int v) {
        try {
            ThreadStatsUid.sSetThreadStatsUid.invoke(null, v);
        }
        catch(IllegalAccessException illegalAccessException0) {
            throw new RuntimeException("TrafficStats.setThreadStatsUid failed", illegalAccessException0);
        }
        catch(InvocationTargetException invocationTargetException0) {
            throw new RuntimeException("TrafficStats.setThreadStatsUid failed", invocationTargetException0);
        }
    }
}

