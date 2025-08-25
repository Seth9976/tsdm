package j$.util.stream;

import j..util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

final class y2 extends c {
    private final b j;
    private final IntFunction k;
    private final long l;
    private final long m;
    private long n;
    private volatile boolean o;

    y2(b b0, b b1, Spliterator spliterator0, IntFunction intFunction0, long v, long v1) {
        super(b1, spliterator0);
        this.j = b0;
        this.k = intFunction0;
        this.l = v;
        this.m = v1;
    }

    y2(y2 y20, Spliterator spliterator0) {
        super(y20, spliterator0);
        this.j = y20.j;
        this.k = y20.k;
        this.l = y20.l;
        this.m = y20.m;
    }

    @Override  // j$.util.stream.e
    protected final Object a() {
        long v = -1L;
        if(this.d()) {
            if(c3.SIZED.w(this.j.c)) {
                v = this.j.G(this.b);
            }
            B0 b00 = this.j.N(v, this.k);
            o2 o20 = this.j.R(this.a.K(), b00);
            o2 o21 = this.a.W(o20);
            this.a.B(this.b, o21);
            return b00.a();
        }
        B0 b01 = this.j.N(-1L, this.k);
        if(this.l == 0L) {
            o2 o22 = this.j.R(this.a.K(), b01);
            o2 o23 = this.a.W(o22);
            this.a.B(this.b, o23);
        }
        else {
            this.a.V(this.b, b01);
        }
        J0 j00 = b01.a();
        this.n = j00.count();
        this.o = true;
        this.b = null;
        return j00;
    }

    @Override  // j$.util.stream.e
    protected final e e(Spliterator spliterator0) {
        return new y2(this, spliterator0);
    }

    @Override  // j$.util.stream.c
    protected final void h() {
        this.i = true;
        if(this.o) {
            this.f(x0.L(this.j.I()));
        }
    }

    @Override  // j$.util.stream.c
    protected final Object j() {
        return x0.L(this.j.I());
    }

    private long k(long v) {
        if(this.o) {
            return this.n;
        }
        y2 y20 = (y2)this.d;
        y2 y21 = (y2)this.e;
        if(y20 != null && y21 != null) {
            long v1 = y20.k(v);
            return v1 < v ? v1 + y21.k(v) : v1;
        }
        return this.n;
    }

    @Override  // j$.util.stream.e
    public final void onCompletion(CountedCompleter countedCompleter0) {
        J0 j00;
        e e0 = this.d;
        if(e0 != null) {
            this.n = ((y2)e0).n + ((y2)this.e).n;
            if(this.i) {
                this.n = 0L;
                j00 = x0.L(this.j.I());
            }
            else if(this.n == 0L) {
                j00 = x0.L(this.j.I());
            }
            else if(((y2)this.d).n == 0L) {
                j00 = (J0)((y2)this.e).c();
            }
            else {
                j00 = x0.I(this.j.I(), ((J0)((y2)this.d).c()), ((J0)((y2)this.e).c()));
            }
            J0 j01 = j00;
            if(this.d()) {
                long v = this.m < 0L ? this.n : Math.min(j01.count(), this.l + this.m);
                j01 = j01.h(this.l, v, this.k);
            }
            this.f(j01);
            this.o = true;
        }
        if(this.m >= 0L && !this.d()) {
            long v1 = this.l + this.m;
            long v2 = this.o ? this.n : this.k(v1);
            if(v2 < v1) {
                y2 y20 = (y2)(((e)this.getCompleter()));
                y2 y21 = this;
                while(y20 != null) {
                    if(y21 == y20.e) {
                        y2 y22 = (y2)y20.d;
                        if(y22 != null) {
                            v2 += y22.k(v1);
                            if(v2 >= v1) {
                                this.i();
                                super.onCompletion(countedCompleter0);
                                return;
                            }
                        }
                    }
                    y21 = y20;
                    y20 = (y2)(((e)y20.getCompleter()));
                }
                if(v2 >= v1) {
                    this.i();
                }
            }
            else {
                this.i();
            }
        }
        super.onCompletion(countedCompleter0);
    }
}

