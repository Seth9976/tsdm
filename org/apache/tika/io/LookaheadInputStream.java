package org.apache.tika.io;

import java.io.InputStream;

public class LookaheadInputStream extends InputStream {
    private final byte[] buffer;
    private int buffered;
    private int mark;
    private int position;
    private InputStream stream;

    public LookaheadInputStream(InputStream inputStream0, int v) {
        this.buffered = 0;
        this.position = 0;
        this.mark = 0;
        this.stream = inputStream0;
        this.buffer = new byte[v];
        if(inputStream0 != null) {
            inputStream0.mark(v);
        }
    }

    @Override
    public int available() {
        return this.buffered - this.position;
    }

    @Override
    public void close() {
        InputStream inputStream0 = this.stream;
        if(inputStream0 != null) {
            inputStream0.reset();
            this.stream = null;
        }
    }

    private void fill() {
        if(this.available() == 0) {
            int v = this.buffered;
            byte[] arr_b = this.buffer;
            if(v < arr_b.length) {
                InputStream inputStream0 = this.stream;
                if(inputStream0 != null) {
                    int v1 = inputStream0.read(arr_b, v, arr_b.length - v);
                    if(v1 != -1) {
                        this.buffered += v1;
                        return;
                    }
                    this.close();
                }
            }
        }
    }

    @Override
    public void mark(int v) {
        synchronized(this) {
            this.mark = this.position;
        }
    }

    @Override
    public boolean markSupported() {
        return true;
    }

    @Override
    public int read() {
        this.fill();
        int v = this.position;
        if(this.buffered > v) {
            this.position = v + 1;
            return this.buffer[v] & 0xFF;
        }
        return -1;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        this.fill();
        int v2 = this.buffered;
        int v3 = this.position;
        if(v2 > v3) {
            int v4 = Math.min(v1, v2 - v3);
            System.arraycopy(this.buffer, this.position, arr_b, v, v4);
            this.position += v4;
            return v4;
        }
        return -1;
    }

    @Override
    public void reset() {
        synchronized(this) {
            this.position = this.mark;
        }
    }

    @Override
    public long skip(long v) {
        this.fill();
        long v1 = Math.min(v, this.available());
        this.position = (int)(((long)this.position) + v1);
        return v1;
    }
}

