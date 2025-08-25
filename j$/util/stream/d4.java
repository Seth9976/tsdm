package j$.util.stream;

import j..util.Spliterator;
import java.util.concurrent.CountedCompleter;
import java.util.function.IntFunction;

final class d4 extends e {
    private final b h;
    private final IntFunction i;
    private final boolean j;
    private long k;
    private long l;

    d4(b b0, b b1, Spliterator spliterator0, IntFunction intFunction0) {
        super(b1, spliterator0);
        this.h = b0;
        this.i = intFunction0;
        this.j = c3.ORDERED.t(b1.K());
    }

    d4(d4 d40, Spliterator spliterator0) {
        super(d40, spliterator0);
        this.h = d40.h;
        this.i = d40.i;
        this.j = d40.j;
    }

    @Override  // j$.util.stream.e
    protected final Object a() {
        boolean z = this.d();
        long v = z || !this.j || !c3.SIZED.w(this.h.c) ? -1L : this.h.G(this.b);
        B0 b00 = this.a.N(v, this.i);
        c4 c40 = ((b4)this.h).k(b00, this.j && !z);
        this.a.V(this.b, c40);
        J0 j00 = b00.a();
        this.k = j00.count();
        this.l = c40.f();
        return j00;
    }

    @Override  // j$.util.stream.e
    protected final e e(Spliterator spliterator0) {
        return new d4(this, spliterator0);
    }

    @Override  // j$.util.stream.e
    public final void onCompletion(CountedCompleter countedCompleter0) {
        J0 j00;
        e e0 = this.d;
        if(e0 != null) {
            if(this.j) {
                long v = ((d4)e0).l;
                this.l = v;
                if(v == ((d4)e0).k) {
                    this.l = v + ((d4)this.e).l;
                }
            }
            long v1 = ((d4)e0).k;
            d4 d40 = (d4)this.e;
            this.k = v1 + d40.k;
            if(((d4)e0).k == 0L) {
                j00 = (J0)d40.c();
            }
            else if(d40.k == 0L) {
                j00 = (J0)((d4)e0).c();
            }
            else {
                j00 = x0.I(this.h.I(), ((J0)((d4)this.d).c()), ((J0)((d4)this.e).c()));
            }
            this.f((!this.d() || !this.j ? j00 : j00.h(this.l, j00.count(), this.i)));
        }
        super.onCompletion(countedCompleter0);
    }
}

