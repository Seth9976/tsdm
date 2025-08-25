package y0;

import D0.a;
import D0.b;
import com.dexterous.flutterlocalnotifications.h;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Map;
import v0.e;
import v0.i;
import v0.l;
import v0.s;
import x0.o;

public final class r extends s {
    public final h a;
    public final h b;
    public final o c;
    public final d d;

    public r(d d0, e e0, Type type0, s s0, Type type1, s s1, o o0) {
        this.d = d0;
        this.a = new h(e0, s0, type0);
        this.b = new h(e0, s1, type1);
        this.c = o0;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        int v = a0.y();
        if(v == 9) {
            a0.u();
            return null;
        }
        Map map0 = (Map)this.c.b();
        if(v == 1) {
            a0.a();
            while(a0.l()) {
                a0.a();
                Object object0 = ((s)this.a.c).b(a0);
                if(map0.put(object0, ((s)this.b.c).b(a0)) != null) {
                    throw new i("duplicate key: " + object0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                a0.f();
            }
            a0.f();
            return map0;
        }
        a0.b();
        while(a0.l()) {
            z2.d.j.getClass();
            if(a0 instanceof y0.o) {
                ((y0.o)a0).H(5);
                Object object1 = ((Iterator)((y0.o)a0).L()).next();
                ((y0.o)a0).N(((Map.Entry)object1).getValue());
                ((y0.o)a0).N(new l(((String)((Map.Entry)object1).getKey())));
            }
            else {
                switch((a0.o == 0 ? a0.e() : a0.o)) {
                    case 12: {
                        a0.o = 8;
                        break;
                    }
                    case 13: {
                        a0.o = 9;
                        break;
                    }
                    case 14: {
                        a0.o = 10;
                        break;
                    }
                    default: {
                        throw a0.G("a name");
                    }
                }
            }
            Object object2 = ((s)this.a.c).b(a0);
            if(map0.put(object2, ((s)this.b.c).b(a0)) != null) {
                throw new i("duplicate key: " + object2);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
            }
            if(false) {
                break;
            }
        }
        a0.g();
        return map0;
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        if(((Map)object0) == null) {
            b0.j();
            return;
        }
        this.d.getClass();
        h h0 = this.b;
        b0.c();
        for(Object object1: ((Map)object0).entrySet()) {
            b0.h(String.valueOf(((Map.Entry)object1).getKey()));
            h0.c(b0, ((Map.Entry)object1).getValue());
        }
        b0.g();
    }
}

