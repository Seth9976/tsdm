package org.chromium.base;

import org.chromium.base.annotations.CalledByNative;

public interface IntStringCallback {
    @CalledByNative
    void onResult(int arg1, String arg2);
}

