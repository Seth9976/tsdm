package e3;

import S0.s;
import c3.a;
import java.io.IOException;
import java.io.OutputStream;

public final class b extends OutputStream {
    public final int i;
    public final a j;
    public final c3.b k;
    public long l;
    public boolean m;

    static {
    }

    public b(b b0, s s0) {
        this.i = 0x7FFFFFFF;
        this.j = b0;
        this.k = s0;
    }

    public final void a(int v) {
        if(!this.m && this.l + ((long)v) > ((long)this.i)) {
            this.m = true;
            this.j.accept(this);
        }
    }

    @Override
    public final void close() {
        try {
            this.flush();
        }
        catch(IOException unused_ex) {
        }
        ((OutputStream)this.k.a(this)).close();
    }

    @Override
    public final void flush() {
        ((OutputStream)this.k.a(this)).flush();
    }

    @Override
    public final void write(int v) {
        this.a(1);
        ((OutputStream)this.k.a(this)).write(v);
        ++this.l;
    }

    @Override
    public final void write(byte[] arr_b) {
        this.a(arr_b.length);
        ((OutputStream)this.k.a(this)).write(arr_b);
        this.l += (long)arr_b.length;
    }

    @Override
    public final void write(byte[] arr_b, int v, int v1) {
        this.a(v1);
        ((OutputStream)this.k.a(this)).write(arr_b, v, v1);
        this.l += (long)v1;
    }
}

