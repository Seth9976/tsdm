package S0;

import F0.f;
import F0.l;
import I1.u;
import T0.h;
import Z1.e;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.drawable.ColorDrawable;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Trace;
import android.provider.Settings.System;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.Window;
import android.view.accessibility.AccessibilityManager;
import android.view.textservice.TextServicesManager;
import android.window.OnBackInvokedCallback;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import b1.k;
import c1.s;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.i;
import io.flutter.plugin.platform.o;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import l1.a;
import o.M0;

public abstract class d extends Activity implements r {
    public boolean i;
    public g j;
    public final t k;
    public final OnBackInvokedCallback l;
    public static final int m;

    static {
        d.m = View.generateViewId();
    }

    public d() {
        OnBackInvokedCallback onBackInvokedCallback0;
        this.i = false;
        int v = Build.VERSION.SDK_INT;
        if(v < 33) {
            onBackInvokedCallback0 = null;
        }
        else if(v >= 34) {
            onBackInvokedCallback0 = new c(this);
        }
        else {
            onBackInvokedCallback0 = new b(this, 0);
        }
        this.l = onBackInvokedCallback0;
        this.k = new t(this);
    }

    @Override  // androidx.lifecycle.r
    public final t a() {
        return this.k;
    }

    public final String b() {
        if((this.getApplicationInfo().flags & 2) != 0 && "android.intent.action.RUN".equals(this.getIntent().getAction())) {
            String s = this.getIntent().getDataString();
            return s == null ? null : s;
        }
        return null;
    }

    public final int c() {
        if(this.getIntent().hasExtra("background_mode")) {
            String s = this.getIntent().getStringExtra("background_mode");
            if(s == null) {
                throw new NullPointerException("Name is null");
            }
            if(s.equals("opaque")) {
                return 1;
            }
            if(!s.equals("transparent")) {
                throw new IllegalArgumentException("No enum constant io.flutter.embedding.android.FlutterActivityLaunchConfigs.BackgroundMode." + s);
            }
            return 2;
        }
        return 1;
    }

    public final String d() {
        return this.getIntent().getStringExtra("cached_engine_id");
    }

