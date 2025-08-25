package e2;

import A2.m;
import C2.B;
import C2.O;
import C2.P;
import C2.q;
import C2.x;
import D2.b;
import D2.g;
import E1.C;
import N1.N;
import N1.Q;
import N1.w;
import N1.z;
import Q1.U;
import Q1.k;
import S0.s;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Build.VERSION;
import android.provider.Settings.Secure;
import android.provider.Settings.SettingNotFoundException;
import android.telephony.TelephonyManager;
import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.datastore.preferences.protobuf.b0;
import c1.n;
import f;
import g2.G;
import g2.I;
import g2.J;
import g2.K;
import g2.L;
import g2.W;
import g2.Z;
import i0.h;
import java.lang.reflect.Constructor;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ConcurrentNavigableMap;
import java.util.concurrent.locks.ReentrantLock;
import m1.j;
import m2.M;
import m2.l;
import n1.o;
import n1.u;
import n1.v;
import n1.y;
import q2.r;
import y2.a;
import y2.e;
import y2.t;
import z1.i;

public final class c implements b, n, f, h, i2.f, a, e {
    public final int i;
    public Object j;
    public Object k;

    public c() {
        this.i = 2;
        super();
        this.j = new ReentrantLock();
        this.k = new LinkedHashMap();
    }

    public c(int v) {
        this.i = v;
        super();
    }

    public c(int v, int v1) {
        this.i = 13;
        super();
        this.j = new int[]{v, v1};
        this.k = new float[]{0.0f, 1.0f};
    }

    public c(int v, int v1, int v2) {
        this.i = 13;
        super();
        this.j = new int[]{v, v1, v2};
        this.k = new float[]{0.0f, 0.5f, 1.0f};
    }

    public c(z z0, m m0) {
        this.i = 15;
        i.e(z0, "module");
        i.e(m0, "notFoundClasses");
        super();
        this.j = z0;
        this.k = m0;
    }

    public c(z z0, m m0, z2.a a0) {
        this.i = 14;
        i.e(z0, "module");
        i.e(a0, "protocol");
        super();
        this.j = a0;
        this.k = new c(z0, m0);
    }

    public c(S1.b b0, e2.f f0) {
        this.i = 1;
        super();
        this.j = b0;
        this.k = f0;
    }

    public c(Y0.a a0, c c0) {
        this.i = 10;
        i.e(a0, "flutterPluginBinding");
        super();
        this.j = c0;
        this.k = new j(new a(4));
    }

    public c(Context context0, Z.n n0, o0.c c0, Z.n n1) {
        this.i = 8;
        super();
        this.j = context0;
        this.k = c0;
    }

    public c(View view0, InputMethodManager inputMethodManager0, b1.e e0) {
        this.i = 5;
        super();
        if(Build.VERSION.SDK_INT >= 33) {
            F0.f.t(view0);
        }
        this.k = view0;
        this.j = inputMethodManager0;
        e0.j = this;
    }

    public c(d d0, HashMap hashMap0, HashMap hashMap1) {
        this.i = 0;
        super();
        this.j = d0;
        this.k = hashMap0;
    }

    public c(L l0, K k0) {
        this.i = 4;
        i.e(l0, "strings");
        i.e(k0, "qualifiedNames");
        super();
        this.j = l0;
        this.k = k0;
    }

    public c(i0.b b0) {
        this.i = 3;
        c c0 = new c();
        super();
        this.j = b0;
        this.k = c0;
    }

    public c(ArrayList arrayList0, ArrayList arrayList1) {
        this.i = 13;
        super();
        int v = arrayList0.size();
        this.j = new int[v];
        this.k = new float[v];
        for(int v1 = 0; v1 < v; ++v1) {
            int[] arr_v = (int[])this.j;
            arr_v[v1] = (int)(((Integer)arrayList0.get(v1)));
            float[] arr_f = (float[])this.k;
            arr_f[v1] = (float)(((Float)arrayList1.get(v1)));
        }
    }

    public c(HashMap hashMap0, D2.c c0) {
        this.i = 9;
        i.e(c0, "equalityAxioms");
        super();
        this.k = hashMap0;
        this.j = c0;
    }

    public c(HashMap hashMap0, ArrayList arrayList0) {
        this.i = 12;
        super();
        this.k = hashMap0;
        this.j = arrayList0;
    }

