package io.flutter.view;

import android.view.Surface;
import g.a;

@a
public interface TextureRegistry.SurfaceProducer {
    Surface getForcedNewSurface();

    int getHeight();

    Surface getSurface();

    int getWidth();

    boolean handlesCropAndRotation();

    long id();

    void release();

    void scheduleFrame();

    void setCallback(p arg1);

    void setSize(int arg1, int arg2);
}

