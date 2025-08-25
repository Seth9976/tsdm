package org.chromium.base;

import android.content.pm.ApplicationInfo;
import android.os.Build.VERSION;
import android.util.ArrayMap;
import java.util.Arrays;
import m3.g;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class JNIUtils {
    public static Boolean a;

    @CalledByNative
    public static ClassLoader getSplitClassLoader(String s) {
        ClassLoader classLoader0;
        boolean z;
        String s1;
        if(!s.isEmpty()) {
            if(Build.VERSION.SDK_INT >= 26) {
                ApplicationInfo applicationInfo0 = h.g.getApplicationInfo();
                String[] arr_s = applicationInfo0.splitNames;
                if(arr_s == null) {
                    s1 = null;
                }
                else {
                    int v = Arrays.binarySearch(arr_s, s);
                    s1 = v >= 0 ? applicationInfo0.splitSourceDirs[v] : null;
                }
                z = s1 == null ? false : true;
            }
            else {
                z = false;
            }
            g.f("JNIUtils", "Init JNI Classloader for %s. isInstalled=%b", s, Boolean.valueOf(z));
            if(z) {
                ArrayMap arrayMap0 = BundleUtils.b;
                synchronized(arrayMap0) {
                    classLoader0 = (ClassLoader)arrayMap0.get(s);
                }
                if(classLoader0 == null) {
                    BundleUtils.a(h.g, s);
                    return (ClassLoader)arrayMap0.get(s);
                }
                return classLoader0;
            }
        }
        return JNIUtils.class.getClassLoader();
    }

    @CalledByNative
    public static boolean isSelectiveJniRegistrationEnabled() {
        if(JNIUtils.a == null) {
            JNIUtils.a = Boolean.FALSE;
        }
        return JNIUtils.a.booleanValue();
    }
}

