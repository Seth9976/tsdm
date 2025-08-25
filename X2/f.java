package X2;

import Y2.c;
import z2.d;

public abstract class f {
    public static final i a;

    static {
        i i0;
        try {
            i0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        catch(ClassNotFoundException unused_ex) {
            i0 = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        f.a = i0;
        z1.i.d("/data/user/0/kzs.th000.tsdm_client/cache", "getProperty(\"java.io.tmpdir\")");
        d.b("/data/user/0/kzs.th000.tsdm_client/cache", false);
        ClassLoader classLoader0 = c.class.getClassLoader();
        z1.i.d(classLoader0, "ResourceFileSystem::class.java.classLoader");
        new c(classLoader0);
    }

    public final boolean a(l l0) {
        z1.i.e(l0, "path");
        return this.b(l0) != null;
    }

    public abstract e b(l arg1);
}

