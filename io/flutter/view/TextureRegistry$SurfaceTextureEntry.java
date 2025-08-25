package io.flutter.view;

import android.graphics.SurfaceTexture;
import g.a;

@a
public interface TextureRegistry.SurfaceTextureEntry {
    long id();

    void release();

    void setOnFrameConsumedListener(n arg1);

    void setOnTrimMemoryListener(o arg1);

    SurfaceTexture surfaceTexture();
}

