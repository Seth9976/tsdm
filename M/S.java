package M;

import O2.p;
import Q.b;
import R2.e;
import j1.y;
import java.util.Set;
import m1.m;
import q1.d;
import r1.a;

public final class s implements e {
    public final int i;
    public final e j;

    public s(e e0, int v) {
        this.i = v;
        this.j = e0;
        super();
    }

    @Override  // R2.e
    public final Object a(Object object0, d d0) {
        r r0;
        y y0;
        if(this.i != 0) {
            if(d0 instanceof y) {
                y0 = (y)d0;
                int v = y0.m;
                if((v & 0x80000000) == 0) {
                    y0 = new y(this, d0);
                }
                else {
                    y0.m = v ^ 0x80000000;
                }
            }
            else {
                y0 = new y(this, d0);
            }
            Object object1 = y0.l;
            a a0 = a.i;
            switch(y0.m) {
                case 0: {
                    b.a.i0(object1);
                    Set set0 = ((b)object0).a().keySet();
                    y0.m = 1;
                    return this.j.a(set0, y0) != a0 ? m.a : a0;
                }
                case 1: {
                    b.a.i0(object1);
                    return m.a;
                }
                default: {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
            }
        }
        if(d0 instanceof r) {
            r0 = (r)d0;
            int v1 = r0.m;
            if((v1 & 0x80000000) == 0) {
                r0 = new r(this, d0);
            }
            else {
                r0.m = v1 ^ 0x80000000;
            }
        }
        else {
            r0 = new r(this, d0);
        }
        Object object2 = r0.l;
        a a1 = a.i;
        boolean z = true;
        switch(r0.m) {
            case 0: {
                b.a.i0(object2);
                if(((Y)object0) instanceof Q) {
                    throw ((Q)(((Y)object0))).b;
                }
                if(((Y)object0) instanceof c) {
                    r0.m = 1;
                    return this.j.a(((c)(((Y)object0))).b, r0) != a1 ? m.a : a1;
                }
                if(!(((Y)object0) instanceof O)) {
                    z = ((Y)object0) instanceof Z;
                }
                if(!z) {
                    throw new p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                }
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            case 1: {
                b.a.i0(object2);
                return m.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