    public c(l l0) {
        this.i = 6;
        super();
        l0.i.getClass();
        Iterator iterator0 = ((b0)l0.i.a.entrySet()).iterator();
        this.j = iterator0;
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            this.k = (Map.Entry)object0;
        }
    }

    @Override  // D2.b
    public boolean A(F2.f f0) {
        return g.E(f0);
    }

    public static String A0(Class class0) {
        int v = class0.getModifiers();
        if(Modifier.isInterface(v)) {
            return "Interfaces can\'t be instantiated! Register an InstanceCreator or a TypeAdapter for this type. Interface name: " + class0.getName();
        }
        return Modifier.isAbstract(v) ? "Abstract classes can\'t be instantiated! Adjust the R8 configuration or register an InstanceCreator or a TypeAdapter for this type. Class name: " + class0.getName() + "\nSee " + "https://github.com/google/gson/blob/main/Troubleshooting.md#r8-abstract-class" : null;
    }

    @Override  // D2.b
    public boolean B(F2.d d0) {
        return g.F(d0);
    }

    public O1.d B0(g2.g g0, i2.f f0) {
        i.e(g0, "proto");
        i.e(f0, "nameResolver");
        l2.b b0 = n1.m.g(f0, g0.k);
        N1.e e0 = w.f(((z)this.j), b0, ((m)this.k));
        Map map0 = v.i;
        if(g0.l.size() != 0 && !E2.i.f(e0) && o2.e.n(e0, 5)) {
            Collection collection0 = e0.T();
            i.d(collection0, "annotationClass.constructors");
            k k0 = (k)n1.l.U(collection0);
            if(k0 != null) {
                List list0 = k0.y0();
                i.d(list0, "constructor.valueParameters");
                int v = y.n(o.u(list0));
                if(v < 16) {
                    v = 16;
                }
                LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
                for(Object object0: list0) {
                    linkedHashMap0.put(((U)object0).getName(), object0);
                }
                List list1 = g0.l;
                i.d(list1, "proto.argumentList");
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: list1) {
                    g2.e e1 = (g2.e)object1;
                    i.d(e1, "it");
                    U u0 = (U)linkedHashMap0.get(n1.m.h(f0, e1.k));
                    q2.g g1 = null;
                    if(u0 != null) {
                        l2.f f1 = n1.m.h(f0, e1.k);
                        x x0 = u0.d();
                        i.d(x0, "parameter.type");
                        g2.d d0 = e1.l;
                        i.d(d0, "proto.value");
                        q2.g g2 = this.E0(x0, d0, f0);
                        if(this.C0(g2, x0, d0)) {
                            g1 = g2;
                        }
                        if(g1 == null) {
                            String s = "Unexpected argument value: actual type " + d0.k + " != expected type " + x0;
                            i.e(s, "message");
                            g1 = new q2.j(s);
                        }
                        g1 = new m1.f(f1, g1);
                    }
                    if(g1 != null) {
                        arrayList0.add(g1);
                    }
                }
                map0 = y.t(arrayList0);
            }
        }
        return new O1.d(e0.q(), map0, N.c);
    }

    @Override  // D2.b
    public C2.m C(F2.d d0) {
        return g.f(d0);
    }

    public boolean C0(q2.g g0, x x0, g2.d d0) {
        int v = d0.k == null ? -1 : y2.b.a[d0.k.ordinal()];
        if(v != 10) {
            z z0 = (z)this.j;
            if(v != 13) {
                return i.a(g0.a(z0), x0);
            }
            if(!(g0 instanceof q2.b) || ((List)((q2.b)g0).a).size() != d0.s.size()) {
                throw new IllegalStateException(("Deserialized ArrayValue should have the same number of elements as the original array value: " + g0).toString());
            }
            x x1 = z0.g().f(x0);
            i.e(((Collection)((q2.b)g0).a), "<this>");
            D1.c c0 = new D1.c(0, ((Collection)((q2.b)g0).a).size() - 1, 1);  // 初始化器: LD1/a;-><init>(III)V
            if(!(c0 instanceof Collection) || !((Collection)c0).isEmpty()) {
                Iterator iterator0 = c0.iterator();
                while(((D1.b)iterator0).k) {
                    int v1 = ((D1.b)iterator0).a();
                    q2.g g1 = (q2.g)((List)((q2.b)g0).a).get(v1);
                    g2.d d1 = (g2.d)d0.s.get(v1);
                    i.d(d1, "value.getArrayElement(i)");
                    if(!this.C0(g1, x1, d1)) {
                        return false;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            return true;
        }
        N1.g g2 = x0.I0().i();
        N1.e e0 = g2 instanceof N1.e ? ((N1.e)g2) : null;
        return e0 == null || K1.i.b(e0, K1.n.P);
    }

    @Override  // D2.b
    public boolean D(F2.d d0) {
        i.e(d0, "<this>");
        return g.D(g.W(d0));
    }

    public x0.o D0(C0.a a0) {
        String s;
        Constructor constructor0;
        x0.o o1;
        Type type0 = a0.b;
        HashMap hashMap0 = (HashMap)this.k;
        if(hashMap0.get(type0) != null) {
            throw new ClassCastException();
        }
        x0.o o0 = null;
        Class class0 = a0.a;
        if(hashMap0.get(class0) != null) {
            throw new ClassCastException();
        }
        if(EnumSet.class.isAssignableFrom(class0)) {
            o1 = new x0.f(type0, 0);
        }
        else if(class0 == EnumMap.class) {
            o1 = new x0.f(type0, 1);
        }
        else {
            o1 = null;
        }
        if(o1 != null) {
            return o1;
        }
        x0.d.f(((ArrayList)this.j));
        x0.o o2 = null;
        if(!Modifier.isAbstract(class0.getModifiers())) {
            try {
                constructor0 = class0.getDeclaredConstructor();
            }
            catch(NoSuchMethodException unused_ex) {
                goto label_28;
            }
            try {
                constructor0.setAccessible(true);
                s = null;
            }
            catch(Exception exception0) {
                s = "Failed making constructor \'" + A0.c.b(constructor0) + "\' accessible; either increase its visibility or write a custom InstanceCreator or TypeAdapter for its declaring type: " + exception0.getMessage() + A0.c.e(exception0);
            }
            o2 = s == null ? new s(constructor0, 5) : new x0.e(s, 1);
        }
    label_28:
        if(o2 != null) {
            return o2;
        }
        if(!Collection.class.isAssignableFrom(class0)) {
            if(Map.class.isAssignableFrom(class0)) {
                if(ConcurrentNavigableMap.class.isAssignableFrom(class0)) {
                    o0 = new b(15);
                }
                else if(ConcurrentMap.class.isAssignableFrom(class0)) {
                    o0 = new b(16);
                }
                else if(SortedMap.class.isAssignableFrom(class0)) {
                    o0 = new b(17);
                }
                else if(type0 instanceof ParameterizedType) {
                    C0.a a1 = new C0.a(((ParameterizedType)type0).getActualTypeArguments()[0]);
                    o0 = String.class.isAssignableFrom(a1.a) ? new b(10) : new b(18);
                }
                else {
                    o0 = new b(10);
                }
            }
        }
        else if(SortedSet.class.isAssignableFrom(class0)) {
            o0 = new b(11);
        }
        else if(Set.class.isAssignableFrom(class0)) {
            o0 = new b(12);
        }
        else if(Queue.class.isAssignableFrom(class0)) {
            o0 = new b(13);
        }
        else {
            o0 = new b(14);
        }
        if(o0 != null) {
            return o0;
        }
        String s1 = c.A0(class0);
        return s1 != null ? new x0.e(s1, 0) : new s(class0, 6);
    }

    @Override  // y2.c
    public ArrayList E(t t0) {
        i.e(t0, "container");
        List list0 = (List)t0.d.i(((z2.a)this.j).c);
        if(list0 == null) {
            list0 = u.i;
        }
        ArrayList arrayList0 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            arrayList0.add(((c)this.k).B0(((g2.g)object0), t0.a));
        }
        return arrayList0;
    }

    public q2.g E0(x x0, g2.d d0, i2.f f0) {
        i.e(d0, "value");
        i.e(f0, "nameResolver");
        boolean z = i2.e.M.c(d0.u).booleanValue();
        switch((d0.k == null ? -1 : y2.b.a[d0.k.ordinal()])) {
            case 1: {
                int v = (byte)(((int)d0.l));
                return z ? new q2.x(((byte)v)) : new q2.d(((byte)v));
            }
            case 2: {
                return new q2.e(Character.valueOf(((char)(((int)d0.l)))));  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
            }
            case 3: {
                int v1 = (short)(((int)d0.l));
                return z ? new q2.x(((short)v1)) : new q2.u(((short)v1));
            }
            case 4: {
                int v2 = (int)d0.l;
                return z ? new q2.x(v2) : new q2.k(v2);
            }
            case 5: {
                long v3 = d0.l;
                return z ? new q2.x(v3) : new q2.s(v3);
            }
            case 6: {
                return new q2.c(d0.m);
            }
            case 7: {
                return new q2.c(d0.n);
            }
            case 8: {
                return d0.l == 0L ? new q2.c(Boolean.FALSE) : new q2.c(Boolean.TRUE);
            }
            case 9: {
                return new q2.v(f0.p(d0.o));  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
            }
            case 10: {
                return new r(n1.m.g(f0, d0.p), d0.t);
            }
            case 11: {
                return new q2.i(n1.m.g(f0, d0.p), n1.m.h(f0, d0.q));
            }
            case 12: {
                g2.g g0 = d0.r;
                i.d(g0, "value.annotation");
                return new q2.a(this.B0(g0, f0));  // 初始化器: Lq2/g;-><init>(Ljava/lang/Object;)V
            }
            case 13: {
                List list0 = d0.s;
                i.d(list0, "value.arrayElementList");
                ArrayList arrayList0 = new ArrayList(o.u(list0));
                for(Object object0: list0) {
                    B b0 = ((z)this.j).g().e();
                    i.d(((g2.d)object0), "it");
                    arrayList0.add(this.E0(b0, ((g2.d)object0), f0));
                }
                return new q2.w(arrayList0, x0);
            }
            default: {
                throw new IllegalStateException(("Unsupported annotation argument type: " + d0.k + " (expected " + x0 + ')').toString());
            }
        }
    }

    @Override  // D2.b
    public boolean F(F2.d d0) {
        return g.B(d0);
    }

    public m1.k F0(int v) {
        LinkedList linkedList0 = new LinkedList();
        LinkedList linkedList1 = new LinkedList();
        boolean z = false;
        while(v != -1) {
            J j0 = (J)((K)this.k).j.get(v);
            String s = (String)((L)this.j).j.get(j0.l);
            I i0 = j0.m;
            i.b(i0);
            switch(i0.ordinal()) {
                case 0: {
                    linkedList1.addFirst(s);
                    break;
                }
                case 1: {
                    linkedList0.addFirst(s);
                    break;
                }
                case 2: {
                    linkedList1.addFirst(s);
                    z = true;
                }
            }
            v = j0.k;
        }
        return new m1.k(linkedList0, linkedList1, Boolean.valueOf(z));
    }

    @Override  // i2.f
    public boolean G(int v) {
        return ((Boolean)this.F0(v).k).booleanValue();
    }

    public m G0(l2.f f0, String s) {
        i.e(f0, "name");
        String s1 = f0.b();
        i.d(s1, "name.asString()");
        return new m(this, new p(s1 + s));
    }

    @Override  // D2.b
    public boolean H(F2.c c0) {
        i.e(c0, "$receiver");
        return c0 instanceof d2.h;
    }

    public void H0(int v, m2.f f0) {
        while(true) {
            Map.Entry map$Entry0 = (Map.Entry)this.k;
            if(map$Entry0 == null || ((m2.m)map$Entry0.getKey()).i >= v) {
                break;
            }
            m2.m m0 = (m2.m)((Map.Entry)this.k).getKey();
            Object object0 = ((Map.Entry)this.k).getValue();
            M m1 = m0.j;
            int v1 = m0.i;
            if(m0.k) {
                for(Object object1: ((List)object0)) {
                    if(m1 == M.m) {
                        f0.z(v1, 3);
                        ((m2.a)object1).d(f0);
                        f0.z(v1, 4);
                    }
                    else {
                        f0.z(v1, m1.j);
                        m2.i.k(f0, m1, object1);
                    }
                }
            }
            else if(m1 == M.m) {
                f0.z(v1, 3);
                ((m2.a)object0).d(f0);
                f0.z(v1, 4);
            }
            else {
                f0.z(v1, m1.j);
                m2.i.k(f0, m1, object0);
            }
            Iterator iterator1 = (Iterator)this.j;
            if(iterator1.hasNext()) {
                Object object2 = iterator1.next();
                this.k = (Map.Entry)object2;
            }
            else {
                this.k = null;
            }
        }
    }

    @Override  // D2.b
    public O I(F2.d d0, int v) {
        i.e(d0, "<this>");
        return v < 0 || v >= g.c(d0) ? null : g.p(d0, v);
    }

    @Override  // D2.b
    public boolean J(F2.f f0) {
        return g.y(f0);
    }

    @Override  // D2.b
    public B K(F2.c c0) {
        return g.h(c0);
    }

    @Override  // D2.b
    public boolean L(F2.f f0) {
        return g.G(f0);
    }

    @Override  // D2.b
    public q M(F2.c c0) {
        return g.g(c0);
    }

    @Override  // D2.b
    public C2.b0 N(ArrayList arrayList0) {
        B b0;
        switch(arrayList0.size()) {
            case 0: {
                throw new IllegalStateException("Expected some types");
            }
            case 1: {
                return (C2.b0)n1.l.T(arrayList0);
            }
            default: {
                ArrayList arrayList1 = new ArrayList(o.u(arrayList0));
                boolean z = false;
                boolean z1 = false;
                for(Object object0: arrayList0) {
                    C2.b0 b00 = (C2.b0)object0;
                    z = z || C2.c.i(b00);
                    if(b00 instanceof B) {
                        b0 = (B)b00;
                    }
                    else {
                        if(!(b00 instanceof q)) {
                            throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                        }
                        i.e(b00, "<this>");
                        b0 = ((q)b00).j;
                        z1 = true;
                    }
                    arrayList1.add(b0);
                }
                if(z) {
                    return E2.i.c(E2.h.F, new String[]{arrayList0.toString()});
                }
                D2.t t0 = D2.t.a;
                if(!z1) {
                    return t0.b(arrayList1);
                }
                ArrayList arrayList2 = new ArrayList(o.u(arrayList0));
                for(Object object1: arrayList0) {
                    arrayList2.add(C2.c.y(((C2.b0)object1)));
                }
                return C2.d.j(t0.b(arrayList1), t0.b(arrayList2));
            }
        }
    }

    @Override  // y2.c
    public List O(y2.v v0, G g0) {
        i.e(g0, "proto");
        ((z2.a)this.j).getClass();
        List list0 = new ArrayList(o.u(u.i));
        for(Object object0: u.i) {
            ((ArrayList)list0).add(((c)this.k).B0(((g2.g)object0), v0.a));
        }
        return list0;
    }

    @Override  // D2.b
    public boolean P(F2.b b0) {
        return g.J(b0);
    }

    @Override  // D2.b
    public D2.i Q(F2.b b0) {
        return g.X(b0);
    }

    @Override  // y2.c
    public List R(y2.v v0, l l0, int v1, int v2, Z z0) {
        i.e(l0, "callableProto");
        d2.b.i(v1, "kind");
        List list0 = (List)z0.i(((z2.a)this.j).j);
        if(list0 == null) {
            list0 = u.i;
        }
        List list1 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            ((ArrayList)list1).add(((c)this.k).B0(((g2.g)object0), v0.a));
        }
        return list1;
    }

    @Override  // D2.b
    public boolean S(Q q0, F2.f f0) {
        return g.v(q0, f0);
    }

    @Override  // D2.b
    public D2.a T(F2.d d0) {
        return g.U(this, d0);
    }

    @Override  // D2.b
    public boolean U(O o0) {
        return g.K(o0);
    }

    @Override  // D2.b
    public O V(p2.b b0) {
        return g.T(b0);
    }

    @Override  // D2.b
    public F2.d W(F2.d d0) {
        i.e(d0, "<this>");
        C2.m m0 = g.f(d0);
        if(m0 != null) {
            F2.d d1 = g.Q(m0);
            return d1 == null ? d0 : d1;
        }
        return d0;
    }

    @Override  // D2.b
    public void X(F2.d d0) {
        g.M(d0);
    }

    @Override  // y2.c
    public ArrayList Y(W w0, i2.f f0) {
        i.e(w0, "proto");
        i.e(f0, "nameResolver");
        List list0 = (List)w0.i(((z2.a)this.j).l);
        if(list0 == null) {
            list0 = u.i;
        }
        ArrayList arrayList0 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            arrayList0.add(((c)this.k).B0(((g2.g)object0), f0));
        }
        return arrayList0;
    }

    @Override  // D2.b
    public int Z(F2.c c0) {
        return g.c(c0);
    }

    @Override  // D2.b
    public void a(F2.d d0) {
        g.L(d0);
    }

    @Override  // D2.b
    public C2.b0 a0(O o0) {
        return g.r(o0);
    }

    @Override  // y2.a
    public Object b(y2.v v0, G g0, x x0) {
        i.e(g0, "proto");
        g2.d d0 = (g2.d)b.a.z(g0, ((z2.a)this.j).i);
        return d0 == null ? null : ((c)this.k).E0(x0, d0, v0.a);
    }

    @Override  // D2.b
    public C2.L b0(F2.c c0) {
        i.e(c0, "<this>");
        B b0 = g.h(c0);
        if(b0 == null) {
            b0 = this.d0(c0);
        }
        return g.W(b0);
    }

    @Override  // D2.b
    public boolean c(F2.f f0) {
        return g.x(f0);
    }

    @Override  // D2.b
    public Set c0(F2.d d0) {
        return g.S(this, d0);
    }

    @Override  // y2.c
    public List d(y2.v v0, l l0, int v1) {
        String s;
        i.e(l0, "proto");
        d2.b.i(v1, "kind");
        z2.a a0 = (z2.a)this.j;
        if(l0 instanceof g2.y) {
            a0.getClass();
        }
        else if(l0 instanceof G) {
            switch(P.i.b(v1)) {
                case 1: 
                case 2: 
                case 3: {
                    a0.getClass();
                    break;
                }
                default: {
                    switch(v1) {
                        case 1: {
                            s = "FUNCTION";
                            break;
                        }
                        case 2: {
                            s = "PROPERTY";
                            break;
                        }
                        case 3: {
                            s = "PROPERTY_GETTER";
                            break;
                        }
                        case 4: {
                            s = "PROPERTY_SETTER";
                            break;
                        }
                        default: {
                            s = "null";
                        }
                    }
                    throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + s).toString());
                }
            }
        }
        else {
            throw new IllegalStateException(("Unknown message: " + l0).toString());
        }
        List list0 = new ArrayList(o.u(u.i));
        for(Object object0: u.i) {
            ((ArrayList)list0).add(((c)this.k).B0(((g2.g)object0), v0.a));
        }
        return list0;
    }

    @Override  // D2.b
    public B d0(F2.c c0) {
        i.e(c0, "<this>");
        q q0 = g.g(c0);
        if(q0 != null) {
            B b0 = g.N(q0);
            if(b0 != null) {
                return b0;
            }
        }
        B b1 = g.h(c0);
        i.b(b1);
        return b1;
    }

    @Override  // D2.b
    public boolean e(F2.b b0) {
        i.e(b0, "$receiver");
        return b0 instanceof p2.a;
    }

    @Override  // D2.b
    public boolean e0(F2.f f0) {
        return g.A(f0);
    }

    @Override  // y2.c
    public List f(y2.v v0, G g0) {
        i.e(g0, "proto");
        ((z2.a)this.j).getClass();
        List list0 = new ArrayList(o.u(u.i));
        for(Object object0: u.i) {
            ((ArrayList)list0).add(((c)this.k).B0(((g2.g)object0), v0.a));
        }
        return list0;
    }

    @Override  // y2.a
    public Object f0(y2.v v0, G g0, x x0) {
        i.e(g0, "proto");
        return null;
    }

    @Override  // D2.b
    public boolean g(F2.d d0) {
        i.e(d0, "<this>");
        return g.G(this.b0(d0)) && !g.H(d0);
    }

    @Override  // D2.b
    public boolean g0(F2.d d0, F2.d d1) {
        return g.w(d0, d1);
    }

    @Override  // D2.b
    public B h(C2.m m0) {
        return g.Q(m0);
    }

    @Override  // D2.b
    public B h0(q q0) {
        return g.N(q0);
    }

    @Override  // D2.b
    public F2.b i(F2.d d0) {
        return g.e(this, d0);
    }

    @Override  // D2.b
    public B i0(F2.d d0) {
        return g.j(d0);
    }

    @Override  // D2.b
    public B j(F2.c c0) {
        i.e(c0, "<this>");
        q q0 = g.g(c0);
        if(q0 != null) {
            B b0 = g.Y(q0);
            if(b0 != null) {
                return b0;
            }
        }
        B b1 = g.h(c0);
        i.b(b1);
        return b1;
    }

    @Override  // D2.b
    public int j0(F2.b b0) {
        return g.k(b0);
    }

    @Override  // D2.b
    public C2.b0 k(F2.b b0) {
        return g.O(b0);
    }

    @Override  // D2.b
    public F2.e k0(F2.d d0) {
        return g.d(d0);
    }

    @Override  // D2.b
    public F2.c l(F2.c c0) {
        return g.a0(this, c0);
    }

    @Override  // D2.b
    public int l0(Q q0) {
        i.e(q0, "$receiver");
        int v = q0.B();
        d2.b.k(v, "this.variance");
        return android.support.v4.media.session.a.g(v);
    }

    @Override  // D2.b
    public C2.L m(F2.d d0) {
        return g.W(d0);
    }

    @Override  // D2.b
    public boolean m0(F2.f f0) {
        return g.z(f0);
    }

    @Override  // D2.b
    public int n(F2.f f0) {
        return g.R(f0);
    }

    @Override  // D2.b
    public int n0(F2.e e0) {
        i.e(e0, "<this>");
        if(e0 instanceof F2.d) {
            return g.c(((F2.c)e0));
        }
        if(e0 instanceof F2.a) {
            return ((F2.a)e0).size();
        }
        Class class0 = e0.getClass();
        throw new IllegalStateException(("unknown type argument list type: " + e0 + ", " + z1.t.a.b(class0)).toString());
    }

    @Override  // y2.c
    public List o(y2.v v0, g2.t t0) {
        i.e(v0, "container");
        List list0 = (List)t0.i(((z2.a)this.j).h);
        if(list0 == null) {
            list0 = u.i;
        }
        List list1 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            ((ArrayList)list1).add(((c)this.k).B0(((g2.g)object0), v0.a));
        }
        return list1;
    }

    @Override  // D2.b
    public boolean o0(F2.c c0) {
        i.e(c0, "<this>");
        B b0 = g.h(c0);
        return (b0 == null ? null : g.f(b0)) != null;
    }

    @Override  // c1.n
    public void onMethodCall(c1.m m0, c1.o o0) {
        boolean z;
        m0.a.getClass();
        Context context0 = (Context)this.j;
        o0.c c0 = (o0.c)this.k;
        Object object0 = m0.b;
        switch(m0.a) {
            case "checkPermissionStatus": {
                ((F0.l)o0).b(c0.a(Integer.parseInt(object0.toString())));
                return;
            }
            case "checkServiceStatus": {
                int v = Integer.parseInt(object0.toString());
                if(context0 == null) {
                    Log.d("permissions_handler", "Context cannot be null.");
                    ((F0.l)o0).a("PermissionHandler.ServiceManager", "Android context cannot be null.", null);
                    return;
                }
                if(v != 3 && v != 4 && v != 5) {
                    switch(v) {
                        case 8: {
                            PackageManager packageManager0 = context0.getPackageManager();
                            if(!packageManager0.hasSystemFeature("android.hardware.telephony")) {
                                ((F0.l)o0).b(2);
                                return;
                            }
                            TelephonyManager telephonyManager0 = (TelephonyManager)context0.getSystemService("phone");
                            if(telephonyManager0 != null && telephonyManager0.getPhoneType() != 0) {
                                Intent intent0 = new Intent("android.intent.action.CALL");
                                intent0.setData(Uri.parse("tel:123123"));
                                if((Build.VERSION.SDK_INT < 33 ? packageManager0.queryIntentActivities(intent0, 0) : packageManager0.queryIntentActivities(intent0, F0.f.y())).isEmpty()) {
                                    ((F0.l)o0).b(2);
                                    return;
                                }
                                if(telephonyManager0.getSimState() != 5) {
                                    ((F0.l)o0).b(0);
                                    return;
                                }
                                ((F0.l)o0).b(1);
                                return;
                            }
                            ((F0.l)o0).b(2);
                            return;
                        }
                        case 16: {
                            ((F0.l)o0).b(((int)(Build.VERSION.SDK_INT < 23 ? 2 : 1)));
                            return;
                        }
                        case 21: {
                            ((F0.l)o0).b(((int)((BluetoothManager)context0.getSystemService("bluetooth")).getAdapter().isEnabled()));
                            return;
                        }
                        default: {
                            ((F0.l)o0).b(2);
                            return;
                        }
                    }
                }
                if(Build.VERSION.SDK_INT >= 28) {
                    LocationManager locationManager0 = (LocationManager)o0.d.c(context0);
                    z = locationManager0 == null ? false : locationManager0.isLocationEnabled();
                }
                else {
                    try {
                        if(Settings.Secure.getInt(context0.getContentResolver(), "location_mode") == 0) {
                            goto label_53;
                        }
                        else {
                            z = true;
                        }
                    }
                    catch(Settings.SettingNotFoundException settings$SettingNotFoundException0) {
                        settings$SettingNotFoundException0.printStackTrace();
                        z = false;
                    }
                    ((F0.l)o0).b(((int)z));
                    return;
                label_53:
                    z = false;
                }
                ((F0.l)o0).b(((int)z));
                return;
            }
            case "openAppSettings": {
                if(context0 == null) {
                    Log.d("permissions_handler", "Context cannot be null.");
                    ((F0.l)o0).a("PermissionHandler.AppSettingsManager", "Android context cannot be null.", null);
                    return;
                }
                try {
                    Intent intent1 = new Intent();
                    intent1.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                    intent1.addCategory("android.intent.category.DEFAULT");
                    intent1.setData(Uri.parse("package:kzs.th000.tsdm_client"));
                    intent1.addFlags(0x10000000);
                    intent1.addFlags(0x40000000);
                    intent1.addFlags(0x800000);
                    context0.startActivity(intent1);
                    ((F0.l)o0).b(Boolean.TRUE);
                }
                catch(Exception unused_ex) {
                    ((F0.l)o0).b(Boolean.FALSE);
                }
                return;
            }
            case "requestPermissions": {
                s s0 = new s(((F0.l)o0), 4);
                if(c0.l > 0) {
                    ((F0.l)o0).a("PermissionHandler.PermissionManager", "A request for permissions is already running, please wait for it to finish before doing another request (note that you can request multiple permissions at the same time).", null);
                    return;
                }
                if(c0.k == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    ((F0.l)o0).a("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    return;
                }
                c0.j = s0;
                c0.m = new HashMap();
                c0.l = 0;
                ArrayList arrayList1 = new ArrayList();
                for(Object object1: ((List)object0)) {
                    Integer integer0 = (Integer)object1;
                    if(c0.a(((int)integer0)) != 1) {
                        ArrayList arrayList2 = y.i(c0.k, ((int)integer0));
                        if(arrayList2 != null && !arrayList2.isEmpty()) {
                            int v2 = Build.VERSION.SDK_INT;
                            if(v2 >= 23 && ((int)integer0) == 16) {
                                c0.c(209, "android.settings.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                            }
                            else if(v2 >= 30 && ((int)integer0) == 22) {
                                c0.c(210, "android.settings.MANAGE_APP_ALL_FILES_ACCESS_PERMISSION");
                            }
                            else if(v2 >= 23 && ((int)integer0) == 23) {
                                c0.c(0xD3, "android.settings.action.MANAGE_OVERLAY_PERMISSION");
                            }
                            else if(v2 >= 26 && ((int)integer0) == 24) {
                                c0.c(0xD4, "android.settings.MANAGE_UNKNOWN_APP_SOURCES");
                            }
                            else if(v2 >= 23 && ((int)integer0) == 27) {
                                c0.c(0xD5, "android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS");
                            }
                            else if(v2 >= 0x1F && ((int)integer0) == 34) {
                                c0.c(0xD6, "android.settings.REQUEST_SCHEDULE_EXACT_ALARM");
                            }
                            else if(((int)integer0) != 0 && ((int)integer0) != 37) {
                                arrayList1.addAll(arrayList2);
                                c0.l = arrayList2.size() + c0.l;
                            }
                            else if(c0.b()) {
                                arrayList1.add("android.permission.WRITE_CALENDAR");
                                arrayList1.add("android.permission.READ_CALENDAR");
                                c0.l += 2;
                            }
                            else {
                                c0.m.put(integer0, 0);
                            }
                        }
                        else if(!c0.m.containsKey(integer0)) {
                            if(((int)integer0) != 16 || Build.VERSION.SDK_INT >= 23) {
                                c0.m.put(integer0, 0);
                            }
                            else {
                                c0.m.put(integer0, 2);
                            }
                            if(((int)integer0) == 22 && Build.VERSION.SDK_INT < 30) {
                                c0.m.put(integer0, 2);
                            }
                            else {
                                c0.m.put(integer0, 0);
                            }
                        }
                    }
                    else if(!c0.m.containsKey(integer0)) {
                        c0.m.put(integer0, 1);
                    }
                }
                if(arrayList1.size() > 0) {
                    String[] arr_s = (String[])arrayList1.toArray(new String[0]);
                    n1.m.m(c0.k, arr_s, 24);
                }
                s s1 = c0.j;
                if(s1 != null && c0.l == 0) {
                    ((F0.l)s1.j).b(c0.m);
                    return;
                }
                return;
            }
            case "shouldShowRequestPermissionRationale": {
                int v1 = Integer.parseInt(object0.toString());
                S0.d d0 = c0.k;
                if(d0 == null) {
                    Log.d("permissions_handler", "Unable to detect current Activity.");
                    ((F0.l)o0).a("PermissionHandler.PermissionManager", "Unable to detect current Android Activity.", null);
                    return;
                }
                ArrayList arrayList0 = y.i(d0, v1);
                if(arrayList0 == null) {
                    Log.d("permissions_handler", "No android specific permissions needed for: " + v1);
                    ((F0.l)o0).b(Boolean.FALSE);
                    return;
                }
                if(arrayList0.isEmpty()) {
                    Log.d("permissions_handler", "No permissions found in manifest for: " + v1 + " no need to show request rationale");
                    ((F0.l)o0).b(Boolean.FALSE);
                    return;
                }
                ((F0.l)o0).b(Boolean.valueOf(n1.m.o(c0.k, ((String)arrayList0.get(0)))));
                return;
            }
            default: {
                ((F0.l)o0).c();
            }
        }
    }

    @Override  // i2.f
    public String p(int v) {
        String s = (String)((L)this.j).j.get(v);
        i.d(s, "strings.getString(index)");
        return s;
    }

    @Override  // D2.b
    public C2.b0 p0(F2.d d0, F2.d d1) {
        return g.m(this, d0, d1);
    }

    @Override  // D2.b
    public P q(F2.c c0) {
        return g.i(c0);
    }

    @Override  // D2.b
    public boolean q0(F2.f f0) {
        return g.D(f0);
    }

    @Override  // D2.b
    public boolean r(F2.d d0) {
        i.e(d0, "<this>");
        return g.y(g.W(d0));
    }

    @Override  // D2.b
    public void r0(F2.c c0) {
        i.e(c0, "<this>");
        g.g(c0);
    }

    @Override  // y2.c
    public List s(y2.v v0, l l0, int v1) {
        List list0;
        i.e(l0, "proto");
        d2.b.i(v1, "kind");
        z2.a a0 = (z2.a)this.j;
        if(l0 instanceof g2.l) {
            list0 = (List)((g2.l)l0).i(a0.b);
        }
        else if(l0 instanceof g2.y) {
            list0 = (List)((g2.y)l0).i(a0.d);
        }
        else if(l0 instanceof G) {
            switch(P.i.b(v1)) {
                case 1: {
                    list0 = (List)((G)l0).i(a0.e);
                    break;
                }
                case 2: {
                    list0 = (List)((G)l0).i(a0.f);
                    break;
                }
                case 3: {
                    list0 = (List)((G)l0).i(a0.g);
                    break;
                }
                default: {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
            }
        }
        else {
            throw new IllegalStateException(("Unknown message: " + l0).toString());
        }
        if(list0 == null) {
            list0 = u.i;
        }
        List list1 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            ((ArrayList)list1).add(((c)this.k).B0(((g2.g)object0), v0.a));
        }
        return list1;
    }

    @Override  // D2.b
    public B s0(F2.d d0, boolean z) {
        return g.Z(d0, z);
    }

    @Override  // D2.b
    public boolean t(C2.b0 b00) {
        i.e(b00, "<this>");
        return g.F(this.d0(b00)) != g.F(this.j(b00));
    }

    @Override  // D2.b
    public Q t0(F2.f f0, int v) {
        return g.q(f0, v);
    }

    @Override
    public String toString() {
        return this.i == 12 ? ((HashMap)this.k).toString() : super.toString();
    }

    @Override  // D2.b
    public Collection u(F2.f f0) {
        return g.V(f0);
    }

    @Override  // i2.f
    public String u0(int v) {
        m1.k k0 = this.F0(v);
        List list0 = (List)k0.i;
        String s = n1.l.K(((List)k0.j), ".", null, null, null, 62);
        return list0.isEmpty() ? s : n1.l.K(list0, "/", null, null, null, 62) + '/' + s;
    }

    @Override  // D2.b
    public void v(F2.d d0, F2.f f0) {
    }

    @Override  // D2.b
    public O v0(F2.e e0, int v) {
        i.e(e0, "<this>");
        if(e0 instanceof F2.d) {
            return g.p(((F2.c)e0), v);
        }
        if(e0 instanceof F2.a) {
            Object object0 = ((F2.a)e0).get(v);
            i.d(object0, "get(index)");
            return (O)object0;
        }
        Class class0 = e0.getClass();
        throw new IllegalStateException(("unknown type argument list type: " + e0 + ", " + z1.t.a.b(class0)).toString());
    }

    @Override  // D2.b
    public boolean w(F2.d d0) {
        i.e(d0, "<this>");
        B b0 = g.h(d0);
        return (b0 == null ? null : g.e(this, b0)) != null;
    }

    @Override  // D2.b
    public boolean w0(F2.f f0, F2.f f1) {
        i.e(f0, "c1");
        i.e(f1, "c2");
        if(!(f0 instanceof C2.L) || !(f1 instanceof C2.L)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if(!g.b(f0, f1) && !((D2.c)this.j).a(((C2.L)f0), ((C2.L)f1))) {
            HashMap hashMap0 = (HashMap)this.k;
            if(hashMap0 != null) {
                C2.L l0 = (C2.L)hashMap0.get(((C2.L)f0));
                C2.L l1 = (C2.L)hashMap0.get(((C2.L)f1));
                return l0 != null && l0.equals(((C2.L)f1)) || l1 != null && l1.equals(((C2.L)f0));
            }
            return false;
        }
        return true;
    }

    @Override  // D2.b
    public C2.b0 x(F2.c c0) {
        return g.P(c0);
    }

    @Override  // y2.c
    public ArrayList x0(g2.Q q0, i2.f f0) {
        i.e(q0, "proto");
        i.e(f0, "nameResolver");
        List list0 = (List)q0.i(((z2.a)this.j).k);
        if(list0 == null) {
            list0 = u.i;
        }
        ArrayList arrayList0 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            arrayList0.add(((c)this.k).B0(((g2.g)object0), f0));
        }
        return arrayList0;
    }

    @Override  // D2.b
    public O y(F2.c c0, int v) {
        return g.p(c0, v);
    }

    @Override  // D2.b
    public B y0(q q0) {
        return g.Y(q0);
    }

    @Override  // y2.e
    public y2.d z(l2.b b0) {
        i.e(b0, "classId");
        e2.f f0 = (e2.f)this.k;
        i.e(f0.c().c, "<this>");
        S1.c c0 = C.x(((S1.b)this.j), b0, k2.f.g);
        if(c0 == null) {
            return null;
        }
        T1.d.a(c0.a).equals(b0);
        return f0.f(c0);
    }

    @Override  // D2.b
    public int z0(O o0) {
        return g.t(o0);
    }
}

