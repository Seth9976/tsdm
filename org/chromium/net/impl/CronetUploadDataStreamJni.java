package org.chromium.net.impl;

import J.N;
import m3.f;

class CronetUploadDataStreamJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        CronetUploadDataStreamJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives cronetUploadDataStream$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    @Override  // org.chromium.net.impl.CronetUploadDataStream$Natives
    public long attachUploadDataToRequest(CronetUploadDataStream cronetUploadDataStream0, long v, long v1) {
        return N.MA4X1aZa(cronetUploadDataStream0, v, v1);
    }

    @Override  // org.chromium.net.impl.CronetUploadDataStream$Natives
    public long createAdapterForTesting(CronetUploadDataStream cronetUploadDataStream0) {
        return N.MnDEFloP_ForTesting(cronetUploadDataStream0);
    }

    @Override  // org.chromium.net.impl.CronetUploadDataStream$Natives
    public long createUploadDataStreamForTesting(CronetUploadDataStream cronetUploadDataStream0, long v, long v1) {
        return N.MymnNC4__ForTesting(cronetUploadDataStream0, v, v1);
    }

    @Override  // org.chromium.net.impl.CronetUploadDataStream$Natives
    public void destroy(long v) {
        N.MMW1G0N1(v);
    }

    public static Natives get() {
        return new CronetUploadDataStreamJni();
    }

    @Override  // org.chromium.net.impl.CronetUploadDataStream$Natives
    public void onReadSucceeded(long v, CronetUploadDataStream cronetUploadDataStream0, int v1, boolean z) {
        N.MpWH3VIr(v, cronetUploadDataStream0, v1, z);
    }

    @Override  // org.chromium.net.impl.CronetUploadDataStream$Natives
    public void onRewindSucceeded(long v, CronetUploadDataStream cronetUploadDataStream0) {
        N.MFpRjSMv(v, cronetUploadDataStream0);
    }
}

