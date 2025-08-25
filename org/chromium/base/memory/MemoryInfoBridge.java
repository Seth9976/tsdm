package org.chromium.base.memory;

import android.app.ActivityManager;
import android.os.Debug.MemoryInfo;
import android.os.Process;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class MemoryInfoBridge {
    @CalledByNative
    public static Debug.MemoryInfo getActivityManagerMemoryInfoForSelf() {
        ActivityManager activityManager0 = (ActivityManager)h.g.getSystemService("activity");
        int v = Process.myPid();
        try {
            Debug.MemoryInfo[] arr_debug$MemoryInfo = activityManager0.getProcessMemoryInfo(new int[]{v});
            return arr_debug$MemoryInfo == null ? null : arr_debug$MemoryInfo[0];
        }
        catch(SecurityException unused_ex) {
            return null;
        }
    }
}

