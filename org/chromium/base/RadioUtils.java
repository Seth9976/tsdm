package org.chromium.base;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build.VERSION;
import android.os.Process;
import android.telephony.SignalStrength;
import android.telephony.TelephonyManager;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class RadioUtils {
    public static Boolean a;
    public static Boolean b;

    @CalledByNative
    public static int getCellDataActivity() {
        try(TraceEvent traceEvent0 = TraceEvent.a("RadioUtils::getCellDataActivity")) {
            TelephonyManager telephonyManager0 = (TelephonyManager)h.g.getSystemService("phone");
            try {
                return telephonyManager0.getDataActivity();
            }
            catch(SecurityException unused_ex) {
                return -1;
            }
        }
    }

    @CalledByNative
    public static int getCellSignalLevel() {
        try(TraceEvent traceEvent0 = TraceEvent.a("RadioUtils::getCellSignalLevel")) {
            TelephonyManager telephonyManager0 = (TelephonyManager)h.g.getSystemService("phone");
            try {
                SignalStrength signalStrength0 = telephonyManager0.getSignalStrength();
                if(signalStrength0 != null) {
                    return signalStrength0.getLevel();
                }
            }
            catch(SecurityException unused_ex) {
            }
            return -1;
        }
    }

    @CalledByNative
    public static boolean isSupported() {
        int v3;
        int v = -1;
        if(Build.VERSION.SDK_INT >= 28) {
            if(RadioUtils.a == null) {
                Context context0 = h.g;
                int v1 = Process.myPid();
                int v2 = Process.myUid();
                try {
                    v3 = -1;
                    v3 = context0.checkPermission("android.permission.ACCESS_NETWORK_STATE", v1, v2);
                }
                catch(RuntimeException unused_ex) {
                }
                RadioUtils.a = Boolean.valueOf(v3 == 0);
            }
            if(RadioUtils.a.booleanValue()) {
                if(RadioUtils.b == null) {
                    Context context1 = h.g;
                    int v4 = Process.myPid();
                    int v5 = Process.myUid();
                    try {
                        v = context1.checkPermission("android.permission.ACCESS_WIFI_STATE", v4, v5);
                    }
                    catch(RuntimeException unused_ex) {
                    }
                    RadioUtils.b = Boolean.valueOf(v == 0);
                }
                return RadioUtils.b.booleanValue();
            }
        }
        return false;
    }

    @CalledByNative
    public static boolean isWifiConnected() {
        try(TraceEvent traceEvent0 = TraceEvent.a("RadioUtils::isWifiConnected")) {
            ConnectivityManager connectivityManager0 = (ConnectivityManager)h.g.getSystemService("connectivity");
            Network network0 = connectivityManager0.getActiveNetwork();
            if(network0 != null) {
                NetworkCapabilities networkCapabilities0 = connectivityManager0.getNetworkCapabilities(network0);
                return networkCapabilities0 != null ? networkCapabilities0.hasTransport(1) : false;
            }
        }
        return false;
    }
}

