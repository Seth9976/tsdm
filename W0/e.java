package W0;

import android.app.ActivityManager.MemoryInfo;
import android.app.ActivityManager;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.util.DisplayMetrics;
import android.util.Log;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.t;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import l1.a;
import z2.d;

public final class e {
    public boolean a;
    public d b;
    public long c;
    public b d;
    public FlutterJNI e;
    public ExecutorService f;
    public Future g;

    public final void a(Context context0, String[] arr_s) {
        if(this.a) {
            return;
        }
        if(Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("ensureInitializationComplete must be called on the main thread");
        }
        if(this.b != null) {
            try {
                a.b("FlutterLoader#ensureInitializationComplete");
                try {
                    W0.d d0 = (W0.d)this.g.get();
                    ArrayList arrayList0 = new ArrayList();
                    arrayList0.add("--icu-symbol-prefix=_binary_icudtl_dat");
                    arrayList0.add("--icu-native-lib-path=" + this.d.d + "/" + "libflutter.so");
                    if(arr_s != null) {
                        Collections.addAll(arrayList0, arr_s);
                    }
                    arrayList0.add("--aot-shared-library-name=" + this.d.a);
                    arrayList0.add("--aot-shared-library-name=" + this.d.d + "/" + this.d.a);
                    arrayList0.add("--cache-dir-path=" + d0.b);
                    arrayList0.add("--domain-network-policy=" + this.d.c);
                    this.b.getClass();
                    Bundle bundle0 = context0.getPackageManager().getApplicationInfo("kzs.th000.tsdm_client", 0x80).metaData;
                    int v = bundle0 == null ? 0 : bundle0.getInt("io.flutter.embedding.android.OldGenHeapSize");
                    if(v == 0) {
                        ActivityManager activityManager0 = (ActivityManager)context0.getSystemService("activity");
                        ActivityManager.MemoryInfo activityManager$MemoryInfo0 = new ActivityManager.MemoryInfo();
                        activityManager0.getMemoryInfo(activityManager$MemoryInfo0);
                        v = (int)(((double)activityManager$MemoryInfo0.totalMem) / 1000000.0 / 2.0);
                    }
                    arrayList0.add("--old-gen-heap-size=" + v);
                    DisplayMetrics displayMetrics0 = context0.getResources().getDisplayMetrics();
                    arrayList0.add("--resource-cache-max-bytes-threshold=" + displayMetrics0.widthPixels * displayMetrics0.heightPixels * 0x30);
                    arrayList0.add("--prefetched-default-font-manager");
                    if(bundle0 != null) {
                        if(bundle0.containsKey("io.flutter.embedding.android.EnableImpeller")) {
                            if(bundle0.getBoolean("io.flutter.embedding.android.EnableImpeller")) {
                                arrayList0.add("--enable-impeller=true");
                            }
                            else {
                                arrayList0.add("--enable-impeller=false");
                            }
                        }
                        if(bundle0.getBoolean("io.flutter.embedding.android.EnableVulkanValidation", false)) {
                            arrayList0.add("--enable-vulkan-validation");
                        }
                        if(bundle0.getBoolean("io.flutter.embedding.android.EnableOpenGLGPUTracing", false)) {
                            arrayList0.add("--enable-opengl-gpu-tracing");
                        }
                        if(bundle0.getBoolean("io.flutter.embedding.android.EnableVulkanGPUTracing", false)) {
                            arrayList0.add("--enable-vulkan-gpu-tracing");
                        }
                        if(bundle0.containsKey("io.flutter.embedding.android.DisableMergedPlatformUIThread") && bundle0.getBoolean("io.flutter.embedding.android.DisableMergedPlatformUIThread")) {
                            arrayList0.add("--no-enable-merged-platform-ui-thread");
                        }
                        if(bundle0.getBoolean("io.flutter.embedding.android.EnableSurfaceControl", false)) {
                            arrayList0.add("--enable-surface-control");
                        }
                        String s = bundle0.getString("io.flutter.embedding.android.ImpellerBackend");
                        if(s != null) {
                            arrayList0.add("--impeller-backend=" + s);
                        }
                        if(bundle0.getBoolean("io.flutter.embedding.android.ImpellerLazyShaderInitialization")) {
                            arrayList0.add("--impeller-lazy-shader-mode");
                        }
                        if(bundle0.getBoolean("io.flutter.embedding.android.ImpellerAntialiasLines")) {
                            arrayList0.add("--impeller-antialias-lines");
                        }
                    }
                    arrayList0.add("--leak-vm=" + ((bundle0 == null ? true : bundle0.getBoolean("io.flutter.embedding.android.LeakVM", true)) ? "true" : "false"));
                    long v1 = SystemClock.uptimeMillis() - this.c;
                    this.e.init(context0, ((String[])arrayList0.toArray(new String[0])), null, d0.a, d0.b, v1, Build.VERSION.SDK_INT);
                    this.a = true;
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
            catch(Exception exception0) {
                Log.e("FlutterLoader", "Flutter initialization failed.", exception0);
                throw new RuntimeException(exception0);
            }
        }
        throw new IllegalStateException("ensureInitializationComplete must be called after startInitialization");
    }

    public final void b(Context context0) {
        d d0 = new d(21);
        if(this.b != null) {
            return;
        }
        if(Looper.myLooper() != Looper.getMainLooper()) {
            throw new IllegalStateException("startInitialization must be called on the main thread");
        }
        a.b("FlutterLoader#startInitialization");
        try {
            Context context1 = context0.getApplicationContext();
            this.b = d0;
            this.c = SystemClock.uptimeMillis();
            this.d = W0.a.a(context1);
            t t0 = t.a(((DisplayManager)context1.getSystemService("display")), this.e);
            t0.b.setAsyncWaitForVsyncDelegate(t0.d);
            c c0 = new c(this, context1);
            this.g = this.f.submit(c0);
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
}

