package S0;

import E.e;
import G.B;
import P.i;
import android.content.Context;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.hardware.HardwareBuffer;
import android.media.Image.Plane;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build.VERSION;
import android.util.Log;
import android.view.Surface;
import android.view.View;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.embedding.engine.renderer.l;
import java.nio.ByteBuffer;

public class h extends View implements l {
    public ImageReader i;
    public Image j;
    public Bitmap k;
    public j l;
    public final int m;
    public boolean n;

    public h(Context context0, int v, int v1, int v2) {
        ImageReader imageReader0 = h.f(v, v1);
        super(context0, null);
        this.n = false;
        this.i = imageReader0;
        this.m = v2;
        this.setAlpha(0.0f);
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void a(j j0) {
        if(i.b(this.m) == 0) {
            Surface surface0 = this.i.getSurface();
            j0.b = surface0;
            j0.a.onSurfaceWindowChanged(surface0);
        }
        this.setAlpha(1.0f);
        this.l = j0;
        this.n = true;
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void b() {
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void c() {
        if(!this.n) {
            return;
        }
        this.setAlpha(0.0f);
        this.e();
        this.k = null;
        Image image0 = this.j;
        if(image0 != null) {
            image0.close();
            this.j = null;
        }
        this.invalidate();
        this.n = false;
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public final void d() {
    }

    public final boolean e() {
        if(this.n) {
            Image image0 = this.i.acquireLatestImage();
            if(image0 != null) {
                Image image1 = this.j;
                if(image1 != null) {
                    image1.close();
                    this.j = null;
                }
                this.j = image0;
                this.invalidate();
            }
            return image0 != null;
        }
        return false;
    }

    public static ImageReader f(int v, int v1) {
        if(v <= 0) {
            Log.w("FlutterImageView", "ImageReader width must be greater than 0, but given width=" + v + ", set width=1");
            v = 1;
        }
        if(v1 <= 0) {
            Log.w("FlutterImageView", "ImageReader height must be greater than 0, but given height=" + v1 + ", set height=1");
            v1 = 1;
        }
        return Build.VERSION.SDK_INT < 29 ? ImageReader.newInstance(v, v1, 1, 3) : B.d(v, v1);
    }

    public final void g(int v, int v1) {
        if(this.l == null || v == this.i.getWidth() && v1 == this.i.getHeight()) {
            return;
        }
        Image image0 = this.j;
        if(image0 != null) {
            image0.close();
            this.j = null;
        }
        this.i.close();
        this.i = h.f(v, v1);
    }

    @Override  // io.flutter.embedding.engine.renderer.l
    public j getAttachedRenderer() {
        return this.l;
    }

    public ImageReader getImageReader() {
        return this.i;
    }

    public Surface getSurface() {
        return this.i.getSurface();
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        Image image0 = this.j;
        if(image0 != null) {
            if(Build.VERSION.SDK_INT >= 29) {
                HardwareBuffer hardwareBuffer0 = image0.getHardwareBuffer();
                this.k = Bitmap.wrapHardwareBuffer(hardwareBuffer0, e.e());
                hardwareBuffer0.close();
            }
            else {
                Image.Plane[] arr_image$Plane = image0.getPlanes();
                if(arr_image$Plane.length == 1) {
                    Image.Plane image$Plane0 = arr_image$Plane[0];
                    int v = image$Plane0.getRowStride() / image$Plane0.getPixelStride();
                    int v1 = this.j.getHeight();
                    if(this.k == null || this.k.getWidth() != v || this.k.getHeight() != v1) {
                        this.k = Bitmap.createBitmap(v, v1, Bitmap.Config.ARGB_8888);
                    }
                    ByteBuffer byteBuffer0 = image$Plane0.getBuffer();
                    byteBuffer0.rewind();
                    this.k.copyPixelsFromBuffer(byteBuffer0);
                }
            }
        }
        Bitmap bitmap0 = this.k;
        if(bitmap0 != null) {
            canvas0.drawBitmap(bitmap0, 0.0f, 0.0f, null);
        }
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        if((v != this.i.getWidth() || v1 != this.i.getHeight()) && this.m == 1 && this.n) {
            this.g(v, v1);
            j j0 = this.l;
            Surface surface0 = this.i.getSurface();
            j0.b = surface0;
            j0.a.onSurfaceWindowChanged(surface0);
        }
    }
}

