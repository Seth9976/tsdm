package G0;

import B2.a;
import F0.j;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.ListIterator;

public final class i implements h {
    public final int a;
    public final int b;
    public final Object c;
    public final Serializable d;
    public final Serializable e;
    public final Serializable f;
    public final Serializable g;

    public i(int v, int v1) {
        this.d = new LinkedList();
        this.e = new HashSet();
        this.f = new HashSet();
        this.g = new HashMap();
        this.c = "Sqflite";
        this.a = v;
        this.b = v1;
    }

    public i(Integer integer0, int v, Boolean boolean0, Integer integer1, int v1, Integer integer2, Boolean boolean1) {
        this.c = integer0;
        this.a = v;
        this.d = boolean0;
        this.e = integer1;
        this.b = v1;
        this.f = integer2;
        this.g = boolean1;
    }

    @Override  // G0.h
    public void a(e e0, Runnable runnable0) {
        f f0 = new f((e0 == null ? null : new a(e0, 4)), runnable0);
        synchronized(this) {
            ((LinkedList)this.d).add(f0);
            for(Object object0: new HashSet(((HashSet)this.e))) {
                this.d(((g)object0));
            }
        }
    }

    @Override  // G0.h
    public void b() {
        synchronized(this) {
            for(Object object0: ((HashSet)this.e)) {
                ((g)object0).a();
            }
            for(Object object1: ((HashSet)this.f)) {
                ((g)object1).a();
            }
        }
    }

    public f c(g g0) {
        synchronized(this) {
            ListIterator listIterator0 = ((LinkedList)this.d).listIterator();
            while(true) {
                g g1 = null;
                if(!listIterator0.hasNext()) {
                    break;
                }
                f f0 = (f)listIterator0.next();
                if(f0.a() != null) {
                    Integer integer0 = f0.a();
                    g1 = (g)((HashMap)this.g).get(integer0);
                }
                if(g1 == null || g1 == g0) {
                    listIterator0.remove();
                    return f0;
                }
            }
            return null;
        }
    }

    public void d(g g0) {
        synchronized(this) {
            f f0 = this.c(g0);
            if(f0 != null) {
                ((HashSet)this.f).add(g0);
                ((HashSet)this.e).remove(g0);
                if(f0.a() != null) {
                    Integer integer0 = f0.a();
                    ((HashMap)this.g).put(integer0, g0);
                }
                g0.d.post(new j(g0, f0, 1));
            }
        }
    }

    @Override  // G0.h
    public void start() {
        synchronized(this) {
            for(int v1 = 0; v1 < this.a; ++v1) {
                g g0 = new g(((String)this.c) + v1, this.b);
                g0.b(new j(this, g0, 2));
                ((HashSet)this.e).add(g0);
            }
        }
    }
}

