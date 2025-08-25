package io.flutter.plugin.editing;

import C2.L;
import D2.c;
import N1.Q;
import N1.b;
import N1.g;
import o2.a;

public final class i implements c {
    public final boolean a;
    public final Object b;
    public final Object c;

    public i(boolean z, Object object0, Object object1) {
        this.a = z;
        this.b = object0;
        this.c = object1;
        super();
    }

    @Override  // D2.c
    public boolean a(L l0, L l1) {
        b b0 = (b)this.b;
        z1.i.e(b0, "$a");
        b b1 = (b)this.c;
        z1.i.e(b1, "$b");
        z1.i.e(l0, "c1");
        z1.i.e(l1, "c2");
        if(l0.equals(l1)) {
            return true;
        }
        g g0 = l0.i();
        g g1 = l1.i();
        if(g0 instanceof Q && g1 instanceof Q) {
            a a0 = new a(b0, b1);
            return o2.c.a.d(((Q)g0), ((Q)g1), this.a, a0);
        }
        return false;
    }

    public void b(double f, double f1) {
        double[] arr_f = (double[])this.b;
        double f2 = this.a ? 1.0 : 1.0 / (arr_f[7] * f1 + arr_f[3] * f + arr_f[15]);
        double f3 = (arr_f[4] * f1 + arr_f[0] * f + arr_f[12]) * f2;
        double f4 = (arr_f[5] * f1 + arr_f[1] * f + arr_f[13]) * f2;
        double[] arr_f1 = (double[])this.c;
        if(f3 < arr_f1[0]) {
            arr_f1[0] = f3;
        }
        else if(f3 > arr_f1[1]) {
            arr_f1[1] = f3;
        }
        if(f4 < arr_f1[2]) {
            arr_f1[2] = f4;
            return;
        }
        if(f4 > arr_f1[3]) {
            arr_f1[3] = f4;
        }
    }
}

