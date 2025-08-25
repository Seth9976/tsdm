package org.chromium.net;

import J.N;
import m3.f;

public class GURLUtilsJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        GURLUtilsJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives gURLUtils$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    public static Natives get() {
        return new GURLUtilsJni();
    }

    @Override  // org.chromium.net.GURLUtils$Natives
    public String getOrigin(String s) {
        return N.MpCt7siL(s);
    }
}

