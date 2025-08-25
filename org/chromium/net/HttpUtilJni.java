package org.chromium.net;

import J.N;
import m3.f;

class HttpUtilJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        HttpUtilJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives httpUtil$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    public static Natives get() {
        return new HttpUtilJni();
    }

    @Override  // org.chromium.net.HttpUtil$Natives
    public boolean isAllowedHeader(String s, String s1) {
        return N.MorcXgQd(s, s1);
    }
}

