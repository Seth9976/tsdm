package io.flutter.embedding.engine;

import E.d;
import E.e;
import F0.f;
import G.B;
import I1.u;
import O2.p;
import S0.o;
import T0.b;
import T0.j;
import T0.k;
import Z.n;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder.ImageInfo;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import android.os.Build.VERSION;
import android.os.Build;
import android.os.LocaleList;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.Size;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.Choreographer;
import android.view.Surface;
import android.view.SurfaceControl.Builder;
import android.view.SurfaceControl.Transaction;
import android.view.SurfaceControl;
import android.view.View;
import android.widget.FrameLayout.LayoutParams;
import b1.l;
import b1.m;
import c1.v;
import e2.c;
import g.a;
import io.flutter.embedding.engine.mutatorsstack.FlutterMutatorsStack;
import io.flutter.embedding.engine.renderer.SurfaceTextureWrapper;
import io.flutter.plugin.platform.g;
import io.flutter.plugin.platform.h;
import io.flutter.plugin.platform.i;
import io.flutter.view.FlutterCallbackInformation;
import io.flutter.view.TextureRegistry.ImageConsumer;
import io.flutter.view.s;
import io.flutter.view.t;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale.Builder;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

@a
public class FlutterJNI {
    private static final String TAG = "FlutterJNI";
    private j accessibilityDelegate;
    private static k asyncWaitForVsyncDelegate = null;
    private V0.a deferredComponentManager;
    private static float displayDensity = -1.0f;
    private static float displayHeight = -1.0f;
    private static float displayWidth = -1.0f;
    private final Set engineLifecycleListeners;
    private final Set flutterUiDisplayListeners;
    private static boolean initCalled = false;
    private static boolean loadLibraryCalled = false;
    private d1.a localizationPlugin;
    private final Looper mainLooper;
    private Long nativeShellHolderId;
    private U0.k platformMessageHandler;
    private i platformViewsController;
    private h platformViewsController2;
    private static boolean prefetchDefaultFontManagerCalled = false;
    private static float refreshRateFPS = 60.0f;
    private ReentrantReadWriteLock shellHolderLock;
    private static String vmServiceUri;

    public FlutterJNI() {
        this.shellHolderLock = new ReentrantReadWriteLock();
        this.engineLifecycleListeners = new CopyOnWriteArraySet();
        this.flutterUiDisplayListeners = new CopyOnWriteArraySet();
        this.mainLooper = Looper.getMainLooper();
    }

    public boolean IsSurfaceControlEnabled() {
        return this.nativeIsSurfaceControlEnabled(((long)this.nativeShellHolderId));
    }

    public void addEngineLifecycleListener(b b0) {
        this.ensureRunningOnMainThread();
        this.engineLifecycleListeners.add(b0);
    }

