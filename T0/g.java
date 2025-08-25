package T0;

import I1.u;
import S0.d;
import U0.a;
import W0.e;
import io.flutter.plugin.platform.i;
import java.util.ArrayList;
import java.util.List;

public final class g {
    public final ArrayList a;

    public g(d d0, String[] arr_s) {
        this.a = new ArrayList();
        e e0 = (e)u.H().j;
        if(!e0.a) {
            e0.b(d0.getApplicationContext());
            e0.a(d0.getApplicationContext(), arr_s);
        }
    }

    public final c a(f f0) {
        c c0;
        d d0 = f0.a;
        a a0 = f0.b;
        String s = f0.c;
        List list0 = f0.d;
        i i0 = new i();
        boolean z = f0.e;
        boolean z1 = f0.f;
        if(a0 == null) {
            e e0 = (e)u.H().j;
            if(!e0.a) {
                throw new AssertionError("DartEntrypoints can only be created once a FlutterEngine is created.");
            }
            a0 = new a(e0.d.b, "main");
        }
        ArrayList arrayList0 = this.a;
        if(arrayList0.size() == 0) {
            c0 = new c(d0, null, i0, z, z1);
            if(s != null) {
                c0.i.a.a("setInitialRoute", s, null);
            }
            c0.c.a(a0, list0);
        }
        else {
            c c1 = (c)arrayList0.get(0);
            if(!c1.a.isAttached()) {
                throw new IllegalStateException("Spawn can only be called on a fully constructed FlutterEngine");
            }
            c0 = new c(d0, c1.a.spawn(a0.c, a0.b, s, list0, c.w), i0, z, z1);
        }
        arrayList0.add(c0);
        T0.e e1 = new T0.e(this, c0);
        c0.t.add(e1);
        return c0;
    }
}

