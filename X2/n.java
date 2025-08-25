package X2;

import java.io.Closeable;
import java.io.Flushable;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import z1.i;

public final class n implements Closeable, Flushable, WritableByteChannel {
    public final c i;
    public final a j;
    public boolean k;

    public n(c c0) {
        this.i = c0;
        this.j = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void a() {
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        a a0 = this.j;
        long v = a0.j;
        if(v == 0L) {
            v = 0L;
        }
        else {
            q q0 = a0.i;
            i.b(q0);
            q q1 = q0.g;
            i.b(q1);
            int v1 = q1.c;
            if(v1 < 0x2000 && q1.e) {
                v -= (long)(v1 - q1.b);
            }
        }
        if(v > 0L) {
            this.i.a(a0, v);
        }
    }

    @Override
    public final void close() {
        c c0 = this.i;
        if(!this.k) {
            try {
                a a0 = this.j;
                long v = a0.j;
                if(v > 0L) {
                    c0.a(a0, v);
                }
                throwable0 = null;
            }
            catch(Throwable throwable0) {
            }
            try {
                c0.close();
            }
            catch(Throwable throwable1) {
                if(throwable0 == null) {
                    throwable0 = throwable1;
                }
            }
            this.k = true;
            if(throwable0 != null) {
                throw throwable0;
            }
        }
    }

    @Override
    public final void flush() {
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        a a0 = this.j;
        long v = a0.j;
        c c0 = this.i;
        if(v > 0L) {
            c0.a(a0, v);
        }
        c0.flush();
    }

    @Override
    public final boolean isOpen() {
        return !this.k;
    }

    @Override
    public final String toString() {
        return "buffer(" + this.i + ')';
    }

    @Override
    public final int write(ByteBuffer byteBuffer0) {
        i.e(byteBuffer0, "source");
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        int v = this.j.write(byteBuffer0);
        this.a();
        return v;
    }
}

