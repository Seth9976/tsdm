package d2;

import m1.m;
import y1.b;
import z1.i;
import z1.k;

public final class l extends k implements b {
    public final int j;
    public final String k;
    public final String l;

    public l(String s, int v, String s1) {
        this.j = v;
        this.k = s;
        this.l = s1;
        super(1);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        m m0 = m.a;
        String s = this.l;
        String s1 = this.k;
        switch(this.j) {
            case 0: {
                i.e(((p)object0), "$this$function");
                ((p)object0).a(s1, new f[]{d2.m.b});
                ((p)object0).a(s, new f[]{d2.m.b, d2.m.b, d2.m.a, d2.m.a});
                ((p)object0).b(s1, new f[]{d2.m.a});
                return m0;
            }
            case 1: {
                i.e(((p)object0), "$this$function");
                ((p)object0).a(s1, new f[]{d2.m.b});
                ((p)object0).a(s, new f[]{d2.m.b, d2.m.b, d2.m.b});
                ((p)object0).b(s1, new f[]{d2.m.b});
                return m0;
            }
            case 2: {
                i.e(((p)object0), "$this$function");
                ((p)object0).a(s1, new f[]{d2.m.b});
                ((p)object0).a(s, new f[]{d2.m.b, d2.m.b, d2.m.c, d2.m.a});
                ((p)object0).b(s1, new f[]{d2.m.a});
                return m0;
            }
            case 3: {
                i.e(((p)object0), "$this$function");
                ((p)object0).a(s1, new f[]{d2.m.b});
                ((p)object0).a(s1, new f[]{d2.m.c});
                ((p)object0).a(s, new f[]{d2.m.b, d2.m.c, d2.m.c, d2.m.a});
                ((p)object0).b(s1, new f[]{d2.m.a});
                return m0;
            }
            case 4: {
                i.e(((p)object0), "$this$function");
                ((p)object0).a(s1, new f[]{d2.m.c});
                ((p)object0).b(s, new f[]{d2.m.b, d2.m.c});
                return m0;
            }
            default: {
                i.e(((p)object0), "$this$function");
                ((p)object0).a(s1, new f[]{d2.m.a});
                ((p)object0).b(s, new f[]{d2.m.b, d2.m.c});
                return m0;
            }
        }
    }
}

