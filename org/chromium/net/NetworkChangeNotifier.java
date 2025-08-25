package org.chromium.net;

import android.annotation.SuppressLint;
import java.util.ArrayList;
import java.util.Iterator;
import m3.h;
import m3.i;
import org.chromium.base.annotations.CalledByNative;

public class NetworkChangeNotifier {
    public interface ConnectionTypeObserver {
        void onConnectionTypeChanged(int arg1);
    }

    interface Natives {
        void notifyConnectionCostChanged(long arg1, NetworkChangeNotifier arg2, int arg3);

        void notifyConnectionTypeChanged(long arg1, NetworkChangeNotifier arg2, int arg3, long arg4);

        void notifyMaxBandwidthChanged(long arg1, NetworkChangeNotifier arg2, int arg3);

        void notifyOfNetworkConnect(long arg1, NetworkChangeNotifier arg2, long arg3, int arg4);

        void notifyOfNetworkDisconnect(long arg1, NetworkChangeNotifier arg2, long arg3);

        void notifyOfNetworkSoonToDisconnect(long arg1, NetworkChangeNotifier arg2, long arg3);

        void notifyPurgeActiveNetworkList(long arg1, NetworkChangeNotifier arg2, long[] arg3);
    }

    static final boolean $assertionsDisabled;
    private NetworkChangeNotifierAutoDetect mAutoDetector;
    private final i mConnectionTypeObservers;
    private int mCurrentConnectionCost;
    private int mCurrentConnectionType;
    private final ArrayList mNativeChangeNotifiers;
    @SuppressLint({"StaticFieldLeak"})
    private static NetworkChangeNotifier sInstance;

    public NetworkChangeNotifier() {
        this.mCurrentConnectionType = 0;
        this.mCurrentConnectionCost = 0;
        this.mNativeChangeNotifiers = new ArrayList();
        this.mConnectionTypeObservers = new i();
    }

    public static void addConnectionTypeObserver(ConnectionTypeObserver networkChangeNotifier$ConnectionTypeObserver0) {
        NetworkChangeNotifier.getInstance().addConnectionTypeObserverInternal(networkChangeNotifier$ConnectionTypeObserver0);
    }

    private void addConnectionTypeObserverInternal(ConnectionTypeObserver networkChangeNotifier$ConnectionTypeObserver0) {
        this.mConnectionTypeObservers.d(networkChangeNotifier$ConnectionTypeObserver0);
    }

    @CalledByNative
    public void addNativeObserver(long v) {
        this.mNativeChangeNotifiers.add(v);
    }

    private void destroyAutoDetector() {
        NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect0 = this.mAutoDetector;
        if(networkChangeNotifierAutoDetect0 != null) {
            networkChangeNotifierAutoDetect0.destroy();
            this.mAutoDetector = null;
        }
    }

    @CalledByNative
    public static void fakeConnectionCostChanged(int v) {
        NetworkChangeNotifier.setAutoDetectConnectivityState(false);
        NetworkChangeNotifier.getInstance().notifyObserversOfConnectionCostChange(v);
    }

    @CalledByNative
    public static void fakeConnectionSubtypeChanged(int v) {
        NetworkChangeNotifier.setAutoDetectConnectivityState(false);
        NetworkChangeNotifier.getInstance().notifyObserversOfConnectionSubtypeChange(v);
    }

    @CalledByNative
    public static void fakeDefaultNetwork(long v, int v1) {
        NetworkChangeNotifier.setAutoDetectConnectivityState(false);
        NetworkChangeNotifier.getInstance().notifyObserversOfConnectionTypeChange(v1, v);
    }

    @CalledByNative
    public static void fakeNetworkConnected(long v, int v1) {
        NetworkChangeNotifier.setAutoDetectConnectivityState(false);
        NetworkChangeNotifier.getInstance().notifyObserversOfNetworkConnect(v, v1);
    }

    @CalledByNative
    public static void fakeNetworkDisconnected(long v) {
        NetworkChangeNotifier.setAutoDetectConnectivityState(false);
        NetworkChangeNotifier.getInstance().notifyObserversOfNetworkDisconnect(v);
    }

    @CalledByNative
    public static void fakeNetworkSoonToBeDisconnected(long v) {
        NetworkChangeNotifier.setAutoDetectConnectivityState(false);
        NetworkChangeNotifier.getInstance().notifyObserversOfNetworkSoonToDisconnect(v);
    }

    @CalledByNative
    public static void fakePurgeActiveNetworkList(long[] arr_v) {
        NetworkChangeNotifier.setAutoDetectConnectivityState(false);
        NetworkChangeNotifier.getInstance().notifyObserversToPurgeActiveNetworkList(arr_v);
    }

