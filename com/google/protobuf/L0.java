package com.google.protobuf;

import C2.X;

public final class l0 implements t0 {
    public final h0 a;
    public final x0 b;
    public final w c;

    public l0(x0 x00, w w0, h0 h00) {
        this.b = x00;
        w0.getClass();
        this.c = w0;
        this.a = h00;
    }

    @Override  // com.google.protobuf.t0
    public final boolean a(Object object0) {
        this.c.getClass();
        X.k(object0);
        throw null;
    }

    @Override  // com.google.protobuf.t0
    public final void b(Object object0, Object object1) {
        u0.x(this.b, object0, object1);
    }

    @Override  // com.google.protobuf.t0
    public final void c(Object object0) {
        this.b.getClass();
        ((G)object0).unknownFields.e = false;
        this.c.getClass();
        X.k(object0);
        throw null;
    }

    @Override  // com.google.protobuf.t0
    public final int d(G g0) {
        this.b.getClass();
        w0 w00 = g0.unknownFields;
        int v = w00.d;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < w00.a; ++v1) {
            v2 += r.q0(3, ((k)w00.c[v1])) + (r.y0(2, w00.b[v1] >>> 3) + 2);
        }
        w00.d = v2;
        return v2;
    }

    @Override  // com.google.protobuf.t0
    public final void e(Object object0, b0 b00) {
        this.c.getClass();
        X.k(object0);
        throw null;
    }

    @Override  // com.google.protobuf.t0
    public final boolean f(G g0, G g1) {
        this.b.getClass();
        return g0.unknownFields.equals(g1.unknownFields);
    }

    @Override  // com.google.protobuf.t0
    public final void g(Object object0, byte[] arr_b, int v, int v1, f f0) {
        if(((G)object0).unknownFields == w0.f) {
            ((G)object0).unknownFields = new w0();
        }
        object0.getClass();
        throw new ClassCastException();
    }

    @Override  // com.google.protobuf.t0
    public final int h(G g0) {
        this.b.getClass();
        return g0.unknownFields.hashCode();
    }

    @Override  // com.google.protobuf.t0
    public final void i(Object object0, androidx.datastore.preferences.protobuf.k k0, v v0) {
        this.b.getClass();
        x0.a(object0);
        this.c.getClass();
        object0.getClass();
        throw new ClassCastException();
    }

    @Override  // com.google.protobuf.t0
    public final Object newInstance() {
        h0 h00 = this.a;
        return h00 instanceof G ? ((G)h00).newMutableInstance() : h00.newBuilderForType().buildPartial();
    }
}

