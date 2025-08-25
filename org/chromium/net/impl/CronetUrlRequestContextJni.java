package org.chromium.net.impl;

import J.N;
import m3.f;

class CronetUrlRequestContextJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        CronetUrlRequestContextJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives cronetUrlRequestContext$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void addPkp(long v, String s, byte[][] arr2_b, boolean z, long v1) {
        N.Muq3ic6p(v, s, arr2_b, z, v1);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void addQuicHint(long v, String s, int v1, int v2) {
        N.MyRIv1Ij(v, s, v1, v2);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void configureNetworkQualityEstimatorForTesting(long v, CronetUrlRequestContext cronetUrlRequestContext0, boolean z, boolean z1, boolean z2) {
        N.M6sIJDgy_ForTesting(v, cronetUrlRequestContext0, z, z1, z2);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public long createRequestContextAdapter(long v) {
        return N.M135Cu0D(v);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public long createRequestContextConfig(byte[] arr_b) {
        return N.MB3ntV7V(arr_b);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void destroy(long v, CronetUrlRequestContext cronetUrlRequestContext0) {
        N.MeBvNXm5(v, cronetUrlRequestContext0);
    }

    public static Natives get() {
        return new CronetUrlRequestContextJni();
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public boolean getEnableTelemetry(long v, CronetUrlRequestContext cronetUrlRequestContext0) {
        return N.MjAZnhE4(v, cronetUrlRequestContext0);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public byte[] getHistogramDeltas() {
        return N.M7CZ_Klr();
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void initRequestContextOnInitThread(long v, CronetUrlRequestContext cronetUrlRequestContext0) {
        N.M6Dz0nZ5(v, cronetUrlRequestContext0);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void provideRTTObservations(long v, CronetUrlRequestContext cronetUrlRequestContext0, boolean z) {
        N.MpnFLFF2(v, cronetUrlRequestContext0, z);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void provideThroughputObservations(long v, CronetUrlRequestContext cronetUrlRequestContext0, boolean z) {
        N.MnPUhNKP(v, cronetUrlRequestContext0, z);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public int setMinLogLevel(int v) {
        return N.MnO2u2DQ(v);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void startNetLogToDisk(long v, CronetUrlRequestContext cronetUrlRequestContext0, String s, boolean z, int v1) {
        N.MTULt02u(v, cronetUrlRequestContext0, s, z, v1);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public boolean startNetLogToFile(long v, CronetUrlRequestContext cronetUrlRequestContext0, String s, boolean z) {
        return N.MgwJQAH1(v, cronetUrlRequestContext0, s, z);
    }

    @Override  // org.chromium.net.impl.CronetUrlRequestContext$Natives
    public void stopNetLog(long v, CronetUrlRequestContext cronetUrlRequestContext0) {
        N.MKFm_qQ7(v, cronetUrlRequestContext0);
    }
}

