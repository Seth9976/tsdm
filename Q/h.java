package Q;

import P.c;
import P.e;
import P.f;
import P.j;
import X2.m;
import X2.n;
import X2.o;
import X2.p;
import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.x;
import androidx.datastore.preferences.protobuf.y;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import n1.l;
import z1.i;

public final class h {
    public static final h a;

    static {
        h.a = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final b a(p p0) {
        byte[] arr_b;
        d d2;
        e e0;
        o o0 = new o(p0);
        try {
            e0 = e.o(o0);
        }
        catch(A a0) {
            throw new M.b("Unable to parse preferences proto.", a0);  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
        b b0 = new b(false);
        Q.e[] arr_e = (Q.e[])Arrays.copyOf(new Q.e[0], 0);
        i.e(arr_e, "pairs");
        b0.b();
        if(arr_e.length <= 0) {
            Map map0 = e0.m();
            i.d(map0, "preferencesProto.preferencesMap");
            for(Object object0: map0.entrySet()) {
                String s = (String)((Map.Entry)object0).getKey();
                j j0 = (j)((Map.Entry)object0).getValue();
                i.d(s, "name");
                i.d(j0, "value");
                int v = j0.C();
                switch((v == 0 ? -1 : g.a[P.i.b(v)])) {
                    case -1: {
                        throw new M.b("Value case is null.", null);  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
                    }
                    case 1: {
                        b0.d(new d(s), Boolean.valueOf(j0.t()));
                        continue;
                    }
                    case 2: {
                        b0.d(new d(s), j0.x());
                        continue;
                    }
                    case 3: {
                        b0.d(new d(s), j0.w());
                        continue;
                    }
                    case 4: {
                        b0.d(new d(s), j0.y());
                        continue;
                    }
                    case 5: {
                        b0.d(new d(s), j0.z());
                        continue;
                    }
                    case 6: {
                        d d0 = new d(s);
                        String s1 = j0.A();
                        i.d(s1, "value.string");
                        b0.d(d0, s1);
                        continue;
                    }
                    case 7: {
                        d d1 = new d(s);
                        x x0 = j0.B().n();
                        i.d(x0, "value.stringSet.stringsList");
                        b0.d(d1, l.b0(x0));
                        continue;
                    }
                    case 8: {
                        d2 = new d(s);
                        androidx.datastore.preferences.protobuf.g g0 = j0.u();
                        int v1 = g0.size();
                        if(v1 == 0) {
                            arr_b = y.b;
                        }
                        else {
                            byte[] arr_b1 = new byte[v1];
                            g0.m(arr_b1, v1);
                            arr_b = arr_b1;
                        }
                        break;
                    }
                    case 9: {
                        throw new M.b("Value not set.", null);  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
                    }
                    default: {
                        throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                    }
                }
                i.d(arr_b, "value.bytes.toByteArray()");
                b0.d(d2, arr_b);
            }
            return new b(new LinkedHashMap(b0.a()), true);
        }
        Q.e e1 = arr_e[0];
        throw null;
    }

    public final void b(Object object0, n n0) {
        j j0;
        Map map0 = ((b)object0).a();
        c c0 = e.n();
        for(Object object1: map0.entrySet()) {
            d d0 = (d)((Map.Entry)object1).getKey();
            Object object2 = ((Map.Entry)object1).getValue();
            String s = d0.a;
            if(object2 instanceof Boolean) {
                P.h h0 = j.D();
                h0.c();
                j.q(((j)h0.j), ((Boolean)object2).booleanValue());
                j0 = (j)h0.a();
            }
            else if(object2 instanceof Float) {
                P.h h1 = j.D();
                h1.c();
                j.r(((j)h1.j), ((Number)object2).floatValue());
                j0 = (j)h1.a();
            }
            else if(object2 instanceof Double) {
                P.h h2 = j.D();
                h2.c();
                j.o(((j)h2.j), ((Number)object2).doubleValue());
                j0 = (j)h2.a();
            }
            else if(object2 instanceof Integer) {
                P.h h3 = j.D();
                h3.c();
                j.s(((j)h3.j), ((Number)object2).intValue());
                j0 = (j)h3.a();
            }
            else if(object2 instanceof Long) {
                P.h h4 = j.D();
                h4.c();
                j.l(((j)h4.j), ((Number)object2).longValue());
                j0 = (j)h4.a();
            }
            else if(object2 instanceof String) {
                P.h h5 = j.D();
                h5.c();
                j.m(((j)h5.j), ((String)object2));
                j0 = (j)h5.a();
            }
            else if(object2 instanceof Set) {
                P.h h6 = j.D();
                f f0 = P.g.o();
                i.c(object2, "null cannot be cast to non-null type kotlin.collections.Set<kotlin.String>");
                f0.c();
                P.g.l(((P.g)f0.j), ((Set)object2));
                h6.c();
                j.n(((j)h6.j), ((P.g)f0.a()));
                j0 = (j)h6.a();
            }
            else {
                if(!(object2 instanceof byte[])) {
                    throw new IllegalStateException("PreferencesSerializer does not support type: " + object2.getClass().getName());
                }
                P.h h7 = j.D();
                androidx.datastore.preferences.protobuf.g g0 = androidx.datastore.preferences.protobuf.g.l(((byte[])object2), 0, ((byte[])object2).length);
                h7.c();
                j.p(((j)h7.j), g0);
                j0 = (j)h7.a();
            }
            c0.getClass();
            s.getClass();
            c0.c();
            e.l(((e)c0.j)).put(s, j0);
        }
        e e0 = (e)c0.a();
        m m0 = new m(n0);
        int v = e0.a(null);
        if(v > 0x1000) {
            v = 0x1000;
        }
        androidx.datastore.preferences.protobuf.m m1 = new androidx.datastore.preferences.protobuf.m(m0, v);
        e0.b(m1);
        if(m1.i > 0) {
            m1.A0();
        }
    }
}