    @CalledByNative
    public static void forceConnectivityState(boolean z) {
        NetworkChangeNotifier.setAutoDetectConnectivityState(false);
        NetworkChangeNotifier.getInstance().forceConnectivityStateInternal(z);
    }

    private void forceConnectivityStateInternal(boolean z) {
        int v = 0;
        if(this.mCurrentConnectionType != 6 != z) {
            if(!z) {
                v = 6;
            }
            this.updateCurrentConnectionType(v);
            this.notifyObserversOfConnectionSubtypeChange(!z);
        }
    }

    public static NetworkChangeNotifierAutoDetect getAutoDetectorForTest() {
        return NetworkChangeNotifier.getInstance().mAutoDetector;
    }

    @CalledByNative
    public int getCurrentConnectionCost() {
        return this.mCurrentConnectionCost;
    }

    @CalledByNative
    public int getCurrentConnectionSubtype() {
        return this.mAutoDetector == null ? 0 : this.mAutoDetector.getCurrentNetworkState().getConnectionSubtype();
    }

    @CalledByNative
    public int getCurrentConnectionType() {
        return this.mCurrentConnectionType;
    }

    @CalledByNative
    public long getCurrentDefaultNetId() {
        return this.mAutoDetector == null ? -1L : this.mAutoDetector.getDefaultNetId();
    }

    @CalledByNative
    public long[] getCurrentNetworksAndTypes() {
        return this.mAutoDetector == null ? new long[0] : this.mAutoDetector.getNetworksAndTypes();
    }

    public static NetworkChangeNotifier getInstance() {
        return NetworkChangeNotifier.sInstance;
    }

    @CalledByNative
    public static NetworkChangeNotifier init() {
        if(NetworkChangeNotifier.sInstance == null) {
            NetworkChangeNotifier.sInstance = new NetworkChangeNotifier();
        }
        return NetworkChangeNotifier.sInstance;
    }

    public static boolean isInitialized() {
        return NetworkChangeNotifier.sInstance != null;
    }

    public static boolean isOnline() {
        return NetworkChangeNotifier.getInstance().getCurrentConnectionType() != 6;
    }

    public void notifyObserversOfConnectionCostChange(int v) {
        for(Object object0: this.mNativeChangeNotifiers) {
            NetworkChangeNotifierJni.get().notifyConnectionCostChanged(((long)(((Long)object0))), this, v);
        }
    }

    public void notifyObserversOfConnectionSubtypeChange(int v) {
        for(Object object0: this.mNativeChangeNotifiers) {
            NetworkChangeNotifierJni.get().notifyMaxBandwidthChanged(((long)(((Long)object0))), this, v);
        }
    }

    private void notifyObserversOfConnectionTypeChange(int v, long v1) {
        for(Object object0: this.mNativeChangeNotifiers) {
            NetworkChangeNotifierJni.get().notifyConnectionTypeChanged(((long)(((Long)object0))), this, v, v1);
        }
        Iterator iterator1 = this.mConnectionTypeObservers.iterator();
        while(((h)iterator1).hasNext()) {
            ((ConnectionTypeObserver)((h)iterator1).next()).onConnectionTypeChanged(v);
        }
    }

    public void notifyObserversOfConnectionTypeChange(int v) {
        this.notifyObserversOfConnectionTypeChange(v, this.getCurrentDefaultNetId());
    }

    public void notifyObserversOfNetworkConnect(long v, int v1) {
        for(Object object0: this.mNativeChangeNotifiers) {
            NetworkChangeNotifierJni.get().notifyOfNetworkConnect(((long)(((Long)object0))), this, v, v1);
        }
    }

    public void notifyObserversOfNetworkDisconnect(long v) {
        for(Object object0: this.mNativeChangeNotifiers) {
            NetworkChangeNotifierJni.get().notifyOfNetworkDisconnect(((long)(((Long)object0))), this, v);
        }
    }

    public void notifyObserversOfNetworkSoonToDisconnect(long v) {
        for(Object object0: this.mNativeChangeNotifiers) {
            NetworkChangeNotifierJni.get().notifyOfNetworkSoonToDisconnect(((long)(((Long)object0))), this, v);
        }
    }

    public void notifyObserversToPurgeActiveNetworkList(long[] arr_v) {
        for(Object object0: this.mNativeChangeNotifiers) {
            NetworkChangeNotifierJni.get().notifyPurgeActiveNetworkList(((long)(((Long)object0))), this, arr_v);
        }
    }

