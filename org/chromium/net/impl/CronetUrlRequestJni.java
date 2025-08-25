package org.chromium.net.impl;

import J.N;
import java.nio.ByteBuffer;
import m3.f;

class CronetUrlRequestJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        CronetUrlRequestJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives cronetUrlRequest$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    @Override  // org.chromium.net.impl.CronetUrlRequest$Natives
    public boolean addRequestHeader(long v, CronetUrlRequest cronetUrlRequest0, String s, String s1) {
        return N.MvHusd1J(v, cronetUrlRequest0, s, s1);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequest$Natives
    public long createRequestAdapter(CronetUrlRequest cronetUrlRequest0, long v, String s, int v1, boolean z, boolean z1, boolean z2, int v2, boolean z3, int v3, int v4, long v5) {
        return N.MuOIsMvf(cronetUrlRequest0, v, s, v1, z, z1, z2, v2, z3, v3, v4, v5);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequest$Natives
    public void destroy(long v, CronetUrlRequest cronetUrlRequest0, boolean z) {
        N.M4znfYdB(v, cronetUrlRequest0, z);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequest$Natives
    public void followDeferredRedirect(long v, CronetUrlRequest cronetUrlRequest0) {
        N.Mhp54Oqs(v, cronetUrlRequest0);
    }

    public static Natives get() {
        return new CronetUrlRequestJni();
    }

    @Override  // org.chromium.net.impl.CronetUrlRequest$Natives
    public void getStatus(long v, CronetUrlRequest cronetUrlRequest0, UrlRequestStatusListener versionSafeCallbacks$UrlRequestStatusListener0) {
        N.MgIIMpT9(v, cronetUrlRequest0, versionSafeCallbacks$UrlRequestStatusListener0);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequest$Natives
    public boolean readData(long v, CronetUrlRequest cronetUrlRequest0, ByteBuffer byteBuffer0, int v1, int v2) {
        return N.MfCxA8r3(v, cronetUrlRequest0, byteBuffer0, v1, v2);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequest$Natives
    public boolean setHttpMethod(long v, CronetUrlRequest cronetUrlRequest0, String s) {
        return N.M51RPBJe(v, cronetUrlRequest0, s);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequest$Natives
    public void start(long v, CronetUrlRequest cronetUrlRequest0) {
        N.MabZ5m6r(v, cronetUrlRequest0);
    }
}

