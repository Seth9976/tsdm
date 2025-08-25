package androidx.datastore.preferences.protobuf;

import java.util.Arrays;
import java.util.List;

public abstract class X {
    public static final Class a;
    public static final e0 b;
    public static final e0 c;

    static {
        Class class1;
        Class class0;
        e0 e00 = null;
        try {
            class0 = null;
            class0 = Class.forName("androidx.datastore.preferences.protobuf.GeneratedMessage");
        }
        catch(Throwable unused_ex) {
        }
        try {
            X.a = class0;
            class1 = null;
            class1 = Class.forName("androidx.datastore.preferences.protobuf.UnknownFieldSetSchema");
        }
        catch(Throwable unused_ex) {
        }
        if(class1 != null) {
            try {
                e00 = (e0)class1.getConstructor().newInstance();
            }
            catch(Throwable unused_ex) {
            }
        }
        X.b = e00;
        X.c = new e0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static int a(List list0) {
        int v = list0.size();
        if(v == 0) {
            return 0;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += m.z0(((int)(((Integer)list0.get(v1)))));
        }
        return v2;
    }

    public static int b(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : (m.x0(v) + 4) * v1;
    }

    public static int c(int v, List list0) {
        int v1 = list0.size();
        return v1 == 0 ? 0 : (m.x0(v) + 8) * v1;
    }

    public static int d(List list0) {
        int v = list0.size();
        if(v == 0) {
            return 0;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += m.z0(((int)(((Integer)list0.get(v1)))));
        }
        return v2;
    }

    public static int e(List list0) {
        int v = list0.size();
        if(v == 0) {
            return 0;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += m.z0(((long)(((Long)list0.get(v1)))));
        }
        return v2;
    }

    public static int f(List list0) {
        int v = list0.size();
        if(v == 0) {
            return 0;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            int v3 = (int)(((Integer)list0.get(v1)));
            v2 += m.y0(v3 >> 0x1F ^ v3 << 1);
        }
        return v2;
    }

    public static int g(List list0) {
        int v = list0.size();
        if(v == 0) {
            return 0;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            long v3 = (long)(((Long)list0.get(v1)));
            v2 += m.z0(v3 >> 0x3F ^ v3 << 1);
        }
        return v2;
    }

    public static int h(List list0) {
        int v = list0.size();
        if(v == 0) {
            return 0;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += m.y0(((int)(((Integer)list0.get(v1)))));
        }
        return v2;
    }

    public static int i(List list0) {
        int v = list0.size();
        if(v == 0) {
            return 0;
        }
        int v2 = 0;
        for(int v1 = 0; v1 < v; ++v1) {
            v2 += m.z0(((long)(((Long)list0.get(v1)))));
        }
        return v2;
    }

    public static Object j(Object object0, int v, x x0, Object object1, e0 e00) {
        return object1;
    }

    public static void k(e0 e00, Object object0, Object object1) {
        e00.getClass();
        d0 d00 = ((w)object0).unknownFields;
        d0 d01 = ((w)object1).unknownFields;
        d0 d02 = d0.f;
        if(!d02.equals(d01)) {
            if(d02.equals(d00)) {
                int v = d00.a + d01.a;
                int[] arr_v = Arrays.copyOf(d00.b, v);
                System.arraycopy(d01.b, 0, arr_v, d00.a, d01.a);
                Object[] arr_object = Arrays.copyOf(d00.c, v);
                System.arraycopy(d01.c, 0, arr_object, d00.a, d01.a);
                d00 = new d0(v, arr_v, arr_object, true);
            }
            else {
                d00.getClass();
                if(!d01.equals(d02)) {
                    if(!d00.e) {
                        throw new UnsupportedOperationException();
                    }
                    int v1 = d00.a + d01.a;
                    d00.a(v1);
                    System.arraycopy(d01.b, 0, d00.b, d00.a, d01.a);
                    System.arraycopy(d01.c, 0, d00.c, d00.a, d01.a);
                    d00.a = v1;
                }
            }
        }
        ((w)object0).unknownFields = d00;
    }

    // 去混淆评级： 低(20)
    public static boolean l(Object object0, Object object1) {
        return object0 == object1 || object0 != null && object0.equals(object1);
    }

    public static void m(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Boolean)list0.get(v2)).getClass();
                    ++v3;
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.C0(((byte)((Boolean)list0.get(v1)).booleanValue()));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.E0(v, ((Boolean)list0.get(v1)).booleanValue());
                ++v1;
            }
        }
    }

    public static void n(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Double)list0.get(v2)).getClass();
                    v3 += 8;
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.K0(Double.doubleToRawLongBits(((double)(((Double)list0.get(v1))))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                double f1 = (double)(((Double)list0.get(v1)));
                m0.getClass();
                m0.J0(v, Double.doubleToRawLongBits(f1));
                ++v1;
            }
        }
    }

    public static void o(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += m.z0(((int)(((Integer)list0.get(v2)))));
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.M0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.L0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void p(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Integer)list0.get(v2)).getClass();
                    v3 += 4;
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.I0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.H0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void q(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Long)list0.get(v2)).getClass();
                    v3 += 8;
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.K0(((long)(((Long)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.J0(v, ((long)(((Long)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void r(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Float)list0.get(v2)).getClass();
                    v3 += 4;
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.I0(Float.floatToRawIntBits(((float)(((Float)list0.get(v1))))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                float f1 = (float)(((Float)list0.get(v1)));
                m0.getClass();
                m0.H0(v, Float.floatToRawIntBits(f1));
                ++v1;
            }
        }
    }

    public static void s(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += m.z0(((int)(((Integer)list0.get(v2)))));
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.M0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.L0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void t(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += m.z0(((long)(((Long)list0.get(v2)))));
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.U0(((long)(((Long)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.T0(v, ((long)(((Long)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void u(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Integer)list0.get(v2)).getClass();
                    v3 += 4;
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.I0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.H0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void v(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    ((Long)list0.get(v2)).getClass();
                    v3 += 8;
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.K0(((long)(((Long)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.J0(v, ((long)(((Long)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void w(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    int v4 = (int)(((Integer)list0.get(v2)));
                    v3 += m.y0(v4 >> 0x1F ^ v4 << 1);
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    int v5 = (int)(((Integer)list0.get(v1)));
                    m0.S0(v5 >> 0x1F ^ v5 << 1);
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                int v6 = (int)(((Integer)list0.get(v1)));
                m0.R0(v, v6 >> 0x1F ^ v6 << 1);
                ++v1;
            }
        }
    }

    public static void x(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    long v4 = (long)(((Long)list0.get(v2)));
                    v3 += m.z0(v4 >> 0x3F ^ v4 << 1);
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    long v5 = (long)(((Long)list0.get(v1)));
                    m0.U0(v5 >> 0x3F ^ v5 << 1);
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                long v6 = (long)(((Long)list0.get(v1)));
                m0.T0(v, v6 >> 0x3F ^ v6 << 1);
                ++v1;
            }
        }
    }

    public static void y(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += m.y0(((int)(((Integer)list0.get(v2)))));
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.S0(((int)(((Integer)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.R0(v, ((int)(((Integer)list0.get(v1)))));
                ++v1;
            }
        }
    }

    public static void z(int v, List list0, F f0, boolean z) {
        if(list0 != null && !list0.isEmpty()) {
            m m0 = (m)f0.a;
            int v1 = 0;
            if(z) {
                m0.Q0(v, 2);
                int v3 = 0;
                for(int v2 = 0; v2 < list0.size(); ++v2) {
                    v3 += m.z0(((long)(((Long)list0.get(v2)))));
                }
                m0.S0(v3);
                while(v1 < list0.size()) {
                    m0.U0(((long)(((Long)list0.get(v1)))));
                    ++v1;
                }
                return;
            }
            while(v1 < list0.size()) {
                m0.T0(v, ((long)(((Long)list0.get(v1)))));
                ++v1;
            }
        }
    }
}

