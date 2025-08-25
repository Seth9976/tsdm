package q1;

import java.io.Serializable;

public final class c implements Serializable, i {
    public final i i;
    public final g j;

    public c(i i0, g g0) {
        z1.i.e(i0, "left");
        z1.i.e(g0, "element");
        super();
        this.i = i0;
        this.j = g0;
    }

    @Override  // q1.i
    public final i b(i i0) {
        z1.i.e(i0, "context");
        return i0 == j.i ? this : ((i)i0.k(this, new b(1)));
    }

    @Override  // q1.i
    public final g e(h h0) {
        i i0;
        z1.i.e(h0, "key");
        for(c c0 = this; true; c0 = (c)i0) {
            g g0 = c0.j.e(h0);
            if(g0 != null) {
                return g0;
            }
            i0 = c0.i;
            if(!(i0 instanceof c)) {
                break;
            }
        }
        return i0.e(h0);
    }

    @Override
    public final boolean equals(Object object0) {
        i i0;
        if(this != object0) {
            if(object0 instanceof c) {
                ((c)object0).getClass();
                int v = 2;
                c c0 = (c)object0;
                int v1;
                for(v1 = 2; true; ++v1) {
                    c0 = c0.i instanceof c ? ((c)c0.i) : null;
                    if(c0 == null) {
                        break;
                    }
                }
                c c1 = this;
                while(true) {
                    c1 = c1.i instanceof c ? ((c)c1.i) : null;
                    if(c1 == null) {
                        break;
                    }
                    ++v;
                }
                if(v1 == v) {
                    for(c c2 = this; true; c2 = (c)i0) {
                        if(!z1.i.a(((c)object0).e(c2.j.getKey()), c2.j)) {
                            return false;
                        }
                        i0 = c2.i;
                        if(!(i0 instanceof c)) {
                            break;
                        }
                    }
                    z1.i.c(i0, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                    return z1.i.a(((c)object0).e(((g)i0).getKey()), ((g)i0));
                }
            }
            return false;
        }
        return true;
    }

    @Override  // q1.i
    public final i g(h h0) {
        z1.i.e(h0, "key");
        i i0 = this.j;
        g g0 = i0.e(h0);
        i i1 = this.i;
        if(g0 != null) {
            return i1;
        }
        i i2 = i1.g(h0);
        if(i2 == i1) {
            return this;
        }
        return i2 == j.i ? i0 : new c(i2, ((g)i0));
    }

    @Override
    public final int hashCode() {
        return this.j.hashCode() + this.i.hashCode();
    }

    @Override  // q1.i
    public final Object k(Object object0, y1.c c0) {
        return c0.k(this.i.k(object0, c0), this.j);
    }

    @Override
    public final String toString() {
        return "[" + ((String)this.k("", new b(0))) + ']';
    }
}

