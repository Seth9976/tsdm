package io.flutter.view;

import android.view.Choreographer.FrameCallback;

public final class s implements Choreographer.FrameCallback {
    public long a;
    public final t b;

    public s(t t0, long v) {
        this.b = t0;
        this.a = v;
    }

    @Override  // android.view.Choreographer$FrameCallback
    public final void doFrame(long v) {
        long v1 = System.nanoTime() - v;
        this.b.b.onVsync((v1 >= 0L ? v1 : 0L), this.b.a, this.a);
        this.b.c = this;
    }
}

