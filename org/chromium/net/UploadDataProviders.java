package org.chromium.net;

import android.os.ParcelFileDescriptor;
import java.io.File;
import java.nio.ByteBuffer;

@Deprecated
public final class UploadDataProviders {
    public static UploadDataProvider create(ParcelFileDescriptor parcelFileDescriptor0) {
        return org.chromium.net.apihelpers.UploadDataProviders.create(parcelFileDescriptor0);
    }

    public static UploadDataProvider create(File file0) {
        return org.chromium.net.apihelpers.UploadDataProviders.create(file0);
    }

    public static UploadDataProvider create(ByteBuffer byteBuffer0) {
        return org.chromium.net.apihelpers.UploadDataProviders.create(byteBuffer0);
    }

    public static UploadDataProvider create(byte[] arr_b) {
        return org.chromium.net.apihelpers.UploadDataProviders.create(arr_b);
    }

    public static UploadDataProvider create(byte[] arr_b, int v, int v1) {
        return org.chromium.net.apihelpers.UploadDataProviders.create(arr_b, v, v1);
    }
}

