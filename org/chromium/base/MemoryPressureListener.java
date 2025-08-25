package org.chromium.base;

import b;
import m3.i;
import org.chromium.base.annotations.CalledByNative;

public class MemoryPressureListener {
    public static i a;

    @CalledByNative
    public static void addNativeCallback() {
        b b0 = new b(7);
        if(MemoryPressureListener.a == null) {
            MemoryPressureListener.a = new i();
        }
        MemoryPressureListener.a.d(b0);
    }
}

