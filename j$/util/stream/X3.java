package j$.util.stream;

import j..util.Spliterator;
import j..util.V;
import j..util.Y;
import j..util.b0;
import j..util.e0;

abstract class x3 {
    final long a;
    final long b;
    Spliterator c;
    long d;
    long e;

    x3(Spliterator spliterator0, long v, long v1, long v2, long v3) {
        this.c = spliterator0;
        this.a = v;
        this.b = v1;
        this.d = v2;
        this.e = v3;
    }

    protected abstract Spliterator a(Spliterator arg1, long arg2, long arg3, long arg4, long arg5);

    public final int characteristics() {
        return this.c.characteristics();
    }

    public final long estimateSize() {
        return this.a >= this.e ? 0L : this.e - Math.max(this.a, this.d);
    }

    public final Spliterator trySplit() {
        if(this.a < this.e && this.d < this.e) {
            Spliterator spliterator0;
            while((spliterator0 = this.c.trySplit()) != null) {
                long v = this.d;
                long v1 = spliterator0.estimateSize() + v;
                long v2 = Math.min(v1, this.b);
                long v3 = v1;
                long v4 = this.a;
                if(v4 >= v2) {
                    this.d = v2;
                    continue;
                }
                long v5 = this.b;
                if(v2 >= v5) {
                    this.c = spliterator0;
                    this.e = v2;
                    continue;
                }
                long v6 = this.d;
                if(v6 >= v4 && v3 <= v5) {
                    this.d = v2;
                    return spliterator0;
                }
                this.d = v2;
                return this.a(spliterator0, v4, v5, v6, v2);
            }
        }
        return null;
    }

    public V trySplit() {
        return (V)this.trySplit();
    }

    public Y trySplit() {
        return (Y)this.trySplit();
    }

    public b0 trySplit() {
        return (b0)this.trySplit();
    }

    public e0 trySplit() {
        return (e0)this.trySplit();
    }
}

