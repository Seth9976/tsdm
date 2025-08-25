package j$.util.stream;

import j..util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

final class e4 extends c {
    private final b j;
    private final IntFunction k;
    private final boolean l;
    private long m;
    private boolean n;
    private volatile boolean o;

    e4(b b0, b b1, Spliterator spliterator0, IntFunction intFunction0) {
        super(b1, spliterator0);
        this.j = b0;
        this.k = intFunction0;
        this.l = c3.ORDERED.t(b1.K());
    }

    e4(e4 e40, Spliterator spliterator0) {
        super(e40, spliterator0);
        this.j = e40.j;
        this.k = e40.k;
        this.l = e40.l;
    }

    @Override  // j$.util.stream.e
    protected final Object a() {
        B0 b00 = this.a.N(-1L, this.k);
        o2 o20 = this.j.R(this.a.K(), b00);
        o2 o21 = this.a.W(o20);
        boolean z = this.a.B(this.b, o21);
        this.n = z;
        if(z) {
            this.i();
        }
        J0 j00 = b00.a();
        this.m = j00.count();
        return j00;
    }

    @Override  // j$.util.stream.e
    protected final e e(Spliterator spliterator0) {
        return new e4(this, spliterator0);
    }

    @Override  // j$.util.stream.c
    protected final void h() {
        this.i = true;
        if(this.l && this.o) {
            this.f(x0.L(this.j.I()));
        }
    }

    @Override  // j$.util.stream.c
    protected final Object j() {
        return x0.L(this.j.I());
    }

    @Override  // j$.util.stream.e
    public final void onCompletion(CountedCompleter countedCompleter0) {
        J0 j00;
        e e0 = this.d;
        if(e0 != null) {
            this.n = ((e4)e0).n | ((e4)this.e).n;
            if(this.l && this.i) {
                this.m = 0L;
                j00 = x0.L(this.j.I());
            }
            else if(this.l) {
                e4 e40 = (e4)this.d;
                if(e40.n) {
                    this.m = e40.m;
                    j00 = (J0)e40.c();
                    this.f(j00);
                    this.o = true;
                    super.onCompletion(countedCompleter0);
                    return;
                }
                goto label_13;
            }
            else {
            label_13:
                e4 e41 = (e4)this.d;
                long v = e41.m;
                e4 e42 = (e4)this.e;
                this.m = v + e42.m;
                if(e41.m == 0L) {
                    j00 = (J0)e42.c();
                }
                else if(e42.m == 0L) {
                    j00 = (J0)e41.c();
                }
                else {
                    j00 = x0.I(this.j.I(), ((J0)((e4)this.d).c()), ((J0)((e4)this.e).c()));
                }
            }
            this.f(j00);
        }
        this.o = true;
        super.onCompletion(countedCompleter0);
    }
}

