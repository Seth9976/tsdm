package m2;

import b1.e;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.Stack;

public abstract class d implements Iterable {
    public static final u i;

    static {
        d.i = new u(new byte[0]);
    }

    public static d d(Iterator iterator0, int v) {
        return v == 1 ? iterator0.next() : d.d(iterator0, v >>> 1).k(d.d(iterator0, v - (v >>> 1)));
    }

    public final d k(d d0) {
        int v = this.size();
        int v1 = d0.size();
        if(((long)v) + ((long)v1) >= 0x7FFFFFFFL) {
            throw new IllegalArgumentException("ByteString would be too long: " + v + "+" + v1);
        }
        z z0 = this instanceof z ? ((z)this) : null;
        if(d0.size() == 0) {
            return this;
        }
        if(this.size() == 0) {
            return d0;
        }
        int v2 = d0.size() + this.size();
        if(v2 < 0x80) {
            int v3 = this.size();
            int v4 = d0.size();
            byte[] arr_b = new byte[v3 + v4];
            this.l(0, 0, v3, arr_b);
            d0.l(0, v3, v4, arr_b);
            return new u(arr_b);
        }
        if(z0 != null) {
            d d1 = z0.l;
            if(d0.size() + d1.size() < 0x80) {
                int v5 = d1.size();
                int v6 = d0.size();
                byte[] arr_b1 = new byte[v5 + v6];
                d1.l(0, 0, v5, arr_b1);
                d0.l(0, v5, v6, arr_b1);
                u u0 = new u(arr_b1);
                return new z(z0.k, u0);
            }
        }
        if(z0 != null) {
            d d2 = z0.k;
            int v7 = d2.n();
            d d3 = z0.l;
            if(v7 > d3.n()) {
                int v8 = d0.n();
                if(z0.n > v8) {
                    return new z(d2, new z(d3, d0));
                }
            }
        }
        if(v2 >= z.p[Math.max(this.n(), d0.n()) + 1]) {
            return new z(this, d0);
        }
        e e0 = new e();
        e0.m(this);
        e0.m(d0);
        Stack stack0 = (Stack)e0.j;
        d d4;
        for(d4 = (d)stack0.pop(); !stack0.isEmpty(); d4 = new z(((d)stack0.pop()), d4)) {
        }
        return d4;
    }

    public final void l(int v, int v1, int v2, byte[] arr_b) {
        if(v < 0) {
            throw new IndexOutOfBoundsException("Source offset < 0: " + v);
        }
        if(v1 < 0) {
            throw new IndexOutOfBoundsException("Target offset < 0: " + v1);
        }
        if(v2 < 0) {
            throw new IndexOutOfBoundsException("Length < 0: " + v2);
        }
        int v3 = v + v2;
        if(v3 > this.size()) {
            throw new IndexOutOfBoundsException("Source end offset < 0: " + v3);
        }
        int v4 = v1 + v2;
        if(v4 > arr_b.length) {
            throw new IndexOutOfBoundsException("Target end offset < 0: " + v4);
        }
        if(v2 > 0) {
            this.m(v, v1, v2, arr_b);
        }
    }

    public abstract void m(int arg1, int arg2, int arg3, byte[] arg4);

    public abstract int n();

    public abstract boolean o();

    public abstract boolean p();

    public static c q() {
        return new c();
    }

    public abstract int r(int arg1, int arg2, int arg3);

    public abstract int s(int arg1, int arg2, int arg3);

    public abstract int size();

    public abstract int t();

    @Override
    public final String toString() {
        return String.format("<ByteString@%s size=%d>", Integer.toHexString(System.identityHashCode(this)), this.size());
    }

    public abstract String u();

    public final String v() {
        try {
            return this.u();
        }
        catch(UnsupportedEncodingException unsupportedEncodingException0) {
            throw new RuntimeException("UTF-8 not supported?", unsupportedEncodingException0);
        }
    }

    public abstract void w(OutputStream arg1, int arg2, int arg3);
}

