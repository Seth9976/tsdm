package org.chromium.base;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetFileDescriptor;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.Log;
import java.io.IOException;
import java.util.Arrays;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class ApkAssets {
    @CalledByNative
    public static long[] open(String s, String s1) {
        long[] arr_v;
        boolean z;
        String s2;
        AssetFileDescriptor assetFileDescriptor0;
        try {
            try {
                assetFileDescriptor0 = null;
                Context context0 = h.g;
                if(!TextUtils.isEmpty(s1)) {
                    if(Build.VERSION.SDK_INT >= 26) {
                        ApplicationInfo applicationInfo0 = h.g.getApplicationInfo();
                        String[] arr_s = applicationInfo0.splitNames;
                        if(arr_s == null) {
                            s2 = null;
                        }
                        else {
                            int v = Arrays.binarySearch(arr_s, s1);
                            s2 = v >= 0 ? applicationInfo0.splitSourceDirs[v] : null;
                        }
                        z = s2 == null ? false : true;
                    }
                    else {
                        z = false;
                    }
                    if(z) {
                        context0 = BundleUtils.a(context0, s1);
                    }
                }
                assetFileDescriptor0 = context0.getAssets().openNonAssetFd(s);
                arr_v = new long[]{((long)assetFileDescriptor0.getParcelFileDescriptor().detachFd()), assetFileDescriptor0.getStartOffset(), assetFileDescriptor0.getLength()};
                goto label_42;
            }
            catch(IOException iOException0) {
            }
            if(!iOException0.getMessage().equals("") && !iOException0.getMessage().equals(s)) {
                Log.e("ApkAssets", "Error while loading asset " + s + ": " + iOException0);
            }
        }
        catch(Throwable throwable0) {
            goto label_36;
        }
        if(assetFileDescriptor0 != null) {
            try {
                assetFileDescriptor0.close();
                return new long[]{-1L, -1L, -1L};
            }
            catch(IOException iOException1) {
                Log.e("ApkAssets", "Unable to close AssetFileDescriptor", iOException1);
            }
        }
        return new long[]{-1L, -1L, -1L};
    label_36:
        if(assetFileDescriptor0 != null) {
            try {
                assetFileDescriptor0.close();
            }
            catch(IOException iOException2) {
                Log.e("ApkAssets", "Unable to close AssetFileDescriptor", iOException2);
            }
        }
        throw throwable0;
        try {
        label_42:
            assetFileDescriptor0.close();
        }
        catch(IOException iOException3) {
            Log.e("ApkAssets", "Unable to close AssetFileDescriptor", iOException3);
        }
        return arr_v;
    }
}

