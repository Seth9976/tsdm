package org.chromium.net;

import H.b;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.net.TransportInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build.VERSION;
import android.os.ParcelFileDescriptor;
import android.os.Process;
import android.security.NetworkSecurityPolicy;
import android.telephony.TelephonyManager;
import android.util.Log;
import java.io.FileDescriptor;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.Socket;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketImpl;
import java.net.URLConnection;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.List;
import org.chromium.base.annotations.CalledByNative;
import org.chromium.base.annotations.CalledByNativeUnchecked;
import s3.h;

class AndroidNetworkLibrary {
    public static class NetworkSecurityPolicyProxy {
        private static NetworkSecurityPolicyProxy sInstance;

        static {
            NetworkSecurityPolicyProxy.sInstance = new NetworkSecurityPolicyProxy();
        }

        public static NetworkSecurityPolicyProxy getInstance() {
            return NetworkSecurityPolicyProxy.sInstance;
        }

        public boolean isCleartextTrafficPermitted() {
            return Build.VERSION.SDK_INT >= 23 ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted() : true;
        }

        public boolean isCleartextTrafficPermitted(String s) {
            return Build.VERSION.SDK_INT >= 24 ? NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(s) : this.isCleartextTrafficPermitted();
        }

        public static void setInstanceForTesting(NetworkSecurityPolicyProxy androidNetworkLibrary$NetworkSecurityPolicyProxy0) {
            NetworkSecurityPolicyProxy.sInstance = androidNetworkLibrary$NetworkSecurityPolicyProxy0;
        }
    }

    static class SetFileDescriptor {
        private static final Method sFileDescriptorSetInt;

        static {
            try {
                SetFileDescriptor.sFileDescriptorSetInt = FileDescriptor.class.getMethod("setInt$", Integer.TYPE);
            }
            catch(NoSuchMethodException | SecurityException exception0) {
                throw new RuntimeException("Unable to get FileDescriptor.setInt$", exception0);
            }
        }

        public static FileDescriptor createWithFd(int v) {
            try {
                FileDescriptor fileDescriptor0 = new FileDescriptor();
                SetFileDescriptor.sFileDescriptorSetInt.invoke(fileDescriptor0, v);
                return fileDescriptor0;
            }
            catch(IllegalAccessException illegalAccessException0) {
                throw new RuntimeException("FileDescriptor.setInt$() failed", illegalAccessException0);
            }
            catch(InvocationTargetException invocationTargetException0) {
                throw new RuntimeException("FileDescriptor.setInt$() failed", invocationTargetException0);
            }
        }
    }

    static class SocketFd extends Socket {
        static class SocketImplFd extends SocketImpl {
            public SocketImplFd(FileDescriptor fileDescriptor0) {
                this.fd = fileDescriptor0;
            }

            @Override
            public void accept(SocketImpl socketImpl0) {
                throw new RuntimeException("accept not implemented");
            }

            @Override
            public int available() {
                throw new RuntimeException("accept not implemented");
            }

            @Override
            public void bind(InetAddress inetAddress0, int v) {
                throw new RuntimeException("accept not implemented");
            }

            @Override
            public void close() {
            }

            @Override
            public void connect(String s, int v) {
                throw new RuntimeException("connect not implemented");
            }

            @Override
            public void connect(InetAddress inetAddress0, int v) {
                throw new RuntimeException("connect not implemented");
            }

            @Override
            public void connect(SocketAddress socketAddress0, int v) {
                throw new RuntimeException("connect not implemented");
            }

            @Override
            public void create(boolean z) {
            }

            @Override
            public InputStream getInputStream() {
                throw new RuntimeException("getInputStream not implemented");
            }

            @Override
            public Object getOption(int v) {
                throw new RuntimeException("getOption not implemented");
            }

            @Override
            public OutputStream getOutputStream() {
                throw new RuntimeException("getOutputStream not implemented");
            }

            @Override
            public void listen(int v) {
                throw new RuntimeException("listen not implemented");
            }

            @Override
            public void sendUrgentData(int v) {
                throw new RuntimeException("sendUrgentData not implemented");
            }

            @Override
            public void setOption(int v, Object object0) {
                throw new RuntimeException("setOption not implemented");
            }
        }

        public SocketFd(FileDescriptor fileDescriptor0) {
            super(new SocketImplFd(fileDescriptor0));
        }
    }

    private static final String TAG = "AndroidNetworkLibrary";
    private static Boolean sHaveAccessNetworkState;
    private static Boolean sHaveAccessWifiState;

    @CalledByNativeUnchecked
    public static void addTestRootCertificate(byte[] arr_b) {
        X509Util.addTestRootCertificate(arr_b);
    }

    @CalledByNativeUnchecked
    public static void clearTestRootCertificates() {
        X509Util.clearTestRootCertificates();
    }

    @CalledByNative
    public static DnsStatus getCurrentDnsStatus() {
        return AndroidNetworkLibrary.getDnsStatus(null);
    }

