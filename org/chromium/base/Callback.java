package org.chromium.base;

import org.chromium.base.annotations.CalledByNative;

public interface Callback {
    public static abstract class Helper {
        @CalledByNative
        public static void onBooleanResultFromNative(Callback callback0, boolean z) {
            callback0.a();
        }

        @CalledByNative
        public static void onIntResultFromNative(Callback callback0, int v) {
            callback0.a();
        }

        @CalledByNative
        public static void onLongResultFromNative(Callback callback0, long v) {
            callback0.a();
        }

        @CalledByNative
        public static void onObjectResultFromNative(Callback callback0, Object object0) {
            callback0.a();
        }

        @CalledByNative
        public static void onTimeResultFromNative(Callback callback0, long v) {
            callback0.a();
        }

        @CalledByNative
        public static void runRunnable(Runnable runnable0) {
            runnable0.run();
        }
    }

    void a();
}

