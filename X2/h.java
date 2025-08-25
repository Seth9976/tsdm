package X2;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

public final class h implements Closeable {
    public final boolean i;
    public boolean j;
    public int k;
    public final ReentrantLock l;
    public final RandomAccessFile m;

    public h(boolean z, RandomAccessFile randomAccessFile0) {
        this.i = z;
        this.l = new ReentrantLock();
        this.m = randomAccessFile0;
    }

    public final void a() {
        if(!this.i) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock0 = this.l;
        reentrantLock0.lock();
        try {
            if(!this.j) {
                synchronized(this) {
                    this.m.getFD().sync();
                }
                return;
            }
        }
        finally {
            reentrantLock0.unlock();
        }
        throw new IllegalStateException("closed");
    }

    public static c b(h h0) {
        if(!h0.i) {
            throw new IllegalStateException("file handle is read-only");
        }
        ReentrantLock reentrantLock0 = h0.l;
        reentrantLock0.lock();
        try {
            if(!h0.j) {
                ++h0.k;
                return new c(h0);
            }
        }
        finally {
            reentrantLock0.unlock();
        }
        throw new IllegalStateException("closed");
    }

    public final long c() {
        ReentrantLock reentrantLock0 = this.l;
        reentrantLock0.lock();
        try {
            if(!this.j) {
                synchronized(this) {
                    return this.m.length();
                }
            }
        }
        finally {
            reentrantLock0.unlock();
        }
        throw new IllegalStateException("closed");
    }

    @Override
    public final void close() {
        ReentrantLock reentrantLock0 = this.l;
        reentrantLock0.lock();
        if(this.j) {
            reentrantLock0.unlock();
            return;
        }
        this.j = true;
        if(this.k != 0) {
            reentrantLock0.unlock();
            return;
        }
        reentrantLock0.unlock();
        synchronized(this) {
            this.m.close();
        }
    }

    public final d e(long v) {
        ReentrantLock reentrantLock0 = this.l;
        reentrantLock0.lock();
        try {
            if(!this.j) {
                ++this.k;
                return new d(this, v);
            }
        }
        finally {
            reentrantLock0.unlock();
        }
        throw new IllegalStateException("closed");
    }
}

