package q2;

import C2.f;
import K1.k;
import Q1.C;
import java.util.ArrayList;
import java.util.List;
import n1.l;
import n1.m;
import z1.i;

public final class h {
    public static final h a;

    static {
        h.a = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final b a(List list0, C c0, k k0) {
        List list1 = l.Z(list0);
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list1) {
            g g0 = this.b(null, object0);
            if(g0 != null) {
                arrayList0.add(g0);
            }
        }
        return c0 != null ? new w(arrayList0, c0.l.q(k0)) : new b(arrayList0, new f(k0, 23));
    }

    public final g b(C c0, Object object0) {
        if(object0 instanceof Byte) {
            return new d(((Number)object0).byteValue());
        }
        if(object0 instanceof Short) {
            return new u(((Number)object0).shortValue());
        }
        if(object0 instanceof Integer) {
            return new q2.k(((Number)object0).intValue());
        }
        if(object0 instanceof Long) {
            return new s(((Number)object0).longValue());
        }
        if(object0 instanceof Character) {
            ((Character)object0).getClass();
            return new e(((Character)object0));  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
        }
        if(object0 instanceof Float) {
            return new c(((Number)object0).floatValue());
        }
        if(object0 instanceof Double) {
            return new c(((Number)object0).doubleValue());
        }
        if(object0 instanceof Boolean) {
            ((Boolean)object0).getClass();
            return new c(((Boolean)object0));
        }
        if(object0 instanceof String) {
            i.e(((String)object0), "value");
            return new v(((String)object0));  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
        }
        List list0 = n1.u.i;
        int v = 0;
        if(object0 instanceof byte[]) {
            i.e(((byte[])object0), "<this>");
            if(((byte[])object0).length != 0) {
                if(((byte[])object0).length != 1) {
                    list0 = new ArrayList(((byte[])object0).length);
                    while(v < ((byte[])object0).length) {
                        ((ArrayList)list0).add(((byte)((byte[])object0)[v]));
                        ++v;
                    }
                    return this.a(list0, c0, k.p);
                }
                list0 = m.j(((byte)((byte[])object0)[0]));
            }
            return this.a(list0, c0, k.p);
        }
        if(object0 instanceof short[]) {
            i.e(((short[])object0), "<this>");
            if(((short[])object0).length != 0) {
                if(((short[])object0).length != 1) {
                    list0 = new ArrayList(((short[])object0).length);
                    while(v < ((short[])object0).length) {
                        ((ArrayList)list0).add(((short)((short[])object0)[v]));
                        ++v;
                    }
                    return this.a(list0, c0, k.q);
                }
                list0 = m.j(((short)((short[])object0)[0]));
            }
            return this.a(list0, c0, k.q);
        }
        if(object0 instanceof int[]) {
            i.e(((int[])object0), "<this>");
            if(((int[])object0).length != 0) {
                if(((int[])object0).length != 1) {
                    list0 = new ArrayList(((int[])object0).length);
                    while(v < ((int[])object0).length) {
                        ((ArrayList)list0).add(((int)((int[])object0)[v]));
                        ++v;
                    }
                    return this.a(list0, c0, k.r);
                }
                list0 = m.j(((int)((int[])object0)[0]));
            }
            return this.a(list0, c0, k.r);
        }
        if(object0 instanceof long[]) {
            i.e(((long[])object0), "<this>");
            if(((long[])object0).length != 0) {
                if(((long[])object0).length != 1) {
                    list0 = new ArrayList(((long[])object0).length);
                    while(v < ((long[])object0).length) {
                        ((ArrayList)list0).add(((long)((long[])object0)[v]));
                        ++v;
                    }
                    return this.a(list0, c0, k.t);
                }
                list0 = m.j(((long)((long[])object0)[0]));
            }
            return this.a(list0, c0, k.t);
        }
        if(object0 instanceof char[]) {
            i.e(((char[])object0), "<this>");
            if(((char[])object0).length != 0) {
                if(((char[])object0).length != 1) {
                    list0 = new ArrayList(((char[])object0).length);
                    while(v < ((char[])object0).length) {
                        ((ArrayList)list0).add(Character.valueOf(((char[])object0)[v]));
                        ++v;
                    }
                    return this.a(list0, c0, k.o);
                }
                list0 = m.j(Character.valueOf(((char[])object0)[0]));
            }
            return this.a(list0, c0, k.o);
        }
        if(object0 instanceof float[]) {
            i.e(((float[])object0), "<this>");
            if(((float[])object0).length != 0) {
                if(((float[])object0).length != 1) {
                    list0 = new ArrayList(((float[])object0).length);
                    while(v < ((float[])object0).length) {
                        ((ArrayList)list0).add(((float)((float[])object0)[v]));
                        ++v;
                    }
                    return this.a(list0, c0, k.s);
                }
                list0 = m.j(((float)((float[])object0)[0]));
            }
            return this.a(list0, c0, k.s);
        }
        if(object0 instanceof double[]) {
            i.e(((double[])object0), "<this>");
            if(((double[])object0).length != 0) {
                if(((double[])object0).length != 1) {
                    list0 = new ArrayList(((double[])object0).length);
                    while(v < ((double[])object0).length) {
                        ((ArrayList)list0).add(((double)((double[])object0)[v]));
                        ++v;
                    }
                    return this.a(list0, c0, k.u);
                }
                list0 = m.j(((double)((double[])object0)[0]));
            }
            return this.a(list0, c0, k.u);
        }
        if(object0 instanceof boolean[]) {
            i.e(((boolean[])object0), "<this>");
            if(((boolean[])object0).length != 0) {
                if(((boolean[])object0).length != 1) {
                    list0 = new ArrayList(((boolean[])object0).length);
                    while(v < ((boolean[])object0).length) {
                        ((ArrayList)list0).add(Boolean.valueOf(((boolean[])object0)[v]));
                        ++v;
                    }
                    return this.a(list0, c0, k.n);
                }
                list0 = m.j(Boolean.valueOf(((boolean[])object0)[0]));
            }
            return this.a(list0, c0, k.n);
        }
        return object0 == null ? new t(null) : null;  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
    }
}

