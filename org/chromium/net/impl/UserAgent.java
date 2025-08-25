package org.chromium.net.impl;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.os.Build;
import java.util.Locale;

public final class UserAgent {
    private static final int VERSION_CODE_UNINITIALIZED;
    private static final Object sLock;
    private static int sVersionCode;

    static {
        UserAgent.sLock = new Object();
    }

    private static void appendCronetVersion(StringBuilder stringBuilder0) {
        stringBuilder0.append(" Cronet/");
        stringBuilder0.append("113.0.5672.61");
    }

    public static String from(Context context0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("kzs.th000.tsdm_client");
        stringBuilder0.append('/');
        stringBuilder0.append(UserAgent.versionFromContext(context0));
        stringBuilder0.append(" (Linux; U; Android ");
        stringBuilder0.append(Build.VERSION.RELEASE);
        stringBuilder0.append("; ");
        stringBuilder0.append(Locale.getDefault().toString());
        String s = Build.MODEL;
        if(s.length() > 0) {
            stringBuilder0.append("; ");
            stringBuilder0.append(s);
        }
        String s1 = Build.ID;
        if(s1.length() > 0) {
            stringBuilder0.append("; Build/");
            stringBuilder0.append(s1);
        }
        stringBuilder0.append(";");
        UserAgent.appendCronetVersion(stringBuilder0);
        stringBuilder0.append(')');
        return stringBuilder0.toString();
    }

    public static String getQuicUserAgentIdFrom(Context context0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append("kzs.th000.tsdm_client");
        UserAgent.appendCronetVersion(stringBuilder0);
        return stringBuilder0.toString();
    }

    private static int versionFromContext(Context context0) {
        synchronized(UserAgent.sLock) {
            if(UserAgent.sVersionCode == 0) {
                PackageManager packageManager0 = context0.getPackageManager();
                try {
                    UserAgent.sVersionCode = packageManager0.getPackageInfo("kzs.th000.tsdm_client", 0).versionCode;
                }
                catch(PackageManager.NameNotFoundException unused_ex) {
                    throw new IllegalStateException("Cannot determine package version");
                }
            }
            return UserAgent.sVersionCode;
        }
    }
}