    public static DnsStatus getDnsStatus(Network network0) {
        LinkProperties linkProperties0;
        if(!AndroidNetworkLibrary.haveAccessNetworkState()) {
            return null;
        }
        ConnectivityManager connectivityManager0 = (ConnectivityManager)h.g.getSystemService("connectivity");
        if(connectivityManager0 == null) {
            return null;
        }
        if(network0 == null) {
            network0 = connectivityManager0.getActiveNetwork();
        }
        if(network0 == null) {
            return null;
        }
        try {
            linkProperties0 = connectivityManager0.getLinkProperties(network0);
        }
        catch(RuntimeException unused_ex) {
            return null;
        }
        if(linkProperties0 == null) {
            return null;
        }
        List list0 = linkProperties0.getDnsServers();
        String s = linkProperties0.getDomains();
        return Build.VERSION.SDK_INT < 28 ? new DnsStatus(list0, false, "", s) : new DnsStatus(list0, linkProperties0.isPrivateDnsActive(), linkProperties0.getPrivateDnsServerName(), s);
    }

    @CalledByNative
    public static DnsStatus getDnsStatusForNetwork(long v) {
        try {
            return AndroidNetworkLibrary.getDnsStatus(Network.fromNetworkHandle(v));
        }
        catch(IllegalArgumentException unused_ex) {
            return null;
        }
    }

    @CalledByNative
    private static boolean getIsCaptivePortal() {
        if(Build.VERSION.SDK_INT < 23) {
            return false;
        }
        ConnectivityManager connectivityManager0 = (ConnectivityManager)h.g.getSystemService("connectivity");
        if(connectivityManager0 == null) {
            return false;
        }
        Network network0 = connectivityManager0.getActiveNetwork();
        if(network0 == null) {
            return false;
        }
        NetworkCapabilities networkCapabilities0 = connectivityManager0.getNetworkCapabilities(network0);
        return networkCapabilities0 != null && networkCapabilities0.hasCapability(17);
    }

    @CalledByNative
    private static boolean getIsRoaming() {
        NetworkInfo networkInfo0 = ((ConnectivityManager)h.g.getSystemService("connectivity")).getActiveNetworkInfo();
        return networkInfo0 == null ? false : networkInfo0.isRoaming();
    }

    @CalledByNative
    public static String getMimeTypeFromExtension(String s) {
        return URLConnection.guessContentTypeFromName(("foo." + s));
    }

    @CalledByNative
    private static String getNetworkOperator() {
        TelephonyManager telephonyManager0 = (TelephonyManager)h.g.getSystemService("phone");
        return telephonyManager0 == null ? "" : telephonyManager0.getNetworkOperator();
    }

    @CalledByNative
    public static byte[][] getUserAddedRoots() {
        return X509Util.getUserAddedRoots();
    }

    private static WifiInfo getWifiInfo() {
        if(AndroidNetworkLibrary.haveAccessWifiState()) {
            if(Build.VERSION.SDK_INT >= 0x1F) {
                ConnectivityManager connectivityManager0 = (ConnectivityManager)h.g.getSystemService("connectivity");
                Network[] arr_network = connectivityManager0.getAllNetworks();
                for(int v = 0; v < arr_network.length; ++v) {
                    NetworkCapabilities networkCapabilities0 = connectivityManager0.getNetworkCapabilities(arr_network[v]);
                    if(networkCapabilities0 != null && networkCapabilities0.hasTransport(1)) {
                        TransportInfo transportInfo0 = networkCapabilities0.getTransportInfo();
                        if(transportInfo0 != null && transportInfo0 instanceof WifiInfo) {
                            return (WifiInfo)transportInfo0;
                        }
                    }
                }
                return null;
            }
            return ((WifiManager)h.g.getSystemService("wifi")).getConnectionInfo();
        }
        Intent intent0 = h.C(h.g, null, new IntentFilter("android.net.wifi.STATE_CHANGE"));
        return intent0 == null ? null : ((WifiInfo)intent0.getParcelableExtra("wifiInfo"));
    }

    @CalledByNative
    public static String getWifiSSID() {
        WifiInfo wifiInfo0 = AndroidNetworkLibrary.getWifiInfo();
        if(wifiInfo0 != null) {
            String s = wifiInfo0.getSSID();
            return s == null || s.equals("<unknown ssid>") ? "" : s;
        }
        return "";
    }

    @CalledByNative
    public static int getWifiSignalLevel(int v) {
        Intent intent0;
        int v1;
        Context context0 = h.g;
        if(context0 == null) {
            return -1;
        }
        if(context0.getContentResolver() == null) {
            return -1;
        }
        if(AndroidNetworkLibrary.haveAccessWifiState()) {
            WifiInfo wifiInfo0 = AndroidNetworkLibrary.getWifiInfo();
            if(wifiInfo0 == null) {
                return -1;
            }
            v1 = wifiInfo0.getRssi();
        }
        else {
            try {
                intent0 = h.C(h.g, null, new IntentFilter("android.net.wifi.RSSI_CHANGED"));
            }
            catch(IllegalArgumentException unused_ex) {
                return -1;
            }
            if(intent0 == null) {
                return -1;
            }
            v1 = intent0.getIntExtra("newRssi", 0x80000000);
        }
        if(v1 == 0x80000000) {
            return -1;
        }
        int v2 = WifiManager.calculateSignalLevel(v1, v);
        return v2 < 0 || v2 >= v ? -1 : v2;
    }

