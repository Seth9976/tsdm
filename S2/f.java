package S2;

import Q2.o;
import R2.e;
import T2.s;
import java.util.ArrayList;
import m1.m;
import n1.l;
import q1.d;
import q1.i;
import r1.a;
import s3.h;

public abstract class f implements j {
    public final i i;
    public final int j;
    public final int k;

    public f(i i0, int v, int v1) {
        this.i = i0;
        this.j = v;
        this.k = v1;
    }

    @Override  // R2.d
    public Object U(e e0, d d0) {
        S2.d d1 = new S2.d(e0, this, null);
        s s0 = new s(d0, d0.getContext());
        Object object0 = h.H(s0, s0, d1);
        return object0 == a.i ? object0 : m.a;
    }

    public abstract Object a(o arg1, d arg2);

    public abstract f b(i arg1, int arg2, int arg3);

    @Override  // S2.j
    public final R2.d o(i i0, int v, int v1) {
        i i1 = this.i;
        i i2 = i0.b(i1);
        int v2 = this.k;
        int v3 = this.j;
        if(v1 == 1) {
            if(v3 != -3) {
                if(v == -3) {
                    v = v3;
                }
                else if(v3 != -2) {
                    if(v == -2) {
                        v = v3;
                    }
                    else {
                        v += v3;
                        if(v < 0) {
                            v = 0x7FFFFFFF;
                        }
                    }
                }
            }
            v1 = v2;
        }
        return !z1.i.a(i2, i1) || v != v3 || v1 != v2 ? this.b(i2, v, v1) : this;
    }

    @Override
    public String toString() {
        String s;
        ArrayList arrayList0 = new ArrayList(4);
        i i0 = this.i;
        if(i0 != q1.j.i) {
            arrayList0.add("context=" + i0);
        }
        int v = this.j;
        if(v != -3) {
            arrayList0.add("capacity=" + v);
        }
        int v1 = this.k;
        if(v1 != 1) {
            switch(v1) {
                case 2: {
                    s = "DROP_OLDEST";
                    break;
                }
                case 3: {
                    s = "DROP_LATEST";
                    break;
                }
                default: {
                    s = "null";
                }
            }
            arrayList0.add("onBufferOverflow=" + s);
        }
        return this.getClass().getSimpleName() + '[' + l.K(arrayList0, ", ", null, null, null, 62) + ']';
    }
}

