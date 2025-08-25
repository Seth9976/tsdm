package v0;

import B0.f;
import e2.c;
import j..util.DesugarCollections;
import j..util.Objects;
import j..util.concurrent.ConcurrentHashMap;
import java.io.EOFException;
import java.io.IOException;
import java.io.Serializable;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import x0.h;
import x0.j;
import y0.A;
import y0.Y;
import y0.a0;
import y0.d;
import y0.i0;
import y0.l;
import y0.m;
import y0.s;
import y0.t;
import y0.u;

public final class e {
    public final ThreadLocal a;
    public final ConcurrentHashMap b;
    public final c c;
    public final l d;
    public final List e;
    public final boolean f;
    public final a g;
    public static final a h;
    public static final v0.q.m i;
    public static final v0.q.n j;

    static {
        e.h = a.d;
        e.i = q.i;
        e.j = q.j;
    }

    public e(h h0, HashMap hashMap0, a a0, ArrayList arrayList0, q q0, q q1, ArrayList arrayList1) {
        this.a = new ThreadLocal();
        this.b = new ConcurrentHashMap();
        c c0 = new c(hashMap0, arrayList1);
        this.c = c0;
        this.f = true;
        this.g = a0;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(i0.A);
        arrayList2.add((q0 == q.i ? u.c : new s(q0, 1)));
        arrayList2.add(h0);
        arrayList2.addAll(arrayList0);
        arrayList2.add(i0.p);
        arrayList2.add(i0.g);
        arrayList2.add(i0.d);
        arrayList2.add(i0.e);
        arrayList2.add(i0.f);
        arrayList2.add(new a0(Long.TYPE, Long.class, i0.k));
        b b0 = new b(0);
        arrayList2.add(new a0(Double.TYPE, Double.class, b0));
        b b1 = new b(1);
        arrayList2.add(new a0(Float.TYPE, Float.class, b1));
        arrayList2.add((q1 == q.j ? t.b : new s(new t(q1), 0)));
        arrayList2.add(i0.h);
        arrayList2.add(i0.i);
        r r0 = new v0.c(i0.k, 0).a();
        arrayList2.add(new Y(AtomicLong.class, r0, 0));
        r r1 = new v0.c(i0.k, 1).a();
        arrayList2.add(new Y(AtomicLongArray.class, r1, 0));
        arrayList2.add(i0.j);
        arrayList2.add(i0.l);
        arrayList2.add(i0.q);
        arrayList2.add(i0.r);
        arrayList2.add(new Y(BigDecimal.class, i0.m, 0));
        arrayList2.add(new Y(BigInteger.class, i0.n, 0));
        arrayList2.add(new Y(j.class, i0.o, 0));
        arrayList2.add(i0.s);
        arrayList2.add(i0.t);
        arrayList2.add(i0.v);
        arrayList2.add(i0.w);
        arrayList2.add(i0.y);
        arrayList2.add(i0.u);
        arrayList2.add(i0.b);
        arrayList2.add(y0.h.c);
        arrayList2.add(i0.x);
        if(f.a) {
            arrayList2.add(f.c);
            arrayList2.add(f.b);
            arrayList2.add(f.d);
        }
        arrayList2.add(y0.b.c);
        arrayList2.add(i0.a);
        arrayList2.add(new d(c0, 0));
        arrayList2.add(new d(c0, 1));
        l l0 = new l(c0);
        this.d = l0;
        arrayList2.add(l0);
        arrayList2.add(i0.B);
        arrayList2.add(new A(c0, h0, l0, arrayList1));
        this.e = DesugarCollections.unmodifiableList(arrayList2);
    }

    public static void a(double f) {
        if(Double.isNaN(f) || Double.isInfinite(f)) {
            throw new IllegalArgumentException(f + " is not a valid double value as per JSON specification. To override this behavior, use GsonBuilder.serializeSpecialFloatingPointValues() method.");
        }
    }

