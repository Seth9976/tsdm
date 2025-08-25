package org.chromium.net;

import android.net.TrafficStats;
import android.os.Process;
import org.chromium.base.annotations.CalledByNative;

public class AndroidTrafficStats {
    @CalledByNative
    private static long getCurrentUidRxBytes() {
        long v = TrafficStats.getUidRxBytes(Process.myUid());
        return v == -1L ? 0L : v;
    }

    @CalledByNative
    private static long getCurrentUidTxBytes() {
        long v = TrafficStats.getUidTxBytes(Process.myUid());
        return v == -1L ? 0L : v;
    }

    @CalledByNative
    private static long getTotalRxBytes() {
        long v = TrafficStats.getTotalRxBytes();
        return v == -1L ? 0L : v;
    }

    @CalledByNative
    private static long getTotalTxBytes() {
        long v = TrafficStats.getTotalTxBytes();
        return v == -1L ? 0L : v;
    }
}

