package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.PackageInfoFlags;
import android.content.pm.PackageManager;

public abstract class h {
    public static PackageInfo a(PackageManager packageManager0, Context context0) {
        return packageManager0.getPackageInfo("kzs.th000.tsdm_client", PackageManager.PackageInfoFlags.of(0L));
    }
}

