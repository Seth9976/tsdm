package m2;

import j..util.DesugarCollections;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;

public final class i {
    public final A a;
    public boolean b;
    public static final i c;

    static {
        i.c = new i(0);
    }

    public i() {
        this.a = new A(16);
    }

    public i(int v) {
        this.a = new A(0);
        this.f();
    }

    public final void a(m m0, Object object0) {
        List list0;
        if(!m0.k) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        i.j(m0.j, object0);
        A a0 = this.a;
        Object object1 = a0.get(m0);
        if(object1 == null) {
            list0 = new ArrayList();
            a0.e(m0, list0);
        }
        else {
            list0 = (List)object1;
        }
        list0.add(object0);
    }

    public final i b() {
        i i0 = new i();
        for(int v = 0; true; ++v) {
            A a0 = this.a;
            if(v >= a0.j.size()) {
                break;
            }
            Map.Entry map$Entry0 = (Map.Entry)a0.j.get(v);
            i0.i(((m)map$Entry0.getKey()), map$Entry0.getValue());
        }
        for(Object object0: a0.c()) {
            i0.i(((m)((Map.Entry)object0).getKey()), ((Map.Entry)object0).getValue());
        }
        return i0;
    }

    public static int c(M m0, Object object0) {
        switch(m0.ordinal()) {
            case 0: {
                ((Double)object0).getClass();
                return 8;
            }
            case 1: {
                ((Float)object0).getClass();
                return 4;
            }
            case 2: {
                return f.h(((long)(((Long)object0))));
            }
            case 3: {
                return f.h(((long)(((Long)object0))));
            }
            case 4: {
                return f.d(((int)(((Integer)object0))));
            }
            case 5: {
                ((Long)object0).getClass();
                return 8;
            }
            case 6: {
                ((Integer)object0).getClass();
                return 4;
            }
            case 7: {
                ((Boolean)object0).getClass();
                return 1;
            }
            case 8: {
                String s = (String)object0;
                try {
                    byte[] arr_b = s.getBytes("UTF-8");
                    return f.g(arr_b.length) + arr_b.length;
                }
                catch(UnsupportedEncodingException unsupportedEncodingException0) {
                    throw new RuntimeException("UTF-8 not supported.", unsupportedEncodingException0);
                }
            }
            case 9: {
                return ((a)object0).a();
            }
            case 10: {
                return f.f(((a)object0));
            }
            case 11: {
                return object0 instanceof d ? ((d)object0).size() + f.g(((d)object0).size()) : f.g(((byte[])object0).length) + ((byte[])object0).length;
            }
            case 12: {
                return f.g(((int)(((Integer)object0))));
            }
            case 13: {
                return object0 instanceof p ? f.d(((p)object0).a()) : f.d(((int)(((Integer)object0))));
            }
            case 14: {
                ((Integer)object0).getClass();
                return 4;
            }
            case 15: {
                ((Long)object0).getClass();
                return 8;
            }
            case 16: {
                int v = (int)(((Integer)object0));
                return f.g(v >> 0x1F ^ v << 1);
            }
            case 17: {
                long v1 = (long)(((Long)object0));
                return f.h(v1 >> 0x3F ^ v1 << 1);
            }
            default: {
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
            }
        }
    }

    @Override
    public final Object clone() {
        return this.b();
    }

    public static int d(m m0, Object object0) {
        M m1 = m0.j;
        int v = m0.i;
        if(m0.k) {
            int v1 = 0;
            for(Object object1: ((List)object0)) {
                v1 += i.c(m1, object1) + (m1 == M.m ? f.i(v) * 2 : f.i(v));
            }
            return v1;
        }
        return i.c(m1, object0) + (m1 == M.m ? f.i(v) * 2 : f.i(v));
    }

