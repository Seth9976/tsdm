package com.google.protobuf;

import androidx.datastore.preferences.protobuf.k;
import java.io.IOException;
import org.chromium.net.RequestContextConfigOptions;

public abstract class B extends b {
    private final G defaultInstance;
    protected G instance;

    public B(RequestContextConfigOptions requestContextConfigOptions0) {
        this.defaultInstance = requestContextConfigOptions0;
        if(requestContextConfigOptions0.isMutable()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = requestContextConfigOptions0.newMutableInstance();
    }

    public final G build() {
        G g0 = this.buildPartial();
        if(!g0.isInitialized()) {
            throw b.newUninitializedMessageException(g0);
        }
        return g0;
    }

    public h0 build() {
        return this.build();
    }

    public G buildPartial() {
        if(!this.instance.isMutable()) {
            return this.instance;
        }
        this.instance.makeImmutable();
        return this.instance;
    }

    @Override  // com.google.protobuf.g0
    public h0 buildPartial() {
        return this.buildPartial();
    }

    public final B clear() {
        if(this.defaultInstance.isMutable()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.instance = this.defaultInstance.newMutableInstance();
        return this;
    }

    public g0 clear() {
        return this.clear();
    }

    public B clone() {
        B b0 = this.getDefaultInstanceForType().newBuilderForType();
        b0.instance = this.buildPartial();
        return b0;
    }

    public b clone() {
        return this.clone();
    }

    public g0 clone() {
        return this.clone();
    }

    @Override
    public Object clone() {
        return this.clone();
    }

    public final void copyOnWrite() {
        if(!this.instance.isMutable()) {
            this.copyOnWriteInternal();
        }
    }

    public void copyOnWriteInternal() {
        G g0 = this.defaultInstance.newMutableInstance();
        G g1 = this.instance;
        q0.c.b(g0).b(g0, g1);
        this.instance = g0;
    }

    public G getDefaultInstanceForType() {
        return this.defaultInstance;
    }

    @Override  // com.google.protobuf.i0
    public h0 getDefaultInstanceForType() {
        return this.getDefaultInstanceForType();
    }

    public B internalMergeFrom(G g0) {
        return this.mergeFrom(g0);
    }

    @Override  // com.google.protobuf.b
    public b internalMergeFrom(c c0) {
        return this.internalMergeFrom(((G)c0));
    }

    public final boolean isInitialized() {
        return G.isInitialized(this.instance, false);
    }

    public B mergeFrom(G g0) {
        if(this.getDefaultInstanceForType().equals(g0)) {
            return this;
        }
        this.copyOnWrite();
        G g1 = this.instance;
        q0.c.b(g1).b(g1, g0);
        return this;
    }

    public B mergeFrom(o o0, v v0) {
        this.copyOnWrite();
        try {
            q0.c.b(this.instance).i(this.instance, (o0.b == null ? new k(o0) : o0.b), v0);
            return this;
        }
        catch(RuntimeException runtimeException0) {
            if(runtimeException0.getCause() instanceof IOException) {
                throw (IOException)runtimeException0.getCause();
            }
            throw runtimeException0;
        }
    }

    public B mergeFrom(byte[] arr_b, int v, int v1) {
        return this.mergeFrom(arr_b, v, v1, v.a());
    }

    public B mergeFrom(byte[] arr_b, int v, int v1, v v2) {
        this.copyOnWrite();
        try {
            q0.c.b(this.instance).g(this.instance, arr_b, v, v + v1, new f(v2));
            return this;
        }
        catch(S s0) {
            throw s0;
        }
        catch(IndexOutOfBoundsException unused_ex) {
            throw S.g();
        }
        catch(IOException iOException0) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", iOException0);
        }
    }

    @Override  // com.google.protobuf.b
    public b mergeFrom(o o0, v v0) {
        return this.mergeFrom(o0, v0);
    }

    @Override  // com.google.protobuf.b
    public b mergeFrom(byte[] arr_b, int v, int v1) {
        return this.mergeFrom(arr_b, v, v1);
    }

    @Override  // com.google.protobuf.b
    public b mergeFrom(byte[] arr_b, int v, int v1, v v2) {
        return this.mergeFrom(arr_b, v, v1, v2);
    }

    public g0 mergeFrom(o o0, v v0) {
        return this.mergeFrom(o0, v0);
    }

    public g0 mergeFrom(byte[] arr_b, int v, int v1) {
        return this.mergeFrom(arr_b, v, v1);
    }

    public g0 mergeFrom(byte[] arr_b, int v, int v1, v v2) {
        return this.mergeFrom(arr_b, v, v1, v2);
    }
}

