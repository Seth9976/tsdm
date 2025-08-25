package org.chromium.net;

import android.net.ConnectivityManager.OnNetworkActiveListener;
import android.net.ConnectivityManager;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class NetworkActiveNotifier implements ConnectivityManager.OnNetworkActiveListener {
    interface Natives {
        void notifyOfDefaultNetworkActive(long arg1);
    }

    private boolean mAreNotificationsEnabled;
    private final ConnectivityManager mConnectivityManager;
    private final long mNativeNetworkActiveObserver;

    private NetworkActiveNotifier(long v) {
        this.mNativeNetworkActiveObserver = v;
        this.mConnectivityManager = (ConnectivityManager)h.g.getSystemService("connectivity");
    }

    @CalledByNative
    public static NetworkActiveNotifier build(long v) {
        return new NetworkActiveNotifier(v);
    }

    @CalledByNative
    public void disableNotifications() {
        this.mAreNotificationsEnabled = false;
        this.mConnectivityManager.removeDefaultNetworkActiveListener(this);
    }

    @CalledByNative
    public void enableNotifications() {
        this.mAreNotificationsEnabled = true;
        this.mConnectivityManager.addDefaultNetworkActiveListener(this);
    }

    @CalledByNative
    public void fakeDefaultNetworkActive() {
        if(this.mAreNotificationsEnabled) {
            this.onNetworkActive();
        }
    }

    @CalledByNative
    public boolean isDefaultNetworkActive() {
        return this.mConnectivityManager.isDefaultNetworkActive();
    }

    @Override  // android.net.ConnectivityManager$OnNetworkActiveListener
    public void onNetworkActive() {
        NetworkActiveNotifierJni.get().notifyOfDefaultNetworkActive(this.mNativeNetworkActiveObserver);
    }
}

