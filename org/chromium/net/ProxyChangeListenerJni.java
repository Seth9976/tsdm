package org.chromium.net;

import J.N;
import m3.f;

class ProxyChangeListenerJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        ProxyChangeListenerJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives proxyChangeListener$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    public static Natives get() {
        return new ProxyChangeListenerJni();
    }

    @Override  // org.chromium.net.ProxyChangeListener$Natives
    public void proxySettingsChanged(long v, ProxyChangeListener proxyChangeListener0) {
        N.MCIk73GZ(v, proxyChangeListener0);
    }

    @Override  // org.chromium.net.ProxyChangeListener$Natives
    public void proxySettingsChangedTo(long v, ProxyChangeListener proxyChangeListener0, String s, int v1, String s1, String[] arr_s) {
        N.MyoFZt$2(v, proxyChangeListener0, s, v1, s1, arr_s);
    }
}

