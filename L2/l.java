package L2;

import B2.a;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import n1.m;
import n1.u;
import z1.i;

public abstract class l {
    public static final j a;

    static {
        l.a = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void a(AbstractCollection abstractCollection0, Object object0) {
        if(object0 != null) {
            abstractCollection0.add(object0);
        }
    }

    public void b(Object object0) {
    }

    public abstract boolean c(Object arg1);

    public static final List d(ArrayList arrayList0) {
        i.e(arrayList0, "<this>");
        switch(arrayList0.size()) {
            case 0: {
                return u.i;
            }
            case 1: {
                return m.j(n1.l.E(arrayList0));
            }
            default: {
                arrayList0.trimToSize();
                return arrayList0;
            }
        }
    }

    public static Object e(List list0, b b0, l l0) {
        a a0 = new a(8);
        for(Object object0: list0) {
            l.f(object0, b0, a0, l0);
        }
        return l0.i();
    }

    public static void f(Object object0, b b0, a a0, l l0) {
        if(object0 == null) {
            throw new IllegalArgumentException("Argument for @NotNull parameter \'current\' of kotlin/reflect/jvm/internal/impl/utils/DFS.doDfs must not be null");
        }
        if(!((HashSet)a0.j).add(object0) || !l0.c(object0)) {
            return;
        }
        for(Object object1: b0.v(object0)) {
            l.f(object1, b0, a0, l0);
        }
        l0.b(object0);
    }

    public static Boolean g(List list0, b b0, y1.b b1) {
        return (Boolean)l.e(list0, b0, new L2.a(b1, ((Serializable)new boolean[1]), 0));
    }

    public static final boolean h(Throwable throwable0) {
        Class class0 = throwable0.getClass();
        do {
            if(i.a(class0.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
                return true;
            }
            class0 = class0.getSuperclass();
        }
        while(class0 != null);
        return false;
    }

    public abstract Object i();

    public static void j(Object object0) {
        if(object0 instanceof k) {
            throw ((k)object0).a;
        }
    }
}

