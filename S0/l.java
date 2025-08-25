package S0;

import android.util.Log;
import android.view.Surface;
import android.view.TextureView;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.j;

public final class l extends TextureView implements io.flutter.embedding.engine.renderer.l {
    public boolean i;
    public boolean j;
    public j k;
    public Surface l;

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void a(j j0) {
        j j1 = this.k;
        if(j1 != null) {
            j1.b();
        }
        this.k = j0;
        this.d();
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void b() {
        if(this.k == null) {
            Log.w("FlutterTextureView", "pause() invoked when no FlutterRenderer was attached.");
            return;
        }
        this.j = true;
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void c() {
        if(this.k != null) {
            if(this.getWindowToken() != null) {
                j j0 = this.k;
                if(j0 == null) {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
                j0.b();
                Surface surface0 = this.l;
                if(surface0 != null) {
                    surface0.release();
                    this.l = null;
                }
            }
            this.k = null;
            return;
        }
        Log.w("FlutterTextureView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void d() {
        if(this.k == null) {
            Log.w("FlutterTextureView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        if(this.i) {
            this.e();
        }
        this.j = false;
    }

    public final void e() {
        if(this.k == null || this.getSurfaceTexture() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getSurfaceTexture() are non-null.");
        }
        Surface surface0 = this.l;
        if(surface0 != null) {
            surface0.release();
            this.l = null;
        }
        Surface surface1 = new Surface(this.getSurfaceTexture());
        this.l = surface1;
        j j0 = this.k;
        boolean z = this.j;
        if(!z) {
            j0.b();
        }
        j0.b = surface1;
        FlutterJNI flutterJNI0 = j0.a;
        if(z) {
            flutterJNI0.onSurfaceWindowChanged(surface1);
            return;
        }
        flutterJNI0.onSurfaceCreated(surface1);
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public j getAttachedRenderer() {
        return this.k;
    }

    public void setRenderSurface(Surface surface0) {
        this.l = surface0;
    }
}

