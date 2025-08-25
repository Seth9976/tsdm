package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.ProxyInfo;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import d2.b;
import m3.g;
import org.chromium.base.TraceEvent;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.build.annotations.UsedByReflection;
import s3.h;

@UsedByReflection
public class ProxyChangeListener {
    public interface Delegate {
        void proxySettingsChanged();
    }

    interface Natives {
        void proxySettingsChanged(long arg1, ProxyChangeListener arg2);

        void proxySettingsChangedTo(long arg1, ProxyChangeListener arg2, String arg3, int arg4, String arg5, String[] arg6);
    }

    static class ProxyConfig {
        public static final ProxyConfig DIRECT;
        public final String[] mExclusionList;
        public final String mHost;
        public final String mPacUrl;
        public final int mPort;

        static {
            ProxyConfig.DIRECT = new ProxyConfig("", 0, "", new String[0]);
        }

        public ProxyConfig(String s, int v, String s1, String[] arr_s) {
            this.mHost = s;
            this.mPort = v;
            this.mPacUrl = s1;
            this.mExclusionList = arr_s;
        }

        private static ProxyConfig fromProxyInfo(ProxyInfo proxyInfo0) {
            String s = null;
            if(proxyInfo0 == null) {
                return null;
            }
            String s1 = proxyInfo0.getHost();
            Uri uri0 = proxyInfo0.getPacFileUrl();
            if(s1 == null) {
                s1 = "";
            }
            int v = proxyInfo0.getPort();
            if(!Uri.EMPTY.equals(uri0)) {
                s = uri0.toString();
            }
            return new ProxyConfig(s1, v, s, proxyInfo0.getExclusionList());
        }

        @Override
        public String toString() {
            StringBuilder stringBuilder0 = new StringBuilder("ProxyConfig [mHost=\"");
            stringBuilder0.append((this.mHost.equals("localhost") || this.mHost.isEmpty() ? this.mHost : "<redacted>"));
            stringBuilder0.append("\", mPort=");
            stringBuilder0.append(this.mPort);
            stringBuilder0.append(", mPacUrl=");
            return b.f(stringBuilder0, (this.mPacUrl == null ? "null" : "\"<redacted>\""), "]");
        }
    }

    @UsedByReflection
    class ProxyReceiver extends BroadcastReceiver {
        private ProxyReceiver() {
        }

        public ProxyReceiver(int v) {
        }

        private void lambda$onReceive$0(Intent intent0) {
            ProxyConfig proxyChangeListener$ProxyConfig0 = ProxyChangeListener.extractNewProxy(intent0);
            ProxyChangeListener.this.proxySettingsChanged(proxyChangeListener$ProxyConfig0);
        }

        @Override  // android.content.BroadcastReceiver
        @UsedByReflection
        public void onReceive(Context context0, Intent intent0) {
            if(intent0.getAction().equals("android.intent.action.PROXY_CHANGE")) {
                org.chromium.net.b b0 = new org.chromium.net.b(this, intent0, 0);
                ProxyChangeListener.this.runOnThread(b0);
            }
        }
    }

    static final boolean $assertionsDisabled = false;
    private static final String TAG = "ProxyChangeListener";
    private Delegate mDelegate;
    private final Handler mHandler;
    private final Looper mLooper;
    private long mNativePtr;
    private ProxyReceiver mProxyReceiver;
    private BroadcastReceiver mRealProxyReceiver;
    private static boolean sEnabled = true;

    private ProxyChangeListener() {
        Looper looper0 = Looper.myLooper();
        this.mLooper = looper0;
        this.mHandler = new Handler(looper0);
    }

    private void assertOnThread() {
    }

    @CalledByNative
    public static ProxyChangeListener create() {
        return new ProxyChangeListener();
    }

    private static ProxyConfig extractNewProxy(Intent intent0) {
        Bundle bundle0 = intent0.getExtras();
        return bundle0 == null ? null : ProxyConfig.fromProxyInfo(((ProxyInfo)bundle0.get("android.intent.extra.PROXY_INFO")));
    }

    @CalledByNative
    public static String getProperty(String s) {
        return System.getProperty(s);
    }

