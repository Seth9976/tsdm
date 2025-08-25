package com.google.protobuf;

import java.util.List;

public abstract class u0 {
    public static final Class a;
    public static final x0 b;
    public static final x0 c;
    public static final x0 d;

    static {
        Class class0 = null;
        try {
            class0 = Class.forName("com.google.protobuf.GeneratedMessageV3");
        }
        catch(Throwable unused_ex) {
        }
        u0.a = class0;
        u0.b = u0.w(false);
        u0.c = u0.w(true);
        u0.d = new x0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static void A(int v, List list0, b0 b00) {
        if(list0 != null && !list0.isEmpty()) {
            b00.getClass();
            for(int v1 = 0; v1 < list0.size(); ++v1) {
                k k0 = (k)list0.get(v1);
                ((r)b00.a).E0(v, k0);
            }
        }
    }

    public static void B(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Double)list0.get(v2)).getClass();
                    v3 += 8;
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.I0(Double.doubleToRawLongBits(((double)(((Double)list0.get(v1))))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                double f = (double)(((Double)list0.get(v1)));
                r0.getClass();
                r0.H0(v, Double.doubleToRawLongBits(f));
                ++v1;
            }
        }
    }

    public static void C(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += r.v0(((int)(((Integer)list0.get(v2)))));
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.K0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.J0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void D(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Integer)list0.get(v2)).getClass();
                    v3 += 4;
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.G0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.F0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void E(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Long)list0.get(v2)).getClass();
                    v3 += 8;
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.I0(((long)(((Long)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.H0(v, ((long)(((Long)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void F(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Float)list0.get(v2)).getClass();
                    v3 += 4;
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.G0(Float.floatToRawIntBits(((float)(((Float)list0.get(v1))))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                float f = (float)(((Float)list0.get(v1)));
                r0.getClass();
                r0.F0(v, Float.floatToRawIntBits(f));
                ++v1;
            }
        }
    }

    public static void G(int v, List list0, b0 b00, t0 t00) {
        if(list0 != null && !list0.isEmpty()) {
            b00.getClass();
            for(int v1 = 0; v1 < list0.size(); ++v1) {
                b00.d(v, list0.get(v1), t00);
            }
        }
    }

    public static void H(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += r.v0(((int)(((Integer)list0.get(v2)))));
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.K0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.J0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void I(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += r.A0(((long)(((Long)list0.get(v2)))));
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.R0(((long)(((Long)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.Q0(v, ((long)(((Long)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void J(int v, List list0, b0 b00, t0 t00) {
        if(list0 != null && !list0.isEmpty()) {
            b00.getClass();
            for(int v1 = 0; v1 < list0.size(); ++v1) {
                b00.g(v, list0.get(v1), t00);
            }
        }
    }

    public static void K(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Integer)list0.get(v2)).getClass();
                    v3 += 4;
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.G0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.F0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void L(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Long)list0.get(v2)).getClass();
                    v3 += 8;
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.I0(((long)(((Long)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.H0(v, ((long)(((Long)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void M(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    int v4 = (int)(((Integer)list0.get(v2)));
                    v3 += r.z0(v4 >> 0x1F ^ v4 << 1);
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    int v5 = (int)(((Integer)list0.get(v1)));
                    r0.P0(v5 >> 0x1F ^ v5 << 1);
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                int v6 = (int)(((Integer)list0.get(v1)));
                r0.O0(v, v6 >> 0x1F ^ v6 << 1);
                ++v1;
            }
        }
    }

    public static void N(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    long v4 = (long)(((Long)list0.get(v2)));
                    v3 += r.A0(v4 >> 0x3F ^ v4 << 1);
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    long v5 = (long)(((Long)list0.get(v1)));
                    r0.R0(v5 >> 0x3F ^ v5 << 1);
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                long v6 = (long)(((Long)list0.get(v1)));
                r0.Q0(v, v6 >> 0x3F ^ v6 << 1);
                ++v1;
            }
        }
    }

    public static void O(int v, List list0, b0 b00) {
        if(list0 != null && !list0.isEmpty()) {
            b00.getClass();
            r r0 = (r)b00.a;
            int v1 = 0;
            if(list0 instanceof V) {
                while(v1 < list0.size()) {
                    Object object0 = ((V)list0).e(v1);
                    if(object0 instanceof String) {
                        r0.M0(v, ((String)object0));
                    }
                    else {
                        r0.E0(v, ((k)object0));
                    }
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.M0(v, ((String)list0.get(v1)));
                ++v1;
            }
        }
    }

    public static void P(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += r.z0(((int)(((Integer)list0.get(v2)))));
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.P0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.O0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void Q(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += r.A0(((long)(((Long)list0.get(v2)))));
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.R0(((long)(((Long)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.Q0(v, ((long)(((Long)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static int a(int v, List list0) {
        int v1 = list0.size();
        if(v1 == 0) {
            return 0;
        }
        int v3 = r.x0(v) * v1;
        for(int v2 = 0; v2 < list0.size(); ++v2) {
            v3 += r.r0(((k)list0.get(v2)));
        }
        return v3;
    }

    public static int b(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : r.x0(v) * v1 + u0.c(list0);
    }

    public static int c(List list0) {
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof H) {
            int v2 = 0;
            while(v1 < v) {
                ((H)list0).l(v1);
                v2 += r.v0(((H)list0).j[v1]);
                ++v1;
            }
            return v2;
        }
        int v3 = 0;
        while(v1 < v) {
            v3 += r.v0(((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
        return v3;
    }

    public static int d(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : r.s0(v) * v1;
    }

    public static int e(List list0) {
        return list0.size() * 4;
    }

    public static int f(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : r.t0(v) * v1;
    }

    public static int g(List list0) {
        return list0.size() * 8;
    }

    public static int h(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : r.x0(v) * v1 + u0.i(list0);
    }

    public static int i(List list0) {
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof H) {
            int v2 = 0;
            while(v1 < v) {
                ((H)list0).l(v1);
                v2 += r.v0(((H)list0).j[v1]);
                ++v1;
            }
            return v2;
        }
        int v3 = 0;
        while(v1 < v) {
            v3 += r.v0(((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
        return v3;
    }

    public static int j(int v, List list0) {
        return list0.size() == 0 ? 0 : r.x0(v) * list0.size() + u0.k(list0);
    }

    public static int k(List list0) {
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof Z) {
            int v2 = 0;
            while(v1 < v) {
                ((Z)list0).l(v1);
                v2 += r.A0(((Z)list0).j[v1]);
                ++v1;
            }
            return v2;
        }
        int v3 = 0;
        while(v1 < v) {
            v3 += r.A0(((long)(((Long)list0.get(v1)))));
            ++v1;
        }
        return v3;
    }

    public static int l(int v, List list0, t0 t00) {
        int v1 = list0.size();
        if(v1 == 0) {
            return 0;
        }
        int v3 = r.x0(v) * v1;
        for(int v2 = 0; v2 < v1; ++v2) {
            int v4 = ((c)(((h0)list0.get(v2)))).getSerializedSize(t00);
            v3 += r.z0(v4) + v4;
        }
        return v3;
    }

    public static int m(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : r.x0(v) * v1 + u0.n(list0);
    }

    public static int n(List list0) {
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof H) {
            int v2 = 0;
            while(v1 < v) {
                ((H)list0).l(v1);
                int v3 = ((H)list0).j[v1];
                v2 += r.z0(v3 >> 0x1F ^ v3 << 1);
                ++v1;
            }
            return v2;
        }
        int v4 = 0;
        while(v1 < v) {
            int v5 = (int)(((Integer)list0.get(v1)));
            v4 += r.z0(v5 >> 0x1F ^ v5 << 1);
            ++v1;
        }
        return v4;
    }

    public static int o(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : r.x0(v) * v1 + u0.p(list0);
    }

    public static int p(List list0) {
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof Z) {
            int v2 = 0;
            while(v1 < v) {
                ((Z)list0).l(v1);
                long v3 = ((Z)list0).j[v1];
                v2 += r.A0(v3 >> 0x3F ^ v3 << 1);
                ++v1;
            }
            return v2;
        }
        int v4 = 0;
        while(v1 < v) {
            long v5 = (long)(((Long)list0.get(v1)));
            v4 += r.A0(v5 >> 0x3F ^ v5 << 1);
            ++v1;
        }
        return v4;
    }

    public static int q(int v, List list0) {
        int v1 = list0.size();
        int v2 = 0;
        if(v1 == 0) {
            return 0;
        }
        int v3 = r.x0(v) * v1;
        if(list0 instanceof V) {
            while(v2 < v1) {
                Object object0 = ((V)list0).e(v2);
                v3 = (object0 instanceof k ? r.r0(((k)object0)) : r.w0(((String)object0))) + v3;
                ++v2;
            }
            return v3;
        }
        while(v2 < v1) {
            Object object1 = list0.get(v2);
            v3 = (object1 instanceof k ? r.r0(((k)object1)) : r.w0(((String)object1))) + v3;
            ++v2;
        }
        return v3;
    }

    public static int r(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : r.x0(v) * v1 + u0.s(list0);
    }

    public static int s(List list0) {
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof H) {
            int v2 = 0;
            while(v1 < v) {
                ((H)list0).l(v1);
                v2 += r.z0(((H)list0).j[v1]);
                ++v1;
            }
            return v2;
        }
        int v3 = 0;
        while(v1 < v) {
            v3 += r.z0(((int)(((Integer)list0.get(v1)))));
            ++v1;
        }
        return v3;
    }

    public static int t(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : r.x0(v) * v1 + u0.u(list0);
    }

    public static int u(List list0) {
        int v = list0.size();
        int v1 = 0;
        if(v == 0) {
            return 0;
        }
        if(list0 instanceof Z) {
            int v2 = 0;
            while(v1 < v) {
                ((Z)list0).l(v1);
                v2 += r.A0(((Z)list0).j[v1]);
                ++v1;
            }
            return v2;
        }
        int v3 = 0;
        while(v1 < v) {
            v3 += r.A0(((long)(((Long)list0.get(v1)))));
            ++v1;
        }
        return v3;
    }

    public static Object v(Object object0, int v, List list0, Object object1, x0 x00) {
        return object1;
    }

    public static x0 w(boolean z) {
        Class class0 = null;
        try {
            class0 = Class.forName("com.google.protobuf.UnknownFieldSetSchema");
        }
        catch(Throwable unused_ex) {
        }
        if(class0 != null) {
            try {
                return (x0)class0.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z));
            }
            catch(Throwable unused_ex) {
            }
        }
        return null;
    }

    public static void x(x0 x00, Object object0, Object object1) {
        x00.getClass();
        w0 w00 = ((G)object0).unknownFields;
        w0 w01 = ((G)object1).unknownFields;
        w0 w02 = w0.f;
        if(!w02.equals(w01)) {
            if(w02.equals(w00)) {
                w00 = w0.e(w00, w01);
            }
            else {
                w00.getClass();
                if(!w01.equals(w02)) {
                    w00.a();
                    int v = w00.a + w01.a;
                    w00.b(v);
                    System.arraycopy(w01.b, 0, w00.b, w00.a, w01.a);
                    System.arraycopy(w01.c, 0, w00.c, w00.a, w01.a);
                    w00.a = v;
                }
            }
        }
        ((G)object0).unknownFields = w00;
    }

    // 去混淆评级： 低(20)
    public static boolean y(Object object0, Object object1) {
        return object0 == object1 || object0 != null && object0.equals(object1);
    }

    public static void z(int v, List list0, b0 b00, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            r r0 = (r)b00.a;
            int v1 = 0;
            if(z) {
                r0.N0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Boolean)list0.get(v2)).getClass();
                    ++v3;
                }
                r0.P0(v3);
                while(v1 < list0.size()) {
                    r0.C0(((byte)((Boolean)list0.get(v1)).booleanValue()));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                r0.D0(v, ((Boolean)list0.get(v1)).booleanValue());
                ++v1;
            }
        }
    }
}

