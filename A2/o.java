package a2;

import S1.c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import java.util.Map;
import n1.u;
import n1.y;
import t2.b;
import y1.a;
import z1.k;

public final class o extends k implements a {
    public final int j;
    public final p k;

    public o(p p0, int v) {
        this.j = v;
        this.k = p0;
        super(0);
    }

    @Override  // y1.a
    public final Object d() {
        String s1;
        switch(this.j) {
            case 0: {
                this.k.m.b();
                ((Z1.a)this.k.p.i).l.getClass();
                return y.t(new ArrayList());
            }
            case 1: {
                HashMap hashMap0 = new HashMap();
                for(Object object0: ((Map)b.a.J(this.k.q, p.u[0])).entrySet()) {
                    String s = (String)((Map.Entry)object0).getKey();
                    c c0 = (c)((Map.Entry)object0).getValue();
                    b b0 = b.d(s);
                    f2.b b1 = c0.b;
                    f2.a a0 = b1.a;
                    switch(a0.ordinal()) {
                        case 2: {
                            hashMap0.put(b0, b0);
                            continue;
                        }
                        case 5: {
                            s1 = a0 == f2.a.p ? b1.f : null;
                            if(s1 != null) {
                                break;
                            }
                            continue;
                        }
                        default: {
                            continue;
                        }
                    }
                    hashMap0.put(b0, b.d(s1));
                }
                return hashMap0;
            }
            default: {
                this.k.o.getClass();
                return new ArrayList(n1.o.u(u.i));
            }
        }
    }
}

