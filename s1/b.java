package S1;

import E1.c;
import N2.m;
import android.app.Activity;
import b.a;
import b1.e;
import f0.d;
import java.lang.reflect.Proxy;
import k2.f;
import s3.h;
import z1.i;

public final class b {
    public final ClassLoader a;

    public b(ClassLoader classLoader0) {
        this.a = classLoader0;
        super();
    }

    public d a(Object object0, c c0, Activity activity0, k0.b b0) {
        i.e(c0, "clazz");
        f0.c c1 = new f0.c(c0, b0);
        Class[] arr_class = {this.c()};
        Object object1 = Proxy.newProxyInstance(this.a, arr_class, c1);
        i.d(object1, "newProxyInstance(loader,…onsumerClass()), handler)");
        Class class0 = object0.getClass();
        Class class1 = this.c();
        class0.getMethod("addWindowLayoutInfoListener", Activity.class, class1).invoke(object0, activity0, object1);
        return new d(object0.getClass().getMethod("removeWindowLayoutInfoListener", this.c()), object0, object1);
    }

    public e b(l2.b b0, f f0) {
        i.e(b0, "classId");
        i.e(f0, "jvmMetadataVersion");
        String s = m.Z(b0.h().b(), '.', '$');
        if(!b0.g().d()) {
            s = b0.g() + '.' + s;
        }
        Class class0 = a.m0(s, this.a);
        if(class0 != null) {
            S1.c c0 = h.k(class0);
            return c0 == null ? null : new e(c0, 17);
        }
        return null;
    }

    public Class c() {
        Class class0 = this.a.loadClass("java.util.function.Consumer");
        i.d(class0, "loader.loadClass(\"java.util.function.Consumer\")");
        return class0;
    }
}

