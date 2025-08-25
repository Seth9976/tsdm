package com.google.protobuf;

import androidx.datastore.preferences.protobuf.d;
import d2.b;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Iterator;
import s3.h;

public abstract class k implements Serializable, Iterable {
    public int i;
    public static final i j;
    public static final j k;

    static {
        k.j = new i(P.b);
        k.k = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public abstract byte d(int arg1);

    @Override
    public final int hashCode() {
        int v = this.i;
        if(v == 0) {
            int v1 = this.size();
            v = this.q(v1, v1);
            if(v == 0) {
                v = 1;
            }
            this.i = v;
        }
        return v;
    }

    @Override
    public final Iterator iterator() {
        return new d(this);
    }

    public static int k(int v, int v1, int v2) {
        int v3 = v1 - v;
        if((v | v1 | v3 | v2 - v1) < 0) {
            if(v < 0) {
                throw new IndexOutOfBoundsException("Beginning index: " + v + " < 0");
            }
            throw v1 >= v ? new IndexOutOfBoundsException("End index: " + v1 + " >= " + v2) : new IndexOutOfBoundsException("Beginning index larger than ending index: " + v + ", " + v1);
        }
        return v3;
    }

    public static i l(byte[] arr_b, int v, int v1) {
        k.k(v, v + v1, arr_b.length);
        k.k.getClass();
        byte[] arr_b1 = new byte[v1];
        System.arraycopy(arr_b, v, arr_b1, 0, v1);
        return new i(arr_b1);
    }

    public static i m(String s) {
        return new i(s.getBytes(P.a));
    }

    public abstract byte n(int arg1);

    public abstract boolean o();

    public abstract o p();

    public abstract int q(int arg1, int arg2);

    public abstract k r(int arg1);

    public abstract String s(Charset arg1);

    public abstract int size();

    public final String t() {
        return this.size() == 0 ? "" : this.s(P.a);
    }

    @Override
    public final String toString() {
        String s = this.size() > 50 ? h.q(this.r(0x2F)) + "..." : h.q(this);
        StringBuilder stringBuilder0 = new StringBuilder("<ByteString@");
        stringBuilder0.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder0.append(" size=");
        stringBuilder0.append(this.size());
        stringBuilder0.append(" contents=\"");
        return b.f(stringBuilder0, s, "\">");
    }

    public abstract void u(r arg1);
}

