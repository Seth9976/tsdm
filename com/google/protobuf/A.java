package com.google.protobuf;

import java.io.FilterInputStream;
import java.io.InputStream;

public final class a extends FilterInputStream {
    public final int i;
    public int j;

    public a(InputStream inputStream0, int v, int v1) {
        this.i = v1;
        super(inputStream0);
        this.j = v;
    }

    @Override
    public final int available() {
        return Math.min(super.available(), this.j);
    }

    @Override
    public final int read() {
        if(this.i != 0) {
            if(this.j <= 0) {
                return -1;
            }
            int v = super.read();
            if(v >= 0) {
                --this.j;
            }
            return v;
        }
        if(this.j <= 0) {
            return -1;
        }
        int v1 = super.read();
        if(v1 >= 0) {
            --this.j;
        }
        return v1;
    }

    @Override
    public final int read(byte[] arr_b, int v, int v1) {
        if(this.i != 0) {
            int v2 = this.j;
            if(v2 <= 0) {
                return -1;
            }
            int v3 = super.read(arr_b, v, Math.min(v1, v2));
            if(v3 >= 0) {
                this.j -= v3;
            }
            return v3;
        }
        int v4 = this.j;
        if(v4 <= 0) {
            return -1;
        }
        int v5 = super.read(arr_b, v, Math.min(v1, v4));
        if(v5 >= 0) {
            this.j -= v5;
        }
        return v5;
    }

    @Override
    public final long skip(long v) {
        if(this.i != 0) {
            long v1 = super.skip(Math.min(v, this.j));
            if(v1 >= 0L) {
                this.j = (int)(((long)this.j) - v1);
            }
            return v1;
        }
        int v2 = (int)super.skip(Math.min(v, this.j));
        if(v2 >= 0) {
            this.j -= v2;
        }
        return (long)v2;
    }
}