    @CalledByNative
    public boolean registerNetworkCallbackFailed() {
        return this.mAutoDetector == null ? false : this.mAutoDetector.registerNetworkCallbackFailed();
    }

    public static void registerToReceiveNotificationsAlways() {
        NetworkChangeNotifier.getInstance().setAutoDetectConnectivityStateInternal(true, new RegistrationPolicyAlwaysRegister());
    }

    public static void removeConnectionTypeObserver(ConnectionTypeObserver networkChangeNotifier$ConnectionTypeObserver0) {
        NetworkChangeNotifier.getInstance().removeConnectionTypeObserverInternal(networkChangeNotifier$ConnectionTypeObserver0);
    }

    private void removeConnectionTypeObserverInternal(ConnectionTypeObserver networkChangeNotifier$ConnectionTypeObserver0) {
        this.mConnectionTypeObservers.k(networkChangeNotifier$ConnectionTypeObserver0);
    }

    @CalledByNative
    public void removeNativeObserver(long v) {
        this.mNativeChangeNotifiers.remove(Long.valueOf(v));
    }

    public static void resetInstanceForTests() {
        NetworkChangeNotifier.sInstance = new NetworkChangeNotifier();
    }

    public static void resetInstanceForTests(NetworkChangeNotifier networkChangeNotifier0) {
        NetworkChangeNotifier.sInstance = networkChangeNotifier0;
    }

    public static void setAutoDetectConnectivityState(RegistrationPolicy networkChangeNotifierAutoDetect$RegistrationPolicy0) {
        NetworkChangeNotifier.getInstance().setAutoDetectConnectivityStateInternal(true, networkChangeNotifierAutoDetect$RegistrationPolicy0);
    }

    @CalledByNative
    public static void setAutoDetectConnectivityState(boolean z) {
        NetworkChangeNotifier.getInstance().setAutoDetectConnectivityStateInternal(z, new RegistrationPolicyApplicationStatus());
    }

    private void setAutoDetectConnectivityStateInternal(boolean z, RegistrationPolicy networkChangeNotifierAutoDetect$RegistrationPolicy0) {
        if(z) {
            if(this.mAutoDetector == null) {
                NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect0 = new NetworkChangeNotifierAutoDetect(new Observer() {
                    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$Observer
                    public void onConnectionCostChanged(int v) {
                        NetworkChangeNotifier.this.notifyObserversOfConnectionCostChange(v);
                    }

                    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$Observer
                    public void onConnectionSubtypeChanged(int v) {
                        NetworkChangeNotifier.this.notifyObserversOfConnectionSubtypeChange(v);
                    }

                    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$Observer
                    public void onConnectionTypeChanged(int v) {
                        NetworkChangeNotifier.this.updateCurrentConnectionType(v);
                    }

                    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$Observer
                    public void onNetworkConnect(long v, int v1) {
                        NetworkChangeNotifier.this.notifyObserversOfNetworkConnect(v, v1);
                    }

                    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$Observer
                    public void onNetworkDisconnect(long v) {
                        NetworkChangeNotifier.this.notifyObserversOfNetworkDisconnect(v);
                    }

                    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$Observer
                    public void onNetworkSoonToDisconnect(long v) {
                        NetworkChangeNotifier.this.notifyObserversOfNetworkSoonToDisconnect(v);
                    }

                    @Override  // org.chromium.net.NetworkChangeNotifierAutoDetect$Observer
                    public void purgeActiveNetworkList(long[] arr_v) {
                        NetworkChangeNotifier.this.notifyObserversToPurgeActiveNetworkList(arr_v);
                    }
                }, networkChangeNotifierAutoDetect$RegistrationPolicy0);
                this.mAutoDetector = networkChangeNotifierAutoDetect0;
                NetworkState networkChangeNotifierAutoDetect$NetworkState0 = networkChangeNotifierAutoDetect0.getCurrentNetworkState();
                this.updateCurrentConnectionType(networkChangeNotifierAutoDetect$NetworkState0.getConnectionType());
                this.updateCurrentConnectionCost(networkChangeNotifierAutoDetect$NetworkState0.getConnectionCost());
                this.notifyObserversOfConnectionSubtypeChange(networkChangeNotifierAutoDetect$NetworkState0.getConnectionSubtype());
            }
            return;
        }
        this.destroyAutoDetector();
    }

    private void updateCurrentConnectionCost(int v) {
        this.mCurrentConnectionCost = v;
        this.notifyObserversOfConnectionCostChange(v);
    }

    private void updateCurrentConnectionType(int v) {
        this.mCurrentConnectionType = v;
        this.notifyObserversOfConnectionTypeChange(v);
    }
}

