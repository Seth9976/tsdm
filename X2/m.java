package X2;

import java.io.IOException;
import java.io.OutputStream;
import z1.i;

public final class m extends OutputStream {
    public final n i;

    public m(n n0) {
        this.i = n0;
        super();
    }

    @Override
    public final void close() {
        this.i.close();
    }

    @Override
    public final void flush() {
        n n0 = this.i;
        if(!n0.k) {
            n0.flush();
        }
    }

    @Override
    public final String toString() {
        return this.i + ".outputStream()";
    }

    @Override
    public final void write(int v) {
        n n0 = this.i;
        if(n0.k) {
            throw new IOException("closed");
        }
        n0.j.o(((int)(((byte)v))));
        n0.a();
    }

    @Override
    public final void write(byte[] arr_b, int v, int v1) {
        i.e(arr_b, "data");
        n n0 = this.i;
        if(n0.k) {
            throw new IOException("closed");
        }
        n0.j.n(arr_b, v, v1);
        n0.a();
    }
}

