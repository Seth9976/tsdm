package org.chromium.base;

import org.chromium.base.annotations.CalledByNative;

public class EventLog {
    @CalledByNative
    public static void writeEvent(int v, int v1) {
        android.util.EventLog.writeEvent(v, v1);
    }
}

