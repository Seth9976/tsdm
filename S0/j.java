package S0;

import android.graphics.Region.Op;
import android.graphics.Region;
import android.util.Log;
import android.view.Surface;
import android.view.SurfaceView;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.l;

public final class j extends SurfaceView implements l {
    public boolean i;
    public boolean j;
    public io.flutter.embedding.engine.renderer.j k;
    public final e l;

    public j(d d0, boolean z) {
        super(d0, null);
        this.i = false;
        this.j = false;
        i i0 = new i(this);
        this.l = new e(this, 1);
        if(z) {
            this.getHolder().setFormat(-2);
            this.setZOrderOnTop(true);
        }
        this.getHolder().addCallback(i0);
        this.setAlpha(0.0f);
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void a(io.flutter.embedding.engine.renderer.j j0) {
        io.flutter.embedding.engine.renderer.j j1 = this.k;
        if(j1 != null) {
            j1.b();
            this.k.a.removeIsDisplayingFlutterUiListener(this.l);
        }
        this.k = j0;
        this.d();
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void b() {
        if(this.k == null) {
            Log.w("FlutterSurfaceView", "pause() invoked when no FlutterRenderer was attached.");
            return;
        }
        this.j = true;
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void c() {
        if(this.k != null) {
            if(this.getWindowToken() != null) {
                io.flutter.embedding.engine.renderer.j j0 = this.k;
                if(j0 == null) {
                    throw new IllegalStateException("disconnectSurfaceFromRenderer() should only be called when flutterRenderer is non-null.");
                }
                j0.b();
            }
            this.setAlpha(0.0f);
            this.k.a.removeIsDisplayingFlutterUiListener(this.l);
            this.k = null;
            return;
        }
        Log.w("FlutterSurfaceView", "detachFromRenderer() invoked when no FlutterRenderer was attached.");
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void d() {
        io.flutter.embedding.engine.renderer.j j0 = this.k;
        if(j0 == null) {
            Log.w("FlutterSurfaceView", "resume() invoked when no FlutterRenderer was attached.");
            return;
        }
        e e0 = this.l;
        j0.a.addIsDisplayingFlutterUiListener(e0);
        if(j0.c) {
            e0.b();
        }
        if(this.i) {
            this.e();
        }
        this.j = false;
    }

    public final void e() {
        if(this.k == null || this.getHolder() == null) {
            throw new IllegalStateException("connectSurfaceToRenderer() should only be called when flutterRenderer and getHolder() are non-null.");
        }
        io.flutter.embedding.engine.renderer.j j0 = this.k;
        Surface surface0 = this.getHolder().getSurface();
        boolean z = this.j;
        if(!z) {
            j0.b();
        }
        j0.b = surface0;
        FlutterJNI flutterJNI0 = j0.a;
        if(z) {
            flutterJNI0.onSurfaceWindowChanged(surface0);
            return;
        }
        flutterJNI0.onSurfaceCreated(surface0);
    }

    @Override  // android.view.SurfaceView
    public final boolean gatherTransparentRegion(Region region0) {
        if(this.getAlpha() < 1.0f) {
            return false;
        }
        int[] arr_v = new int[2];
        this.getLocationInWindow(arr_v);
        int v = arr_v[0];
        int v1 = arr_v[1];
        int v2 = this.getRight();
        int v3 = this.getLeft();
        int v4 = arr_v[1];
        region0.op(v, v1, v2 + v - v3, this.getBottom() + v4 - this.getTop(), Region.Op.DIFFERENCE);
        return true;
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public io.flutter.embedding.engine.renderer.j getAttachedRenderer() {
        return this.k;
    }
}

