package com.google.protobuf;

public final class a0 implements f0 {
    public f0[] a;

    @Override  // com.google.protobuf.f0
    public final boolean a(Class class0) {
        f0[] arr_f0 = this.a;
        for(int v = 0; v < arr_f0.length; ++v) {
            if(arr_f0[v].a(class0)) {
                return true;
            }
        }
        return false;
    }

    @Override  // com.google.protobuf.f0
    public final s0 b(Class class0) {
        f0[] arr_f0 = this.a;
        for(int v = 0; v < arr_f0.length; ++v) {
            f0 f00 = arr_f0[v];
            if(f00.a(class0)) {
                return f00.b(class0);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: " + class0.getName());
    }
}

