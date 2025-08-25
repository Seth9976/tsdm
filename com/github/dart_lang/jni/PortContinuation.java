package com.github.dart_lang.jni;

import O2.C;
import q1.d;
import q1.i;

public class PortContinuation implements d {
    private final long port;

    static {
        System.loadLibrary("dartjni");
    }

    public PortContinuation(long v) {
        this.port = v;
    }

    private native void _resumeWith(long arg1, Object arg2) {
    }

    @Override  // q1.d
    public i getContext() {
        return C.b;
    }

    @Override  // q1.d
    public void resumeWith(Object object0) {
        this._resumeWith(this.port, object0);
    }
}

