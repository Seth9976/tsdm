package j$.util;

import java.security.AccessController;

abstract class v0 {
    static final boolean a;

    static {
        v0.a = ((Boolean)AccessController.doPrivileged(new u0())).booleanValue();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    static void a(Class class0, String s) {
        throw new UnsupportedOperationException(class0 + " tripwire tripped but logging not supported: " + s);
    }
}