    public final String e() {
        if(this.getIntent().hasExtra("dart_entrypoint")) {
            return this.getIntent().getStringExtra("dart_entrypoint");
        }
        try {
            Bundle bundle0 = this.g();
            if(bundle0 != null) {
                String s = bundle0.getString("io.flutter.Entrypoint");
                return s == null ? "main" : s;
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        return "main";
    }

    public final String f() {
        if(this.getIntent().hasExtra("route")) {
            return this.getIntent().getStringExtra("route");
        }
        try {
            Bundle bundle0 = this.g();
            return bundle0 == null ? null : bundle0.getString("io.flutter.InitialRoute");
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        return null;
    }

    public final Bundle g() {
        return this.getPackageManager().getActivityInfo(this.getComponentName(), 0x80).metaData;
    }

    public final void h(boolean z) {
        if(z && !this.i) {
            if(Build.VERSION.SDK_INT >= 33) {
                f.v(this.getOnBackInvokedDispatcher(), this.l);
                this.i = true;
            }
        }
        else if(!z && this.i && Build.VERSION.SDK_INT >= 33) {
            this.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.l);
            this.i = false;
        }
    }

    public final boolean i() {
        boolean z = this.getIntent().getBooleanExtra("destroy_engine_with_activity", false);
        return this.d() != null || this.j.f ? z : this.getIntent().getBooleanExtra("destroy_engine_with_activity", true);
    }

    // 去混淆评级： 低(20)
    public final boolean j() {
        return this.getIntent().hasExtra("enable_state_restoration") ? this.getIntent().getBooleanExtra("enable_state_restoration", false) : this.d() == null;
    }

    public final boolean k(String s) {
        g g0 = this.j;
        if(g0 == null) {
            Log.w("FlutterActivity", "FlutterActivity " + this.hashCode() + " " + s + " called after release.");
            return false;
        }
        if(!g0.i) {
            Log.w("FlutterActivity", "FlutterActivity " + this.hashCode() + " " + s + " called after detach.");
            return false;
        }
        return true;
    }

    @Override  // android.app.Activity
    public final void onActivityResult(int v, int v1, Intent intent0) {
        if(this.k("onActivityResult")) {
            g g0 = this.j;
            g0.c();
            if(g0.b != null) {
                T0.d d0 = g0.b.d;
                if(d0.f()) {
                    a.b("FlutterEngineConnectionRegistry#onActivityResult");
                    try {
                        M0 m00 = d0.f;
                        m00.getClass();
                        Iterator iterator0 = new HashSet(((HashSet)m00.m)).iterator();
                    alab1:
                        while(true) {
                        label_10:
                            boolean z = false;
                            while(true) {
                                if(!iterator0.hasNext()) {
                                    goto label_23;
                                }
                                Object object0 = iterator0.next();
                                if(!((c1.r)object0).onActivityResult(v, v1, intent0) && !z) {
                                    break alab1;
                                }
                                z = true;
                            }
                        }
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
                    goto label_10;
                label_23:
                    Trace.endSection();
                    return;
                }
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onActivityResult, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onActivityResult() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override  // android.app.Activity
    public final void onBackPressed() {
        if(this.k("onBackPressed")) {
            g g0 = this.j;
            g0.c();
            T0.c c0 = g0.b;
            if(c0 != null) {
                c0.i.a.a("popRoute", null, null);
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "Invoked onBackPressed() before FlutterFragment was attached to an Activity.");
        }
    }

    @Override  // android.app.Activity
    public final void onCreate(Bundle bundle0) {
        byte[] arr_b;
        try {
            Bundle bundle1 = this.g();
            if(bundle1 != null) {
                int v = bundle1.getInt("io.flutter.embedding.android.NormalTheme", -1);
                if(v != -1) {
                    this.setTheme(v);
                }
            }
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            Log.e("FlutterActivity", "Could not read meta-data for FlutterActivity. Using the launch theme as normal theme.");
        }
        super.onCreate(bundle0);
        if(bundle0 != null) {
            this.h(bundle0.getBoolean("enableOnBackInvokedCallbackState"));
        }
        g g0 = new g(this);
        this.j = g0;
        g0.c();
        if(g0.b == null) {
            String s = g0.a.d();
            if(s == null) {
                g0.a.getClass();
                g0.b = null;
                String s1 = g0.a.getIntent().getStringExtra("cached_engine_group_id");
                if(s1 == null) {
                    d d1 = g0.a;
                    d1.getClass();
                    Intent intent0 = g0.a.getIntent();
                    ArrayList arrayList0 = new ArrayList();
                    if(intent0.getBooleanExtra("trace-startup", false)) {
                        arrayList0.add("--trace-startup");
                    }
                    if(intent0.getBooleanExtra("start-paused", false)) {
                        arrayList0.add("--start-paused");
                    }
                    int v1 = intent0.getIntExtra("vm-service-port", 0);
                    if(v1 > 0) {
                        arrayList0.add("--vm-service-port=" + Integer.toString(v1));
                    }
                    else {
                        int v2 = intent0.getIntExtra("observatory-port", 0);
                        if(v2 > 0) {
                            arrayList0.add("--vm-service-port=" + Integer.toString(v2));
                        }
                    }
                    if(intent0.getBooleanExtra("disable-service-auth-codes", false)) {
                        arrayList0.add("--disable-service-auth-codes");
                    }
                    if(intent0.getBooleanExtra("endless-trace-buffer", false)) {
                        arrayList0.add("--endless-trace-buffer");
                    }
                    if(intent0.getBooleanExtra("use-test-fonts", false)) {
                        arrayList0.add("--use-test-fonts");
                    }
                    if(intent0.getBooleanExtra("enable-dart-profiling", false)) {
                        arrayList0.add("--enable-dart-profiling");
                    }
                    if(intent0.getBooleanExtra("enable-software-rendering", false)) {
                        arrayList0.add("--enable-software-rendering");
                    }
                    if(intent0.getBooleanExtra("skia-deterministic-rendering", false)) {
                        arrayList0.add("--skia-deterministic-rendering");
                    }
                    if(intent0.getBooleanExtra("trace-skia", false)) {
                        arrayList0.add("--trace-skia");
                    }
                    String s2 = intent0.getStringExtra("trace-skia-allowlist");
                    if(s2 != null) {
                        arrayList0.add("--trace-skia-allowlist=" + s2);
                    }
                    if(intent0.getBooleanExtra("trace-systrace", false)) {
                        arrayList0.add("--trace-systrace");
                    }
                    if(intent0.hasExtra("trace-to-file")) {
                        arrayList0.add("--trace-to-file=" + intent0.getStringExtra("trace-to-file"));
                    }
                    if(intent0.hasExtra("enable-impeller")) {
                        if(intent0.getBooleanExtra("enable-impeller", false)) {
                            arrayList0.add("--enable-impeller=true");
                        }
                        else {
                            arrayList0.add("--enable-impeller=false");
                        }
                    }
                    if(intent0.getBooleanExtra("enable-vulkan-validation", false)) {
                        arrayList0.add("--enable-vulkan-validation");
                    }
                    if(intent0.getBooleanExtra("dump-skp-on-shader-compilation", false)) {
                        arrayList0.add("--dump-skp-on-shader-compilation");
                    }
                    if(intent0.getBooleanExtra("cache-sksl", false)) {
                        arrayList0.add("--cache-sksl");
                    }
                    if(intent0.getBooleanExtra("purge-persistent-cache", false)) {
                        arrayList0.add("--purge-persistent-cache");
                    }
                    if(intent0.getBooleanExtra("verbose-logging", false)) {
                        arrayList0.add("--verbose-logging");
                    }
                    if(intent0.hasExtra("dart-flags")) {
                        arrayList0.add("--dart-flags=" + intent0.getStringExtra("dart-flags"));
                    }
                    HashSet hashSet0 = new HashSet(arrayList0);
                    T0.g g2 = new T0.g(d1, ((String[])hashSet0.toArray(new String[hashSet0.size()])));
                    d d2 = g0.a;
                    d2.getClass();
                    T0.f f1 = new T0.f(d2);
                    f1.e = false;
                    f1.f = g0.a.j();
                    g0.a(f1);
                    g0.b = g2.a(f1);
                }
                else {
                    if(h.b == null) {
                        Class class0 = h.class;
                        synchronized(class0) {
                            if(h.b == null) {
                                h.b = new h(0);
                            }
                        }
                    }
                    T0.g g1 = (T0.g)h.b.a.get(s1);
                    if(g1 == null) {
                        throw new IllegalStateException("The requested cached FlutterEngineGroup did not exist in the FlutterEngineGroupCache: \'" + s1 + "\'");
                    }
                    d d0 = g0.a;
                    d0.getClass();
                    T0.f f0 = new T0.f(d0);
                    g0.a(f0);
                    g0.b = g1.a(f0);
                }
                g0.f = false;
            }
            else {
                if(h.c == null) {
                    h.c = new h(1);
                }
                T0.c c0 = (T0.c)h.c.a.get(s);
                g0.b = c0;
                g0.f = true;
                if(c0 == null) {
                    throw new IllegalStateException("The requested cached FlutterEngine did not exist in the FlutterEngineCache: \'" + s + "\'");
                }
            }
        }
        g0.a.getClass();
        T0.d d3 = g0.b.d;
        t t0 = g0.a.k;
        d3.getClass();
        a.b("FlutterEngineConnectionRegistry#attachToActivity");
        try {
            g g3 = d3.e;
            if(g3 != null) {
                g3.b();
            }
            d3.e();
            d3.e = g0;
            d d4 = g0.a;
            d4.getClass();
            d3.b(d4, t0);
        }
        catch(Throwable throwable1) {
            try {
                Trace.endSection();
            }
            catch(Throwable throwable2) {
                throwable1.addSuppressed(throwable2);
            }
            throw throwable1;
        }
        Trace.endSection();
        d d5 = g0.a;
        d5.getClass();
        g0.d = new e(d5, g0.b.l, d5);
        T0.c c1 = g0.b;
        if(!g0.a.j.f) {
            b.a.X(c1);
        }
        g0.i = true;
        g g4 = this.j;
        g4.c();
        if(bundle0 == null) {
            arr_b = null;
        }
        else {
            bundle0.getBundle("plugins");
            arr_b = bundle0.getByteArray("framework");
        }
        if(g4.a.j()) {
            k k0 = g4.b.k;
            k0.e = true;
            l l0 = k0.d;
            if(l0 != null) {
                l0.b(k.a(arr_b));
                k0.d = null;
                k0.b = arr_b;
            }
            else if(k0.f) {
                HashMap hashMap0 = k.a(arr_b);
                l l1 = new l(k0, arr_b, 1);
                k0.c.a("push", hashMap0, l1);
            }
            else {
                k0.b = arr_b;
            }
        }
        g4.a.getClass();
        T0.d d6 = g4.b.d;
        if(d6.f()) {
            a.b("FlutterEngineConnectionRegistry#onRestoreInstanceState");
            try {
                Iterator iterator0 = ((HashSet)d6.f.p).iterator();
                if(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    if(object0 != null) {
                        throw new ClassCastException();
                    }
                    throw null;
                }
            }
            catch(Throwable throwable3) {
                try {
                    Trace.endSection();
                }
                catch(Throwable throwable4) {
                    throwable3.addSuppressed(throwable4);
                }
                throw throwable3;
            }
            Trace.endSection();
        }
        else {
            Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRestoreInstanceState, but no Activity was attached.");
        }
        this.k.e(androidx.lifecycle.k.ON_CREATE);
        if(this.c() == 2) {
            this.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        }
        g g5 = this.j;
        boolean z = this.c() == 1;
        g5.c();
        if(g5.a.c() == 1) {
            d d7 = g5.a;
            d7.getClass();
            j j0 = new j(d7, g5.a.c() != 1);
            g5.a.getClass();
            d d8 = g5.a;
            d8.getClass();
            g5.c = new p(d8, j0);
        }
        else {
            d d9 = g5.a;
            d9.getClass();
            S0.l l2 = new S0.l(d9, null);  // 初始化器: Landroid/view/TextureView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
            l2.i = false;
            l2.j = false;
            l2.setSurfaceTextureListener(new S0.k(l2));
            l2.setOpaque(g5.a.c() == 1);
            g5.a.getClass();
            d d10 = g5.a;
            d10.getClass();
            g5.c = new p(d10, l2);
        }
        g5.c.n.add(g5.k);
        g5.a.getClass();
        p p0 = g5.c;
        T0.c c2 = g5.b;
        p0.getClass();
        if(p0.c()) {
            if(c2 == p0.p) {
                goto label_286;
            }
            p0.a();
        }
        p0.p = c2;
        p0.o = c2.b.c;
        ((io.flutter.embedding.engine.renderer.l)p0.l).a(c2.b);
        S0.e e0 = p0.D;
        c2.b.a.addIsDisplayingFlutterUiListener(e0);
        if(c2.b.c) {
            e0.b();
        }
        if(Build.VERSION.SDK_INT >= 24) {
            p0.r = new L0.a(p0, p0.p.h);
        }
        p0.s = new io.flutter.plugin.editing.j(p0, p0.p.q, p0.p.m, p0.p.r, p0.p.s);
        try {
            TextServicesManager textServicesManager0 = (TextServicesManager)p0.getContext().getSystemService("textservices");
            p0.y = textServicesManager0;
            p0.t = new io.flutter.plugin.editing.f(textServicesManager0, p0.p.o);
        }
        catch(Exception unused_ex) {
            Log.e("FlutterView", "TextServicesManager not supported by device, spell check disabled.");
        }
        new e2.c(p0, p0.s.b, p0.p.m);
        p0.u = p0.p.e;
        p0.v = new u(p0);
        p0.w = new S0.a(p0.p.b, false);
        Object object1 = p0.getContext().getSystemService("accessibility");
        ContentResolver contentResolver0 = p0.getContext().getContentResolver();
        io.flutter.view.k k1 = new io.flutter.view.k(p0, c2.f, ((AccessibilityManager)object1), contentResolver0, p0.p.r);
        p0.x = k1;
        k1.r = p0.B;
        boolean z1 = k1.c.isEnabled();
        boolean z2 = p0.x.c.isTouchExplorationEnabled();
        if(p0.p.b.a.getIsSoftwareRenderingEnabled()) {
            p0.setWillNotDraw(false);
        }
        else {
            p0.setWillNotDraw(!z1 && !z2);
        }
        p0.p.r.g.a = p0.x;
        new S0.a(p0.p.b, true);
        p0.p.s.f.a = p0.x;
        new S0.a(p0.p.b, true);
        p0.s.b.restartInput(p0);
        p0.d();
        p0.getContext().getContentResolver().registerContentObserver(Settings.System.getUriFor("show_password"), false, p0.C);
        p0.e();
        i i0 = c2.r;
        i0.c = p0;
        for(int v3 = 0; true; ++v3) {
            SparseArray sparseArray0 = i0.m;
            if(v3 >= sparseArray0.size()) {
                break;
            }
            io.flutter.plugin.platform.e e1 = (io.flutter.plugin.platform.e)sparseArray0.valueAt(v3);
            i0.c.addView(e1);
        }
        for(int v4 = 0; true; ++v4) {
            SparseArray sparseArray1 = i0.k;
            if(v4 >= sparseArray1.size()) {
                break;
            }
            if(sparseArray1.valueAt(v4) != null) {
                throw new ClassCastException();
            }
            i0.c.addView(null);
        }
        SparseArray sparseArray2 = i0.j;
        if(sparseArray2.size() <= 0) {
            io.flutter.plugin.platform.h h0 = c2.s;
            h0.c = p0;
            for(int v5 = 0; true; ++v5) {
                SparseArray sparseArray3 = h0.h;
                if(v5 >= sparseArray3.size()) {
                    break;
                }
                if(sparseArray3.valueAt(v5) != null) {
                    throw new ClassCastException();
                }
                h0.c.addView(null);
            }
            SparseArray sparseArray4 = h0.g;
            if(sparseArray4.size() <= 0) {
                Iterator iterator1 = p0.q.iterator();
                if(!iterator1.hasNext()) {
                    if(p0.o) {
                        e0.b();
                    }
                label_286:
                    g5.c.setId(d.m);
                    if(z) {
                        p p1 = g5.c;
                        if(g5.a.c() != 1) {
                            throw new IllegalArgumentException("Cannot delay the first Android view draw when the render mode is not set to `RenderMode.surface`.");
                        }
                        if(g5.e != null) {
                            p1.getViewTreeObserver().removeOnPreDrawListener(g5.e);
                        }
                        g5.e = new S0.f(g5, p1);
                        p1.getViewTreeObserver().addOnPreDrawListener(g5.e);
                    }
                    this.setContentView(g5.c);
                    Window window0 = this.getWindow();
                    window0.addFlags(0x80000000);
                    window0.setStatusBarColor(0x40000000);
                    window0.getDecorView().setSystemUiVisibility(0x500);
                    return;
                }
                Object object2 = iterator1.next();
                object2.getClass();
                throw new ClassCastException();
            }
            sparseArray4.valueAt(0).getClass();
            throw new ClassCastException();
        }
        sparseArray2.valueAt(0).getClass();
        throw new ClassCastException();
    }

    @Override  // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        if(this.k("onDestroy")) {
            this.j.e();
            this.j.f();
        }
        if(Build.VERSION.SDK_INT >= 33) {
            this.getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.l);
            this.i = false;
        }
        g g0 = this.j;
        if(g0 != null) {
            g0.a = null;
            g0.b = null;
            g0.c = null;
            g0.d = null;
            this.j = null;
        }
        this.k.e(androidx.lifecycle.k.ON_DESTROY);
    }

    @Override  // android.app.Activity
    public final void onNewIntent(Intent intent0) {
        super.onNewIntent(intent0);
        if(this.k("onNewIntent")) {
            g g0 = this.j;
            g0.c();
            T0.c c0 = g0.b;
            if(c0 == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onNewIntent() invoked before FlutterFragment was attached to an Activity.");
            }
            else {
                T0.d d0 = c0.d;
                if(d0.f()) {
                    a.b("FlutterEngineConnectionRegistry#onNewIntent");
                    try {
                        for(Object object0: ((HashSet)d0.f.n)) {
                            ((s)object0).onNewIntent(intent0);
                        }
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
                else {
                    Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onNewIntent, but no Activity was attached.");
                }
                String s = g0.d(intent0);
                if(s != null && !s.isEmpty()) {
                    b1.b b0 = g0.b.i;
                    b0.getClass();
                    HashMap hashMap0 = new HashMap();
                    hashMap0.put("location", s);
                    b0.a.a("pushRouteInformation", hashMap0, null);
                }
            }
        }
    }

    @Override  // android.app.Activity
    public final void onPause() {
        super.onPause();
        if(this.k("onPause")) {
            g g0 = this.j;
            g0.c();
            g0.a.getClass();
            T0.c c0 = g0.b;
            if(c0 != null) {
                c0.g.a(3, c0.g.c);
            }
        }
        this.k.e(androidx.lifecycle.k.ON_PAUSE);
    }

    @Override  // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        if(this.k("onPostResume")) {
            g g0 = this.j;
            g0.c();
            if(g0.b == null) {
                Log.w("FlutterActivityAndFragmentDelegate", "onPostResume() invoked before FlutterFragment was attached to an Activity.");
            }
            else {
                e e0 = g0.d;
                if(e0 != null) {
                    e0.e();
                }
                Iterator iterator0 = g0.b.r.h.values().iterator();
                if(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    ((o)object0).getClass();
                    throw null;
                }
            }
        }
    }

    @Override  // android.app.Activity
    public final void onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        if(this.k("onRequestPermissionsResult")) {
            g g0 = this.j;
            g0.c();
            if(g0.b != null) {
                Arrays.toString(arr_s);
                Arrays.toString(arr_v);
                T0.d d0 = g0.b.d;
                if(d0.f()) {
                    a.b("FlutterEngineConnectionRegistry#onRequestPermissionsResult");
                    try {
                        Iterator iterator0 = ((HashSet)d0.f.l).iterator();
                    alab1:
                        while(true) {
                        label_10:
                            boolean z = false;
                            while(true) {
                                if(!iterator0.hasNext()) {
                                    goto label_23;
                                }
                                Object object0 = iterator0.next();
                                if(!((c1.t)object0).onRequestPermissionsResult(v, arr_s, arr_v) && !z) {
                                    break alab1;
                                }
                                z = true;
                            }
                        }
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
                    goto label_10;
                label_23:
                    Trace.endSection();
                    return;
                }
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onRequestPermissionsResult, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onRequestPermissionResult() invoked before FlutterFragment was attached to an Activity.");
        }
    }

    @Override  // android.app.Activity
    public final void onResume() {
        super.onResume();
        this.k.e(androidx.lifecycle.k.ON_RESUME);
        if(this.k("onResume")) {
            g g0 = this.j;
            g0.c();
            g0.a.getClass();
            T0.c c0 = g0.b;
            if(c0 != null) {
                c0.g.a(2, c0.g.c);
            }
        }
    }

    @Override  // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle0) {
        super.onSaveInstanceState(bundle0);
        if(this.k("onSaveInstanceState")) {
            g g0 = this.j;
            g0.c();
            if(g0.a.j()) {
                bundle0.putByteArray("framework", g0.b.k.b);
            }
            g0.a.getClass();
            Bundle bundle1 = new Bundle();
            T0.d d0 = g0.b.d;
            if(d0.f()) {
                a.b("FlutterEngineConnectionRegistry#onSaveInstanceState");
                try {
                    Iterator iterator0 = ((HashSet)d0.f.p).iterator();
                    if(iterator0.hasNext()) {
                        Object object0 = iterator0.next();
                        if(object0 != null) {
                            throw new ClassCastException();
                        }
                        throw null;
                    }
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
            else {
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onSaveInstanceState, but no Activity was attached.");
            }
            bundle0.putBundle("plugins", bundle1);
            if(g0.a.d() != null && !g0.a.i()) {
                bundle0.putBoolean("enableOnBackInvokedCallbackState", g0.a.i);
            }
        }
        return;
    }

    @Override  // android.app.Activity
    public final void onStart() {
        String s1;
        super.onStart();
        this.k.e(androidx.lifecycle.k.ON_START);
        if(this.k("onStart")) {
            g g0 = this.j;
            g0.c();
            if(g0.a.d() == null && !g0.b.c.n) {
                String s = g0.a.f();
                if(s == null) {
                    d d0 = g0.a;
                    d0.getClass();
                    s = g0.d(d0.getIntent());
                    if(s == null) {
                        s = "/";
                    }
                }
                d d1 = g0.a;
                d1.getClass();
                try {
                    Bundle bundle0 = d1.g();
                    s1 = null;
                    if(bundle0 != null) {
                        s1 = bundle0.getString("io.flutter.EntrypointUri");
                    }
                }
                catch(PackageManager.NameNotFoundException unused_ex) {
                }
                g0.a.e();
                g0.b.i.a.a("setInitialRoute", s, null);
                String s2 = g0.a.b();
                if(s2 == null || s2.isEmpty()) {
                    s2 = ((W0.e)u.H().j).d.b;
                }
                U0.a a0 = s1 == null ? new U0.a(s2, g0.a.e()) : new U0.a(s2, s1, g0.a.e());
                g0.b.c.a(a0, ((List)g0.a.getIntent().getSerializableExtra("dart_entrypoint_args")));
            }
            Integer integer0 = g0.j;
            if(integer0 != null) {
                g0.c.setVisibility(((int)integer0));
            }
        }
    }

    @Override  // android.app.Activity
    public final void onStop() {
        super.onStop();
        if(this.k("onStop")) {
            g g0 = this.j;
            g0.c();
            g0.a.getClass();
            T0.c c0 = g0.b;
            if(c0 != null) {
                c0.g.a(5, c0.g.c);
            }
            g0.j = g0.c.getVisibility();
            g0.c.setVisibility(8);
            T0.c c1 = g0.b;
            if(c1 != null) {
                c1.b.a(40);
            }
        }
        this.k.e(androidx.lifecycle.k.ON_STOP);
    }

    @Override  // android.app.Activity
    public final void onTrimMemory(int v) {
        super.onTrimMemory(v);
        if(this.k("onTrimMemory")) {
            g g0 = this.j;
            g0.c();
            T0.c c0 = g0.b;
            if(c0 != null) {
                if(g0.h && v >= 10) {
                    FlutterJNI flutterJNI0 = c0.c.i;
                    if(flutterJNI0.isAttached()) {
                        flutterJNI0.notifyLowMemoryWarning();
                    }
                    b1.c c1 = g0.b.p;
                    c1.getClass();
                    HashMap hashMap0 = new HashMap(1);
                    hashMap0.put("type", "memoryPressure");
                    c1.a.g(hashMap0, null);
                }
                g0.b.b.a(v);
                i i0 = g0.b.r;
                if(v < 40) {
                    i0.getClass();
                    return;
                }
                Iterator iterator0 = i0.h.values().iterator();
                if(iterator0.hasNext()) {
                    Object object0 = iterator0.next();
                    ((o)object0).getClass();
                    throw null;
                }
            }
        }
    }

    @Override  // android.app.Activity
    public final void onUserLeaveHint() {
        if(this.k("onUserLeaveHint")) {
            g g0 = this.j;
            g0.c();
            T0.c c0 = g0.b;
            if(c0 != null) {
                T0.d d0 = c0.d;
                if(d0.f()) {
                    a.b("FlutterEngineConnectionRegistry#onUserLeaveHint");
                    try {
                        Iterator iterator0 = ((HashSet)d0.f.o).iterator();
                        if(iterator0.hasNext()) {
                            Object object0 = iterator0.next();
                            if(object0 == null) {
                                throw null;
                            }
                            throw new ClassCastException();
                        }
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
                    return;
                }
                Log.e("FlutterEngineCxnRegstry", "Attempted to notify ActivityAware plugins of onUserLeaveHint, but no Activity was attached.");
                return;
            }
            Log.w("FlutterActivityAndFragmentDelegate", "onUserLeaveHint() invoked before FlutterFragment was attached to an Activity.");
        }
        return;
    }

    @Override  // android.app.Activity
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if(this.k("onWindowFocusChanged")) {
            g g0 = this.j;
            g0.c();
            g0.a.getClass();
            T0.c c0 = g0.b;
            if(c0 != null) {
                b1.d d0 = c0.g;
                if(z) {
                    d0.a(d0.a, true);
                    return;
                }
                d0.a(d0.a, false);
            }
        }
    }
}

