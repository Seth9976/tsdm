package org.chromium.net.impl;

import android.content.Context;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import m3.g;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.net.NetworkChangeNotifier;
import s3.h;

public class CronetLibraryLoader {
    interface Natives {
        void cronetInitOnInitThread();

        String getCronetVersion();
    }

    static final boolean $assertionsDisabled;
    private static final String LIBRARY_NAME;
    private static final String TAG;
    private static final HandlerThread sInitThread;
    private static volatile boolean sInitThreadInitDone;
    private static volatile boolean sLibraryLoaded;
    private static final Object sLoadLock;
    private static final ConditionVariable sWaitForLibLoad;

    static {
        CronetLibraryLoader.sLoadLock = new Object();
        CronetLibraryLoader.LIBRARY_NAME = "cronet.113.0.5672.61";
        CronetLibraryLoader.TAG = "CronetLibraryLoader";
        CronetLibraryLoader.sInitThread = new HandlerThread("CronetInit");
        CronetLibraryLoader.sLibraryLoaded = false;
        CronetLibraryLoader.sWaitForLibLoad = new ConditionVariable();
    }

    public static void ensureInitialized(Context context0, CronetEngineBuilderImpl cronetEngineBuilderImpl0) {
        synchronized(CronetLibraryLoader.sLoadLock) {
            if(!CronetLibraryLoader.sInitThreadInitDone) {
                h.g = context0;
                HandlerThread handlerThread0 = CronetLibraryLoader.sInitThread;
                if(!handlerThread0.isAlive()) {
                    handlerThread0.start();
                }
                CronetLibraryLoader.postToInitThread(() -> {
                    if(CronetLibraryLoader.sInitThreadInitDone) {
                        return;
                    }
                    NetworkChangeNotifier.init();
                    NetworkChangeNotifier.registerToReceiveNotificationsAlways();
                    CronetLibraryLoader.sWaitForLibLoad.block();
                    CronetLibraryLoaderJni.get().cronetInitOnInitThread();
                    CronetLibraryLoader.sInitThreadInitDone = true;
                });
            }
            if(!CronetLibraryLoader.sLibraryLoaded) {
                if(cronetEngineBuilderImpl0.libraryLoader() == null) {
                    System.loadLibrary("cronet.113.0.5672.61");
                }
                else {
                    cronetEngineBuilderImpl0.libraryLoader().loadLibrary("cronet.113.0.5672.61");
                }
                if(!"113.0.5672.61".equals(CronetLibraryLoaderJni.get().getCronetVersion())) {
                    throw new RuntimeException("Expected Cronet version number 113.0.5672.61, actual version number " + CronetLibraryLoaderJni.get().getCronetVersion() + ".");
                }
                g.f("CronetLibraryLoader", "Cronet version: %s, arch: %s", "113.0.5672.61", "aarch64");
                CronetLibraryLoader.sLibraryLoaded = true;
                CronetLibraryLoader.sWaitForLibLoad.open();
            }
        }

        class org.chromium.net.impl.CronetLibraryLoader.1 implements Runnable {
            @Override
            public void run() {
                CronetLibraryLoader.ensureInitializedOnInitThread();
            }
        }

    }

    @CalledByNative
    private static void ensureInitializedFromNative() {
        synchronized(CronetLibraryLoader.sLoadLock) {
            CronetLibraryLoader.sLibraryLoaded = true;
            CronetLibraryLoader.sWaitForLibLoad.open();
        }
        CronetLibraryLoader.ensureInitialized(h.g, null);
    }

    // 检测为 Lambda 实现
    public static void ensureInitializedOnInitThread() [...]

    @CalledByNative
    private static String getDefaultUserAgent() {
        return UserAgent.from(h.g);
    }

    private static boolean onInitThread() {
        return CronetLibraryLoader.sInitThread.getLooper() == Looper.myLooper();
    }

    public static void postToInitThread(Runnable runnable0) {
        if(CronetLibraryLoader.onInitThread()) {
            runnable0.run();
            return;
        }
        new Handler(CronetLibraryLoader.sInitThread.getLooper()).post(runnable0);
    }

    @CalledByNative
    private static void setNetworkThreadPriorityOnNetworkThread(int v) {
        Process.setThreadPriority(v);
    }
}

