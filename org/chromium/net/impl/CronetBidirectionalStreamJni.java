package org.chromium.net.impl;

import J.N;
import java.nio.ByteBuffer;
import m3.f;

class CronetBidirectionalStreamJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        CronetBidirectionalStreamJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives cronetBidirectionalStream$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    @Override  // org.chromium.net.impl.CronetBidirectionalStream$Natives
    public long createBidirectionalStream(CronetBidirectionalStream cronetBidirectionalStream0, long v, boolean z, boolean z1, int v1, boolean z2, int v2, long v3) {
        return N.MqTDYvZd(cronetBidirectionalStream0, v, z, z1, v1, z2, v2, v3);
    }

    @Override  // org.chromium.net.impl.CronetBidirectionalStream$Natives
    public void destroy(long v, CronetBidirectionalStream cronetBidirectionalStream0, boolean z) {
        N.MS2l1kNx(v, cronetBidirectionalStream0, z);
    }

    public static Natives get() {
        return new CronetBidirectionalStreamJni();
    }

    @Override  // org.chromium.net.impl.CronetBidirectionalStream$Natives
    public boolean readData(long v, CronetBidirectionalStream cronetBidirectionalStream0, ByteBuffer byteBuffer0, int v1, int v2) {
        return N.Md_rPmgC(v, cronetBidirectionalStream0, byteBuffer0, v1, v2);
    }

    @Override  // org.chromium.net.impl.CronetBidirectionalStream$Natives
    public void sendRequestHeaders(long v, CronetBidirectionalStream cronetBidirectionalStream0) {
        N.MGLIR7Sc(v, cronetBidirectionalStream0);
    }

    @Override  // org.chromium.net.impl.CronetBidirectionalStream$Natives
    public int start(long v, CronetBidirectionalStream cronetBidirectionalStream0, String s, int v1, String s1, String[] arr_s, boolean z) {
        return N.McDUim_I(v, cronetBidirectionalStream0, s, v1, s1, arr_s, z);
    }

    @Override  // org.chromium.net.impl.CronetBidirectionalStream$Natives
    public boolean writevData(long v, CronetBidirectionalStream cronetBidirectionalStream0, ByteBuffer[] arr_byteBuffer, int[] arr_v, int[] arr_v1, boolean z) {
        return N.MwJCBTMQ(v, cronetBidirectionalStream0, arr_byteBuffer, arr_v, arr_v1, z);
    }
}

