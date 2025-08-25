package e3;

import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;

public final class c extends OutputStream {
    public final ArrayList i;
    public int j;
    public byte[] k;
    public int l;
    public int m;
    public static final int n;

    public c() {
        this.i = new ArrayList();
        this.a(0x2000);
    }

    public final void a(int v) {
        ArrayList arrayList0 = this.i;
        if(this.l < arrayList0.size() - 1) {
            this.m += this.k.length;
            int v1 = this.l + 1;
            this.l = v1;
            this.k = (byte[])arrayList0.get(v1);
            return;
        }
        byte[] arr_b = this.k;
        if(arr_b == null) {
            this.m = 0;
        }
        else {
            v = Math.max(arr_b.length << 1, v - this.m);
            this.m += this.k.length;
        }
        ++this.l;
        byte[] arr_b1 = new byte[v];
        this.k = arr_b1;
        arrayList0.add(arr_b1);
    }

    public final byte[] b() {
        int v = this.j;
        if(v == 0) {
            return Z2.c.a;
        }
        byte[] arr_b = new byte[v];
        int v1 = 0;
        for(Object object0: this.i) {
            int v2 = Math.min(((byte[])object0).length, v);
            System.arraycopy(((byte[])object0), 0, arr_b, v1, v2);
            v1 += v2;
            v -= v2;
            if(v == 0) {
                break;
            }
        }
        return arr_b;
    }

    @Override
    public final void close() {
    }

    @Override
    public final String toString() {
        return new String(this.b(), Charset.defaultCharset());
    }

    @Override
    public final void write(int v) {
        int v1 = this.j;
        int v2 = v1 - this.m;
        if(v2 == this.k.length) {
            this.a(v1 + 1);
            v2 = 0;
        }
        this.k[v2] = (byte)v;
        ++this.j;
    }

    @Override
    public final void write(byte[] arr_b) {
        this.write(arr_b, 0, arr_b.length);
    }

    @Override
    public final void write(byte[] arr_b, int v, int v1) {
        if(v >= 0 && v <= arr_b.length && v1 >= 0) {
            int v2 = v + v1;
            if(v2 <= arr_b.length && v2 >= 0) {
                if(v1 == 0) {
                    return;
                }
                int v3 = this.j + v1;
                int v4 = this.j - this.m;
                while(v1 > 0) {
                    int v5 = Math.min(v1, this.k.length - v4);
                    System.arraycopy(arr_b, v2 - v1, this.k, v4, v5);
                    v1 -= v5;
                    if(v1 > 0) {
                        this.a(v3);
                        v4 = 0;
                    }
                }
                this.j = v3;
                return;
            }
        }
        throw new IndexOutOfBoundsException(String.format("offset=%,d, length=%,d", v, v1));
    }
}

