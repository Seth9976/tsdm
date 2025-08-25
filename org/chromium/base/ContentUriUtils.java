package org.chromium.base;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.IOException;
import m3.g;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public abstract class ContentUriUtils {
    public static final Object a;

    static {
        ContentUriUtils.a = new Object();
    }

    public static AssetFileDescriptor a(String s) {
        ContentResolver contentResolver0 = h.g.getContentResolver();
        Uri uri0 = Uri.parse(s);
        try {
            if(ContentUriUtils.d(uri0)) {
                String[] arr_s = contentResolver0.getStreamTypes(uri0, "*/*");
                if(arr_s != null && arr_s.length > 0) {
                    AssetFileDescriptor assetFileDescriptor0 = contentResolver0.openTypedAssetFileDescriptor(uri0, arr_s[0], null);
                    if(assetFileDescriptor0 == null || assetFileDescriptor0.getStartOffset() == 0L) {
                        return assetFileDescriptor0;
                    }
                    try {
                        assetFileDescriptor0.close();
                    }
                    catch(IOException unused_ex) {
                    }
                    throw new SecurityException("Cannot open files with non-zero offset type.");
                }
            }
            else {
                ParcelFileDescriptor parcelFileDescriptor0 = contentResolver0.openFileDescriptor(uri0, "r");
                if(parcelFileDescriptor0 != null) {
                    return new AssetFileDescriptor(parcelFileDescriptor0, 0L, -1L);
                }
            }
        }
        catch(Exception exception0) {
            g.h("ContentUriUtils", "Cannot open content uri: %s", s, exception0);
        }
        return null;
    }

    public static String b(Context context0, Uri uri0) {
        if(uri0 != null) {
            ContentResolver contentResolver0 = context0.getContentResolver();
            try(Cursor cursor0 = contentResolver0.query(uri0, null, null, null, null)) {
                if(cursor0 != null && cursor0.getCount() >= 1) {
                    cursor0.moveToFirst();
                    int v = cursor0.getColumnIndex("_display_name");
                    if(v != -1) {
                        String s = cursor0.getString(v);
                        if(ContentUriUtils.c(cursor0)) {
                            String[] arr_s = contentResolver0.getStreamTypes(uri0, "*/*");
                            if(arr_s != null && arr_s.length > 0) {
                                String s1 = MimeTypeMap.getSingleton().getExtensionFromMimeType(arr_s[0]);
                                if(s1 != null) {
                                    return s + "." + s1;
                                }
                            }
                        }
                        return s;
                    }
                    return "";
                }
                return "";
            }
            catch(NullPointerException unused_ex) {
            }
        }
        return "";
    }

    public static boolean c(Cursor cursor0) {
        if(Build.VERSION.SDK_INT >= 24) {
            int v = cursor0.getColumnIndex("flags");
            return v > -1 && (cursor0.getLong(v) & 0x200L) != 0L;
        }
        return false;
    }

    @CalledByNative
    public static boolean contentUriExists(String s) {
        AssetFileDescriptor assetFileDescriptor0 = ContentUriUtils.a(s);
        if(assetFileDescriptor0 != null) {
            try {
                assetFileDescriptor0.close();
            }
            catch(IOException unused_ex) {
            }
        }
        return assetFileDescriptor0 != null;
    }

    public static boolean d(Uri uri0) {
        if(uri0 == null) {
            return false;
        }
        if(!DocumentsContract.isDocumentUri(h.g, uri0)) {
            return false;
        }
        ContentResolver contentResolver0 = h.g.getContentResolver();
        try(Cursor cursor0 = contentResolver0.query(uri0, null, null, null, null)) {
            if(cursor0 != null && cursor0.getCount() >= 1) {
                cursor0.moveToFirst();
                return ContentUriUtils.c(cursor0);
            }
        }
        catch(NullPointerException unused_ex) {
        }
        return false;
    }

    @CalledByNative
    public static boolean delete(String s) {
        Uri uri0 = Uri.parse(s);
        return h.g.getContentResolver().delete(uri0, null, null) > 0;
    }

    @CalledByNative
    public static String getContentUriFromFilePath(String s) {
        try {
            new File(s);
            __monitor_enter(ContentUriUtils.a);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            g.b("ContentUriUtils", "Cannot retrieve content uri from file: %s", s, illegalArgumentException0);
            return null;
        }
        __monitor_exit(ContentUriUtils.a);
        return null;
    }

    @CalledByNative
    public static String getMimeType(String s) {
        ContentResolver contentResolver0 = h.g.getContentResolver();
        Uri uri0 = Uri.parse(s);
        if(ContentUriUtils.d(uri0)) {
            String[] arr_s = contentResolver0.getStreamTypes(uri0, "*/*");
            return arr_s == null || arr_s.length <= 0 ? null : arr_s[0];
        }
        return contentResolver0.getType(uri0);
    }

    @CalledByNative
    public static String maybeGetDisplayName(String s) {
        Uri uri0 = Uri.parse(s);
        try {
            String s1 = ContentUriUtils.b(h.g, uri0);
            return TextUtils.isEmpty(s1) ? null : s1;
        }
        catch(Exception exception0) {
            g.h("ContentUriUtils", "Cannot open content uri: %s", s, exception0);
            return null;
        }
    }

    @CalledByNative
    public static int openContentUriForRead(String s) {
        AssetFileDescriptor assetFileDescriptor0 = ContentUriUtils.a(s);
        return assetFileDescriptor0 == null ? -1 : assetFileDescriptor0.getParcelFileDescriptor().detachFd();
    }
}