    public static boolean e(Map.Entry map$Entry0) {
        m m0 = (m)map$Entry0.getKey();
        if(m0.j.i == N.r) {
            if(m0.k) {
                Iterator iterator0 = ((List)map$Entry0.getValue()).iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        return true;
                    }
                    Object object0 = iterator0.next();
                    if(((a)object0).isInitialized()) {
                        continue;
                    }
                    return false;
                }
            }
            Object object1 = map$Entry0.getValue();
            if(!(object1 instanceof a)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            return ((a)object1).isInitialized();
        }
        return true;
    }

    public final void f() {
        if(this.b) {
            return;
        }
        A a0 = this.a;
        if(!a0.l) {
            for(int v = 0; v < a0.j.size(); ++v) {
                Map.Entry map$Entry0 = (Map.Entry)a0.j.get(v);
                if(((m)map$Entry0.getKey()).k) {
                    map$Entry0.setValue(DesugarCollections.unmodifiableList(((List)map$Entry0.getValue())));
                }
            }
            for(Object object0: a0.c()) {
                Map.Entry map$Entry1 = (Map.Entry)object0;
                if(((m)map$Entry1.getKey()).k) {
                    map$Entry1.setValue(DesugarCollections.unmodifiableList(((List)map$Entry1.getValue())));
                }
            }
        }
        if(!a0.l) {
            a0.k = a0.k.isEmpty() ? Collections.EMPTY_MAP : DesugarCollections.unmodifiableMap(a0.k);
            a0.l = true;
        }
        this.b = true;
    }

    public final void g(Map.Entry map$Entry0) {
        m m0 = (m)map$Entry0.getKey();
        byte[] arr_b = map$Entry0.getValue();
        A a0 = this.a;
        if(m0.k) {
            ArrayList arrayList0 = a0.get(m0);
            if(arrayList0 == null) {
                arrayList0 = new ArrayList();
            }
            for(byte[] arr_b1: ((List)arr_b)) {
                if(arr_b1 instanceof byte[]) {
                    byte[] arr_b2 = new byte[arr_b1.length];
                    System.arraycopy(arr_b1, 0, arr_b2, 0, arr_b1.length);
                    arr_b1 = arr_b2;
                }
                arrayList0.add(arr_b1);
            }
            a0.e(m0, arrayList0);
            return;
        }
        if(m0.j.i == N.r) {
            Object object0 = a0.get(m0);
            if(object0 == null) {
                if(arr_b instanceof byte[]) {
                    byte[] arr_b3 = new byte[arr_b.length];
                    System.arraycopy(arr_b, 0, arr_b3, 0, arr_b.length);
                    arr_b = arr_b3;
                }
                a0.e(m0, arr_b);
                return;
            }
            a0.e(m0, ((a)object0).c().c(((o)(((a)arr_b)))).a());
            return;
        }
        if(arr_b instanceof byte[]) {
            byte[] arr_b4 = new byte[arr_b.length];
            System.arraycopy(arr_b, 0, arr_b4, 0, arr_b.length);
            arr_b = arr_b4;
        }
        a0.e(m0, arr_b);
    }

    public static Object h(e e0, M m0) {
        boolean z = true;
        switch(m0.ordinal()) {
            case 0: {
                return Double.longBitsToDouble(e0.j());
            }
            case 1: {
                return Float.intBitsToFloat(e0.i());
            }
            case 2: {
                return e0.l();
            }
            case 3: {
                return e0.l();
            }
            case 4: {
                return e0.k();
            }
            case 5: {
                return e0.j();
            }
            case 6: {
                return e0.i();
            }
            case 7: {
                if(e0.l() == 0L) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
            case 8: {
                int v = e0.k();
                int v1 = e0.d;
                if(v <= e0.b - v1 && v > 0) {
                    String s = new String(e0.a, v1, v, "UTF-8");
                    e0.d += v;
                    return s;
                }
                return v == 0 ? "" : new String(e0.h(v), "UTF-8");
            }
            case 9: {
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            }
            case 10: {
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            }
            case 11: {
                return e0.e();
            }
            case 12: {
                return e0.k();
            }
            case 13: {
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            }
            case 14: {
                return e0.i();
            }
            case 15: {
                return e0.j();
            }
            case 16: {
                int v2 = e0.k();
                return (int)(-(v2 & 1) ^ v2 >>> 1);
            }
            case 17: {
                long v3 = e0.l();
                return (long)(-(v3 & 1L) ^ v3 >>> 1);
            }
            default: {
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
            }
        }
    }

    public final void i(m m0, Object object0) {
        M m1 = m0.j;
        if(m0.k) {
            if(!(object0 instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList0 = new ArrayList();
            arrayList0.addAll(((List)object0));
            for(Object object1: arrayList0) {
                i.j(m1, object1);
            }
            object0 = arrayList0;
        }
        else {
            i.j(m1, object0);
        }
        this.a.e(m0, object0);
    }

    public static void j(M m0, Object object0) {
        object0.getClass();
        boolean z = true;
        boolean z1 = false;
        switch(m0.i.ordinal()) {
            case 0: {
                z1 = object0 instanceof Integer;
                break;
            }
            case 1: {
                z1 = object0 instanceof Long;
                break;
            }
            case 2: {
                z1 = object0 instanceof Float;
                break;
            }
            case 3: {
                z1 = object0 instanceof Double;
                break;
            }
            case 4: {
                z1 = object0 instanceof Boolean;
                break;
            }
            case 5: {
                z1 = object0 instanceof String;
                break;
            }
            case 6: {
                if(!(object0 instanceof d) && !(object0 instanceof byte[])) {
                    z = false;
                }
                z1 = z;
                break;
            }
            case 7: {
                if(!(object0 instanceof Integer) && !(object0 instanceof p)) {
                    z = false;
                }
                z1 = z;
                break;
            }
            case 8: {
                z1 = object0 instanceof a;
            }
        }
        if(!z1) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
        }
    }

    public static void k(f f0, M m0, Object object0) {
        switch(m0.ordinal()) {
            case 0: {
                f0.getClass();
                f0.w(Double.doubleToRawLongBits(((double)(((Double)object0)))));
                return;
            }
            case 1: {
                f0.getClass();
                f0.v(Float.floatToRawIntBits(((float)(((Float)object0)))));
                return;
            }
            case 2: {
                f0.y(((long)(((Long)object0))));
                return;
            }
            case 3: {
                f0.y(((long)(((Long)object0))));
                return;
            }
            case 4: {
                f0.p(((int)(((Integer)object0))));
                return;
            }
            case 5: {
                f0.w(((long)(((Long)object0))));
                return;
            }
            case 6: {
                f0.v(((int)(((Integer)object0))));
                return;
            }
            case 7: {
                f0.s(((int)((Boolean)object0).booleanValue()));
                return;
            }
            case 8: {
                f0.getClass();
                byte[] arr_b = ((String)object0).getBytes("UTF-8");
                f0.x(arr_b.length);
                f0.u(arr_b);
                return;
            }
            case 9: {
                f0.getClass();
                ((a)object0).d(f0);
                return;
            }
            case 10: {
                f0.r(((a)object0));
                return;
            }
            case 11: {
                if(object0 instanceof d) {
                    f0.getClass();
                    f0.x(((d)object0).size());
                    f0.t(((d)object0));
                    return;
                }
                f0.getClass();
                f0.x(((byte[])object0).length);
                f0.u(((byte[])object0));
                return;
            }
            case 12: {
                f0.x(((int)(((Integer)object0))));
                return;
            }
            case 13: {
                if(object0 instanceof p) {
                    f0.p(((p)object0).a());
                    return;
                }
                f0.p(((int)(((Integer)object0))));
                return;
            }
            case 14: {
                f0.v(((int)(((Integer)object0))));
                return;
            }
            case 15: {
                f0.w(((long)(((Long)object0))));
                return;
            }
            case 16: {
                int v = (int)(((Integer)object0));
                f0.x(v >> 0x1F ^ v << 1);
                return;
            }
            case 17: {
                long v1 = (long)(((Long)object0));
                f0.y(v1 >> 0x3F ^ v1 << 1);
            }
        }
    }
}

