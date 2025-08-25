package X2;

import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;
import z1.i;

public final class p implements t, ReadableByteChannel {
    public final t i;
    public final a j;
    public boolean k;

    public p(t t0) {
        i.e(t0, "source");
        super();
        this.i = t0;
        this.j = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int a() {
        this.f(4L);
        int v = this.j.h();
        return (v & 0xFF) << 24 | ((0xFF000000 & v) >>> 24 | (0xFF0000 & v) >>> 8 | (0xFF00 & v) << 8);
    }

    public final long b() {
        this.f(8L);
        a a0 = this.j;
        if(a0.j < 8L) {
            throw new EOFException();
        }
        q q0 = a0.i;
        i.b(q0);
        int v = q0.b;
        int v1 = q0.c;
        if(((long)(v1 - v)) < 8L) {
            long v2 = (((long)a0.h()) & 0xFFFFFFFFL) << 0x20 | 0xFFFFFFFFL & ((long)a0.h());
            return (v2 & 0xFFL) << 56 | ((0xFF00000000000000L & v2) >>> 56 | (0xFF000000000000L & v2) >>> 40 | (0xFF0000000000L & v2) >>> 24 | (0xFF00000000L & v2) >>> 8 | (0xFF000000L & v2) << 8 | (0xFF0000L & v2) << 24 | (0xFF00L & v2) << 40);
        }
        long v3 = (((long)q0.a[v]) & 0xFFL) << 56 | (((long)q0.a[v + 1]) & 0xFFL) << 0x30 | (((long)q0.a[v + 2]) & 0xFFL) << 40 | (((long)q0.a[v + 3]) & 0xFFL) << 0x20 | (((long)q0.a[v + 4]) & 0xFFL) << 24 | (((long)q0.a[v + 5]) & 0xFFL) << 16 | (((long)q0.a[v + 6]) & 0xFFL) << 8 | ((long)q0.a[v + 7]) & 0xFFL;
        a0.j -= 8L;
        if(v + 8 == v1) {
            a0.i = q0.a();
            r.a(q0);
            return (v3 & 0xFFL) << 56 | ((0xFF00000000000000L & v3) >>> 56 | (0xFF000000000000L & v3) >>> 40 | (0xFF0000000000L & v3) >>> 24 | (0xFF00000000L & v3) >>> 8 | (0xFF000000L & v3) << 8 | (0xFF0000L & v3) << 24 | (0xFF00L & v3) << 40);
        }
        q0.b = v + 8;
        return (v3 & 0xFFL) << 56 | ((0xFF00000000000000L & v3) >>> 56 | (0xFF000000000000L & v3) >>> 40 | (0xFF0000000000L & v3) >>> 24 | (0xFF00000000L & v3) >>> 8 | (0xFF000000L & v3) << 8 | (0xFF0000L & v3) << 24 | (0xFF00L & v3) << 40);
    }

    public final short c() {
        this.f(2L);
        a a0 = this.j;
        if(a0.j < 2L) {
            throw new EOFException();
        }
        q q0 = a0.i;
        i.b(q0);
        int v = q0.b;
        int v1 = q0.c;
        if(v1 - v < 2) {
            int v2 = a0.e();
            int v3 = (short)(a0.e() & 0xFF | (v2 & 0xFF) << 8);
            return (short)((v3 & 0xFF) << 8 | (0xFF00 & v3) >>> 8);
        }
        int v4 = q0.a[v + 1] & 0xFF | (q0.a[v] & 0xFF) << 8;
        a0.j -= 2L;
        if(v + 2 == v1) {
            a0.i = q0.a();
            r.a(q0);
            return (short)((((short)v4) & 0xFF) << 8 | (0xFF00 & ((short)v4)) >>> 8);
        }
        q0.b = v + 2;
        return (short)((((short)v4) & 0xFF) << 8 | (0xFF00 & ((short)v4)) >>> 8);
    }

    @Override
    public final void close() {
        if(!this.k) {
            this.k = true;
            this.i.close();
            this.j.i(this.j.j);
        }
    }

    @Override  // X2.t
    public final long d(a a0, long v) {
        i.e(a0, "sink");
        if(v < 0L) {
            throw new IllegalArgumentException(("byteCount < 0: " + v).toString());
        }
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        return this.j.j != 0L || this.i.d(this.j, 0x2000L) != -1L ? this.j.d(a0, Math.min(v, this.j.j)) : -1L;
    }

    public final String e(long v) {
        this.f(v);
        a a0 = this.j;
        a0.getClass();
        Charset charset0 = N2.a.a;
        i.e(charset0, "charset");
        int v1 = Long.compare(v, 0L);
        if(v1 < 0 || v > 0x7FFFFFFFL) {
            throw new IllegalArgumentException(("byteCount: " + v).toString());
        }
        if(a0.j < v) {
            throw new EOFException();
        }
        if(v1 == 0) {
            return "";
        }
        q q0 = a0.i;
        i.b(q0);
        int v2 = q0.b;
        if(((long)v2) + v > ((long)q0.c)) {
            return new String(a0.f(v), charset0);
        }
        String s = new String(q0.a, v2, ((int)v), charset0);
        int v3 = q0.b + ((int)v);
        q0.b = v3;
        a0.j -= v;
        if(v3 == q0.c) {
            a0.i = q0.a();
            r.a(q0);
        }
        return s;
    }

    public final void f(long v) {
        if(v < 0L) {
            throw new IllegalArgumentException(("byteCount < 0: " + v).toString());
        }
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        while(true) {
            a a0 = this.j;
            if(a0.j >= v) {
                break;
            }
            if(this.i.d(a0, 0x2000L) == -1L) {
                throw new EOFException();
            }
        }
    }

    public final void g(long v) {
        if(this.k) {
            throw new IllegalStateException("closed");
        }
        while(v > 0L) {
            a a0 = this.j;
            if(a0.j == 0L && this.i.d(a0, 0x2000L) == -1L) {
                throw new EOFException();
            }
            long v1 = Math.min(v, a0.j);
            a0.i(v1);
            v -= v1;
        }
    }

    @Override
    public final boolean isOpen() {
        return !this.k;
    }

    @Override
    public final int read(ByteBuffer byteBuffer0) {
        i.e(byteBuffer0, "sink");
        return this.j.j != 0L || this.i.d(this.j, 0x2000L) != -1L ? this.j.read(byteBuffer0) : -1;
    }

    @Override
    public final String toString() {
        return "buffer(" + this.i + ')';
    }
}

