package s;

import Z.n;
import d2.q;
import java.util.Map.Entry;
import java.util.Set;
import n1.l;

public class i {
    public final int a;
    public final q b;
    public final n c;
    public int d;
    public int e;
    public int f;

    public i(int v) {
        this.a = v;
        if(v <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.b = new q(1);
        this.c = new n(23);
    }

    public final Object a(Object object0) {
        z1.i.e(object0, "key");
        synchronized(this.c) {
            this.b.getClass();
            Object object1 = this.b.a.get(object0);
            if(object1 != null) {
                ++this.e;
                return object1;
            }
            ++this.f;
            return null;
        }
    }

    public final Object b(Object object0, Object object1) {
        Object object2;
        z1.i.e(object0, "key");
        synchronized(this.c) {
            ++this.d;
            this.b.getClass();
            object2 = this.b.a.put(object0, object1);
            if(object2 != null) {
                --this.d;
            }
        }
        this.c(this.a);
        return object2;
    }

    public final void c(int v) {
        n n0;
        while(true) {
            n0 = this.c;
            synchronized(n0) {
                if(this.d < 0 || this.b.a.isEmpty() && this.d != 0) {
                    throw new IllegalStateException("LruCache.sizeOf() is reporting inconsistent results!");
                }
                if(this.d <= v || this.b.a.isEmpty()) {
                    break;
                }
                Set set0 = this.b.a.entrySet();
                z1.i.d(set0, "map.entries");
                Map.Entry map$Entry0 = (Map.Entry)l.F(set0);
                if(map$Entry0 == null) {
                    return;
                }
                Object object0 = map$Entry0.getKey();
                Object object1 = map$Entry0.getValue();
                this.b.getClass();
                z1.i.e(object0, "key");
                this.b.a.remove(object0);
                int v1 = this.d;
                z1.i.e(object1, "value");
                this.d = v1 - 1;
            }
        }
    }

    @Override
    public final String toString() {
        synchronized(this.c) {
            int v1 = this.f + this.e;
            int v2 = v1 == 0 ? 0 : this.e * 100 / v1;
            return "LruCache[maxSize=" + this.a + ",hits=" + this.e + ",misses=" + this.f + ",hitRate=" + v2 + "%]";
        }
    }
}

