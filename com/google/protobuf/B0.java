package com.google.protobuf;

public final class b0 {
    public final Object a;
    public static final A b;

    static {
        b0.b = new A(1);
    }

    public b0() {
        f0 f00;
        try {
            f00 = (f0)Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance").invoke(null);
        }
        catch(Exception unused_ex) {
            f00 = b0.b;
        }
        a0 a00 = new a0();  // 初始化器: Ljava/lang/Object;-><init>()V
        a00.a = new f0[]{A.b, f00};
        super();
        this.a = a00;
    }

    public b0(r r0) {
        P.a(r0, "output");
        this.a = r0;
        r0.f = this;
    }

    public void a(int v, k k0) {
        ((r)this.a).E0(v, k0);
    }

    public void b(int v, int v1) {
        ((r)this.a).F0(v, v1);
    }

    public void c(int v, long v1) {
        ((r)this.a).H0(v, v1);
    }

    public void d(int v, Object object0, t0 t00) {
        ((r)this.a).N0(v, 3);
        t00.e(((h0)object0), ((r)this.a).f);
        ((r)this.a).N0(v, 4);
    }

    public void e(int v, int v1) {
        ((r)this.a).J0(v, v1);
    }

    public void f(int v, long v1) {
        ((r)this.a).Q0(v, v1);
    }

    public void g(int v, Object object0, t0 t00) {
        ((r)this.a).L0(v, ((h0)object0), t00);
    }
}

