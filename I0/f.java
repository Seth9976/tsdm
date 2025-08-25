package i0;

import S1.b;
import androidx.window.extensions.layout.WindowLayoutComponent;
import k0.c;
import k0.d;
import y1.a;
import z1.i;
import z1.k;

public final class f extends k implements a {
    public static final f j;

    static {
        f.j = new f(0);  // 初始化器: Lz1/k;-><init>(I)V
    }

    @Override  // y1.a
    public final Object d() {
        try {
            ClassLoader classLoader0 = h.class.getClassLoader();
            e e0 = classLoader0 == null ? null : new e(classLoader0, new b(classLoader0));
            if(e0 != null) {
                WindowLayoutComponent windowLayoutComponent0 = e0.a();
                if(windowLayoutComponent0 != null) {
                    i.d(classLoader0, "loader");
                    b b0 = new b(classLoader0);
                    int v = f0.e.a();
                    if(v >= 2) {
                        return new d(windowLayoutComponent0);
                    }
                    return v == 1 ? new c(windowLayoutComponent0, b0) : new k0.a();  // 初始化器: Ljava/lang/Object;-><init>()V
                }
            }
        }
        catch(Throwable unused_ex) {
        }
        return null;
    }
}

