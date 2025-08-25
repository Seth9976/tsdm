package m2;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;

public final class z extends d {
    public final int j;
    public final d k;
    public final d l;
    public final int m;
    public final int n;
    public int o;
    public static final int[] p;

    static {
        ArrayList arrayList0 = new ArrayList();
        int v = 1;
        for(int v1 = 1; v1 > 0; v1 = v2) {
            arrayList0.add(v1);
            int v2 = v + v1;
            v = v1;
        }
        arrayList0.add(0x7FFFFFFF);
        z.p = new int[arrayList0.size()];
        for(int v3 = 0; true; ++v3) {
            int[] arr_v = z.p;
            if(v3 >= arr_v.length) {
                break;
            }
            arr_v[v3] = (int)(((Integer)arrayList0.get(v3)));
        }
    }

    public z(d d0, d d1) {
        this.o = 0;
        this.k = d0;
        this.l = d1;
        int v = d0.size();
        this.m = v;
        this.j = d1.size() + v;
        this.n = Math.max(d0.n(), d1.n()) + 1;
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 != this) {
            if(!(object0 instanceof d)) {
                return false;
            }
            int v = this.j;
            if(v != ((d)object0).size()) {
                return false;
            }
            if(v != 0) {
                if(this.o == 0) {
                label_8:
                    x x0 = new x(this);
                    u u0 = x0.a();
                    x x1 = new x(((d)object0));
                    u u1 = x1.a();
                    int v2 = 0;
                    int v3 = 0;
                    int v4 = 0;
                    while(true) {
                        int v5 = u0.j.length - v2;
                        int v6 = u1.j.length - v3;
                        int v7 = Math.min(v5, v6);
                        if(!(v2 == 0 ? u0.x(u1, v3, v7) : u1.x(u0, v2, v7))) {
                            break;
                        }
                        v4 += v7;
                        if(v4 >= v) {
                            if(v4 != v) {
                                throw new IllegalStateException();
                            }
                            return true;
                        }
                        if(v7 == v5) {
                            u0 = x0.a();
                            v2 = 0;
                        }
                        else {
                            v2 += v7;
                        }
                        if(v7 == v6) {
                            u1 = x1.a();
                            v3 = 0;
                        }
                        else {
                            v3 += v7;
                        }
                    }
                }
                else {
                    int v1 = ((d)object0).t();
                    if(v1 == 0 || this.o == v1) {
                        goto label_8;
                    }
                }
                return false;
            }
        }
        return true;
    }

    @Override
    public final int hashCode() {
        int v = this.o;
        if(v == 0) {
            v = this.r(this.j, 0, this.j);
            if(v == 0) {
                v = 1;
            }
            this.o = v;
        }
        return v;
    }

    @Override
    public final Iterator iterator() {
        return new y(this);
    }

    @Override  // m2.d
    public final void m(int v, int v1, int v2, byte[] arr_b) {
        d d0 = this.k;
        int v3 = this.m;
        if(v + v2 <= v3) {
            d0.m(v, v1, v2, arr_b);
            return;
        }
        d d1 = this.l;
        if(v >= v3) {
            d1.m(v - v3, v1, v2, arr_b);
            return;
        }
        int v4 = v3 - v;
        d0.m(v, v1, v4, arr_b);
        d1.m(0, v1 + v4, v2 - v4, arr_b);
    }

    @Override  // m2.d
    public final int n() {
        return this.n;
    }

    @Override  // m2.d
    public final boolean o() {
        return this.j >= z.p[this.n];
    }

    @Override  // m2.d
    public final boolean p() {
        int v = this.k.s(0, 0, this.m);
        return this.l.s(v, 0, this.l.size()) == 0;
    }

    @Override  // m2.d
    public final int r(int v, int v1, int v2) {
        d d0 = this.k;
        int v3 = this.m;
        if(v1 + v2 <= v3) {
            return d0.r(v, v1, v2);
        }
        return v1 < v3 ? this.l.r(d0.r(v, v1, v3 - v1), 0, v2 - (v3 - v1)) : this.l.r(v, v1 - v3, v2);
    }

    @Override  // m2.d
    public final int s(int v, int v1, int v2) {
        d d0 = this.k;
        int v3 = this.m;
        if(v1 + v2 <= v3) {
            return d0.s(v, v1, v2);
        }
        return v1 < v3 ? this.l.s(d0.s(v, v1, v3 - v1), 0, v2 - (v3 - v1)) : this.l.s(v, v1 - v3, v2);
    }

    @Override  // m2.d
    public final int size() {
        return this.j;
    }

    @Override  // m2.d
    public final int t() {
        return this.o;
    }

    @Override  // m2.d
    public final String u() {
        int v = this.j;
        if(v == 0) {
            return "";
        }
        byte[] arr_b = new byte[v];
        this.m(0, 0, v, arr_b);
        return new String(arr_b, "UTF-8");
    }

    @Override  // m2.d
    public final void w(OutputStream outputStream0, int v, int v1) {
        d d0 = this.k;
        int v2 = this.m;
        if(v + v1 <= v2) {
            d0.w(outputStream0, v, v1);
            return;
        }
        d d1 = this.l;
        if(v >= v2) {
            d1.w(outputStream0, v - v2, v1);
            return;
        }
        int v3 = v2 - v;
        d0.w(outputStream0, v, v3);
        d1.w(outputStream0, 0, v1 - v3);
    }
}