    public final Object b(String s, Type type0) {
        C0.a a0 = new C0.a(type0);
        Object object0 = null;
        if(s == null) {
            return null;
        }
        D0.a a1 = new D0.a(new StringReader(s));
        boolean z = true;
        a1.w = 1;
        try {
            a1.y();
            z = false;
            object0 = this.c(a0).b(a1);
        }
        catch(EOFException eOFException0) {
            if(!z) {
                throw new i(eOFException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
            }
        }
        catch(IllegalStateException illegalStateException0) {
            throw new i(illegalStateException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
        catch(IOException iOException0) {
            throw new i(iOException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
        catch(AssertionError assertionError0) {
            throw new AssertionError("AssertionError (GSON 2.12.0): " + assertionError0.getMessage(), assertionError0);
        }
        finally {
            a1.w = 2;
        }
        if(object0 == null) {
            return object0;
        }
        else {
            try {
                if(a1.y() != 10) {
                    throw new i("JSON document was not fully consumed.");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
                }
                return object0;
            }
            catch(D0.c c0) {
            }
            catch(IOException iOException1) {
                throw new i(iOException1);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
            }
        }
        throw new i(c0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
    }

    public final v0.s c(C0.a a0) {
        v0.s s2;
        boolean z;
        Objects.requireNonNull(a0, "type must not be null");
        ConcurrentHashMap concurrentHashMap0 = this.b;
        v0.s s0 = (v0.s)concurrentHashMap0.get(a0);
        if(s0 != null) {
            return s0;
        }
        ThreadLocal threadLocal0 = this.a;
        Map map0 = (Map)threadLocal0.get();
        if(map0 == null) {
            map0 = new HashMap();
            threadLocal0.set(map0);
            z = true;
        }
        else {
            v0.s s1 = (v0.s)map0.get(a0);
            if(s1 != null) {
                return s1;
            }
            z = false;
        }
        try {
            v0.d d0 = new v0.d();
            map0.put(a0, d0);
            s2 = null;
            for(Object object0: this.e) {
                s2 = ((v0.t)object0).create(this, a0);
                if(s2 != null) {
                    if(d0.a != null) {
                        throw new AssertionError("Delegate is already set");
                    }
                    d0.a = s2;
                    map0.put(a0, s2);
                    break;
                }
                if(false) {
                    break;
                }
            }
        }
        finally {
            if(z) {
                threadLocal0.remove();
            }
        }
        if(s2 == null) {
            throw new IllegalArgumentException("GSON (2.12.0) cannot handle " + a0);
        }
        if(z) {
            concurrentHashMap0.putAll(map0);
        }
        return s2;
    }

    public final v0.s d(v0.t t0, C0.a a0) {
        Objects.requireNonNull(t0, "skipPast must not be null");
        Objects.requireNonNull(a0, "type must not be null");
        l l0 = this.d;
        l0.getClass();
        if(t0 == l.k) {
            t0 = l0;
        }
        else {
            ConcurrentHashMap concurrentHashMap0 = l0.j;
            Class class0 = a0.a;
            v0.t t1 = (v0.t)concurrentHashMap0.get(class0);
            if(t1 == null) {
                w0.a a1 = (w0.a)class0.getAnnotation(w0.a.class);
                if(a1 != null) {
                    Class class1 = a1.value();
                    if(v0.t.class.isAssignableFrom(class1)) {
                        C0.a a2 = new C0.a(class1);
                        v0.t t2 = (v0.t)l0.i.D0(a2).b();
                        v0.t t3 = (v0.t)concurrentHashMap0.putIfAbsent(class0, t2);
                        if(t3 != null) {
                            t2 = t3;
                        }
                        if(t2 == t0) {
                            t0 = l0;
                        }
                    }
                }
            }
            else if(t1 == t0) {
                t0 = l0;
            }
        }
        boolean z = false;
        for(Object object0: this.e) {
            v0.t t4 = (v0.t)object0;
            if(z) {
                v0.s s0 = t4.create(this, a0);
                if(s0 != null) {
                    return s0;
                }
                if(false) {
                    break;
                }
            }
            else {
                if(t4 != t0) {
                    continue;
                }
                z = true;
            }
        }
        if(z) {
            throw new IllegalArgumentException("GSON cannot serialize or deserialize " + a0);
        }
        return this.c(a0);
    }

    public final D0.b e(Writer writer0) {
        D0.b b0 = new D0.b(writer0);
        b0.l(this.g);
        b0.q = this.f;
        b0.m(2);
        b0.s = false;
        return b0;
    }

    public final String f(Serializable serializable0) {
        if(serializable0 == null) {
            StringWriter stringWriter0 = new StringWriter();
            try {
                this.g(this.e(stringWriter0));
                return stringWriter0.toString();
            }
            catch(IOException iOException0) {
                throw new i(iOException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
            }
        }
        Class class0 = serializable0.getClass();
        StringWriter stringWriter1 = new StringWriter();
        try {
            this.h(serializable0, class0, this.e(stringWriter1));
            return stringWriter1.toString();
        }
        catch(IOException iOException1) {
            throw new i(iOException1);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
    }

    public final void g(D0.b b0) {
        v0.j j0 = v0.j.i;
        int v = b0.p;
        boolean z = b0.q;
        boolean z1 = b0.s;
        b0.q = this.f;
        b0.s = false;
        if(v == 2) {
            b0.p = 1;
        }
        try {
            i0.z.getClass();
            m.e(b0, j0);
        }
        catch(IOException iOException0) {
            throw new i(iOException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
        catch(AssertionError assertionError0) {
            throw new AssertionError("AssertionError (GSON 2.12.0): " + assertionError0.getMessage(), assertionError0);
        }
        finally {
            b0.m(v);
            b0.q = z;
            b0.s = z1;
        }
    }

    public final void h(Serializable serializable0, Class class0, D0.b b0) {
        boolean z1;
        boolean z;
        v0.s s0 = this.c(new C0.a(class0));
        int v = b0.p;
        if(v == 2) {
            b0.p = 1;
        }
        try {
            z = b0.q;
            z1 = b0.s;
            b0.q = this.f;
            b0.s = false;
            s0.c(b0, serializable0);
        }
        catch(IOException iOException0) {
            throw new i(iOException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
        catch(AssertionError assertionError0) {
            throw new AssertionError("AssertionError (GSON 2.12.0): " + assertionError0.getMessage(), assertionError0);
        }
        finally {
            b0.m(v);
            b0.q = z;
            b0.s = z1;
        }
    }

    @Override
    public final String toString() {
        return "{serializeNulls:false,factories:" + this.e + ",instanceCreators:" + this.c + "}";
    }
}

