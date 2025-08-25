package S0;

import android.view.SurfaceHolder.Callback;
import android.view.SurfaceHolder;

public final class i implements SurfaceHolder.Callback {
    public final j a;

    public i(j j0) {
        this.a = j0;
    }

    @Override  // android.view.SurfaceHolder$Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder0, int v, int v1, int v2) {
        io.flutter.embedding.engine.renderer.j j0 = this.a.k;
        if(j0 != null && !this.a.j) {
            if(j0 == null) {
                throw new IllegalStateException("changeSurfaceSize() should only be called when flutterRenderer is non-null.");
            }
            j0.a.onSurfaceChanged(v1, v2);
        }
    }

    @Override  // android.view.SurfaceHolder$Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder0) {
        j j0 = this.a;
        j0.i = true;
        if(j0.k != null && !j0.j) {
            j0.e();
        }
    }

    @Override  // android.view.SurfaceHolder$Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder0) {
        this.a.i = false;
        io.flutter.embedding.engine.renderer.j j0 = this.a.k;
        if(j0 != null && !this.a.j) {
            if(j0 == null) {
                throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
            }
            j0.b();
        }
    }
}

