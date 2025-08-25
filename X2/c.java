package X2;

import java.io.Closeable;
import java.io.Flushable;
import java.util.concurrent.locks.ReentrantLock;
import z1.i;

public final class c implements Closeable, Flushable {
    public final h i;
    public long j;
    public boolean k;

    public c(h h0) {
        i.e(h0, "fileHandle");
        super();
        this.i = h0;
        this.j = 0L;
    }

    public final void a(a a0, long v) {
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        h h0 = this.i;
        long v1 = this.j;
        h0.getClass();
        s3.h.c(a0.j, 0L, v);
        long v2 = v1 + v;
        while(v1 < v2) {
            q q0 = a0.i;
            i.b(q0);
            int v3 = (int)Math.min(v2 - v1, q0.c - q0.b);
            int v4 = q0.b;
            synchronized(h0) {
                i.e(q0.a, "array");
                h0.m.seek(v1);
                h0.m.write(q0.a, v4, v3);
            }
            int v6 = q0.b + v3;
            q0.b = v6;
            v1 += (long)v3;
            a0.j -= (long)v3;
            if(v6 == q0.c) {
                a0.i = q0.a();
                r.a(q0);
            }
        }
        this.j += v;
    }

    @Override
    public final void close() {
        if(this.k) {
            return;
        }
        this.k = true;
        h h0 = this.i;
        ReentrantLock reentrantLock0 = h0.l;
        reentrantLock0.lock();
        int v = h0.k - 1;
        h0.k = v;
        if(v == 0 && h0.j) {
            reentrantLock0.unlock();
            synchronized(h0) {
                h0.m.close();
            }
            return;
        }
        reentrantLock0.unlock();
    }

    @Override
    public final void flush() {
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        synchronized(this.i) {
            this.i.m.getFD().sync();
        }
    }
}

