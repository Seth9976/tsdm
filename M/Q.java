package M;

import O.c;
import R2.e;
import m1.m;
import r1.a;
import s1.f;
import y1.d;

public final class q extends f implements d {
    public final int m;
    public int n;
    public Object o;

    public q(int v, q1.d d0) {
        this.m = 1;
        super(v, d0);
    }

    public q(N n0, q1.d d0) {
        this.m = 0;
        this.o = n0;
        super(3, d0);
    }

    @Override  // y1.d
    public final Object j(Object object0, Object object1, Object object2) {
        if(this.m != 0) {
            ((Boolean)object1).getClass();
            q q0 = new q(3, ((q1.d)object2));
            q0.o = (c)object0;
            return q0.n(m.a);
        }
        e e0 = (e)object0;
        Throwable throwable0 = (Throwable)object1;
        return new q(((N)this.o), ((q1.d)object2)).n(m.a);
    }

    @Override  // s1.b
    public final Object n(Object object0) {
        if(this.m != 0) {
            a a0 = a.i;
            switch(this.n) {
                case 0: {
                    b.a.i0(object0);
                    c c0 = (c)this.o;
                    this.n = 1;
                    c0.getClass();
                    object0 = c.a(c0, this);
                    return object0 == a0 ? a0 : object0;
                }
                case 1: {
                    b.a.i0(object0);
                    return object0;
                }
                default: {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
            }
        }
        a a1 = a.i;
        switch(this.n) {
            case 0: {
                b.a.i0(object0);
                this.n = 1;
                return N.a(((N)this.o), this) != a1 ? m.a : a1;
            }
            case 1: {
                b.a.i0(object0);
                return m.a;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

