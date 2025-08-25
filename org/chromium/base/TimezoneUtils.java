package org.chromium.base;

import android.os.StrictMode;
import org.chromium.base.annotations.CalledByNative;

public class TimezoneUtils {
    @CalledByNative
    public static String getDefaultTimeZoneId() {
        StrictMode.setThreadPolicy(StrictMode.allowThreadDiskReads());
        return "Asia/Shanghai";
    }
}

