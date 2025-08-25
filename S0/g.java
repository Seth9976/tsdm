package S0;

import I1.u;
import T0.b;
import T0.c;
import U0.a;
import Z1.e;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import android.os.Trace;
import android.util.Log;
import android.util.SparseArray;
import io.flutter.plugin.platform.h;
import io.flutter.plugin.platform.i;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public final class g {
    public d a;
    public c b;
    public p c;
    public e d;
    public f e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Integer j;
    public final S0.e k;

    public g(d d0) {
        this.k = new S0.e(this, 0);
        this.a = d0;
        this.h = false;
    }

    public final void a(T0.f f0) {
        String s = this.a.b();
        if(s == null || s.isEmpty()) {
            s = ((W0.e)u.H().j).d.b;
        }
        a a0 = new a(s, this.a.e());
        String s1 = this.a.f();
        if(s1 == null) {
            d d0 = this.a;
            d0.getClass();
            s1 = this.d(d0.getIntent());
            if(s1 == null) {
                s1 = "/";
            }
        }
        f0.b = a0;
        f0.c = s1;
        f0.d = (List)this.a.getIntent().getSerializableExtra("dart_entrypoint_args");
    }

    public final void b() {
        if(this.a.i()) {
            throw new AssertionError("The internal FlutterEngine created by " + this.a + " has been attached to by another activity. To persist a FlutterEngine beyond the ownership of this activity, explicitly create a FlutterEngine");
        }
        d d0 = this.a;
        d0.getClass();
        Log.w("FlutterActivity", "FlutterActivity " + d0 + " connection to the engine " + d0.j.b + " evicted by another attaching activity");
        g g0 = d0.j;
        if(g0 != null) {
            g0.e();
            d0.j.f();
        }
    }

    public final void c() {
        if(this.a == null) {
            throw new IllegalStateException("Cannot execute method on a destroyed FlutterActivityAndFragmentDelegate.");
        }
    }

    public final String d(Intent intent0) {
        boolean z;
        d d0 = this.a;
        d0.getClass();
        try {
            Bundle bundle0 = d0.g();
            z = bundle0 == null || !bundle0.containsKey("flutter_deeplinking_enabled") ? true : bundle0.getBoolean("flutter_deeplinking_enabled");
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            z = false;
        }
        if(z) {
            Uri uri0 = intent0.getData();
            return uri0 == null ? null : uri0.toString();
        }
        return null;
    }

    public final void e() {
        this.c();
        if(this.e != null) {
            this.c.getViewTreeObserver().removeOnPreDrawListener(this.e);
            this.e = null;
        }
        p p0 = this.c;
        if(p0 != null) {
            p0.a();
            this.c.n.remove(this.k);
        }
    }

    public final void f() {
        if(!this.i) {
            return;
        }
        this.c();
        this.a.getClass();
        this.a.getClass();
        d d0 = this.a;
        d0.getClass();
        if(d0.isChangingConfigurations()) {
            T0.d d1 = this.b.d;
            if(d1.f()) {
                l1.a.b("FlutterEngineConnectionRegistry#detachFromActivityForConfigChanges");
                try {
                    d1.g = true;
                    for(Object object0: d1.d.values()) {
                        ((Z0.a)object0).onDetachedFromActivityForConfigChanges();
                    }
                    d1.d();
                    goto label_25;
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
            label_25:
                Trace.endSection();
            }
            else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to detach plugins from an Activity when no Activity was attached.");
            }
        }
        else {
            this.b.d.c();
        }
        e e0 = this.d;
        if(e0 != null) {
            ((L0.a)e0.c).k = null;
            this.d = null;
        }
        this.a.getClass();
        c c0 = this.b;
        if(c0 != null) {
            c0.g.a(1, c0.g.c);
        }
        if(this.a.i()) {
            c c1 = this.b;
            for(Object object1: c1.t) {
                ((b)object1).b();
            }
            T0.d d2 = c1.d;
            d2.e();
            HashMap hashMap0 = d2.a;
            for(Object object2: new HashSet(hashMap0.keySet())) {
                Class class0 = (Class)object2;
                Y0.b b0 = (Y0.b)hashMap0.get(class0);
                if(b0 != null) {
                    l1.a.b(("FlutterEngineConnectionRegistry#remove " + class0.getSimpleName()));
                    try {
                        if(b0 instanceof Z0.a) {
                            if(d2.f()) {
                                ((Z0.a)b0).onDetachedFromActivity();
                            }
                            d2.d.remove(class0);
                        }
                        b0.onDetachedFromEngine(d2.c);
                        hashMap0.remove(class0);
                        goto label_68;
                    }
                    catch(Throwable throwable2) {
                    }
                    try {
                        Trace.endSection();
                    }
                    catch(Throwable throwable3) {
                        throwable2.addSuppressed(throwable3);
                    }
                    throw throwable2;
                label_68:
                    Trace.endSection();
                }
            }
            hashMap0.clear();
            while(true) {
                i i0 = c1.r;
                SparseArray sparseArray0 = i0.j;
                if(sparseArray0.size() <= 0) {
                    break;
                }
                int v = sparseArray0.keyAt(0);
                i0.t.l(v);
            }
            while(true) {
                h h0 = c1.s;
                SparseArray sparseArray1 = h0.g;
                if(sparseArray1.size() <= 0) {
                    break;
                }
                int v1 = sparseArray1.keyAt(0);
                h0.m.l(v1);
            }
            c1.c.i.setPlatformMessageHandler(null);
            c1.a.removeEngineLifecycleListener(c1.v);
            c1.a.setDeferredComponentManager(null);
            c1.a.detachFromNativeAndReleaseResources();
            u.H().getClass();
            c.x.remove(c1.u);
            if(this.a.d() != null) {
                if(T0.h.c == null) {
                    T0.h.c = new T0.h(1);
                }
                T0.h h1 = T0.h.c;
                String s = this.a.d();
                h1.a.remove(s);
            }
            this.b = null;
        }
        this.i = false;
    }
}

