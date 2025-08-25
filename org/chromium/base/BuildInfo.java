package org.chromium.base;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import m3.a;
import org.chromium.base.annotations.CalledByNative;
import s3.h;
import z1.i;

public class BuildInfo {
    public final String a;
    public final long b;
    public final String c;
    public final long d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final String j;
    public final String k;
    public final boolean l;
    public final boolean m;

    public BuildInfo() {
        boolean z1;
        PackageInfo packageInfo2;
        PackageInfo packageInfo1;
        Context context0 = h.g;
        PackageManager packageManager0 = context0.getPackageManager();
        PackageManager packageManager1 = h.g.getPackageManager();
        PackageInfo packageInfo0 = null;
        boolean z = false;
        try {
            packageInfo1 = null;
            packageInfo1 = packageManager1.getPackageInfo("kzs.th000.tsdm_client", 0);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        long v = Build.VERSION.SDK_INT < 28 ? ((long)packageInfo1.versionCode) : packageInfo1.getLongVersionCode();
        this.b = v;
        this.c = "kzs.th000.tsdm_client";
        this.d = v;
        String s = "";
        this.e = packageInfo1.versionName == null ? "" : packageInfo1.versionName.toString();
        context0.getApplicationInfo();
        CharSequence charSequence0 = packageManager0.getApplicationLabel(packageInfo1.applicationInfo);
        this.a = charSequence0 == null ? "" : charSequence0.toString();
        String s1 = packageManager0.getInstallerPackageName("kzs.th000.tsdm_client");
        if(s1 != null) {
            s = s1.toString();
        }
        this.f = s;
        PackageManager packageManager2 = h.g.getPackageManager();
        try {
            packageInfo2 = null;
            packageInfo2 = packageManager2.getPackageInfo("com.google.android.gms", 0);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        this.g = packageInfo2 == null ? "gms versionCode not available." : String.valueOf((Build.VERSION.SDK_INT < 28 ? ((long)packageInfo2.versionCode) : packageInfo2.getLongVersionCode()));
        PackageManager packageManager3 = h.g.getPackageManager();
        try {
            packageInfo0 = packageManager3.getPackageInfo("projekt.substratum", 0);
            z1 = true;
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
        this.j = String.valueOf(packageInfo0 != null);
        this.k = "Not Enabled";
        this.h = TextUtils.join(", ", Build.SUPPORTED_ABIS);
        this.i = "google/sunfish/sunfish:13/TQ2A.230405.003/9719927:user/release-keys";
        UiModeManager uiModeManager0 = (UiModeManager)context0.getSystemService("uimode");
        if(uiModeManager0 == null || uiModeManager0.getCurrentModeType() != 4) {
            z1 = false;
        }
        try {
            this.l = z1;
            z = packageManager0.hasSystemFeature("android.hardware.type.automotive");
        }
        catch(SecurityException securityException0) {
            Log.e("cr_BuildInfo", "Unable to query for Automotive system feature", securityException0);
        }
        this.m = z;
    }

    @CalledByNative
    public static String[] getAll() {
        String s13;
        BuildInfo buildInfo0 = a.a;
        buildInfo0.getClass();
        String s = Build.BRAND;
        String s1 = Build.DEVICE;
        String s2 = Build.ID;
        String s3 = Build.MANUFACTURER;
        String s4 = Build.MODEL;
        int v = Build.VERSION.SDK_INT;
        String s5 = Build.TYPE;
        String s6 = Build.BOARD;
        String s7 = String.valueOf(buildInfo0.b);
        String s8 = String.valueOf(buildInfo0.d);
        String s9 = "eng".equals(s5) || "userdebug".equals(s5) ? "1" : "0";
        String s10 = buildInfo0.l ? "1" : "0";
        String s11 = Build.VERSION.INCREMENTAL;
        String s12 = Build.HARDWARE;
        if(v >= 33) {
            s13 = "1";
        }
        else if(v >= 0x20) {
            i.d(Build.VERSION.CODENAME, "CODENAME");
            s13 = C.a.a("Tiramisu") ? "1" : "0";
        }
        else {
            s13 = "0";
        }
        String s14 = buildInfo0.m ? "1" : "0";
        String s15 = C.a.b() ? "1" : "0";
        return !C.a.b() || true ? new String[]{s, s1, s2, s3, s4, "33", s5, s6, "kzs.th000.tsdm_client", s7, buildInfo0.a, buildInfo0.c, s8, buildInfo0.e, buildInfo0.i, buildInfo0.g, buildInfo0.f, buildInfo0.h, "", buildInfo0.j, buildInfo0.k, "36", s9, s10, s11, s12, s13, s14, s15, "0", Build.VERSION.CODENAME} : new String[]{s, s1, s2, s3, s4, "33", s5, s6, "kzs.th000.tsdm_client", s7, buildInfo0.a, buildInfo0.c, s8, buildInfo0.e, buildInfo0.i, buildInfo0.g, buildInfo0.f, buildInfo0.h, "", buildInfo0.j, buildInfo0.k, "36", s9, s10, s11, s12, s13, s14, s15, "1", Build.VERSION.CODENAME};
    }
}

