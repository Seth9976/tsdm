package org.chromium.net;

import J.N;
import m3.f;

class NetworkActiveNotifierJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        NetworkActiveNotifierJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives networkActiveNotifier$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    public static Natives get() {
        return new NetworkActiveNotifierJni();
    }

    @Override  // org.chromium.net.NetworkActiveNotifier$Natives
    public void notifyOfDefaultNetworkActive(long v) {
        N.MSZPA7qE(v);
    }
}

