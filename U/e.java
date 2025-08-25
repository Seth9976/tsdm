package u;

import n1.j;

public final class e extends j {
    @Override  // n1.j
    public final boolean a(g g0, c c0) {
        c c1 = c.b;
        synchronized(g0) {
            if(g0.j == c0) {
                g0.j = c1;
                return true;
            }
        }
        return false;
    }

    @Override  // n1.j
    public final boolean b(g g0, Object object0, Object object1) {
        synchronized(g0) {
            if(g0.i == object0) {
                g0.i = object1;
                return true;
            }
        }
        return false;
    }

    @Override  // n1.j
    public final boolean c(g g0, f f0, f f1) {
        synchronized(g0) {
            if(g0.k == f0) {
                g0.k = f1;
                return true;
            }
        }
        return false;
    }

    @Override  // n1.j
    public final void r(f f0, f f1) {
        f0.b = f1;
    }

    @Override  // n1.j
    public final void s(f f0, Thread thread0) {
        f0.a = thread0;
    }
}

