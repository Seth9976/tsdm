package io.flutter.embedding.engine.renderer;

import android.media.Image;
import android.media.ImageReader.OnImageAvailableListener;
import android.media.ImageReader;
import android.util.Log;

public final class f implements ImageReader.OnImageAvailableListener {
    public final g a;

    public f(g g0) {
        this.a = g0;
    }

    @Override  // android.media.ImageReader$OnImageAvailableListener
    public final void onImageAvailable(ImageReader imageReader0) {
        Image image0;
        g g0 = this.a;
        g0.getClass();
        try {
            image0 = imageReader0.acquireLatestImage();
        }
        catch(IllegalStateException illegalStateException0) {
            Log.e("ImageReaderSurfaceProducer", "onImageAvailable acquireLatestImage failed: " + illegalStateException0);
            image0 = null;
        }
        if(image0 != null) {
            FlutterRenderer.ImageReaderSurfaceProducer flutterRenderer$ImageReaderSurfaceProducer0 = g0.d;
            if(!flutterRenderer$ImageReaderSurfaceProducer0.released && !g0.c) {
                flutterRenderer$ImageReaderSurfaceProducer0.onImage(imageReader0, image0);
                return;
            }
            image0.close();
        }
    }
}

