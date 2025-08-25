package X2;

import z1.i;

public final class q {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public q f;
    public q g;

    public q() {
        this.a = new byte[0x2000];
        this.e = true;
        this.d = false;
    }

    public q(byte[] arr_b, int v, int v1, boolean z) {
        i.e(arr_b, "data");
        super();
        this.a = arr_b;
        this.b = v;
        this.c = v1;
        this.d = z;
        this.e = false;
    }

    public final q a() {
        q q0 = this.f == this ? null : this.f;
        q q1 = this.g;
        i.b(q1);
        q1.f = this.f;
        q q2 = this.f;
        i.b(q2);
        q2.g = this.g;
        this.f = null;
        this.g = null;
        return q0;
    }

    public final void b(q q0) {
        i.e(q0, "segment");
        q0.g = this;
        q0.f = this.f;
        q q1 = this.f;
        i.b(q1);
        q1.g = q0;
        this.f = q0;
    }

    public final q c() {
        this.d = true;
        return new q(this.a, this.b, this.c, true);
    }

    public final void d(q q0, int v) {
        i.e(q0, "sink");
        if(!q0.e) {
            throw new IllegalStateException("only owner can write");
        }
        int v1 = q0.c;
        int v2 = v1 + v;
        byte[] arr_b = q0.a;
        if(v2 > 0x2000) {
            if(q0.d) {
                throw new IllegalArgumentException();
            }
            int v3 = q0.b;
            if(v2 - v3 > 0x2000) {
                throw new IllegalArgumentException();
            }
            n1.i.A(0, v3, v1, arr_b, arr_b);
            q0.c -= q0.b;
            q0.b = 0;
        }
        n1.i.A(q0.c, this.b, this.b + v, this.a, arr_b);
        q0.c += v;
        this.b += v;
    }
}

