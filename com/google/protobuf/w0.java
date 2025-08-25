package com.google.protobuf;

import java.util.Arrays;

public final class w0 {
    public int a;
    public int[] b;
    public Object[] c;
    public int d;
    public boolean e;
    public static final w0 f;

    static {
        w0.f = new w0(0, new int[0], new Object[0], false);
    }

    public w0() {
        this(0, new int[8], new Object[8], true);
    }

    public w0(int v, int[] arr_v, Object[] arr_object, boolean z) {
        this.d = -1;
        this.a = v;
        this.b = arr_v;
        this.c = arr_object;
        this.e = z;
    }

    public final void a() {
        if(!this.e) {
            throw new UnsupportedOperationException();
        }
    }

    public final void b(int v) {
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

    public final int c() {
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
                    v2 = r.A0(((long)(((Long)this.c[v1])))) + r.x0(v4) + v2;
                    break;
                }
                case 1: {
                    ((Long)this.c[v1]).getClass();
                    v2 = r.t0(v4) + v2;
                    break;
                }
                case 2: {
                    v2 = r.q0(v4, ((k)this.c[v1])) + v2;
                    break;
                }
                case 3: {
                    v2 = ((w0)this.c[v1]).c() + r.x0(v4) * 2 + v2;
                    break;
                }
                case 5: {
                    ((Integer)this.c[v1]).getClass();
                    v2 = r.s0(v4) + v2;
                    break;
                }
                default: {
                    throw new IllegalStateException(S.c());
                }
            }
        }
        this.d = v2;
        return v2;
    }

    public final boolean d(int v, o o0) {
        this.a();
        switch(v & 7) {
            case 0: {
                this.f(v, o0.r());
                return true;
            }
            case 1: {
                this.f(v, o0.o());
                return true;
            }
            default: {
                if((v & 7) != 2) {
                    switch(v & 7) {
                        case 3: {
                            w0 w00 = new w0();
                            do {
                                int v1 = o0.z();
                            }
                            while(v1 != 0 && w00.d(v1, o0));
                            o0.a(v >>> 3 << 3 | 4);
                            this.f(v, w00);
                            return true;
                        }
                        case 4: {
                            return false;
                        }
                        default: {
                            if((v & 7) != 5) {
                                throw S.c();
                            }
                            this.f(v, o0.n());
                            return true;
                        }
                    }
                }
                this.f(v, o0.k());
                return true;
            }
        }
    }

    public static w0 e(w0 w00, w0 w01) {
        int v = w00.a + w01.a;
        int[] arr_v = Arrays.copyOf(w00.b, v);
        System.arraycopy(w01.b, 0, arr_v, w00.a, w01.a);
        Object[] arr_object = Arrays.copyOf(w00.c, v);
        System.arraycopy(w01.c, 0, arr_object, w00.a, w01.a);
        return new w0(v, arr_v, arr_object, true);
    }

    @Override
    public final boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof w0)) {
            return false;
        }
        int v = this.a;
        if(v == ((w0)object0).a) {
            int[] arr_v = this.b;
            int[] arr_v1 = ((w0)object0).b;
            for(int v1 = 0; v1 < v; ++v1) {
                if(arr_v[v1] != arr_v1[v1]) {
                    return false;
                }
            }
            Object[] arr_object = this.c;
            Object[] arr_object1 = ((w0)object0).c;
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

    public final void f(int v, Object object0) {
        this.a();
        this.b(this.a + 1);
        int v1 = this.a;
        this.b[v1] = v;
        this.c[v1] = object0;
        this.a = v1 + 1;
    }

    public final void g(b0 b00) {
        if(this.a != 0) {
            b00.getClass();
            for(int v = 0; v < this.a; ++v) {
                int v1 = this.b[v];
                Object object0 = this.c[v];
                int v2 = v1 >>> 3;
                switch(v1 & 7) {
                    case 0: {
                        b00.f(v2, ((long)(((Long)object0))));
                        break;
                    }
                    case 1: {
                        b00.c(v2, ((long)(((Long)object0))));
                        break;
                    }
                    case 2: {
                        b00.a(v2, ((k)object0));
                        break;
                    }
                    case 3: {
                        ((r)b00.a).N0(v2, 3);
                        ((w0)object0).g(b00);
                        ((r)b00.a).N0(v2, 4);
                        break;
                    }
                    case 5: {
                        b00.b(v2, ((int)(((Integer)object0))));
                        break;
                    }
                    default: {
                        throw new RuntimeException(S.c());
                    }
                }
            }
        }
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

