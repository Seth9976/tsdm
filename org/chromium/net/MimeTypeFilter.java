package org.chromium.net;

import android.net.Uri;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileFilter;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public class MimeTypeFilter implements FileFilter {
    private boolean mAcceptAllMimeTypes;
    private boolean mAcceptDirectory;
    private HashSet mExtensions;
    private HashSet mMimeSupertypes;
    private MimeTypeMap mMimeTypeMap;
    private HashSet mMimeTypes;

    public MimeTypeFilter(List list0, boolean z) {
        this.mExtensions = new HashSet();
        this.mMimeTypes = new HashSet();
        this.mMimeSupertypes = new HashSet();
        for(Object object0: list0) {
            String s = ((String)object0).trim().toLowerCase(Locale.US);
            if(s.startsWith(".")) {
                this.mExtensions.add(s.substring(1));
            }
            else if(s.equals("*/*")) {
                this.mAcceptAllMimeTypes = true;
            }
            else if(s.endsWith("/*")) {
                this.mMimeSupertypes.add(s.substring(0, s.length() - 2));
            }
            else if(s.contains("/")) {
                this.mMimeTypes.add(s);
            }
        }
        this.mMimeTypeMap = MimeTypeMap.getSingleton();
        this.mAcceptDirectory = z;
    }

    public boolean accept(Uri uri0, String s) {
        if(uri0 != null) {
            String s1 = MimeTypeMap.getFileExtensionFromUrl(uri0.toString()).toLowerCase(Locale.US);
            if(this.mExtensions.contains(s1)) {
                return true;
            }
            if(s == null) {
                s = this.getMimeTypeFromExtension(s1);
            }
        }
        return s != null && (this.mAcceptAllMimeTypes || this.mMimeTypes.contains(s) || this.mMimeSupertypes.contains(MimeTypeFilter.getMimeSupertype(s)));
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean accept(File file0) {
        return file0.isDirectory() ? this.mAcceptDirectory : this.accept(Uri.fromFile(file0), null);
    }

    private static String getMimeSupertype(String s) {
        return s.split("/", 2)[0];
    }

    private String getMimeTypeFromExtension(String s) {
        String s1 = this.mMimeTypeMap.getMimeTypeFromExtension(s);
        return s1 == null ? null : s1.toLowerCase(Locale.US);
    }
}

