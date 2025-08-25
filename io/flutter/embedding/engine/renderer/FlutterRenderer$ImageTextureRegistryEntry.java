package io.flutter.embedding.engine.renderer;

import android.annotation.TargetApi;
import android.media.Image;
import android.os.Build.VERSION;
import android.util.Log;
import g.a;
import io.flutter.view.TextureRegistry.ImageConsumer;
import io.flutter.view.TextureRegistry.ImageTextureEntry;
import java.io.IOException;

@a
final class FlutterRenderer.ImageTextureRegistryEntry implements TextureRegistry.ImageConsumer, TextureRegistry.ImageTextureEntry {
    private static final String TAG = "ImageTextureRegistryEntry";
    private final long id;
    private boolean ignoringFence;
    private Image image;
    private boolean released;

    public FlutterRenderer.ImageTextureRegistryEntry(j j0, long v) {
        j.this = j0;
        super();
        this.ignoringFence = false;
        this.id = v;
    }

    @Override  // io.flutter.view.TextureRegistry$ImageConsumer
    @TargetApi(29)
    public Image acquireLatestImage() {
        Image image0;
        synchronized(this) {
            image0 = this.image;
            this.image = null;
        }
        this.maybeWaitOnFence(image0);
        return image0;
    }

    @Override
    public void finalize() {
        if(this.released) {
            super.finalize();
            return;
        }
        try {
            Image image0 = this.image;
            if(image0 != null) {
                image0.close();
                this.image = null;
            }
            this.released = true;
            h h0 = new h(this.id, j.this.a);
            j.this.d.post(h0);
        }
        finally {
            super.finalize();
        }
    }

    @Override  // io.flutter.view.TextureRegistry$ImageTextureEntry
    public long id() {
        return this.id;
    }

    @TargetApi(29)
    private void maybeWaitOnFence(Image image0) {
        if(image0 == null || this.ignoringFence) {
            return;
        }
        if(Build.VERSION.SDK_INT >= 33) {
            this.waitOnFence(image0);
            return;
        }
        this.ignoringFence = true;
    }

    @Override  // io.flutter.view.TextureRegistry$ImageTextureEntry
    public void pushImage(Image image0) {
        Image image1;
        if(!this.released) {
            synchronized(this) {
                image1 = this.image;
                this.image = image0;
            }
            if(image1 != null) {
                Log.e("ImageTextureRegistryEntry", "Dropping PlatformView Frame");
                image1.close();
            }
            if(image0 != null) {
                j.this.a.scheduleFrame();
            }
        }
    }

    @Override  // io.flutter.view.TextureRegistry$ImageTextureEntry
    public void release() {
        if(this.released) {
            return;
        }
        this.released = true;
        Image image0 = this.image;
        if(image0 != null) {
            image0.close();
            this.image = null;
        }
        j.this.a.unregisterTexture(this.id);
    }

    @TargetApi(33)
    private void waitOnFence(Image image0) {
        try {
            image0.getFence().awaitForever();
        }
        catch(IOException unused_ex) {
        }
    }
}

