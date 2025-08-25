package org.chromium.net;

import J.N;
import m3.f;

class HttpNegotiateAuthenticatorJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        HttpNegotiateAuthenticatorJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives httpNegotiateAuthenticator$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    public static Natives get() {
        return new HttpNegotiateAuthenticatorJni();
    }

    @Override  // org.chromium.net.HttpNegotiateAuthenticator$Natives
    public void setResult(long v, HttpNegotiateAuthenticator httpNegotiateAuthenticator0, int v1, String s) {
        N.M0s8NeYn(v, httpNegotiateAuthenticator0, v1, s);
    }
}