    private static boolean haveAccessNetworkState() {
        int v2;
        if(AndroidNetworkLibrary.sHaveAccessNetworkState == null) {
            Context context0 = h.g;
            int v = Process.myPid();
            int v1 = Process.myUid();
            try {
                v2 = -1;
                v2 = context0.checkPermission("android.permission.ACCESS_NETWORK_STATE", v, v1);
            }
            catch(RuntimeException unused_ex) {
            }
            AndroidNetworkLibrary.sHaveAccessNetworkState = Boolean.valueOf(v2 == 0);
        }
        return AndroidNetworkLibrary.sHaveAccessNetworkState.booleanValue();
    }

    private static boolean haveAccessWifiState() {
        int v2;
        if(AndroidNetworkLibrary.sHaveAccessWifiState == null) {
            Context context0 = h.g;
            int v = Process.myPid();
            int v1 = Process.myUid();
            try {
                v2 = -1;
                v2 = context0.checkPermission("android.permission.ACCESS_WIFI_STATE", v, v1);
            }
            catch(RuntimeException unused_ex) {
            }
            AndroidNetworkLibrary.sHaveAccessWifiState = Boolean.valueOf(v2 == 0);
        }
        return AndroidNetworkLibrary.sHaveAccessWifiState.booleanValue();
    }

    @CalledByNative
    public static boolean haveOnlyLoopbackAddresses() {
        Enumeration enumeration0;
        try {
            enumeration0 = NetworkInterface.getNetworkInterfaces();
        }
        catch(Exception exception0) {
            Log.w("AndroidNetworkLibrary", "could not get network interfaces: " + exception0);
            return false;
        }
        if(enumeration0 == null) {
            return false;
        }
        while(enumeration0.hasMoreElements()) {
            NetworkInterface networkInterface0 = (NetworkInterface)enumeration0.nextElement();
            try {
                if(!networkInterface0.isUp() || networkInterface0.isLoopback()) {
                    continue;
                }
            }
            catch(SocketException unused_ex) {
                continue;
            }
            return false;
        }
        return true;
    }

    @CalledByNative
    private static boolean isCleartextPermitted(String s) {
        try {
            return NetworkSecurityPolicyProxy.getInstance().isCleartextTrafficPermitted(s);
        }
        catch(IllegalArgumentException unused_ex) {
            return NetworkSecurityPolicyProxy.getInstance().isCleartextTrafficPermitted();
        }
    }

    @CalledByNative
    private static boolean reportBadDefaultNetwork() {
        if(Build.VERSION.SDK_INT >= 23) {
            ConnectivityManager connectivityManager0 = (ConnectivityManager)h.g.getSystemService("connectivity");
            if(connectivityManager0 != null) {
                b.n(connectivityManager0);
                return true;
            }
        }
        return false;
    }

    @CalledByNative
    public static void setWifiEnabled(boolean z) {
        ((WifiManager)h.g.getSystemService("wifi")).setWifiEnabled(z);
    }

    @CalledByNative
    private static void tagSocket(int v, int v1, int v2) {
        ParcelFileDescriptor parcelFileDescriptor0;
        FileDescriptor fileDescriptor0;
        int v3 = TrafficStats.getThreadStatsTag();
        if(v2 != v3) {
            TrafficStats.setThreadStatsTag(v2);
        }
        if(v1 != -1) {
            ThreadStatsUid.set(v1);
        }
        if(Build.VERSION.SDK_INT < 23) {
            fileDescriptor0 = SetFileDescriptor.createWithFd(v);
            parcelFileDescriptor0 = null;
        }
        else {
            parcelFileDescriptor0 = ParcelFileDescriptor.adoptFd(v);
            fileDescriptor0 = parcelFileDescriptor0.getFileDescriptor();
        }
        SocketFd androidNetworkLibrary$SocketFd0 = new SocketFd(fileDescriptor0);
        TrafficStats.tagSocket(androidNetworkLibrary$SocketFd0);
        androidNetworkLibrary$SocketFd0.close();
        if(parcelFileDescriptor0 != null) {
            parcelFileDescriptor0.detachFd();
        }
        if(v2 != v3) {
            TrafficStats.setThreadStatsTag(v3);
        }
        if(v1 != -1) {
            ThreadStatsUid.clear();
        }
    }

    @CalledByNative
    public static AndroidCertVerifyResult verifyServerCertificates(byte[][] arr2_b, String s, String s1) {
        try {
            return X509Util.verifyServerCertificates(arr2_b, s, s1);
        }
        catch(KeyStoreException unused_ex) {
            return new AndroidCertVerifyResult(-1);
        }
        catch(NoSuchAlgorithmException unused_ex) {
            return new AndroidCertVerifyResult(-1);
        }
        catch(IllegalArgumentException unused_ex) {
            return new AndroidCertVerifyResult(-1);
        }
    }
}

