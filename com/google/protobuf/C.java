package com.google.protobuf;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Collection;
import java.util.List;

public abstract class c implements h0 {
    protected int memoizedHashCode;

    public final String a(String s) {
        return "Serializing " + this.getClass().getName() + " to a " + s + " threw an IOException (should never happen).";
    }

    @Deprecated
    public static void addAll(Iterable iterable0, Collection collection0) {
        b.addAll(iterable0, ((List)collection0));
    }

    public static void addAll(Iterable iterable0, List list0) {
        b.addAll(iterable0, list0);
    }

    public static void checkByteStringIsUtf8(k k0) {
        if(!k0.o()) {
            throw new IllegalArgumentException("Byte string is not UTF-8.");
        }
    }

    public abstract int getSerializedSize(t0 arg1);

    public v0 newUninitializedMessageException() {
        return new v0();
    }

    public byte[] toByteArray() {
        try {
            int v = this.getSerializedSize();
            byte[] arr_b = new byte[v];
            p p0 = new p(arr_b, v);
            this.writeTo(p0);
            if(p0.S0() != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            return arr_b;
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.a("byte array"), iOException0);
        }
    }

    public k toByteString() {
        try {
            int v = this.getSerializedSize();
            byte[] arr_b = new byte[v];
            p p0 = new p(arr_b, v);
            this.writeTo(p0);
            if(p0.S0() != 0) {
                throw new IllegalStateException("Did not write as much data as expected.");
            }
            return new i(arr_b);
        }
        catch(IOException iOException0) {
            throw new RuntimeException(this.a("ByteString"), iOException0);
        }
    }

    public void writeDelimitedTo(OutputStream outputStream0) {
        int v = this.getSerializedSize();
        q q0 = new q(outputStream0, (r.z0(v) + v <= 0x1000 ? r.z0(v) + v : 0x1000));
        q0.P0(v);
        this.writeTo(q0);
        if(q0.k > 0) {
            q0.X0();
        }
    }

    public void writeTo(OutputStream outputStream0) {
        int v = this.getSerializedSize();
        if(v > 0x1000) {
            v = 0x1000;
        }
        q q0 = new q(outputStream0, v);
        this.writeTo(q0);
        if(q0.k > 0) {
            q0.X0();
        }
    }
}

