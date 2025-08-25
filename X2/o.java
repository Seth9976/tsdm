package X2;

import java.io.IOException;
import java.io.InputStream;
import s3.h;
import z1.i;

public final class o extends InputStream {
    public final p i;

    public o(p p0) {
        this.i = p0;
        super();
    }

    @Override
    public final int available() {
        p p0 = this.i;
        if(p0.k) {
            throw new IOException("closed");
        }
        return (int)Math.min(p0.j.j, 0x7FFFFFFFL);
    }

    @Override
    public final void close() {
        this.i.close();
    }

    @Override
    public final int read() {
        p p0 = this.i;
        if(p0.k) {
            throw new IOException("closed");
        }
        return p0.j.j != 0L || p0.i.d(p0.j, 0x2000L) != -1L ? p0.j.e() & 0xFF : -1;
    }

    @Override
    public final int read(byte[] arr_b, int v, int v1) {
        i.e(arr_b, "data");
        p p0 = this.i;
        if(p0.k) {
            throw new IOException("closed");
        }
        h.c(arr_b.length, v, v1);
        return p0.j.j != 0L || p0.i.d(p0.j, 0x2000L) != -1L ? p0.j.read(arr_b, v, v1) : -1;
    }

    @Override
    public final String toString() {
        return this.i + ".inputStream()";
    }
}

