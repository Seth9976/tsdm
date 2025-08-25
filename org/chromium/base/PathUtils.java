package org.chromium.base;

import H.b;
import android.content.pm.ApplicationInfo;
import android.os.Build.VERSION;
import android.os.Environment;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import android.os.storage.StorageManager;
import android.provider.MediaStore.Files;
import android.provider.MediaStore;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import m3.g;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public abstract class PathUtils {
    static {
        new AtomicBoolean();
    }

    public static String[] a(List list0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            File file0 = (File)object0;
            if(file0 != null && !TextUtils.isEmpty(file0.getAbsolutePath())) {
                arrayList0.add(file0.getAbsolutePath());
            }
        }
        return (String[])arrayList0.toArray(new String[arrayList0.size()]);
    }

    @CalledByNative
    public static String[] getAllPrivateDownloadsDirectories() {
        List list0 = new ArrayList();
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskWrites();
        try {
            File[] arr_file = h.g.getExternalFilesDirs(Environment.DIRECTORY_DOWNLOADS);
            if(arr_file != null) {
                list0 = Arrays.asList(arr_file);
            }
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
        return PathUtils.a(list0);
    }

    @CalledByNative
    public static String getCacheDirectory() {
        throw null;
    }

    @CalledByNative
    public static String getDataDirectory() {
        throw null;
    }

    @CalledByNative
    public static String getDownloadsDirectory() {
        String s1;
        String s;
        StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskReads();
        try {
            if(Build.VERSION.SDK_INT >= 29) {
                String[] arr_s = PathUtils.getAllPrivateDownloadsDirectories();
                s = arr_s.length == 0 ? "" : arr_s[0];
                if(strictMode$ThreadPolicy0 != null) {
                    goto label_5;
                }
                return s;
            }
            s1 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
            goto label_16;
        }
        catch(Throwable throwable0) {
            goto label_10;
        }
    label_5:
        StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        return s;
        try {
            s1 = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS).getPath();
            goto label_16;
        label_10:
            if(strictMode$ThreadPolicy0 == null) {
                throw throwable0;
            }
        }
        catch(Throwable throwable0) {
            goto label_10;
        }
        try {
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        }
        catch(Throwable throwable1) {
            throwable0.addSuppressed(throwable1);
        }
        throw throwable0;
    label_16:
        if(strictMode$ThreadPolicy0 != null) {
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        }
        return s1;
    }

    @CalledByNative
    public static String[] getExternalDownloadVolumesNames() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: MediaStore.getExternalVolumeNames(h.g)) {
            String s = (String)object0;
            if(!TextUtils.isEmpty(s) && !s.contains("external_primary")) {
                File file0 = ((StorageManager)b.y(h.g)).getStorageVolume(MediaStore.Files.getContentUri(s)).getDirectory();
                File file1 = new File(file0, Environment.DIRECTORY_DOWNLOADS);
                if(!file1.isDirectory()) {
                    g.i("PathUtils", "Download dir missing: %s, parent dir:%s, isDirectory:%s", new Object[]{file1.getAbsolutePath(), file0.getAbsolutePath(), Boolean.valueOf(file0.isDirectory())});
                }
                arrayList0.add(file1);
            }
        }
        return PathUtils.a(arrayList0);
    }

    @CalledByNative
    public static String getExternalStorageDirectory() {
        return Environment.getExternalStorageDirectory().getAbsolutePath();
    }

    @CalledByNative
    public static String getNativeLibraryDirectory() {
        ApplicationInfo applicationInfo0 = h.g.getApplicationInfo();
        return (applicationInfo0.flags & 0x80) != 0 || (applicationInfo0.flags & 1) == 0 ? applicationInfo0.nativeLibraryDir : "/system/lib/";
    }

    @CalledByNative
    public static String getThumbnailCacheDirectory() {
        throw null;
    }
}

