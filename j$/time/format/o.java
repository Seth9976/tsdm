package j$.time.format;

import j..time.chrono.m;
import j..time.chrono.n;
import j..time.temporal.a;
import j..time.temporal.l;
import java.util.Iterator;
import java.util.Map.Entry;

final class o implements f {
    private final a a;
    private final A b;
    private final b c;
    private volatile i d;

    o(a a0, A a1, b b0) {
        this.a = a0;
        this.b = a1;
        this.c = b0;
    }

    @Override  // j$.time.format.f
    public final boolean o(t t0, StringBuilder stringBuilder0) {
        Long long0 = t0.e(this.a);
        if(long0 == null) {
            return false;
        }
        m m0 = (m)t0.d().B(l.e());
        String s = this.c.a.a(((long)long0), this.b);
        if(s == null) {
            if(this.d == null) {
                this.d = new i(this.a, 1, 19, z.NORMAL);
            }
            return this.d.o(t0, stringBuilder0);
        }
        stringBuilder0.append(s);
        return true;
    }

    @Override  // j$.time.format.f
    public final int q(q q0, CharSequence charSequence0, int v) {
        if(v < 0 || v > charSequence0.length()) {
            throw new IndexOutOfBoundsException();
        }
        m m0 = q0.g();
        a a0 = this.a;
        Iterator iterator0 = this.c.a.b((q0.k() ? this.b : null));
        if(iterator0 != null) {
            while(iterator0.hasNext()) {
                Object object0 = iterator0.next();
                Map.Entry map$Entry0 = (Map.Entry)object0;
                String s = (String)map$Entry0.getKey();
                if(q0.r(s, 0, charSequence0, v, s.length())) {
                    long v1 = (long)(((Long)map$Entry0.getValue()));
                    return q0.n(this.a, v1, v, s.length() + v);
                }
                if(false) {
                    break;
                }
            }
            if(a0 == a.ERA && !q0.k()) {
                for(Object object1: m0.N()) {
                    n n0 = (n)object1;
                    String s1 = n0.toString();
                    if(q0.r(s1, 0, charSequence0, v, s1.length())) {
                        long v2 = (long)n0.getValue();
                        return q0.n(this.a, v2, v, s1.length() + v);
                    }
                    if(false) {
                        break;
                    }
                }
            }
            if(q0.k()) {
                return ~v;
            }
        }
        if(this.d == null) {
            this.d = new i(this.a, 1, 19, z.NORMAL);
        }
        return this.d.q(q0, charSequence0, v);
    }

    @Override
    public final String toString() {
        return this.b == A.FULL ? "Text(" + this.a + ")" : "Text(" + this.a + "," + this.b + ")";
    }
}

