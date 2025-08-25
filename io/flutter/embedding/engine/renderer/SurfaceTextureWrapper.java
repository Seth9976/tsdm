package io.flutter.embedding.engine.renderer;

import android.graphics.SurfaceTexture;
import g.a;

@a
public class SurfaceTextureWrapper {
    private boolean attached;
    private boolean newFrameAvailable;
    private Runnable onFrameConsumed;
    private boolean released;
    private SurfaceTexture surfaceTexture;

    public SurfaceTextureWrapper(SurfaceTexture surfaceTexture0) {
        this(surfaceTexture0, null);
    }

    public SurfaceTextureWrapper(SurfaceTexture surfaceTexture0, Runnable runnable0) {
        this.newFrameAvailable = false;
        this.surfaceTexture = surfaceTexture0;
        this.released = false;
        this.onFrameConsumed = runnable0;
    }

    public void attachToGLContext(int v) {
        synchronized(this) {
            if(this.released) {
                return;
            }
            if(this.attached) {
                this.surfaceTexture.detachFromGLContext();
            }
            this.surfaceTexture.attachToGLContext(v);
            this.attached = true;
        }
    }

    public void detachFromGLContext() {
        synchronized(this) {
            if(this.attached && !this.released) {
                this.surfaceTexture.detachFromGLContext();
                this.attached = false;
            }
        }
    }

    public void getTransformMatrix(float[] arr_f) {
        this.surfaceTexture.getTransformMatrix(arr_f);
    }

    public void markDirty() {
        synchronized(this) {
            this.newFrameAvailable = true;
        }
    }

    public void release() {
        synchronized(this) {
            if(!this.released) {
                this.surfaceTexture.release();
                this.released = true;
                this.attached = false;
            }
        }
    }

    public boolean shouldUpdate() {
        synchronized(this) {
        }
        return this.newFrameAvailable;
    }

    public SurfaceTexture surfaceTexture() {
        return this.surfaceTexture;
    }

    public void updateTexImage() {
        synchronized(this) {
            this.newFrameAvailable = false;
            if(!this.released) {
                this.surfaceTexture.updateTexImage();
                Runnable runnable0 = this.onFrameConsumed;
                if(runnable0 != null) {
                    runnable0.run();
                }
            }
        }
    }
}

