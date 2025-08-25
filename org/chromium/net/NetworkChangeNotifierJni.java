package org.chromium.net;

import J.N;
import m3.f;

class NetworkChangeNotifierJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        NetworkChangeNotifierJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives networkChangeNotifier$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    public static Natives get() {
        return new NetworkChangeNotifierJni();
    }

    @Override  // org.chromium.net.NetworkChangeNotifier$Natives
    public void notifyConnectionCostChanged(long v, NetworkChangeNotifier networkChangeNotifier0, int v1) {
        N.Mg0W7eRL(v, networkChangeNotifier0, v1);
    }

    @Override  // org.chromium.net.NetworkChangeNotifier$Natives
    public void notifyConnectionTypeChanged(long v, NetworkChangeNotifier networkChangeNotifier0, int v1, long v2) {
        N.MbPIImnU(v, networkChangeNotifier0, v1, v2);
    }

    @Override  // org.chromium.net.NetworkChangeNotifier$Natives
    public void notifyMaxBandwidthChanged(long v, NetworkChangeNotifier networkChangeNotifier0, int v1) {
        N.Mt26m31j(v, networkChangeNotifier0, v1);
    }

    @Override  // org.chromium.net.NetworkChangeNotifier$Natives
    public void notifyOfNetworkConnect(long v, NetworkChangeNotifier networkChangeNotifier0, long v1, int v2) {
        N.MBT1i5cd(v, networkChangeNotifier0, v1, v2);
    }

    @Override  // org.chromium.net.NetworkChangeNotifier$Natives
    public void notifyOfNetworkDisconnect(long v, NetworkChangeNotifier networkChangeNotifier0, long v1) {
        N.MDpuHJTB(v, networkChangeNotifier0, v1);
    }

    @Override  // org.chromium.net.NetworkChangeNotifier$Natives
    public void notifyOfNetworkSoonToDisconnect(long v, NetworkChangeNotifier networkChangeNotifier0, long v1) {
        N.MiJIMrTb(v, networkChangeNotifier0, v1);
    }

    @Override  // org.chromium.net.NetworkChangeNotifier$Natives
    public void notifyPurgeActiveNetworkList(long v, NetworkChangeNotifier networkChangeNotifier0, long[] arr_v) {
        N.MpF$179U(v, networkChangeNotifier0, arr_v);
    }
}