    public void addIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.k k0) {
        this.ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.add(k0);
    }

    @SuppressLint({"NewApi"})
    public void applyTransactions() {
        ArrayList arrayList0;
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction surfaceControl$Transaction0 = B.g();
        for(int v = 0; true; ++v) {
            arrayList0 = h0.i;
            if(v >= arrayList0.size()) {
                break;
            }
            surfaceControl$Transaction0 = surfaceControl$Transaction0.merge(B.i(arrayList0.get(v)));
        }
        surfaceControl$Transaction0.apply();
        arrayList0.clear();
    }

    private static void asyncWaitForVsync(long v) {
        k k0 = FlutterJNI.asyncWaitForVsyncDelegate;
        if(k0 == null) {
            throw new IllegalStateException("An AsyncWaitForVsyncDelegate must be registered with FlutterJNI before asyncWaitForVsync() is invoked.");
        }
        ((io.flutter.view.a)k0).getClass();
        Choreographer choreographer0 = Choreographer.getInstance();
        t t0 = (t)((io.flutter.view.a)k0).a;
        s s0 = t0.c;
        if(s0 == null) {
            s0 = new s(t0, v);
        }
        else {
            s0.a = v;
            t0.c = null;
        }
        choreographer0.postFrameCallback(s0);
    }

    public void attachToNative() {
        this.ensureRunningOnMainThread();
        this.ensureNotAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeShellHolderId = this.performNativeAttach(this);
        }
        finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void cleanupMessageData(long v) {
        this.nativeCleanupMessageData(v);
    }

    public String[] computePlatformResolvedLocale(String[] arr_s) {
        Locale locale1;
        if(this.localizationPlugin == null) {
            return new String[0];
        }
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_s.length; v += 3) {
            String s = arr_s[v];
            String s1 = arr_s[v + 1];
            String s2 = arr_s[v + 2];
            Locale.Builder locale$Builder0 = new Locale.Builder();
            if(!s.isEmpty()) {
                locale$Builder0.setLanguage(s);
            }
            if(!s1.isEmpty()) {
                locale$Builder0.setRegion(s1);
            }
            if(!s2.isEmpty()) {
                locale$Builder0.setScript(s2);
            }
            arrayList0.add(locale$Builder0.build());
        }
        d1.a a0 = this.localizationPlugin;
        a0.getClass();
        if(arrayList0.isEmpty()) {
            throw new NullPointerException();
        }
        int v1 = Build.VERSION.SDK_INT;
        Context context0 = a0.b;
        if(v1 >= 26) {
            ArrayList arrayList1 = new ArrayList();
            LocaleList localeList0 = context0.getResources().getConfiguration().getLocales();
            int v2 = localeList0.size();
            for(int v3 = 0; v3 < v2; ++v3) {
                Locale locale0 = localeList0.get(v3);
                String s3 = locale0.getLanguage();
                if(!locale0.getScript().isEmpty()) {
                    s3 = s3 + "-" + locale0.getScript();
                }
                if(!locale0.getCountry().isEmpty()) {
                    s3 = s3 + "-" + locale0.getCountry();
                }
                arrayList1.add(com.dexterous.flutterlocalnotifications.a.o(s3));
                arrayList1.add(com.dexterous.flutterlocalnotifications.a.o(locale0.getLanguage()));
                arrayList1.add(com.dexterous.flutterlocalnotifications.a.o((locale0.getLanguage() + "-*")));
            }
            locale1 = Locale.lookup(arrayList1, arrayList0);
            if(locale1 == null) {
                locale1 = (Locale)arrayList0.get(0);
                return locale1 == null ? new String[0] : new String[]{locale1.getLanguage(), locale1.getCountry(), locale1.getScript()};
            }
        }
        else {
            if(v1 >= 24) {
                LocaleList localeList1 = context0.getResources().getConfiguration().getLocales();
                for(int v4 = 0; v4 < localeList1.size(); ++v4) {
                    Locale locale2 = localeList1.get(v4);
                    for(Object object0: arrayList0) {
                        Locale locale3 = (Locale)object0;
                        if(locale2.equals(locale3)) {
                            return locale3 == null ? new String[0] : new String[]{locale3.getLanguage(), locale3.getCountry(), locale3.getScript()};
                        }
                        if(false) {
                            break;
                        }
                    }
                    for(Object object1: arrayList0) {
                        Locale locale4 = (Locale)object1;
                        if(locale2.getLanguage().equals(locale4.toLanguageTag())) {
                            return locale4 == null ? new String[0] : new String[]{locale4.getLanguage(), locale4.getCountry(), locale4.getScript()};
                        }
                        if(false) {
                            break;
                        }
                    }
                    for(Object object2: arrayList0) {
                        Locale locale5 = (Locale)object2;
                        if(locale2.getLanguage().equals(locale5.getLanguage())) {
                            return locale5 == null ? new String[0] : new String[]{locale5.getLanguage(), locale5.getCountry(), locale5.getScript()};
                        }
                        if(false) {
                            break;
                        }
                    }
                }
                locale1 = (Locale)arrayList0.get(0);
                return locale1 == null ? new String[0] : new String[]{locale1.getLanguage(), locale1.getCountry(), locale1.getScript()};
            }
            Locale locale6 = context0.getResources().getConfiguration().locale;
            if(locale6 != null) {
                for(Object object3: arrayList0) {
                    Locale locale7 = (Locale)object3;
                    if(locale6.equals(locale7)) {
                        return locale7 == null ? new String[0] : new String[]{locale7.getLanguage(), locale7.getCountry(), locale7.getScript()};
                    }
                    if(false) {
                        break;
                    }
                }
                for(Object object4: arrayList0) {
                    Locale locale8 = (Locale)object4;
                    if(locale6.getLanguage().equals(locale8.toString())) {
                        return locale8 == null ? new String[0] : new String[]{locale8.getLanguage(), locale8.getCountry(), locale8.getScript()};
                    }
                    if(false) {
                        break;
                    }
                }
            }
            locale1 = (Locale)arrayList0.get(0);
        }
        return locale1 == null ? new String[0] : new String[]{locale1.getLanguage(), locale1.getCountry(), locale1.getScript()};
    }

    public FlutterOverlaySurface createOverlaySurface() {
        this.ensureRunningOnMainThread();
        i i0 = this.platformViewsController;
        if(i0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        io.flutter.plugin.platform.b b0 = new io.flutter.plugin.platform.b(i0.c.getContext(), i0.c.getWidth(), i0.c.getHeight(), 2);  // 初始化器: LS0/h;-><init>(Landroid/content/Context;III)V
        b0.o = i0.g;
        int v = i0.n;
        i0.n = v + 1;
        i0.l.put(v, b0);
        return new FlutterOverlaySurface(v, b0.getSurface());
    }

    @SuppressLint({"NewApi"})
    public FlutterOverlaySurface createOverlaySurface2() {
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        if(h0.k == null) {
            SurfaceControl.Builder surfaceControl$Builder0 = B.f();
            surfaceControl$Builder0.setBufferSize(h0.c.getWidth(), h0.c.getHeight());
            g.i(surfaceControl$Builder0);
            g.n(surfaceControl$Builder0);
            g.p(surfaceControl$Builder0);
            f.s(surfaceControl$Builder0);
            SurfaceControl surfaceControl0 = surfaceControl$Builder0.build();
            SurfaceControl.Transaction surfaceControl$Transaction0 = h0.c.getRootSurfaceControl().buildReparentTransaction(surfaceControl0);
            B.x(surfaceControl$Transaction0, surfaceControl0);
            surfaceControl$Transaction0.apply();
            h0.k = B.e(surfaceControl0);
            h0.l = surfaceControl0;
        }
        return new FlutterOverlaySurface(0, h0.k);
    }

    @SuppressLint({"NewApi"})
    public SurfaceControl.Transaction createTransaction() {
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction surfaceControl$Transaction0 = B.g();
        h0.i.add(surfaceControl$Transaction0);
        return surfaceControl$Transaction0;
    }

    public static Bitmap decodeImage(ByteBuffer byteBuffer0, long v) {
        if(Build.VERSION.SDK_INT >= 28) {
            ImageDecoder.Source imageDecoder$Source0 = ImageDecoder.createSource(byteBuffer0);
            try {
                return ImageDecoder.decodeBitmap(imageDecoder$Source0, (ImageDecoder imageDecoder0, ImageDecoder.ImageInfo imageDecoder$ImageInfo0, ImageDecoder.Source imageDecoder$Source0) -> {
                    imageDecoder0.setTargetColorSpace(e.e());
                    d.u(imageDecoder0);
                    Size size0 = imageDecoder$ImageInfo0.getSize();
                    FlutterJNI.nativeImageHeaderCallback(v, size0.getWidth(), size0.getHeight());
                });
            }
            catch(IOException iOException0) {
                Log.e("FlutterJNI", "Failed to decode image", iOException0);
            }
        }
        return null;
    }

    public void deferredComponentInstallFailure(int v, String s, boolean z) {
        this.ensureRunningOnMainThread();
        this.nativeDeferredComponentInstallFailure(v, s, z);
    }

    @SuppressLint({"NewApi"})
    public void destroyOverlaySurface2() {
        this.ensureRunningOnMainThread();
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        Surface surface0 = h0.k;
        if(surface0 != null) {
            surface0.release();
            h0.k = null;
            h0.l = null;
        }
    }

    public void destroyOverlaySurfaces() {
        this.ensureRunningOnMainThread();
        i i0 = this.platformViewsController;
        if(i0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        i0.e();
    }

    public void detachFromNativeAndReleaseResources() {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.shellHolderLock.writeLock().lock();
        try {
            this.nativeDestroy(((long)this.nativeShellHolderId));
            this.nativeShellHolderId = null;
        }
        finally {
            this.shellHolderLock.writeLock().unlock();
        }
    }

    public void dispatchEmptyPlatformMessage(String s, int v) {
        this.ensureRunningOnMainThread();
        if(this.isAttached()) {
            this.nativeDispatchEmptyPlatformMessage(((long)this.nativeShellHolderId), s, v);
            return;
        }
        Log.w("FlutterJNI", "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + s + ". Response ID: " + v);
    }

    public void dispatchPlatformMessage(String s, ByteBuffer byteBuffer0, int v, int v1) {
        this.ensureRunningOnMainThread();
        if(this.isAttached()) {
            this.nativeDispatchPlatformMessage(((long)this.nativeShellHolderId), s, byteBuffer0, v, v1);
            return;
        }
        Log.w("FlutterJNI", "Tried to send a platform message to Flutter, but FlutterJNI was detached from native C++. Could not send. Channel: " + s + ". Response ID: " + v1);
    }

    public void dispatchPointerDataPacket(ByteBuffer byteBuffer0, int v) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeDispatchPointerDataPacket(((long)this.nativeShellHolderId), byteBuffer0, v);
    }

    public void dispatchSemanticsAction(int v, int v1, ByteBuffer byteBuffer0, int v2) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeDispatchSemanticsAction(((long)this.nativeShellHolderId), v, v1, byteBuffer0, v2);
    }

    public void dispatchSemanticsAction(int v, io.flutter.view.d d0) {
        this.dispatchSemanticsAction(v, d0, null);
    }

    public void dispatchSemanticsAction(int v, io.flutter.view.d d0, Object object0) {
        int v1;
        ByteBuffer byteBuffer0;
        this.ensureAttachedToNative();
        if(object0 == null) {
            byteBuffer0 = null;
            v1 = 0;
        }
        else {
            byteBuffer0 = v.a.b(object0);
            v1 = byteBuffer0.position();
        }
        this.dispatchSemanticsAction(v, d0.i, byteBuffer0, v1);
    }

    @SuppressLint({"NewApi"})
    public void endFrame2() {
        ArrayList arrayList0;
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("");
        }
        SurfaceControl.Transaction surfaceControl$Transaction0 = B.g();
        for(int v = 0; true; ++v) {
            arrayList0 = h0.j;
            if(v >= arrayList0.size()) {
                break;
            }
            surfaceControl$Transaction0 = surfaceControl$Transaction0.merge(B.i(arrayList0.get(v)));
        }
        arrayList0.clear();
        h0.c.invalidate();
        h0.c.getRootSurfaceControl().applyTransactionOnDraw(surfaceControl$Transaction0);
    }

    private void ensureAttachedToNative() {
        if(this.nativeShellHolderId == null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is not attached to native.");
        }
    }

    private void ensureNotAttachedToNative() {
        if(this.nativeShellHolderId != null) {
            throw new RuntimeException("Cannot execute operation because FlutterJNI is attached to native.");
        }
    }

    private void ensureRunningOnMainThread() {
        if(Looper.myLooper() != this.mainLooper) {
            throw new RuntimeException("Methods marked with @UiThread must be executed on the main thread. Current thread: " + Thread.currentThread().getName());
        }
    }

    public Bitmap getBitmap() {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        return this.nativeGetBitmap(((long)this.nativeShellHolderId));
    }

    public boolean getIsSoftwareRenderingEnabled() {
        return this.nativeGetIsSoftwareRenderingEnabled();
    }

    @Deprecated
    public static String getObservatoryUri() {
        return FlutterJNI.vmServiceUri;
    }

    public float getScaledFontSize(float f, int v) {
        l l1;
        DisplayMetrics displayMetrics0;
        u u0 = m.b;
        l l0 = (l)u0.k;
        ConcurrentLinkedQueue concurrentLinkedQueue0 = (ConcurrentLinkedQueue)u0.j;
        if(l0 == null) {
            u0.k = (l)concurrentLinkedQueue0.poll();
        }
        while(true) {
            displayMetrics0 = null;
            l1 = (l)u0.k;
            if(l1 == null || l1.a >= v) {
                break;
            }
            u0.k = (l)concurrentLinkedQueue0.poll();
        }
        if(l1 == null) {
            Log.e("SettingsChannel", "Cannot find config with generation: " + v + ", after exhausting the queue.");
            l1 = null;
        }
        else if(l1.a != v) {
            Log.e("SettingsChannel", "Cannot find config with generation: " + v + ", the oldest config is now: " + ((l)u0.k).a);
            l1 = null;
        }
        if(l1 != null) {
            displayMetrics0 = l1.b;
        }
        if(displayMetrics0 == null) {
            Log.e("FlutterJNI", "getScaledFontSize called with configurationId " + v + ", which can\'t be found.");
            return -1.0f;
        }
        return TypedValue.applyDimension(2, f, displayMetrics0) / displayMetrics0.density;
    }

    public static String getVMServiceUri() {
        return FlutterJNI.vmServiceUri;
    }

    public void handlePlatformMessage(String s, ByteBuffer byteBuffer0, int v, long v1) {
        U0.f f0;
        U0.k k0 = this.platformMessageHandler;
        if(k0 != null) {
            U0.j j0 = (U0.j)k0;
            synchronized(j0.l) {
                f0 = (U0.f)j0.j.get(s);
                boolean z = j0.m.get() && f0 == null;
                if(z) {
                    if(!j0.k.containsKey(s)) {
                        LinkedList linkedList0 = new LinkedList();
                        j0.k.put(s, linkedList0);
                    }
                    ((List)j0.k.get(s)).add(new U0.d(v1, byteBuffer0, v));
                }
            }
            if(!z) {
                j0.a(s, f0, byteBuffer0, v, v1);
            }
            return;
        }
        this.nativeCleanupMessageData(v1);
    }

    private void handlePlatformMessageResponse(int v, ByteBuffer byteBuffer0) {
        U0.k k0 = this.platformMessageHandler;
        if(k0 != null) {
            c1.e e0 = (c1.e)((U0.j)k0).n.remove(v);
            if(e0 != null) {
                try {
                    e0.a(byteBuffer0);
                    if(byteBuffer0 != null && byteBuffer0.isDirect()) {
                        byteBuffer0.limit(0);
                    }
                }
                catch(Exception exception0) {
                    Log.e("DartMessenger", "Uncaught exception in binary message reply handler", exception0);
                }
                catch(Error error0) {
                    Thread thread0 = Thread.currentThread();
                    if(thread0.getUncaughtExceptionHandler() == null) {
                        throw error0;
                    }
                    thread0.getUncaughtExceptionHandler().uncaughtException(thread0, error0);
                }
            }
        }
    }

    @SuppressLint({"NewApi"})
    public void hideOverlaySurface2() {
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if(h0.l == null) {
            return;
        }
        SurfaceControl.Transaction surfaceControl$Transaction0 = B.g();
        B.r(surfaceControl$Transaction0, h0.l);
        surfaceControl$Transaction0.apply();
    }

    public void init(Context context0, String[] arr_s, String s, String s1, String s2, long v, int v1) {
        if(FlutterJNI.initCalled) {
            Log.w("FlutterJNI", "FlutterJNI.init called more than once");
        }
        FlutterJNI.nativeInit(context0, arr_s, s, s1, s2, v, v1);
        FlutterJNI.initCalled = true;
    }

    public void invokePlatformMessageEmptyResponseCallback(int v) {
        this.shellHolderLock.readLock().lock();
        try {
            if(this.isAttached()) {
                this.nativeInvokePlatformMessageEmptyResponseCallback(((long)this.nativeShellHolderId), v);
            }
            else {
                Log.w("FlutterJNI", "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + v);
            }
        }
        finally {
            this.shellHolderLock.readLock().unlock();
        }
    }

    public void invokePlatformMessageResponseCallback(int v, ByteBuffer byteBuffer0, int v1) {
        if(!byteBuffer0.isDirect()) {
            throw new IllegalArgumentException("Expected a direct ByteBuffer.");
        }
        this.shellHolderLock.readLock().lock();
        try {
            if(this.isAttached()) {
                this.nativeInvokePlatformMessageResponseCallback(((long)this.nativeShellHolderId), v, byteBuffer0, v1);
            }
            else {
                Log.w("FlutterJNI", "Tried to send a platform message response, but FlutterJNI was detached from native C++. Could not send. Response ID: " + v);
            }
        }
        finally {
            this.shellHolderLock.readLock().unlock();
        }
    }

    public boolean isAttached() {
        return this.nativeShellHolderId != null;
    }

    public boolean isCodePointEmoji(int v) {
        return this.nativeFlutterTextUtilsIsEmoji(v);
    }

    public boolean isCodePointEmojiModifier(int v) {
        return this.nativeFlutterTextUtilsIsEmojiModifier(v);
    }

    public boolean isCodePointEmojiModifierBase(int v) {
        return this.nativeFlutterTextUtilsIsEmojiModifierBase(v);
    }

    public boolean isCodePointRegionalIndicator(int v) {
        return this.nativeFlutterTextUtilsIsRegionalIndicator(v);
    }

    public boolean isCodePointVariantSelector(int v) {
        return this.nativeFlutterTextUtilsIsVariationSelector(v);
    }

    // 检测为 Lambda 实现
    private static void lambda$decodeImage$0(long v, ImageDecoder imageDecoder0, ImageDecoder.ImageInfo imageDecoder$ImageInfo0, ImageDecoder.Source imageDecoder$Source0) [...]

    public void loadDartDeferredLibrary(int v, String[] arr_s) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeLoadDartDeferredLibrary(((long)this.nativeShellHolderId), v, arr_s);
    }

    public void loadLibrary(Context context0) {
        String[] arr_s1;
        InputStream inputStream1;
        FileOutputStream fileOutputStream1;
        InputStream inputStream0;
        ZipFile zipFile0;
        c c1;
        c c0;
        if(FlutterJNI.loadLibraryCalled) {
            Log.w("FlutterJNI", "FlutterJNI.loadLibrary called more than once");
        }
        u u0 = new u(21);
        if(context0 == null) {
            throw new IllegalArgumentException("Given context is null");
        }
        n n0 = (n)u0.k;
        HashSet hashSet0 = (HashSet)u0.j;
        if(!hashSet0.contains("flutter")) {
            try {
                n0.getClass();
                System.loadLibrary("flutter");
                hashSet0.add("flutter");
            }
            catch(UnsatisfiedLinkError unsatisfiedLinkError0) {
                u.I("Loading the library normally failed: %s", new Object[]{Log.getStackTraceString(unsatisfiedLinkError0)});
                File file0 = u0.E(context0);
                if(!file0.exists()) {
                    File file1 = context0.getDir("lib", 0);
                    File file2 = u0.E(context0);
                    n0.getClass();
                    File[] arr_file = file1.listFiles(new u0.a("flutter.dll"));
                    if(arr_file != null) {
                        for(int v = 0; v < arr_file.length; ++v) {
                            File file3 = arr_file[v];
                            if(!file3.getAbsolutePath().equals(file2.getAbsolutePath())) {
                                file3.delete();
                            }
                        }
                    }
                    FileOutputStream fileOutputStream0 = null;
                    String[] arr_s = Build.SUPPORTED_ABIS.length > 0 ? Build.SUPPORTED_ABIS : new String[]{"arm64-v8a", "arm64-v8a"};
                    ((n)u0.l).getClass();
                    try {
                        c0 = n.i(context0, arr_s, "flutter.dll", u0);
                    }
                    catch(Throwable throwable0) {
                        c1 = null;
                        goto label_105;
                    }
                    if(c0 != null) {
                        int v1 = 0;
                        while(true) {
                            zipFile0 = (ZipFile)c0.j;
                            if(v1 >= 5) {
                                goto label_93;
                            }
                            try {
                                if(!file0.exists() && !file0.createNewFile()) {
                                    ++v1;
                                    continue;
                                }
                                goto label_42;
                            }
                            catch(IOException unused_ex) {
                            }
                            catch(Throwable throwable0) {
                                goto label_104;
                            }
                            ++v1;
                            continue;
                            try {
                            label_42:
                                inputStream0 = null;
                                inputStream0 = zipFile0.getInputStream(((ZipEntry)c0.k));
                            }
                            catch(FileNotFoundException unused_ex) {
                                fileOutputStream1 = null;
                                goto label_69;
                            }
                            catch(IOException unused_ex) {
                                fileOutputStream1 = null;
                                goto label_72;
                            }
                            catch(Throwable throwable1) {
                                inputStream1 = null;
                                goto label_78;
                            }
                            try {
                                fileOutputStream1 = null;
                                fileOutputStream1 = new FileOutputStream(file0);
                                goto label_58;
                            }
                            catch(FileNotFoundException unused_ex) {
                                goto label_69;
                            }
                            catch(IOException unused_ex) {
                                goto label_72;
                            }
                            catch(Throwable throwable1) {
                            }
                            inputStream1 = inputStream0;
                            goto label_78;
                            try {
                            label_58:
                                byte[] arr_b = new byte[0x1000];
                                long v2 = 0L;
                                int v3;
                                while((v3 = inputStream0.read(arr_b)) != -1) {
                                    fileOutputStream1.write(arr_b, 0, v3);
                                    v2 += (long)v3;
                                }
                                fileOutputStream1.flush();
                                fileOutputStream1.getFD().sync();
                                if(v2 == file0.length()) {
                                    goto label_85;
                                }
                                else {
                                    goto label_81;
                                }
                                goto label_93;
                            }
                            catch(FileNotFoundException unused_ex) {
                            }
                            catch(IOException unused_ex) {
                                goto label_72;
                            }
                            catch(Throwable throwable1) {
                                goto label_76;
                            }
                            try {
                            label_69:
                                n.d(inputStream0);
                                n.d(fileOutputStream1);
                                ++v1;
                                continue;
                            label_72:
                                n.d(inputStream0);
                                n.d(fileOutputStream1);
                                ++v1;
                                continue;
                            label_76:
                                inputStream1 = inputStream0;
                                fileOutputStream0 = fileOutputStream1;
                            label_78:
                                n.d(inputStream1);
                                n.d(fileOutputStream0);
                                throw throwable1;
                            label_81:
                                n.d(inputStream0);
                                n.d(fileOutputStream1);
                                ++v1;
                                continue;
                            label_85:
                                n.d(inputStream0);
                                n.d(fileOutputStream1);
                                file0.setReadable(true, false);
                                file0.setExecutable(true, false);
                                file0.setWritable(true);
                                break;
                            }
                            catch(Throwable throwable0) {
                                goto label_104;
                            }
                        }
                        try {
                            zipFile0.close();
                            goto label_108;
                        label_93:
                            zipFile0.close();
                        }
                        catch(IOException unused_ex) {
                        }
                        goto label_108;
                    }
                    try {
                        try {
                            arr_s1 = n.l(context0, "flutter.dll");
                        }
                        catch(Exception exception0) {
                            arr_s1 = new String[]{exception0.toString()};
                        }
                        StringBuilder stringBuilder0 = d2.b.h("Could not find \'", "flutter.dll", "\'. Looked for: ");
                        stringBuilder0.append(Arrays.toString(arr_s));
                        stringBuilder0.append(", but only found: ");
                        throw new p(d2.b.f(stringBuilder0, Arrays.toString(arr_s1), "."));  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                    }
                    catch(Throwable throwable0) {
                    label_104:
                        c1 = c0;
                    }
                label_105:
                    if(c1 != null) {
                        try {
                            ((ZipFile)c1.j).close();
                        }
                        catch(IOException unused_ex) {
                        }
                    }
                    throw throwable0;
                }
            label_108:
                String s = file0.getAbsolutePath();
                n0.getClass();
                System.load(s);
                hashSet0.add("flutter");
            }
        }
        FlutterJNI.loadLibraryCalled = true;
    }

    public void markTextureFrameAvailable(long v) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeMarkTextureFrameAvailable(((long)this.nativeShellHolderId), v);
    }

    private native long nativeAttach(FlutterJNI arg1) {
    }

    private native void nativeCleanupMessageData(long arg1) {
    }

    private native void nativeDeferredComponentInstallFailure(int arg1, String arg2, boolean arg3) {
    }

    private native void nativeDestroy(long arg1) {
    }

    private native void nativeDispatchEmptyPlatformMessage(long arg1, String arg2, int arg3) {
    }

    private native void nativeDispatchPlatformMessage(long arg1, String arg2, ByteBuffer arg3, int arg4, int arg5) {
    }

    private native void nativeDispatchPointerDataPacket(long arg1, ByteBuffer arg2, int arg3) {
    }

    private native void nativeDispatchSemanticsAction(long arg1, int arg2, int arg3, ByteBuffer arg4, int arg5) {
    }

    private native boolean nativeFlutterTextUtilsIsEmoji(int arg1) {
    }

    private native boolean nativeFlutterTextUtilsIsEmojiModifier(int arg1) {
    }

    private native boolean nativeFlutterTextUtilsIsEmojiModifierBase(int arg1) {
    }

    private native boolean nativeFlutterTextUtilsIsRegionalIndicator(int arg1) {
    }

    private native boolean nativeFlutterTextUtilsIsVariationSelector(int arg1) {
    }

    private native Bitmap nativeGetBitmap(long arg1) {
    }

    private native boolean nativeGetIsSoftwareRenderingEnabled() {
    }

    public static native void nativeImageHeaderCallback(long arg0, int arg1, int arg2) {
    }

    private static native void nativeInit(Context arg0, String[] arg1, String arg2, String arg3, String arg4, long arg5, int arg6) {
    }

    private native void nativeInvokePlatformMessageEmptyResponseCallback(long arg1, int arg2) {
    }

    private native void nativeInvokePlatformMessageResponseCallback(long arg1, int arg2, ByteBuffer arg3, int arg4) {
    }

    private native boolean nativeIsSurfaceControlEnabled(long arg1) {
    }

    private native void nativeLoadDartDeferredLibrary(long arg1, int arg2, String[] arg3) {
    }

    @Deprecated
    public static native FlutterCallbackInformation nativeLookupCallbackInformation(long arg0) {
    }

    private native void nativeMarkTextureFrameAvailable(long arg1, long arg2) {
    }

    private native void nativeNotifyLowMemoryWarning(long arg1) {
    }

    private native void nativeOnVsync(long arg1, long arg2, long arg3) {
    }

    private static native void nativePrefetchDefaultFontManager() {
    }

    private native void nativeRegisterImageTexture(long arg1, long arg2, WeakReference arg3, boolean arg4) {
    }

    private native void nativeRegisterTexture(long arg1, long arg2, WeakReference arg3) {
    }

    private native void nativeRunBundleAndSnapshotFromLibrary(long arg1, String arg2, String arg3, String arg4, AssetManager arg5, List arg6, long arg7) {
    }

    private native void nativeScheduleFrame(long arg1) {
    }

    private native void nativeSetAccessibilityFeatures(long arg1, int arg2) {
    }

    private native void nativeSetSemanticsEnabled(long arg1, boolean arg2) {
    }

    private native void nativeSetViewportMetrics(long arg1, float arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9, int arg10, int arg11, int arg12, int arg13, int arg14, int arg15, int arg16, int arg17, int[] arg18, int[] arg19, int[] arg20) {
    }

    private native FlutterJNI nativeSpawn(long arg1, String arg2, String arg3, String arg4, List arg5, long arg6) {
    }

    private native void nativeSurfaceChanged(long arg1, int arg2, int arg3) {
    }

    private native void nativeSurfaceCreated(long arg1, Surface arg2) {
    }

    private native void nativeSurfaceDestroyed(long arg1) {
    }

    private native void nativeSurfaceWindowChanged(long arg1, Surface arg2) {
    }

    private native void nativeUnregisterTexture(long arg1, long arg2) {
    }

    private native void nativeUpdateDisplayMetrics(long arg1) {
    }

    private native void nativeUpdateJavaAssetManager(long arg1, AssetManager arg2, String arg3) {
    }

    private native void nativeUpdateRefreshRate(float arg1) {
    }

    public void notifyLowMemoryWarning() {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeNotifyLowMemoryWarning(((long)this.nativeShellHolderId));
    }

    public void onBeginFrame() {
        this.ensureRunningOnMainThread();
        i i0 = this.platformViewsController;
        if(i0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to begin the frame");
        }
        i0.q.clear();
        i0.r.clear();
    }

    public void onDisplayOverlaySurface(int v, int v1, int v2, int v3, int v4) {
        this.ensureRunningOnMainThread();
        i i0 = this.platformViewsController;
        if(i0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position an overlay surface");
        }
        SparseArray sparseArray0 = i0.l;
        if(sparseArray0.get(v) == null) {
            throw new IllegalStateException("The overlay surface (id:" + v + ") doesn\'t exist");
        }
        i0.g();
        io.flutter.plugin.platform.b b0 = (io.flutter.plugin.platform.b)sparseArray0.get(v);
        if(b0.getParent() == null) {
            i0.c.addView(b0);
        }
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = new FrameLayout.LayoutParams(v3, v4);
        frameLayout$LayoutParams0.leftMargin = v1;
        frameLayout$LayoutParams0.topMargin = v2;
        b0.setLayoutParams(frameLayout$LayoutParams0);
        b0.setVisibility(0);
        b0.bringToFront();
        i0.q.add(v);
    }

    public void onDisplayPlatformView(int v, int v1, int v2, int v3, int v4, int v5, int v6, FlutterMutatorsStack flutterMutatorsStack0) {
        this.ensureRunningOnMainThread();
        i i0 = this.platformViewsController;
        if(i0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        i0.g();
        if(i0.j.get(v) != null) {
            throw new ClassCastException();
        }
    }

    @SuppressLint({"NewApi"})
    public void onDisplayPlatformView2(int v, int v1, int v2, int v3, int v4, int v5, int v6, FlutterMutatorsStack flutterMutatorsStack0) {
        this.ensureRunningOnMainThread();
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to position a platform view");
        }
        if(h0.g.get(v) != null) {
            throw new ClassCastException();
        }
    }

    public void onEndFrame() {
        boolean z = false;
        this.ensureRunningOnMainThread();
        i i0 = this.platformViewsController;
        if(i0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to end the frame");
        }
        if(i0.o && i0.r.isEmpty()) {
            i0.o = false;
            S0.p p0 = i0.c;
            F0.k k0 = new F0.k(i0, 5);
            S0.h h0 = p0.k;
            if(h0 != null) {
                View view0 = p0.m;
                if(view0 != null) {
                    p0.l = view0;
                    p0.m = null;
                    io.flutter.embedding.engine.renderer.j j0 = p0.p.b;
                    if(j0 == null) {
                        h0.c();
                        S0.h h1 = p0.k;
                        if(h1 != null) {
                            h1.i.close();
                            p0.removeView(p0.k);
                            p0.k = null;
                        }
                        k0.run();
                        return;
                    }
                    ((io.flutter.embedding.engine.renderer.l)view0).d();
                    o o0 = new o(p0, j0, k0);
                    j0.a.addIsDisplayingFlutterUiListener(o0);
                    if(j0.c) {
                        o0.b();
                    }
                }
            }
            return;
        }
        if(i0.o) {
            S0.h h2 = i0.c.k;
            if((h2 == null ? false : h2.e())) {
                z = true;
            }
        }
        i0.f(z);
    }

    public void onFirstFrame() {
        this.ensureRunningOnMainThread();
        for(Object object0: this.flutterUiDisplayListeners) {
            ((io.flutter.embedding.engine.renderer.k)object0).b();
        }
    }

    private void onPreEngineRestart() {
        for(Object object0: this.engineLifecycleListeners) {
            ((b)object0).a();
        }
    }

    public void onRenderingStopped() {
        this.ensureRunningOnMainThread();
        for(Object object0: this.flutterUiDisplayListeners) {
            ((io.flutter.embedding.engine.renderer.k)object0).a();
        }
    }

    public void onSurfaceChanged(int v, int v1) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeSurfaceChanged(((long)this.nativeShellHolderId), v, v1);
    }

    public void onSurfaceCreated(Surface surface0) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeSurfaceCreated(((long)this.nativeShellHolderId), surface0);
    }

    public void onSurfaceDestroyed() {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.onRenderingStopped();
        this.nativeSurfaceDestroyed(((long)this.nativeShellHolderId));
    }

    public void onSurfaceWindowChanged(Surface surface0) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeSurfaceWindowChanged(((long)this.nativeShellHolderId), surface0);
    }

    public void onVsync(long v, long v1, long v2) {
        this.nativeOnVsync(v, v1, v2);
    }

    public long performNativeAttach(FlutterJNI flutterJNI0) {
        return this.nativeAttach(flutterJNI0);
    }

    public void prefetchDefaultFontManager() {
        if(FlutterJNI.prefetchDefaultFontManagerCalled) {
            Log.w("FlutterJNI", "FlutterJNI.prefetchDefaultFontManager called more than once");
        }
        FlutterJNI.nativePrefetchDefaultFontManager();
        FlutterJNI.prefetchDefaultFontManagerCalled = true;
    }

    public void registerImageTexture(long v, TextureRegistry.ImageConsumer textureRegistry$ImageConsumer0, boolean z) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeRegisterImageTexture(((long)this.nativeShellHolderId), v, new WeakReference(textureRegistry$ImageConsumer0), z);
    }

    public void registerTexture(long v, SurfaceTextureWrapper surfaceTextureWrapper0) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeRegisterTexture(((long)this.nativeShellHolderId), v, new WeakReference(surfaceTextureWrapper0));
    }

    public void removeEngineLifecycleListener(b b0) {
        this.ensureRunningOnMainThread();
        this.engineLifecycleListeners.remove(b0);
    }

    public void removeIsDisplayingFlutterUiListener(io.flutter.embedding.engine.renderer.k k0) {
        this.ensureRunningOnMainThread();
        this.flutterUiDisplayListeners.remove(k0);
    }

    public void requestDartDeferredLibrary(int v) {
        Log.e("FlutterJNI", "No DeferredComponentManager found. Android setup must be completed before using split AOT deferred components.");
    }

    public void runBundleAndSnapshotFromLibrary(String s, String s1, String s2, AssetManager assetManager0, List list0, long v) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeRunBundleAndSnapshotFromLibrary(((long)this.nativeShellHolderId), s, s1, s2, assetManager0, list0, v);
    }

    public void scheduleFrame() {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeScheduleFrame(((long)this.nativeShellHolderId));
    }

    public void setAccessibilityDelegate(j j0) {
        this.ensureRunningOnMainThread();
        this.accessibilityDelegate = j0;
    }

    public void setAccessibilityFeatures(int v) {
        this.ensureRunningOnMainThread();
        if(this.isAttached()) {
            this.setAccessibilityFeaturesInNative(v);
        }
    }

    public void setAccessibilityFeaturesInNative(int v) {
        this.nativeSetAccessibilityFeatures(((long)this.nativeShellHolderId), v);
    }

    public void setAsyncWaitForVsyncDelegate(k k0) {
        FlutterJNI.asyncWaitForVsyncDelegate = k0;
    }

    public void setDeferredComponentManager(V0.a a0) {
        this.ensureRunningOnMainThread();
        if(a0 != null) {
            a0.a();
        }
    }

    public void setLocalizationPlugin(d1.a a0) {
        this.ensureRunningOnMainThread();
        this.localizationPlugin = a0;
    }

    public void setPlatformMessageHandler(U0.k k0) {
        this.ensureRunningOnMainThread();
        this.platformMessageHandler = k0;
    }

    public void setPlatformViewsController(i i0) {
        this.ensureRunningOnMainThread();
        this.platformViewsController = i0;
    }

    public void setPlatformViewsController2(h h0) {
        this.ensureRunningOnMainThread();
        this.platformViewsController2 = h0;
    }

    public void setRefreshRateFPS(float f) {
        FlutterJNI.refreshRateFPS = f;
        this.updateRefreshRate();
    }

    public void setSemanticsEnabled(boolean z) {
        this.ensureRunningOnMainThread();
        if(this.isAttached()) {
            this.setSemanticsEnabledInNative(z);
        }
    }

    public void setSemanticsEnabledInNative(boolean z) {
        this.nativeSetSemanticsEnabled(((long)this.nativeShellHolderId), z);
    }

    public void setViewportMetrics(float f, int v, int v1, int v2, int v3, int v4, int v5, int v6, int v7, int v8, int v9, int v10, int v11, int v12, int v13, int v14, int[] arr_v, int[] arr_v1, int[] arr_v2) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeSetViewportMetrics(((long)this.nativeShellHolderId), f, v, v1, v2, v3, v4, v5, v6, v7, v8, v9, v10, v11, v12, v13, v14, arr_v, arr_v1, arr_v2);
    }

    @SuppressLint({"NewApi"})
    public void showOverlaySurface2() {
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("platformViewsController must be set before attempting to destroy an overlay surface");
        }
        if(h0.l == null) {
            return;
        }
        SurfaceControl.Transaction surfaceControl$Transaction0 = B.g();
        B.C(surfaceControl$Transaction0, h0.l);
        surfaceControl$Transaction0.apply();
    }

    public FlutterJNI spawn(String s, String s1, String s2, List list0, long v) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        FlutterJNI flutterJNI0 = this.nativeSpawn(((long)this.nativeShellHolderId), s, s1, s2, list0, v);
        if(flutterJNI0.nativeShellHolderId == null || ((long)flutterJNI0.nativeShellHolderId) == 0L) {
            throw new IllegalStateException("Failed to spawn new JNI connected shell from existing shell.");
        }
        return flutterJNI0;
    }

    @SuppressLint({"NewApi"})
    public void swapTransactions() {
        h h0 = this.platformViewsController2;
        if(h0 == null) {
            throw new RuntimeException("");
        }
        synchronized(h0) {
            h0.j.clear();
            for(int v1 = 0; v1 < h0.i.size(); ++v1) {
                SurfaceControl.Transaction surfaceControl$Transaction0 = B.i(h0.i.get(v1));
                h0.j.add(surfaceControl$Transaction0);
            }
            h0.i.clear();
        }
    }

    public void unregisterTexture(long v) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeUnregisterTexture(((long)this.nativeShellHolderId), v);
    }

    private void updateCustomAccessibilityActions(ByteBuffer byteBuffer0, String[] arr_s) {
        this.ensureRunningOnMainThread();
        j j0 = this.accessibilityDelegate;
        if(j0 != null) {
            ((io.flutter.view.a)j0).getClass();
            byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
            io.flutter.view.k k0 = (io.flutter.view.k)((io.flutter.view.a)j0).a;
            k0.getClass();
            while(byteBuffer0.hasRemaining()) {
                io.flutter.view.e e0 = k0.a(byteBuffer0.getInt());
                e0.c = byteBuffer0.getInt();
                int v = byteBuffer0.getInt();
                String s = null;
                e0.d = v == -1 ? null : arr_s[v];
                int v1 = byteBuffer0.getInt();
                if(v1 != -1) {
                    s = arr_s[v1];
                }
                e0.e = s;
            }
        }
    }

    public void updateDisplayMetrics(int v, float f, float f1, float f2) {
        FlutterJNI.displayWidth = f;
        FlutterJNI.displayHeight = f1;
        FlutterJNI.displayDensity = f2;
        if(!FlutterJNI.loadLibraryCalled) {
            return;
        }
        this.nativeUpdateDisplayMetrics(((long)this.nativeShellHolderId));
    }

    public void updateJavaAssetManager(AssetManager assetManager0, String s) {
        this.ensureRunningOnMainThread();
        this.ensureAttachedToNative();
        this.nativeUpdateJavaAssetManager(((long)this.nativeShellHolderId), assetManager0, s);
    }

    public void updateRefreshRate() {
        if(!FlutterJNI.loadLibraryCalled) {
            return;
        }
        this.nativeUpdateRefreshRate(FlutterJNI.refreshRateFPS);
    }

    private void updateSemantics(ByteBuffer byteBuffer0, String[] arr_s, ByteBuffer[] arr_byteBuffer) {
        this.ensureRunningOnMainThread();
        j j0 = this.accessibilityDelegate;
        if(j0 != null) {
            ((io.flutter.view.a)j0).a(byteBuffer0, arr_s, arr_byteBuffer);
        }
    }
}

