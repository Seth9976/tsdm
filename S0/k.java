package S0;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.TextureView.SurfaceTextureListener;
import io.flutter.embedding.engine.renderer.j;

public final class k implements TextureView.SurfaceTextureListener {
    public final l a;

    public k(l l0) {
        this.a = l0;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture0, int v, int v1) {
        l l0 = this.a;
        l0.i = true;
        if(l0.k != null && !l0.j) {
            l0.e();
        }
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture0) {
        l l0 = this.a;
        l0.i = false;
        j j0 = l0.k;
        if(j0 != null && !l0.j) {
            if(j0 == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            j0.b();
            Surface surface0 = l0.l;
            if(surface0 != null) {
                surface0.release();
                l0.l = null;
            }
        }
        Surface surface1 = l0.l;
        if(surface1 != null) {
            surface1.release();
            l0.l = null;
        }
        return true;
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture0, int v, int v1) {
        j j0 = this.a.k;
        if(j0 != null && !this.a.j) {
            if(j0 == null) {
                throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
            }
            j0.a.onSurfaceChanged(v, v1);
        }
    }

    @Override  // android.view.TextureView$SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture0) {
    }
}

