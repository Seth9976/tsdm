package org.apache.tika.io;

import Z2.c;
import java.io.InputStream;
import java.io.OutputStream;

public class BoundedInputStream extends InputStream {
    private static final int EOF = -1;
    private final InputStream in;
    private final long max;
    private long pos;

    public BoundedInputStream(long v, InputStream inputStream0) {
        this.max = v;
        this.in = inputStream0;
    }

    @Override
    public int available() {
        return this.in.available();
    }

    public long getPos() {
        return this.pos;
    }

    public boolean hasHitBound() {
        return this.pos >= this.max;
    }

    @Override
    public void mark(int v) {
        this.in.mark(v);
    }

    @Override
    public boolean markSupported() {
        return this.in.markSupported();
    }

    @Override
    public int read() {
        if(this.max >= 0L && this.pos >= this.max) {
            return -1;
        }
        int v = this.in.read();
        ++this.pos;
        return v;
    }

    @Override
    public int read(byte[] arr_b) {
        return this.read(arr_b, 0, arr_b.length);
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        long v2 = this.max;
        if(v2 >= 0L && this.pos >= v2) {
            return -1;
        }
        int v3 = this.in.read(arr_b, v, ((int)(v2 < 0L ? ((long)v1) : Math.min(v1, v2 - this.pos))));
        if(v3 == -1) {
            return -1;
        }
        this.pos += (long)v3;
        return v3;
    }

    @Override
    public int readNBytes(byte[] arr_b, int v, int v1) {
        return this.in.readNBytes(arr_b, v, v1);
    }

    @Override
    public byte[] readNBytes(int v) {
        return this.in.readNBytes(v);
    }

    @Override
    public void reset() {
        this.in.reset();
        this.pos = 0L;
    }

    @Override
    public long skip(long v) {
        long v1 = this.max;
        if(v1 >= 0L) {
            v = Math.min(v, v1 - this.pos);
        }
        long v2 = this.in.skip(v);
        this.pos += v2;
        return v2;
    }

    @Override
    public long transferTo(OutputStream outputStream0) {
        return (long)c.b(this, outputStream0);
    }
}

