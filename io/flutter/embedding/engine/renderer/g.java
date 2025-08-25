package io.flutter.embedding.engine.renderer;

import android.media.ImageReader;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayDeque;

public final class g {
    public final ImageReader a;
    public final ArrayDeque b;
    public boolean c;
    public final FlutterRenderer.ImageReaderSurfaceProducer d;

    public g(FlutterRenderer.ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer0, ImageReader imageReader0) {
        this.d = flutterRenderer$ImageReaderSurfaceProducer0;
        this.b = new ArrayDeque();
        this.c = false;
        this.a = imageReader0;
        imageReader0.setOnImageAvailableListener(new f(this), new Handler(Looper.getMainLooper()));
    }
}

