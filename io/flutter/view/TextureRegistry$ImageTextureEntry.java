package io.flutter.view;

import android.media.Image;
import g.a;

@a
public interface TextureRegistry.ImageTextureEntry {
    long id();

    void pushImage(Image arg1);

    void release();
}

