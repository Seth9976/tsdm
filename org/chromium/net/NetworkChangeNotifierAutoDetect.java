package org.chromium.net;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager.NetworkCallback;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo.DetailedState;
import android.net.NetworkInfo;
import android.net.NetworkRequest.Builder;
import android.net.NetworkRequest;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.os.StrictMode.VmPolicy;
import android.os.StrictMode;
import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.TraceEvent;
import s3.h;

@SuppressLint({"NewApi"})
public class NetworkChangeNotifierAutoDetect extends BroadcastReceiver {
    class AndroidRDefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
        LinkProperties mLinkProperties;
        NetworkCapabilities mNetworkCapabilities;

        private AndroidRDefaultNetworkCallback() {
        }

        public AndroidRDefaultNetworkCallback(int v) {
        }

        private NetworkState getNetworkState(Network network0) {
            int v = -1;
            if(!this.mNetworkCapabilities.hasTransport(1) && !this.mNetworkCapabilities.hasTransport(5)) {
                if(this.mNetworkCapabilities.hasTransport(0)) {
                    NetworkInfo networkInfo0 = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getRawNetworkInfo(network0);
                    if(networkInfo0 != null) {
                        v = networkInfo0.getSubtype();
                    }
                    return new NetworkState(true, 0, v, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), this.mLinkProperties.isPrivateDnsActive(), this.mLinkProperties.getPrivateDnsServerName());
                }
                if(this.mNetworkCapabilities.hasTransport(3)) {
                    return new NetworkState(true, 9, -1, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), this.mLinkProperties.isPrivateDnsActive(), this.mLinkProperties.getPrivateDnsServerName());
                }
                if(this.mNetworkCapabilities.hasTransport(2)) {
                    return new NetworkState(true, 7, -1, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), this.mLinkProperties.isPrivateDnsActive(), this.mLinkProperties.getPrivateDnsServerName());
                }
                if(this.mNetworkCapabilities.hasTransport(4)) {
                    NetworkInfo networkInfo1 = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getNetworkInfo(network0);
                    return networkInfo1 == null ? new NetworkState(true, 17, -1, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), this.mLinkProperties.isPrivateDnsActive(), this.mLinkProperties.getPrivateDnsServerName()) : new NetworkState(true, networkInfo1.getType(), -1, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), this.mLinkProperties.isPrivateDnsActive(), this.mLinkProperties.getPrivateDnsServerName());
                }
                return new NetworkState(true, -1, -1, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), this.mLinkProperties.isPrivateDnsActive(), this.mLinkProperties.getPrivateDnsServerName());
            }
            return new NetworkState(true, 1, -1, !this.mNetworkCapabilities.hasCapability(11), String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), this.mLinkProperties.isPrivateDnsActive(), this.mLinkProperties.getPrivateDnsServerName());
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onAvailable(Network network0) {
            this.mLinkProperties = null;
            this.mNetworkCapabilities = null;
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onCapabilitiesChanged(Network network0, NetworkCapabilities networkCapabilities0) {
            this.mNetworkCapabilities = networkCapabilities0;
            if(NetworkChangeNotifierAutoDetect.this.mRegistered && this.mLinkProperties != null && this.mNetworkCapabilities != null) {
                NetworkState networkChangeNotifierAutoDetect$NetworkState0 = this.getNetworkState(network0);
                NetworkChangeNotifierAutoDetect.this.connectionTypeChangedTo(networkChangeNotifierAutoDetect$NetworkState0);
            }
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onLinkPropertiesChanged(Network network0, LinkProperties linkProperties0) {
            this.mLinkProperties = linkProperties0;
            if(NetworkChangeNotifierAutoDetect.this.mRegistered && this.mLinkProperties != null && this.mNetworkCapabilities != null) {
                NetworkState networkChangeNotifierAutoDetect$NetworkState0 = this.getNetworkState(network0);
                NetworkChangeNotifierAutoDetect.this.connectionTypeChangedTo(networkChangeNotifierAutoDetect$NetworkState0);
            }
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onLost(Network network0) {
            this.mLinkProperties = null;
            this.mNetworkCapabilities = null;
            if(NetworkChangeNotifierAutoDetect.this.mRegistered) {
                NetworkState networkChangeNotifierAutoDetect$NetworkState0 = new NetworkState(false, -1, -1, false, null, false, "");
                NetworkChangeNotifierAutoDetect.this.connectionTypeChangedTo(networkChangeNotifierAutoDetect$NetworkState0);
            }
        }
    }

    static class ConnectivityManagerDelegate {
        static final boolean $assertionsDisabled;
        private final ConnectivityManager mConnectivityManager;

        public ConnectivityManagerDelegate() {
            this.mConnectivityManager = null;
        }

        public ConnectivityManagerDelegate(Context context0) {
            this.mConnectivityManager = (ConnectivityManager)context0.getSystemService("connectivity");
        }

        public Network[] getAllNetworksUnfiltered() {
            Network[] arr_network = this.mConnectivityManager.getAllNetworks();
            return arr_network == null ? new Network[0] : arr_network;
        }

        public int getConnectionType(Network network0) {
            NetworkInfo networkInfo0 = this.getNetworkInfo(network0);
            return networkInfo0 == null || !networkInfo0.isConnected() ? 6 : NetworkChangeNotifierAutoDetect.convertToConnectionType(networkInfo0.getType(), networkInfo0.getSubtype());
        }

        public Network getDefaultNetwork() {
            Network network0;
            if(Build.VERSION.SDK_INT >= 23) {
                network0 = this.mConnectivityManager.getActiveNetwork();
                if(network0 != null) {
                    return network0;
                }
            }
            else {
                network0 = null;
            }
            NetworkInfo networkInfo0 = this.mConnectivityManager.getActiveNetworkInfo();
            if(networkInfo0 == null) {
                return null;
            }
            Network[] arr_network = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(this, null);
            for(int v = 0; v < arr_network.length; ++v) {
                Network network1 = arr_network[v];
                NetworkInfo networkInfo1 = this.getRawNetworkInfo(network1);
                if(networkInfo1 != null && (networkInfo1.getType() == networkInfo0.getType() || networkInfo1.getType() == 17)) {
                    if(network0 == null || Build.VERSION.SDK_INT < 29) {
                        network0 = network1;
                    }
                    else if(networkInfo1.getDetailedState() != NetworkInfo.DetailedState.CONNECTING) {
                        NetworkInfo networkInfo2 = this.getRawNetworkInfo(network0);
                        if(networkInfo2 != null) {
                            networkInfo2.getDetailedState();
                        }
                        network0 = network1;
                    }
                }
            }
            return network0;
        }

        public NetworkCapabilities getNetworkCapabilities(Network network0) {
            int v = 0;
            while(true) {
                try {
                    return this.mConnectivityManager.getNetworkCapabilities(network0);
                }
                catch(SecurityException unused_ex) {
                    ++v;
                }
            }
        }

        public NetworkInfo getNetworkInfo(Network network0) {
            NetworkInfo networkInfo0 = this.getRawNetworkInfo(network0);
            return networkInfo0 == null || networkInfo0.getType() != 17 ? networkInfo0 : this.mConnectivityManager.getActiveNetworkInfo();
        }

        public NetworkState getNetworkState(WifiManagerDelegate networkChangeNotifierAutoDetect$WifiManagerDelegate0) {
            NetworkInfo networkInfo0;
            Network network0;
            if(Build.VERSION.SDK_INT >= 23) {
                network0 = this.getDefaultNetwork();
                networkInfo0 = this.getNetworkInfo(network0);
            }
            else {
                networkInfo0 = this.mConnectivityManager.getActiveNetworkInfo();
                network0 = null;
            }
            NetworkInfo networkInfo1 = this.processActiveNetworkInfo(networkInfo0);
            if(networkInfo1 == null) {
                return new NetworkState(false, -1, -1, false, null, false, "");
            }
            if(network0 != null) {
                NetworkCapabilities networkCapabilities0 = this.getNetworkCapabilities(network0);
                boolean z = networkCapabilities0 != null && !networkCapabilities0.hasCapability(11);
                DnsStatus dnsStatus0 = AndroidNetworkLibrary.getDnsStatus(network0);
                return dnsStatus0 == null ? new NetworkState(true, networkInfo1.getType(), networkInfo1.getSubtype(), z, String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), false, "") : new NetworkState(true, networkInfo1.getType(), networkInfo1.getSubtype(), z, String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(network0)), dnsStatus0.getPrivateDnsActive(), dnsStatus0.getPrivateDnsServerName());
            }
            if(networkInfo1.getType() == 1) {
                return networkInfo1.getExtraInfo() == null || "".equals(networkInfo1.getExtraInfo()) ? new NetworkState(true, networkInfo1.getType(), networkInfo1.getSubtype(), false, networkChangeNotifierAutoDetect$WifiManagerDelegate0.getWifiSsid(), false, "") : new NetworkState(true, networkInfo1.getType(), networkInfo1.getSubtype(), false, networkInfo1.getExtraInfo(), false, "");
            }
            return new NetworkState(true, networkInfo1.getType(), networkInfo1.getSubtype(), false, null, false, "");
        }

        public NetworkInfo getRawNetworkInfo(Network network0) {
            try {
                return this.mConnectivityManager.getNetworkInfo(network0);
            }
            catch(NullPointerException unused_ex) {
                try {
                    return this.mConnectivityManager.getNetworkInfo(network0);
                }
                catch(NullPointerException unused_ex) {
                    return null;
                }
            }
        }

        private NetworkInfo processActiveNetworkInfo(NetworkInfo networkInfo0) {
            if(networkInfo0 == null) {
                return null;
            }
            if(!networkInfo0.isConnected()) {
                if(networkInfo0.getDetailedState() != NetworkInfo.DetailedState.BLOCKED) {
                    return null;
                }
                return ApplicationStatus.getStateForApplication() == 1 ? networkInfo0 : null;
            }
            return networkInfo0;
        }

        public void registerDefaultNetworkCallback(ConnectivityManager.NetworkCallback connectivityManager$NetworkCallback0, Handler handler0) {
            this.mConnectivityManager.registerDefaultNetworkCallback(connectivityManager$NetworkCallback0, handler0);
        }

        public void registerNetworkCallback(NetworkRequest networkRequest0, ConnectivityManager.NetworkCallback connectivityManager$NetworkCallback0, Handler handler0) {
            if(Build.VERSION.SDK_INT >= 26) {
                this.mConnectivityManager.registerNetworkCallback(networkRequest0, connectivityManager$NetworkCallback0, handler0);
                return;
            }
            this.mConnectivityManager.registerNetworkCallback(networkRequest0, connectivityManager$NetworkCallback0);
        }

        public void unregisterNetworkCallback(ConnectivityManager.NetworkCallback connectivityManager$NetworkCallback0) {
            this.mConnectivityManager.unregisterNetworkCallback(connectivityManager$NetworkCallback0);
        }

        public boolean vpnAccessible(Network network0) {
            StrictMode.VmPolicy strictMode$VmPolicy0;
            Socket socket0 = new Socket();
            try {
                strictMode$VmPolicy0 = StrictMode.getVmPolicy();
                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
            }
            catch(IOException unused_ex) {
                goto label_17;
            }
            catch(Throwable throwable0) {
                goto label_19;
            }
            try {
                network0.bindSocket(socket0);
                goto label_12;
            }
            catch(Throwable throwable1) {
                if(strictMode$VmPolicy0 != null) {
                    try {
                        StrictMode.setVmPolicy(strictMode$VmPolicy0);
                    }
                    catch(Throwable throwable2) {
                        try {
                            throwable1.addSuppressed(throwable2);
                            throw throwable1;
                        label_12:
                            if(strictMode$VmPolicy0 != null) {
                                StrictMode.setVmPolicy(strictMode$VmPolicy0);
                            }
                            goto label_21;
                        }
                        catch(IOException unused_ex) {
                            goto label_17;
                        }
                        catch(Throwable throwable0) {
                            goto label_19;
                        }
                    }
                }
                throw throwable1;
            }
            try {
            label_17:
                socket0.close();
            }
            catch(IOException unused_ex) {
            }
            return false;
            try {
            label_19:
                socket0.close();
            }
            catch(IOException unused_ex) {
            }
            throw throwable0;
            try {
            label_21:
                socket0.close();
            }
            catch(IOException unused_ex) {
            }
            return true;
        }
    }

    class DefaultNetworkCallback extends ConnectivityManager.NetworkCallback {
        private DefaultNetworkCallback() {
        }

        public DefaultNetworkCallback(int v) {
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onAvailable(Network network0) {
            if(NetworkChangeNotifierAutoDetect.this.mRegistered) {
                NetworkChangeNotifierAutoDetect.this.connectionTypeChanged();
            }
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onLinkPropertiesChanged(Network network0, LinkProperties linkProperties0) {
            this.onAvailable(null);
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onLost(Network network0) {
            this.onAvailable(null);
        }
    }

    class MyNetworkCallback extends ConnectivityManager.NetworkCallback {
        static final boolean $assertionsDisabled;
        private Network mVpnInPlace;

        private MyNetworkCallback() {
        }

        public MyNetworkCallback(int v) {
        }

        private boolean ignoreConnectedInaccessibleVpn(Network network0, NetworkCapabilities networkCapabilities0) {
            if(networkCapabilities0 == null) {
                networkCapabilities0 = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getNetworkCapabilities(network0);
            }
            return networkCapabilities0 == null || networkCapabilities0.hasTransport(4) && !NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.vpnAccessible(network0);
        }

        // 去混淆评级： 低(20)
        private boolean ignoreConnectedNetwork(Network network0, NetworkCapabilities networkCapabilities0) {
            return this.ignoreNetworkDueToVpn(network0) || this.ignoreConnectedInaccessibleVpn(network0, networkCapabilities0);
        }

        private boolean ignoreNetworkDueToVpn(Network network0) {
            return this.mVpnInPlace != null && !this.mVpnInPlace.equals(network0);
        }

        public void initializeVpnInPlace() {
            Network[] arr_network = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate, null);
            this.mVpnInPlace = null;
            if(arr_network.length == 1) {
                NetworkCapabilities networkCapabilities0 = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getNetworkCapabilities(arr_network[0]);
                if(networkCapabilities0 != null && networkCapabilities0.hasTransport(4)) {
                    this.mVpnInPlace = arr_network[0];
                }
            }
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onAvailable(Network network0) {
            boolean z;
            try(TraceEvent traceEvent0 = TraceEvent.a("NetworkChangeNotifierCallback::onAvailable")) {
                NetworkCapabilities networkCapabilities0 = NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getNetworkCapabilities(network0);
                if(!this.ignoreConnectedNetwork(network0, networkCapabilities0)) {
                    z = !networkCapabilities0.hasTransport(4) || this.mVpnInPlace != null && network0.equals(this.mVpnInPlace) ? false : true;
                    if(z) {
                        this.mVpnInPlace = network0;
                    }
                    org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.1 networkChangeNotifierAutoDetect$MyNetworkCallback$10 = new Runnable() {
                        @Override
                        public void run() {
                            NetworkChangeNotifierAutoDetect.this.mObserver.onNetworkConnect(NetworkChangeNotifierAutoDetect.networkToNetId(network0), NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getConnectionType(network0));
                            if(z) {
                                NetworkChangeNotifierAutoDetect.this.mObserver.onConnectionTypeChanged(NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getConnectionType(network0));
                                NetworkChangeNotifierAutoDetect.this.mObserver.purgeActiveNetworkList(new long[]{NetworkChangeNotifierAutoDetect.networkToNetId(network0)});
                            }
                        }
                    };
                    NetworkChangeNotifierAutoDetect.this.runOnThread(networkChangeNotifierAutoDetect$MyNetworkCallback$10);
                    return;
                }
            }
            if(traceEvent0 != null) {
            }
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onCapabilitiesChanged(Network network0, NetworkCapabilities networkCapabilities0) {
            try(TraceEvent traceEvent0 = TraceEvent.a("NetworkChangeNotifierCallback::onCapabilitiesChanged")) {
                if(!this.ignoreConnectedNetwork(network0, networkCapabilities0)) {
                    org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.2 networkChangeNotifierAutoDetect$MyNetworkCallback$20 = new Runnable() {
                        @Override
                        public void run() {
                            NetworkChangeNotifierAutoDetect.this.mObserver.onNetworkConnect(NetworkChangeNotifierAutoDetect.networkToNetId(network0), NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate.getConnectionType(network0));
                        }
                    };
                    NetworkChangeNotifierAutoDetect.this.runOnThread(networkChangeNotifierAutoDetect$MyNetworkCallback$20);
                    return;
                }
            }
            if(traceEvent0 != null) {
            }
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onLosing(Network network0, int v) {
            try(TraceEvent traceEvent0 = TraceEvent.a("NetworkChangeNotifierCallback::onLosing")) {
                if(!this.ignoreConnectedNetwork(network0, null)) {
                    org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.3 networkChangeNotifierAutoDetect$MyNetworkCallback$30 = new Runnable() {
                        @Override
                        public void run() {
                            NetworkChangeNotifierAutoDetect.this.mObserver.onNetworkSoonToDisconnect(NetworkChangeNotifierAutoDetect.networkToNetId(network0));
                        }
                    };
                    NetworkChangeNotifierAutoDetect.this.runOnThread(networkChangeNotifierAutoDetect$MyNetworkCallback$30);
                    return;
                }
            }
            if(traceEvent0 != null) {
            }
        }

        @Override  // android.net.ConnectivityManager$NetworkCallback
        public void onLost(Network network0) {
            try(TraceEvent traceEvent0 = TraceEvent.a("NetworkChangeNotifierCallback::onLost")) {
                if(!this.ignoreNetworkDueToVpn(network0)) {
                    org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.4 networkChangeNotifierAutoDetect$MyNetworkCallback$40 = new Runnable() {
                        @Override
                        public void run() {
                            long v = NetworkChangeNotifierAutoDetect.networkToNetId(network0);
                            NetworkChangeNotifierAutoDetect.this.mObserver.onNetworkDisconnect(v);
                        }
                    };
                    NetworkChangeNotifierAutoDetect.this.runOnThread(networkChangeNotifierAutoDetect$MyNetworkCallback$40);
                    if(this.mVpnInPlace != null) {
                        this.mVpnInPlace = null;
                        Network[] arr_network = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(NetworkChangeNotifierAutoDetect.this.mConnectivityManagerDelegate, network0);
                        for(int v = 0; true; ++v) {
                            if(v >= arr_network.length) {
                                break;
                            }
                            this.onAvailable(arr_network[v]);
                        }
                        org.chromium.net.NetworkChangeNotifierAutoDetect.MyNetworkCallback.5 networkChangeNotifierAutoDetect$MyNetworkCallback$50 = new Runnable() {
                            @Override
                            public void run() {
                                NetworkChangeNotifierAutoDetect.this.mObserver.onConnectionTypeChanged(NetworkChangeNotifierAutoDetect.this.getCurrentNetworkState().getConnectionType());
                            }
                        };
                        NetworkChangeNotifierAutoDetect.this.runOnThread(networkChangeNotifierAutoDetect$MyNetworkCallback$50);
                    }
                }
                else if(traceEvent0 != null) {
                }
            }
        }
    }

    static class NetworkConnectivityIntentFilter extends IntentFilter {
        public NetworkConnectivityIntentFilter() {
            this.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    public static class NetworkState {
        private final boolean mConnected;
        private final boolean mIsMetered;
        private final boolean mIsPrivateDnsActive;
        private final String mNetworkIdentifier;
        private final String mPrivateDnsServerName;
        private final int mSubtype;
        private final int mType;

        public NetworkState(boolean z, int v, int v1, boolean z1, String s, boolean z2, String s1) {
            this.mConnected = z;
            this.mType = v;
            this.mSubtype = v1;
            this.mIsMetered = z1;
            if(s == null) {
                s = "";
            }
            this.mNetworkIdentifier = s;
            this.mIsPrivateDnsActive = z2;
            if(s1 == null) {
                s1 = "";
            }
            this.mPrivateDnsServerName = s1;
        }

        // 去混淆评级： 低(20)
        public int getConnectionCost() {
            return this.isMetered() ? 2 : 1;
        }

        public int getConnectionSubtype() {
            if(!this.isConnected()) {
                return 1;
            }
            if(this.getNetworkType() != 0 && this.getNetworkType() != 4 && this.getNetworkType() != 5) {
                return 0;
            }
            switch(this.getNetworkSubType()) {
                case 1: {
                    return 7;
                }
                case 2: {
                    return 8;
                }
                case 3: {
                    return 9;
                }
                case 4: {
                    return 5;
                }
                case 5: {
                    return 10;
                }
                case 6: {
                    return 11;
                }
                case 7: {
                    return 6;
                }
                case 8: {
                    return 14;
                }
                case 9: {
                    return 15;
                }
                case 10: {
                    return 12;
                }
                case 11: {
                    return 4;
                }
                case 12: {
                    return 13;
                }
                case 13: {
                    return 18;
                }
                case 14: {
                    return 16;
                }
                case 15: {
                    return 17;
                }
                default: {
                    return 0;
                }
            }
        }

        public int getConnectionType() {
            return this.isConnected() ? NetworkChangeNotifierAutoDetect.convertToConnectionType(this.getNetworkType(), this.getNetworkSubType()) : 6;
        }

        public String getNetworkIdentifier() {
            return this.mNetworkIdentifier;
        }

        public int getNetworkSubType() {
            return this.mSubtype;
        }

        public int getNetworkType() {
            return this.mType;
        }

        public String getPrivateDnsServerName() {
            return this.mPrivateDnsServerName;
        }

        public boolean isConnected() {
            return this.mConnected;
        }

        public boolean isMetered() {
            return this.mIsMetered;
        }

        public boolean isPrivateDnsActive() {
            return this.mIsPrivateDnsActive;
        }
    }

    public interface Observer {
        void onConnectionCostChanged(int arg1);

        void onConnectionSubtypeChanged(int arg1);

        void onConnectionTypeChanged(int arg1);

        void onNetworkConnect(long arg1, int arg2);

        void onNetworkDisconnect(long arg1);

        void onNetworkSoonToDisconnect(long arg1);

        void purgeActiveNetworkList(long[] arg1);
    }

    public static abstract class RegistrationPolicy {
        static final boolean $assertionsDisabled;
        private NetworkChangeNotifierAutoDetect mNotifier;

        public abstract void destroy();

        public void init(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect0) {
            this.mNotifier = networkChangeNotifierAutoDetect0;
        }

        public final void register() {
            this.mNotifier.register();
        }

        public final void unregister() {
            this.mNotifier.unregister();
        }
    }

    static class WifiManagerDelegate {
        static final boolean $assertionsDisabled;
        private final Context mContext;
        private boolean mHasWifiPermission;
        private boolean mHasWifiPermissionComputed;
        private final Object mLock;
        private WifiManager mWifiManager;

        public WifiManagerDelegate() {
            this.mLock = new Object();
            this.mContext = null;
        }

        public WifiManagerDelegate(Context context0) {
            this.mLock = new Object();
            this.mContext = context0;
        }

        private WifiInfo getWifiInfoLocked() {
            try {
                return this.mWifiManager.getConnectionInfo();
            }
            catch(NullPointerException unused_ex) {
                try {
                    return this.mWifiManager.getConnectionInfo();
                }
                catch(NullPointerException unused_ex) {
                    return null;
                }
            }
        }

        public String getWifiSsid() {
            synchronized(this.mLock) {
                if(this.hasPermissionLocked()) {
                    WifiInfo wifiInfo0 = this.getWifiInfoLocked();
                    return wifiInfo0 != null ? wifiInfo0.getSSID() : "";
                }
            }
            return AndroidNetworkLibrary.getWifiSSID();
        }

        @SuppressLint({"WifiManagerPotentialLeak"})
        private boolean hasPermissionLocked() {
            if(this.mHasWifiPermissionComputed) {
                return this.mHasWifiPermission;
            }
            boolean z = this.mContext.getPackageManager().checkPermission("android.permission.ACCESS_WIFI_STATE", "kzs.th000.tsdm_client") == 0;
            this.mHasWifiPermission = z;
            this.mWifiManager = z ? ((WifiManager)this.mContext.getSystemService("wifi")) : null;
            this.mHasWifiPermissionComputed = true;
            return this.mHasWifiPermission;
        }
    }

    private static final String TAG = "NetworkChangeNotifierAutoDetect";
    private static final int UNKNOWN_LINK_SPEED = -1;
    private ConnectivityManagerDelegate mConnectivityManagerDelegate;
    private ConnectivityManager.NetworkCallback mDefaultNetworkCallback;
    private final Handler mHandler;
    private boolean mIgnoreNextBroadcast;
    private final NetworkConnectivityIntentFilter mIntentFilter;
    private final Looper mLooper;
    private MyNetworkCallback mNetworkCallback;
    private NetworkRequest mNetworkRequest;
    private NetworkState mNetworkState;
    private final Observer mObserver;
    private boolean mRegisterNetworkCallbackFailed;
    private boolean mRegistered;
    private final RegistrationPolicy mRegistrationPolicy;
    private boolean mShouldSignalObserver;
    private WifiManagerDelegate mWifiManagerDelegate;

    public NetworkChangeNotifierAutoDetect(Observer networkChangeNotifierAutoDetect$Observer0, RegistrationPolicy networkChangeNotifierAutoDetect$RegistrationPolicy0) {
        Looper looper0 = Looper.myLooper();
        this.mLooper = looper0;
        this.mHandler = new Handler(looper0);
        this.mObserver = networkChangeNotifierAutoDetect$Observer0;
        this.mConnectivityManagerDelegate = new ConnectivityManagerDelegate(h.g);
        int v = Build.VERSION.SDK_INT;
        if(v < 23) {
            this.mWifiManagerDelegate = new WifiManagerDelegate(h.g);
        }
        this.mNetworkCallback = new MyNetworkCallback(this, 0);
        this.mNetworkRequest = new NetworkRequest.Builder().addCapability(12).removeCapability(15).build();
        if(v >= 30) {
            this.mDefaultNetworkCallback = new AndroidRDefaultNetworkCallback(this, 0);
        }
        else {
            this.mDefaultNetworkCallback = v < 28 ? null : new DefaultNetworkCallback(this, 0);
        }
        this.mNetworkState = this.getCurrentNetworkState();
        this.mIntentFilter = new NetworkConnectivityIntentFilter();
        this.mIgnoreNextBroadcast = false;
        this.mShouldSignalObserver = false;
        this.mRegistrationPolicy = networkChangeNotifierAutoDetect$RegistrationPolicy0;
        networkChangeNotifierAutoDetect$RegistrationPolicy0.init(this);
        this.mShouldSignalObserver = true;
    }

    private void assertOnThread() {
    }

    private void connectionTypeChanged() {
        this.connectionTypeChangedTo(this.getCurrentNetworkState());
    }

    private void connectionTypeChangedTo(NetworkState networkChangeNotifierAutoDetect$NetworkState0) {
        if(networkChangeNotifierAutoDetect$NetworkState0.getConnectionType() != this.mNetworkState.getConnectionType() || !networkChangeNotifierAutoDetect$NetworkState0.getNetworkIdentifier().equals(this.mNetworkState.getNetworkIdentifier()) || networkChangeNotifierAutoDetect$NetworkState0.isPrivateDnsActive() != this.mNetworkState.isPrivateDnsActive() || !networkChangeNotifierAutoDetect$NetworkState0.getPrivateDnsServerName().equals(this.mNetworkState.getPrivateDnsServerName())) {
            int v = networkChangeNotifierAutoDetect$NetworkState0.getConnectionType();
            this.mObserver.onConnectionTypeChanged(v);
        }
        if(networkChangeNotifierAutoDetect$NetworkState0.getConnectionType() != this.mNetworkState.getConnectionType() || networkChangeNotifierAutoDetect$NetworkState0.getConnectionSubtype() != this.mNetworkState.getConnectionSubtype()) {
            int v1 = networkChangeNotifierAutoDetect$NetworkState0.getConnectionSubtype();
            this.mObserver.onConnectionSubtypeChanged(v1);
        }
        if(networkChangeNotifierAutoDetect$NetworkState0.getConnectionCost() != this.mNetworkState.getConnectionCost()) {
            int v2 = networkChangeNotifierAutoDetect$NetworkState0.getConnectionCost();
            this.mObserver.onConnectionCostChanged(v2);
        }
        this.mNetworkState = networkChangeNotifierAutoDetect$NetworkState0;
    }

    private static int convertToConnectionType(int v, int v1) {
        if(v != 0) {
            switch(v) {
                case 1: {
                    return 2;
                }
                case 4: 
                case 5: {
                    break;
                }
                case 6: {
                    return 5;
                }
                case 7: {
                    return 7;
                }
                case 9: {
                    return 1;
                }
                default: {
                    return 0;
                }
            }
        }
        if(v1 != 20) {
            switch(v1) {
                case 1: 
                case 2: 
                case 4: 
                case 7: 
                case 11: {
                    return 3;
                }
                case 13: {
                    return 5;
                }
                case 3: 
                case 5: 
                case 6: 
                case 8: 
                case 9: 
                case 10: 
                case 12: 
                case 14: 
                case 15: {
                    return 4;
                }
                default: {
                    return 0;
                }
            }
        }
        return 8;
    }

    public void destroy() {
        this.mRegistrationPolicy.destroy();
        this.unregister();
    }

    public static void f(NetworkChangeNotifierAutoDetect networkChangeNotifierAutoDetect0) {
        networkChangeNotifierAutoDetect0.mIgnoreNextBroadcast = false;
    }

    private static Network[] getAllNetworksFiltered(ConnectivityManagerDelegate networkChangeNotifierAutoDetect$ConnectivityManagerDelegate0, Network network0) {
        Network[] arr_network = networkChangeNotifierAutoDetect$ConnectivityManagerDelegate0.getAllNetworksUnfiltered();
        int v1 = 0;
        for(int v = 0; v < arr_network.length; ++v) {
            Network network1 = arr_network[v];
            if(!network1.equals(network0)) {
                NetworkCapabilities networkCapabilities0 = networkChangeNotifierAutoDetect$ConnectivityManagerDelegate0.getNetworkCapabilities(network1);
                if(networkCapabilities0 != null && networkCapabilities0.hasCapability(12)) {
                    if(!networkCapabilities0.hasTransport(4)) {
                        arr_network[v1] = network1;
                        ++v1;
                    }
                    else if(networkChangeNotifierAutoDetect$ConnectivityManagerDelegate0.vpnAccessible(network1)) {
                        return new Network[]{network1};
                    }
                }
            }
        }
        return (Network[])Arrays.copyOf(arr_network, v1);
    }

    public NetworkState getCurrentNetworkState() {
        return this.mConnectivityManagerDelegate.getNetworkState(this.mWifiManagerDelegate);
    }

    public long getDefaultNetId() {
        Network network0 = this.mConnectivityManagerDelegate.getDefaultNetwork();
        return network0 == null ? -1L : NetworkChangeNotifierAutoDetect.networkToNetId(network0);
    }

    public long[] getNetworksAndTypes() {
        Network[] arr_network = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(this.mConnectivityManagerDelegate, null);
        long[] arr_v = new long[arr_network.length * 2];
        int v1 = 0;
        for(int v = 0; v < arr_network.length; ++v) {
            Network network0 = arr_network[v];
            int v2 = v1 + 1;
            arr_v[v1] = NetworkChangeNotifierAutoDetect.networkToNetId(network0);
            v1 += 2;
            arr_v[v2] = (long)this.mConnectivityManagerDelegate.getConnectionType(network0);
        }
        return arr_v;
    }

    public RegistrationPolicy getRegistrationPolicy() {
        return this.mRegistrationPolicy;
    }

    public boolean isReceiverRegisteredForTesting() {
        return this.mRegistered;
    }

    private void lambda$runOnThread$0(Runnable runnable0) {
        if(this.mRegistered) {
            runnable0.run();
        }
    }

    public static long networkToNetId(Network network0) {
        return Build.VERSION.SDK_INT < 23 ? ((long)Integer.parseInt(network0.toString())) : network0.getNetworkHandle();
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        this.runOnThread(new Runnable() {
            @Override
            public void run() {
                if(NetworkChangeNotifierAutoDetect.this.mIgnoreNextBroadcast) {
                    NetworkChangeNotifierAutoDetect.f(NetworkChangeNotifierAutoDetect.this);
                    return;
                }
                NetworkChangeNotifierAutoDetect.this.connectionTypeChanged();
            }
        });
    }

    private boolean onThread() {
        Looper looper0 = Looper.myLooper();
        return this.mLooper == looper0;
    }

    public void register() {
        if(this.mRegistered) {
            this.connectionTypeChanged();
            return;
        }
        if(this.mShouldSignalObserver) {
            this.connectionTypeChanged();
        }
        ConnectivityManager.NetworkCallback connectivityManager$NetworkCallback0 = this.mDefaultNetworkCallback;
        if(connectivityManager$NetworkCallback0 != null) {
            try {
                this.mConnectivityManagerDelegate.registerDefaultNetworkCallback(connectivityManager$NetworkCallback0, this.mHandler);
            }
            catch(RuntimeException unused_ex) {
                this.mDefaultNetworkCallback = null;
            }
        }
        if(this.mDefaultNetworkCallback == null) {
            this.mIgnoreNextBroadcast = h.C(h.g, this, this.mIntentFilter) != null;
        }
        this.mRegistered = true;
        MyNetworkCallback networkChangeNotifierAutoDetect$MyNetworkCallback0 = this.mNetworkCallback;
        if(networkChangeNotifierAutoDetect$MyNetworkCallback0 != null) {
            networkChangeNotifierAutoDetect$MyNetworkCallback0.initializeVpnInPlace();
            try {
                this.mConnectivityManagerDelegate.registerNetworkCallback(this.mNetworkRequest, this.mNetworkCallback, this.mHandler);
            }
            catch(RuntimeException unused_ex) {
                this.mRegisterNetworkCallbackFailed = true;
                this.mNetworkCallback = null;
            }
            if(!this.mRegisterNetworkCallbackFailed && this.mShouldSignalObserver) {
                Network[] arr_network = NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(this.mConnectivityManagerDelegate, null);
                long[] arr_v = new long[arr_network.length];
                for(int v = 0; v < arr_network.length; ++v) {
                    arr_v[v] = NetworkChangeNotifierAutoDetect.networkToNetId(arr_network[v]);
                }
                this.mObserver.purgeActiveNetworkList(arr_v);
            }
        }
    }

    public boolean registerNetworkCallbackFailed() {
        return this.mRegisterNetworkCallbackFailed;
    }

    private void runOnThread(Runnable runnable0) {
        if(this.onThread()) {
            runnable0.run();
            return;
        }
        b b0 = new b(this, runnable0, 1);
        this.mHandler.post(b0);
    }

    public void setConnectivityManagerDelegateForTests(ConnectivityManagerDelegate networkChangeNotifierAutoDetect$ConnectivityManagerDelegate0) {
        this.mConnectivityManagerDelegate = networkChangeNotifierAutoDetect$ConnectivityManagerDelegate0;
    }

    public void setWifiManagerDelegateForTests(WifiManagerDelegate networkChangeNotifierAutoDetect$WifiManagerDelegate0) {
        this.mWifiManagerDelegate = networkChangeNotifierAutoDetect$WifiManagerDelegate0;
    }

    public void unregister() {
        if(!this.mRegistered) {
            return;
        }
        this.mRegistered = false;
        MyNetworkCallback networkChangeNotifierAutoDetect$MyNetworkCallback0 = this.mNetworkCallback;
        if(networkChangeNotifierAutoDetect$MyNetworkCallback0 != null) {
            this.mConnectivityManagerDelegate.unregisterNetworkCallback(networkChangeNotifierAutoDetect$MyNetworkCallback0);
        }
        ConnectivityManager.NetworkCallback connectivityManager$NetworkCallback0 = this.mDefaultNetworkCallback;
        if(connectivityManager$NetworkCallback0 != null) {
            this.mConnectivityManagerDelegate.unregisterNetworkCallback(connectivityManager$NetworkCallback0);
            return;
        }
        h.g.unregisterReceiver(this);
    }
}

