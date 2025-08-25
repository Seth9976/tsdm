package androidx.datastore.preferences.protobuf;

import java.util.Arrays;

public final class d0 {
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;
    public static final d0 f;

    static {
        d0.f = new d0(0, new int[0], new Object[0], false);
    }

    public d0(int v, int[] arr_v, Object[] arr_object, boolean z) {
        this.d = -1;
        this.a = v;
        this.b = arr_v;
        this.c = arr_object;
        this.e = z;
    }

    public final void a(int v) {
        int[] arr_v = this.b;
        if(v > arr_v.length) {
            int v1 = this.a / 2 + this.a;
            if(v1 >= v) {
                v = v1;
            }
            if(v < 8) {
                v = 8;
            }
            this.b = Arrays.copyOf(arr_v, v);
            this.c = Arrays.copyOf(this.c, v);
        }
    }

    public final int b() {
        int v = this.d;
        if(v != -1) {
            return v;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < this.a; ++v1) {
            int v3 = this.b[v1];
            int v4 = v3 >>> 3;
            switch(v3 & 7) {
                case 0: {
                    v2 = m.z0(((long)(((Long)this.c[v1])))) + m.x0(v4) + v2;
                    break;
                }
                case 1: {
                    ((Long)this.c[v1]).getClass();
                    v2 = m.x0(v4) + 8 + v2;
                    break;
                }
                case 2: {
                    v2 = m.v0(v4, ((g)this.c[v1])) + v2;
                    break;
                }
                case 3: {
                    v2 = ((d0)this.c[v1]).b() + m.x0(v4) * 2 + v2;
                    break;
                }
                case 5: {
                    ((Integer)this.c[v1]).getClass();
                    v2 = m.x0(v4) + 4 + v2;
                    break;
                }
                default: {
                    throw new IllegalStateException(A.b());
                }
            }
        }
        this.d = v2;
        return v2;
    }

    public final void c(int v, Object object0) {
        if(!this.e) {
            throw new UnsupportedOperationException();
        }
        this.a(this.a + 1);
        int v1 = this.a;
        this.b[v1] = v;
        this.c[v1] = object0;
        this.a = v1 + 1;
    }

    public final void d(F f0) {
        if(this.a != 0) {
            f0.getClass();
            for(int v = 0; v < this.a; ++v) {
                int v1 = this.b[v];
                Object object0 = this.c[v];
                int v2 = v1 >>> 3;
                m m0 = (m)f0.a;
                switch(v1 & 7) {
                    case 0: {
                        m0.T0(v2, ((long)(((Long)object0))));
                        break;
                    }
                    case 1: {
                        m0.J0(v2, ((long)(((Long)object0))));
                        break;
                    }
                    case 2: {
                        m0.F0(v2, ((g)object0));
                        break;
                    }
                    case 3: {
                        m0.Q0(v2, 3);
                        ((d0)object0).d(f0);
                        m0.Q0(v2, 4);
                        break;
                    }
                    case 5: {
                        m0.H0(v2, ((int)(((Integer)object0))));
                        break;
                    }
                    default: {
                        throw new RuntimeException(A.b());
                    }
                }
            }
        }
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d0)) {
            return false;
        }
        int v = this.a;
        if(v == ((d0)object0).a) {
            int[] arr_v = this.b;
            int[] arr_v1 = ((d0)object0).b;
            for(int v1 = 0; v1 < v; ++v1) {
                if(arr_v[v1] != arr_v1[v1]) {
                    return false;
                }
            }
            Object[] arr_object = this.c;
            Object[] arr_object1 = ((d0)object0).c;
            int v2 = this.a;
            for(int v3 = 0; v3 < v2; ++v3) {
                if(!arr_object[v3].equals(arr_object1[v3])) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int v = this.a;
        int[] arr_v = this.b;
        int v2 = 17;
        int v4 = 17;
        for(int v3 = 0; v3 < v; ++v3) {
            v4 = v4 * 0x1F + arr_v[v3];
        }
        Object[] arr_object = this.c;
        int v5 = this.a;
        for(int v1 = 0; v1 < v5; ++v1) {
            v2 = v2 * 0x1F + arr_object[v1].hashCode();
        }
        return ((v + 0x20F) * 0x1F + v4) * 0x1F + v2;
    }
}

