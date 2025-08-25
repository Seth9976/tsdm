package U0;

import B2.a;
import android.content.res.AssetManager;
import android.os.Trace;
import android.util.Log;
import c1.e;
import c1.f;
import c1.k;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.List;
import z2.d;

public final class b implements f {
    public final FlutterJNI i;
    public final AssetManager j;
    public final long k;
    public final j l;
    public final a m;
    public boolean n;

    public b(FlutterJNI flutterJNI0, AssetManager assetManager0, long v) {
        this.n = false;
        a a0 = new a(this, 19);
        this.i = flutterJNI0;
        this.j = assetManager0;
        this.k = v;
        j j0 = new j(flutterJNI0);
        this.l = j0;
        j0.C("flutter/isolate", a0, null);
        this.m = new a(j0, 20);
        if(flutterJNI0.isAttached()) {
            this.n = true;
        }
    }

    @Override  // c1.f
    public final d A() {
        k k0 = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
        return ((j)this.m.j).b(k0);
    }

    @Override  // c1.f
    public final void C(String s, c1.d d0, d d1) {
        this.m.C(s, d0, d1);
    }

    public final void a(U0.a a0, List list0) {
        if(this.n) {
            Log.w("DartExecutor", "Attempted to run a DartExecutor that is already running.");
            return;
        }
        l1.a.b("DartExecutor#executeDartEntrypoint");
        try {
            this.i.runBundleAndSnapshotFromLibrary(a0.a, a0.c, a0.b, this.j, list0, this.k);
            this.n = true;
        }
        catch(Throwable throwable0) {
            try {
                Trace.endSection();
            }
            catch(Throwable throwable1) {
                throwable0.addSuppressed(throwable1);
            }
            throw throwable0;
        }
        Trace.endSection();
    }

    @Override  // c1.f
    public final void c(String s, c1.d d0) {
        this.m.c(s, d0);
    }

    @Override  // c1.f
    public final void r(ByteBuffer byteBuffer0, String s) {
        this.m.r(byteBuffer0, s);
    }

    @Override  // c1.f
    public final void w(String s, ByteBuffer byteBuffer0, e e0) {
        this.m.w(s, byteBuffer0, e0);
    }
}

