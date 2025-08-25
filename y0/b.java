package y0;

import com.dexterous.flutterlocalnotifications.h;
import java.lang.reflect.Array;
import java.util.ArrayList;
import v0.e;
import v0.s;

public final class b extends s {
    public final Class a;
    public final h b;
    public static final a c;

    static {
        b.c = new a();
    }

    public b(e e0, s s0, Class class0) {
        this.b = new h(e0, s0, class0);
        this.a = class0;
    }

    @Override  // v0.s
    public final Object b(D0.a a0) {
        if(a0.y() == 9) {
            a0.u();
            return null;
        }
        ArrayList arrayList0 = new ArrayList();
        a0.a();
        while(a0.l()) {
            arrayList0.add(((s)this.b.c).b(a0));
        }
        a0.f();
        int v = arrayList0.size();
        Class class0 = this.a;
        if(class0.isPrimitive()) {
            Object object0 = Array.newInstance(class0, v);
            for(int v1 = 0; v1 < v; ++v1) {
                Array.set(object0, v1, arrayList0.get(v1));
            }
            return object0;
        }
        return arrayList0.toArray(((Object[])Array.newInstance(class0, v)));
    }

    @Override  // v0.s
    public final void c(D0.b b0, Object object0) {
        if(object0 == null) {
            b0.j();
            return;
        }
        b0.b();
        int v = Array.getLength(object0);
        for(int v1 = 0; v1 < v; ++v1) {
            Object object1 = Array.get(object0, v1);
            this.b.c(b0, object1);
        }
        b0.f();
    }
}

