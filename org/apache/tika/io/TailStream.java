package org.apache.tika.io;

import java.io.FilterInputStream;
import java.io.InputStream;

public class TailStream extends FilterInputStream {
    private static final int SKIP_SIZE = 0x1000;
    private long bytesRead;
    private int currentIndex;
    private byte[] markBuffer;
    private long markBytesRead;
    private int markIndex;
    private final byte[] tailBuffer;
    private final int tailSize;

    public TailStream(InputStream inputStream0, int v) {
        super(inputStream0);
        this.tailSize = v;
        this.tailBuffer = new byte[v];
    }

    private void appendBuf(byte[] arr_b, int v, int v1) {
        if(v1 >= this.tailSize) {
            this.replaceTailBuffer(arr_b, v, v1);
        }
        else {
            this.copyToTailBuffer(arr_b, v, v1);
        }
        this.bytesRead += (long)v1;
    }

    private void appendByte(byte b) {
        int v = this.currentIndex;
        this.currentIndex = v + 1;
        this.tailBuffer[v] = b;
        if(v + 1 >= this.tailSize) {
            this.currentIndex = 0;
        }
        ++this.bytesRead;
    }

    private void copyToTailBuffer(byte[] arr_b, int v, int v1) {
        int v2 = Math.min(this.tailSize - this.currentIndex, v1);
        System.arraycopy(arr_b, v, this.tailBuffer, this.currentIndex, v2);
        System.arraycopy(arr_b, v + v2, this.tailBuffer, 0, v1 - v2);
        this.currentIndex = (this.currentIndex + v1) % this.tailSize;
    }

    public byte[] getTail() {
        int v = (int)Math.min(this.tailSize, this.bytesRead);
        byte[] arr_b = new byte[v];
        System.arraycopy(this.tailBuffer, this.currentIndex, arr_b, 0, v - this.currentIndex);
        System.arraycopy(this.tailBuffer, 0, arr_b, v - this.currentIndex, this.currentIndex);
        return arr_b;
    }

    @Override
    public void mark(int v) {
        byte[] arr_b = new byte[this.tailSize];
        this.markBuffer = arr_b;
        System.arraycopy(this.tailBuffer, 0, arr_b, 0, this.tailSize);
        this.markIndex = this.currentIndex;
        this.markBytesRead = this.bytesRead;
    }

    @Override
    public int read() {
        int v = super.read();
        if(v != -1) {
            this.appendByte(((byte)v));
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b) {
        int v = super.read(arr_b);
        if(v > 0) {
            this.appendBuf(arr_b, 0, v);
        }
        return v;
    }

    @Override
    public int read(byte[] arr_b, int v, int v1) {
        int v2 = super.read(arr_b, v, v1);
        if(v2 > 0) {
            this.appendBuf(arr_b, v, v2);
        }
        return v2;
    }

    private void replaceTailBuffer(byte[] arr_b, int v, int v1) {
        System.arraycopy(arr_b, v + v1 - this.tailSize, this.tailBuffer, 0, this.tailSize);
        this.currentIndex = 0;
    }

    @Override
    public void reset() {
        byte[] arr_b = this.markBuffer;
        if(arr_b != null) {
            System.arraycopy(arr_b, 0, this.tailBuffer, 0, this.tailSize);
            this.currentIndex = this.markIndex;
            this.bytesRead = this.markBytesRead;
        }
    }

    @Override
    public long skip(long v) {
        int v1 = (int)Math.min(v, 0x1000L);
        byte[] arr_b = new byte[v1];
        long v2 = 0L;
        int v3 = 0;
        while(v2 < v && v3 != -1) {
            v3 = this.read(arr_b, 0, ((int)Math.min(v1, v - v2)));
            if(v3 != -1) {
                v2 += (long)v3;
            }
        }
        return v3 >= 0 || v2 != 0L ? v2 : -1L;
    }
}

