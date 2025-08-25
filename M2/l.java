package m2;

import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

public abstract class l extends o {
    public final i i;

    public l() {
        this.i = new i();
    }

    public l(k k0) {
        k0.j.f();
        k0.k = false;
        this.i = k0.j;
    }

    public final boolean g() {
        for(int v = 0; true; ++v) {
            A a0 = this.i.a;
            if(v >= a0.j.size()) {
                break;
            }
            if(!i.e(((Map.Entry)a0.j.get(v)))) {
                return false;
            }
        }
        for(Object object0: a0.c()) {
            if(i.e(((Map.Entry)object0))) {
                continue;
            }
            return false;
        }
        return true;
    }

    public final int h() {
        int v1 = 0;
        for(int v = 0; true; ++v) {
            A a0 = this.i.a;
            if(v >= a0.j.size()) {
                break;
            }
            Map.Entry map$Entry0 = (Map.Entry)a0.j.get(v);
            v1 += i.d(((m)map$Entry0.getKey()), map$Entry0.getValue());
        }
        for(Object object0: a0.c()) {
            v1 += i.d(((m)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue());
        }
        return v1;
    }

    public final Object i(n n0) {
        this.m(n0);
        m m0 = n0.d;
        Object object0 = this.i.a.get(m0);
        if(object0 == null) {
            return n0.b;
        }
        if(m0.k) {
            if(m0.j.i == N.q) {
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: ((List)object0)) {
                    arrayList0.add(n0.a(object1));
                }
                return arrayList0;
            }
            return object0;
        }
        return n0.a(object0);
    }

    public final boolean j(n n0) {
        this.m(n0);
        i i0 = this.i;
        i0.getClass();
        m m0 = n0.d;
        if(m0.k) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return i0.a.get(m0) != null;
    }

    public final void k() {
        this.i.f();
    }

    public final boolean l(e e0, f f0, h h0, int v) {
        a a1;
        boolean z1;
        boolean z;
        a a0 = this.getDefaultInstanceForType();
        h0.getClass();
        g g0 = new g(v >>> 3, a0);
        n n0 = (n)h0.a.get(g0);
        if(n0 == null) {
            z = true;
            z1 = false;
        }
        else {
            m m0 = n0.d;
            M m1 = m0.j;
            if((v & 7) == m1.j) {
                z = false;
                z1 = false;
            }
            else if(!m0.k || !m1.a() || (v & 7) != 2) {
                z = true;
                z1 = false;
            }
            else {
                z1 = true;
                z = false;
            }
        }
        if(z) {
            return e0.q(v, f0);
        }
        j j0 = null;
        i i0 = this.i;
        if(z1) {
            int v1 = e0.d(e0.k());
            m m2 = n0.d;
            if(m2.j != M.o) {
                while(e0.b() > 0) {
                    i0.a(m2, i.h(e0, m2.j));
                }
            }
            else if(e0.b() > 0) {
                e0.k();
                throw null;
            }
            e0.c(v1);
            return true;
        }
        m m3 = n0.d;
        switch(n0.d.j.i.ordinal()) {
            case 7: {
                e0.k();
                m3.getClass();
                throw null;
            }
            case 8: {
                if(!m3.k) {
                    a a2 = (a)i0.a.get(m3);
                    if(a2 != null) {
                        j0 = a2.c();
                    }
                }
                if(j0 == null) {
                    j0 = n0.c.b();
                }
                if(m3.j == M.m) {
                    int v2 = e0.i;
                    if(v2 >= 0x40) {
                        throw new r("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    e0.i = v2 + 1;
                    j0.b(e0, h0);
                    e0.a(m3.i << 3 | 4);
                    --e0.i;
                }
                else {
                    int v3 = e0.k();
                    if(e0.i >= 0x40) {
                        throw new r("Protocol message had too many levels of nesting.  May be malicious.  Use CodedInputStream.setRecursionLimit() to increase the depth limit.");
                    }
                    int v4 = e0.d(v3);
                    ++e0.i;
                    j0.b(e0, h0);
                    e0.a(0);
                    --e0.i;
                    e0.c(v4);
                }
                a1 = j0.a();
            label_68:
                if(m3.k) {
                    i0.a(m3, n0.b(a1));
                    return true;
                }
                i0.i(m3, n0.b(a1));
                return true;
            }
            default: {
                a1 = i.h(e0, m3.j);
                goto label_68;
            }
        }
    }

    public final void m(n n0) {
        a a0 = this.getDefaultInstanceForType();
        if(n0.a != a0) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
        }
    }
}

