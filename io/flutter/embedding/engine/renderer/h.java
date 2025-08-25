package io.flutter.embedding.engine.renderer;

import J.N;
import io.flutter.embedding.engine.FlutterJNI;
import org.chromium.base.JavaHandlerThread;

public final class h implements Runnable {
    public final int i;
    public final long j;
    public final Object k;

    public h(long v, FlutterJNI flutterJNI0) {
        this.i = 0;
        super();
        this.j = v;
        this.k = flutterJNI0;
    }

    public h(JavaHandlerThread javaHandlerThread0, long v) {
        this.i = 1;
        super();
        this.k = javaHandlerThread0;
        this.j = v;
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            ((JavaHandlerThread)this.k).a.quit();
            N.MYwg$x8E(this.j);
            return;
        }
        FlutterJNI flutterJNI0 = (FlutterJNI)this.k;
        if(flutterJNI0.isAttached()) {
            flutterJNI0.unregisterTexture(this.j);
        }
    }
}

