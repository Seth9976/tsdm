package T0;

import S0.g;
import Y0.a;
import Y0.b;
import android.content.Context;
import android.os.Trace;
import android.util.Log;
import android.view.Surface;
import androidx.lifecycle.t;
import b1.e;
import io.flutter.plugin.platform.h;
import io.flutter.plugin.platform.i;
import java.util.HashMap;
import o.M0;

public final class d {
    public final HashMap a;
    public final c b;
    public final a c;
    public final HashMap d;
    public g e;
    public M0 f;
    public boolean g;

    public d(Context context0, c c0) {
        this.a = new HashMap();
        this.d = new HashMap();
        this.g = false;
        new HashMap();
        new HashMap();
        new HashMap();
        this.b = c0;
        this.c = new a(context0, c0.c);
    }

    public final void a(b b0) {
        HashMap hashMap0;
        l1.a.b(("FlutterEngineConnectionRegistry#add " + b0.getClass().getSimpleName()));
        try {
            Class class0 = b0.getClass();
            hashMap0 = this.a;
            if(hashMap0.containsKey(class0)) {
                Log.w("FlutterEngineCxnRegstry", "Attempted to register plugin (" + b0 + ") but it was already registered with this FlutterEngine (" + this.b + ").");
                goto label_5;
            }
            goto label_7;
        }
        catch(Throwable throwable0) {
            goto label_16;
        }
    label_5:
        Trace.endSection();
        return;
        try {
        label_7:
            hashMap0.put(b0.getClass(), b0);
            b0.onAttachedToEngine(this.c);
            if(b0 instanceof Z0.a) {
                Class class1 = b0.getClass();
                this.d.put(class1, ((Z0.a)b0));
                if(this.f()) {
                    ((Z0.a)b0).onAttachedToActivity(this.f);
                }
            }
        }
        catch(Throwable throwable0) {
            try {
            label_16:
                Trace.endSection();
            }
            catch(Throwable throwable1) {
                throwable0.addSuppressed(throwable1);
            }
            throw throwable0;
        }
        Trace.endSection();
    }

    public final void b(S0.d d0, t t0) {
        this.f = new M0(d0, t0);
        if(d0.getIntent() != null) {
            d0.getIntent().getBooleanExtra("enable-software-rendering", false);
        }
        c c0 = this.b;
        i i0 = c0.r;
        i0.getClass();
        if(i0.b != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        i0.b = d0;
        i0.d = c0.b;
        U0.b b0 = c0.c;
        e e0 = new e(b0, 7);
        i0.f = e0;
        e0.j = i0.t;
        h h0 = c0.s;
        if(h0.b != null) {
            throw new AssertionError("A PlatformViewsController can only be attached to a single output target.\nattach was called while the PlatformViewsController was already attached.");
        }
        h0.b = d0;
        e e1 = new e(b0, 6);
        h0.e = e1;
        e1.j = h0.m;
        for(Object object0: this.d.values()) {
            Z0.a a0 = (Z0.a)object0;
            if(this.g) {
                a0.onReattachedToActivityForConfigChanges(this.f);
            }
            else {
                a0.onAttachedToActivity(this.f);
            }
        }
        this.g = false;
    }

    public final void c() {
        if(this.f()) {
            l1.a.b("FlutterEngineConnectionRegistry#detachFromActivity");
            try {
                for(Object object0: this.d.values()) {
                    ((Z0.a)object0).onDetachedFromActivity();
                }
                this.d();
                goto label_15;
            }
            catch(Throwable throwable0) {
            }
            try {
                Trace.endSection();
            }
            catch(Throwable throwable1) {
                throwable0.addSuppressed(throwable1);
            }
            throw throwable0;
        label_15:
            Trace.endSection();
            return;
        }
        Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
    }

    public final void d() {
        c c0 = this.b;
        i i0 = c0.r;
        e e0 = i0.f;
        if(e0 != null) {
            e0.j = null;
        }
        i0.e();
        i0.f = null;
        i0.b = null;
        i0.d = null;
        h h0 = c0.s;
        e e1 = h0.e;
        if(e1 != null) {
            e1.j = null;
        }
        Surface surface0 = h0.k;
        if(surface0 != null) {
            surface0.release();
            h0.k = null;
            h0.l = null;
        }
        h0.e = null;
        h0.b = null;
        this.e = null;
        this.f = null;
    }

    public final void e() {
        if(this.f()) {
            this.c();
        }
    }

    public final boolean f() {
        return this.e != null;
    }
}

