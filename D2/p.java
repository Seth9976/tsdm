package d2;

import K0.b;
import L0.a;
import M2.q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import m1.f;
import n1.o;
import n1.x;
import n1.y;
import t2.c;
import z1.i;

public final class p {
    public final String a;
    public final ArrayList b;
    public f c;

    public p(a a0, String s) {
        this.a = s;
        this.b = new ArrayList();
        this.c = new f("V", null);
    }

    public final void a(String s, d2.f[] arr_f) {
        s s1;
        i.e(s, "type");
        ArrayList arrayList0 = this.b;
        if(arr_f.length == 0) {
            s1 = null;
        }
        else {
            q q0 = new q(new b(arr_f, 2), 2);
            int v = y.n(o.u(q0));
            if(v < 16) {
                v = 16;
            }
            LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
            Iterator iterator0 = q0.iterator();
            while(((M2.b)iterator0).j.hasNext()) {
                x x0 = (x)((M2.b)iterator0).next();
                linkedHashMap0.put(x0.a, ((d2.f)x0.b));
            }
            s1 = new s(linkedHashMap0);
        }
        arrayList0.add(new f(s, s1));
    }

    public final void b(String s, d2.f[] arr_f) {
        i.e(s, "type");
        q q0 = new q(new b(arr_f, 2), 2);
        int v = y.n(o.u(q0));
        if(v < 16) {
            v = 16;
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
        Iterator iterator0 = q0.iterator();
        while(((M2.b)iterator0).j.hasNext()) {
            x x0 = (x)((M2.b)iterator0).next();
            linkedHashMap0.put(x0.a, ((d2.f)x0.b));
        }
        this.c = new f(s, new s(linkedHashMap0));
    }

    public final void c(c c0) {
        i.e(c0, "type");
        String s = c0.c();
        i.d(s, "type.desc");
        this.c = new f(s, null);
    }
}

