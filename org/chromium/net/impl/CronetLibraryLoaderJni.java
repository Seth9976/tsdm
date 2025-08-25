package org.chromium.net.impl;

import J.N;
import m3.f;

class CronetLibraryLoaderJni implements Natives {
    public static final f TEST_HOOKS;
    private static Natives testInstance;

    static {
        CronetLibraryLoaderJni.TEST_HOOKS = new f() {
            public void setInstanceForTesting(Object object0) {
                this.setInstanceForTesting(((Natives)object0));
            }

            public void setInstanceForTesting(Natives cronetLibraryLoader$Natives0) {
                throw new RuntimeException("Tried to set a JNI mock when mocks aren\'t enabled!");
            }
        };
    }

    @Override  // org.chromium.net.impl.CronetLibraryLoader$Natives
    public void cronetInitOnInitThread() {
        N.MROCxiBo();
    }

    public static Natives get() {
        return new CronetLibraryLoaderJni();
    }

    @Override  // org.chromium.net.impl.CronetLibraryLoader$Natives
    public String getCronetVersion() {
        return N.M6xubM8G();
    }
}

