package org.chromium.net;

import J.N;
import m3.f;

class X509UtilJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        X509UtilJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives x509Util$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    public static Natives get() {
        return new X509UtilJni();
    }

    @Override  // org.chromium.net.X509Util$Natives
    public void notifyKeyChainChanged() {
        N.MGVAvp19();
    }
}