    private ProxyConfig getProxyConfig(Intent intent0) {
        ProxyConfig proxyChangeListener$ProxyConfig0 = ProxyConfig.fromProxyInfo(((ConnectivityManager)h.g.getSystemService("connectivity")).getDefaultProxy());
        if(proxyChangeListener$ProxyConfig0 == null) {
            return ProxyConfig.DIRECT;
        }
        if(Build.VERSION.SDK_INT >= 29 && proxyChangeListener$ProxyConfig0.mHost.equals("localhost") && proxyChangeListener$ProxyConfig0.mPort == -1) {
            ProxyConfig proxyChangeListener$ProxyConfig1 = ProxyChangeListener.extractNewProxy(intent0);
            g.f("ProxyChangeListener", "configFromConnectivityManager = %s, configFromIntent = %s", proxyChangeListener$ProxyConfig0, proxyChangeListener$ProxyConfig1);
            return proxyChangeListener$ProxyConfig1 == null ? null : new ProxyConfig(proxyChangeListener$ProxyConfig1.mHost, proxyChangeListener$ProxyConfig1.mPort, proxyChangeListener$ProxyConfig0.mPacUrl, proxyChangeListener$ProxyConfig0.mExclusionList);
        }
        return proxyChangeListener$ProxyConfig0;
    }

    private void lambda$updateProxyConfigFromConnectivityManager$0(Intent intent0) {
        this.proxySettingsChanged(this.getProxyConfig(intent0));
    }

    private boolean onThread() {
        Looper looper0 = Looper.myLooper();
        return this.mLooper == looper0;
    }

    private void proxySettingsChanged(ProxyConfig proxyChangeListener$ProxyConfig0) {
        if(ProxyChangeListener.sEnabled) {
            Delegate proxyChangeListener$Delegate0 = this.mDelegate;
            if(proxyChangeListener$Delegate0 != null) {
                proxyChangeListener$Delegate0.proxySettingsChanged();
            }
            if(this.mNativePtr != 0L) {
                if(proxyChangeListener$ProxyConfig0 != null) {
                    ProxyChangeListenerJni.get().proxySettingsChangedTo(this.mNativePtr, this, proxyChangeListener$ProxyConfig0.mHost, proxyChangeListener$ProxyConfig0.mPort, proxyChangeListener$ProxyConfig0.mPacUrl, proxyChangeListener$ProxyConfig0.mExclusionList);
                    return;
                }
                ProxyChangeListenerJni.get().proxySettingsChanged(this.mNativePtr, this);
            }
        }
    }

    private void registerBroadcastReceiver() {
        IntentFilter intentFilter0 = new IntentFilter();
        intentFilter0.addAction("android.intent.action.PROXY_CHANGE");
        boolean z = false;
        ProxyReceiver proxyChangeListener$ProxyReceiver0 = new ProxyReceiver(this, 0);
        this.mProxyReceiver = proxyChangeListener$ProxyReceiver0;
        int v = Build.VERSION.SDK_INT;
        if(v < 23) {
            h.C(h.g, proxyChangeListener$ProxyReceiver0, intentFilter0);
            return;
        }
        if(v >= 33) {
            z = Process.isSdkSandbox();
        }
        if(!z) {
            Context context0 = h.g;
            ProxyReceiver proxyChangeListener$ProxyReceiver1 = this.mProxyReceiver;
            IntentFilter intentFilter1 = new IntentFilter();
            if(v >= 26) {
                io.flutter.plugin.editing.h.b(context0, proxyChangeListener$ProxyReceiver1, intentFilter1, 4);
            }
            else {
                context0.registerReceiver(proxyChangeListener$ProxyReceiver1, intentFilter1, null, null);
            }
        }
        ProxyBroadcastReceiver proxyBroadcastReceiver0 = new ProxyBroadcastReceiver(this);
        this.mRealProxyReceiver = proxyBroadcastReceiver0;
        h.C(h.g, proxyBroadcastReceiver0, intentFilter0);
    }

    private void runOnThread(Runnable runnable0) {
        if(this.onThread()) {
            runnable0.run();
            return;
        }
        this.mHandler.post(runnable0);
    }

    public void setDelegateForTesting(Delegate proxyChangeListener$Delegate0) {
        this.mDelegate = proxyChangeListener$Delegate0;
    }

    public static void setEnabled(boolean z) {
        ProxyChangeListener.sEnabled = z;
    }

    @CalledByNative
    public void start(long v) {
        try(TraceEvent traceEvent0 = TraceEvent.a("ProxyChangeListener.start")) {
            this.mNativePtr = v;
            this.registerBroadcastReceiver();
        }
    }

    @CalledByNative
    public void stop() {
        this.mNativePtr = 0L;
        this.unregisterBroadcastReceiver();
    }

    private void unregisterBroadcastReceiver() {
        h.g.unregisterReceiver(this.mProxyReceiver);
        BroadcastReceiver broadcastReceiver0 = this.mRealProxyReceiver;
        if(broadcastReceiver0 != null) {
            h.g.unregisterReceiver(broadcastReceiver0);
        }
        this.mProxyReceiver = null;
        this.mRealProxyReceiver = null;
    }

    public void updateProxyConfigFromConnectivityManager(Intent intent0) {
        this.runOnThread(new org.chromium.net.b(this, intent0, 2));
    }
}

