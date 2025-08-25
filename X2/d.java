package X2;

import java.util.concurrent.locks.ReentrantLock;
import jeb.synthetic.FIN;
import z1.i;

public final class d implements t {
    public final h i;
    public long j;
    public boolean k;

    public d(h h0, long v) {
        i.e(h0, "fileHandle");
        super();
        this.i = h0;
        this.j = v;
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

    @Override  // X2.t
    public final long d(a a0, long v) {
        long v9;
        i.e(a0, "sink");
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        h h0 = this.i;
        long v1 = this.j;
        h0.getClass();
        if(v < 0L) {
            throw new IllegalArgumentException(("byteCount < 0: " + v).toString());
        }
        long v2 = v + v1;
        long v3 = v1;
        while(true) {
            if(v3 >= v2) {
                goto label_42;
            }
            q q0 = a0.k(1);
            byte[] arr_b = q0.a;
            int v4 = q0.c;
            int v5 = (int)Math.min(v2 - v3, 0x2000 - v4);
            __monitor_enter(h0);
            int v6 = FIN.finallyOpen$NT();
            i.e(arr_b, "array");
            h0.m.seek(v3);
            int v7 = 0;
            while(true) {
                if(v7 < v5) {
                    int v8 = h0.m.read(arr_b, v4, v5 - v7);
                    if(v8 != -1) {
                        v7 += v8;
                        continue;
                    }
                    else if(v7 == 0) {
                        FIN.finallyCodeBegin$NT(v6);
                        __monitor_exit(h0);
                        FIN.finallyCodeEnd$NT(v6);
                        v7 = -1;
                        break;
                    }
                }
                FIN.finallyExec$NT(v6);
                break;
            }
            if(v7 == -1) {
                if(q0.b == q0.c) {
                    a0.i = q0.a();
                    r.a(q0);
                }
                if(v1 == v3) {
                    v9 = -1L;
                    break;
                }
                else {
                    goto label_42;
                }
            }
            else {
                q0.c += v7;
                v3 += (long)v7;
                a0.j += (long)v7;
                continue;
            label_42:
                v9 = v3 - v1;
                break;
            }
            return v9;
        }
        if(v9 != -1L) {
            this.j += v9;
        }
        return v9;
    }
}

