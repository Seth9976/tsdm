package org.chromium.base;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import android.util.ArrayMap;
import dalvik.system.BaseDexClassLoader;
import j..util.DesugarCollections;
import java.lang.reflect.Field;
import java.util.Arrays;
import o3.b;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class BundleUtils {
    public static final Object a;
    public static final ArrayMap b;

    static {
        BundleUtils.a = new Object();
        BundleUtils.b = new ArrayMap();
        DesugarCollections.synchronizedMap(new ArrayMap());
    }

    public static Context a(Context context0, String s) {
        boolean z;
        Context context2;
        if(Build.VERSION.SDK_INT < 26) {
            return context0;
        }
        Context context1 = context0;
        try {
            while(context1 instanceof ContextWrapper) {
                if(!(context1 instanceof Application)) {
                    context1 = ((ContextWrapper)context1).getBaseContext();
                    continue;
                }
                StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskReads();
                try {
                    context2 = context0.createContextForSplit(s);
                }
                catch(Throwable throwable0) {
                    if(strictMode$ThreadPolicy0 != null) {
                        try {
                            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                        }
                        catch(Throwable throwable1) {
                            throwable0.addSuppressed(throwable1);
                        }
                    }
                    throw throwable0;
                }
                if(strictMode$ThreadPolicy0 != null) {
                    StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                }
                goto label_39;
            }
            synchronized(BundleUtils.a) {
                StrictMode.ThreadPolicy strictMode$ThreadPolicy1 = StrictMode.allowThreadDiskReads();
                try {
                    context2 = context0.createContextForSplit(s);
                }
                catch(Throwable throwable2) {
                    if(strictMode$ThreadPolicy1 != null) {
                        try {
                            StrictMode.setThreadPolicy(strictMode$ThreadPolicy1);
                        }
                        catch(Throwable throwable3) {
                            throwable2.addSuppressed(throwable3);
                        }
                    }
                    throw throwable2;
                }
                if(strictMode$ThreadPolicy1 != null) {
                    StrictMode.setThreadPolicy(strictMode$ThreadPolicy1);
                }
            }
        label_39:
            context2.getClassLoader().getParent();
            ArrayMap arrayMap0 = BundleUtils.b;
            synchronized(arrayMap0) {
                ClassLoader classLoader0 = (ClassLoader)arrayMap0.get(s);
                if(classLoader0 == null) {
                    arrayMap0.put(s, context2.getClassLoader());
                    z = false;
                    b.a.O("Android.IsolatedSplits.ClassLoaderReplaced." + s, z);
                    return context2;
                }
                else if(classLoader0.equals(context2.getClassLoader())) {
                    z = false;
                }
                else {
                    Context context3;
                    for(context3 = context2; context3 instanceof ContextWrapper; context3 = ((ContextWrapper)context3).getBaseContext()) {
                    }
                    try {
                        Field field0 = context3.getClass().getDeclaredField("mClassLoader");
                        z = true;
                        field0.setAccessible(true);
                        field0.set(context3, classLoader0);
                    }
                    catch(ReflectiveOperationException reflectiveOperationException0) {
                        throw new RuntimeException("Error setting ClassLoader.", reflectiveOperationException0);
                    }
                }
            }
            b.a.O("Android.IsolatedSplits.ClassLoaderReplaced." + s, z);
            return context2;
        }
        catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
            throw new RuntimeException(packageManager$NameNotFoundException0);
        }
    }

    public static String b(String s, String s1) {
        String s2;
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
            if(s2 != null) {
                try {
                    ApplicationInfo applicationInfo1 = h.g.getApplicationInfo();
                    return s2 + "!/lib/" + ((String)applicationInfo1.getClass().getField("primaryCpuAbi").get(applicationInfo1)) + "/" + System.mapLibraryName(s);
                }
                catch(ReflectiveOperationException reflectiveOperationException0) {
                    throw new RuntimeException(reflectiveOperationException0);
                }
            }
        }
        return null;
    }

    @CalledByNative
    public static String getNativeLibraryPath(String s, String s1) {
        String s3;
        String s2;
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskReads();
        try {
            s2 = ((BaseDexClassLoader)BundleUtils.class.getClassLoader()).findLibrary(s);
            if(s2 == null) {
                ClassLoader classLoader0 = h.g.getClassLoader();
                if(classLoader0 instanceof BaseDexClassLoader) {
                    s2 = ((BaseDexClassLoader)classLoader0).findLibrary(s);
                }
                if(s2 == null) {
                    s3 = BundleUtils.b(s, s1);
                    goto label_16;
                }
                goto label_19;
            }
            goto label_22;
        }
        catch(Throwable throwable0) {
            if(strictMode$ThreadPolicy0 != null) {
                try {
                    StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                }
                catch(Throwable throwable1) {
                    throwable0.addSuppressed(throwable1);
                }
            }
            throw throwable0;
        }
    label_16:
        if(strictMode$ThreadPolicy0 != null) {
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        }
        return s3;
    label_19:
        if(strictMode$ThreadPolicy0 != null) {
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        }
        return s2;
    label_22:
        if(strictMode$ThreadPolicy0 != null) {
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        }
        return s2;
    }

    @CalledByNative
    public static boolean isBundleForNative() {
        return false;
    }
}

