package org.chromium.net.impl;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Bundle;

public final class CronetManifest {
    static final String TELEMETRY_OPT_IN_META_DATA_STR = "org.chromium.net.EnableCronetTelemetry";

    public static boolean isAppOptedInForTelemetry(Context context0, CronetSource cronetLogger$CronetSource0) {
        try {
            Bundle bundle0 = context0.getPackageManager().getApplicationInfo("kzs.th000.tsdm_client", 0x80).metaData;
            return bundle0 == null ? false : bundle0.getBoolean("org.chromium.net.EnableCronetTelemetry");
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return false;
        }
    }
}

