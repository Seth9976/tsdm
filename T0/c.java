package T0;

import I1.u;
import Z.n;
import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.AssetManager;
import b1.e;
import b1.k;
import b1.m;
import d1.a;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.plugin.platform.h;
import io.flutter.plugin.platform.i;
import java.util.HashMap;
import java.util.HashSet;
import l1.b;

public final class c implements b {
    public final FlutterJNI a;
    public final j b;
    public final U0.b c;
    public final d d;
    public final a e;
    public final u f;
    public final b1.d g;
    public final e h;
    public final b1.b i;
    public final b1.b j;
    public final k k;
    public final L0.a l;
    public final e m;
    public final m n;
    public final e o;
    public final b1.c p;
    public final L0.a q;
    public final i r;
    public final h s;
    public final HashSet t;
    public final long u;
    public final T0.a v;
    public static long w = 1L;
    public static final HashMap x;

    static {
        c.x = new HashMap();
    }

    public c(Context context0, FlutterJNI flutterJNI0, i i0, boolean z, boolean z1) {
        AssetManager assetManager0;
        this.t = new HashSet();
        this.v = new T0.a(this);
        long v = c.w;
        c.w = v + 1L;
        this.u = v;
        c.x.put(v, this);
        try {
            assetManager0 = context0.createPackageContext("kzs.th000.tsdm_client", 0).getAssets();
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            assetManager0 = context0.getAssets();
        }
        u u0 = u.H();
        if(flutterJNI0 == null) {
            flutterJNI0 = new FlutterJNI();
        }
        this.a = flutterJNI0;
        U0.b b0 = new U0.b(flutterJNI0, assetManager0, this.u);
        this.c = b0;
        flutterJNI0.setPlatformMessageHandler(b0.l);
        u.H().getClass();
        this.f = new u(b0, flutterJNI0);
        new n(b0);
        this.g = new b1.d(b0);
        L0.a a0 = new L0.a(b0, 19);
        this.h = new e(b0, 2);
        this.i = new b1.b(b0, 1);
        this.j = new b1.b(b0, 0);
        this.l = new L0.a(b0, 20);
        L0.a a1 = new L0.a(b0, context0.getPackageManager());
        this.k = new k(b0, z1);
        this.m = new e(b0, 11);
        this.n = new m(b0);
        this.o = new e(b0, 13);
        this.p = new b1.c(b0);
        this.q = new L0.a(b0, 23);
        a a2 = new a(context0, a0);
        this.e = a2;
        W0.e e0 = (W0.e)u0.j;
        if(!flutterJNI0.isAttached()) {
            e0.b(context0.getApplicationContext());
            e0.a(context0, null);
        }
        h h0 = new h();
        h0.a = i0.a;
        h0.d = flutterJNI0;
        flutterJNI0.addEngineLifecycleListener(this.v);
        flutterJNI0.setPlatformViewsController(i0);
        flutterJNI0.setPlatformViewsController2(h0);
        flutterJNI0.setLocalizationPlugin(a2);
        u0.getClass();
        flutterJNI0.setDeferredComponentManager(null);
        if(!flutterJNI0.isAttached()) {
            flutterJNI0.attachToNative();
            if(!flutterJNI0.isAttached()) {
                throw new RuntimeException("FlutterEngine failed to attach to its native Object reference.");
            }
        }
        this.b = new j(flutterJNI0);
        this.r = i0;
        this.s = h0;
        d d0 = new d(context0.getApplicationContext(), this);
        this.d = d0;
        a2.b(context0.getResources().getConfiguration());
        if(z && e0.d.e) {
            b.a.X(this);
        }
        b.a.d(context0, this);
        d0.a(new f1.a(a1));
    }
}

