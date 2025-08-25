package z;

import C.b;
import D.k;
import D.p;
import L0.a;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import j..util.DesugarCollections;
import j..util.Objects;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import n1.j;
import o.m;
import s.i;
import y.d;

public abstract class e {
    public static final j a;
    public static final i b;

    static {
        Trace.beginSection("TypefaceCompat static init");
        int v = Build.VERSION.SDK_INT;
        if(v >= 29) {
            e.a = new z.j();  // 初始化器: Ln1/j;-><init>()V
        }
        else if(v >= 28) {
            e.a = new z.i();  // 初始化器: Lz/h;-><init>()V
        }
        else if(v >= 26) {
            e.a = new h();
        }
        else if(v >= 24) {
            Method method0 = g.c;
            if(method0 == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            e.a = method0 == null ? new f() : new g();  // 初始化器: Ln1/j;-><init>()V / 初始化器: Ln1/j;-><init>()V
        }
        else {
            e.a = new f();  // 初始化器: Ln1/j;-><init>()V
        }
        e.b = new i(16);
        Trace.endSection();
    }

    public static Typeface a(Context context0, d d0, Resources resources0, int v, String s, int v1, int v2, m2.f f0) {
        s.j j1;
        Object object2;
        Future future0;
        Typeface typeface2;
        List list0;
        Typeface typeface1;
        Typeface typeface0;
        if(d0 instanceof y.g) {
            String s1 = ((y.g)d0).e;
            typeface0 = null;
            if(s1 == null || s1.isEmpty()) {
                typeface1 = null;
            }
            else {
                typeface1 = Typeface.create(s1, 0);
                if(typeface1 == null || typeface1.equals(Typeface.create(Typeface.DEFAULT, 0))) {
                    typeface1 = null;
                }
            }
            if(typeface1 != null) {
                new Handler(Looper.getMainLooper()).post(new F0.j(f0, typeface1, 7));
                return typeface1;
            }
            boolean z = ((y.g)d0).d == 0;
            int v3 = ((y.g)d0).c;
            Handler handler0 = new Handler(Looper.getMainLooper());
            m m0 = new m();  // 初始化器: Ljava/lang/Object;-><init>()V
            m0.i = f0;
            D.g g0 = ((y.g)d0).b;
            if(g0 == null) {
                ArrayList arrayList1 = new ArrayList(1);
                Object object1 = new Object[]{((y.g)d0).a}[0];
                Objects.requireNonNull(object1);
                arrayList1.add(object1);
                list0 = DesugarCollections.unmodifiableList(arrayList1);
            }
            else {
                Object[] arr_object = {((y.g)d0).a, g0};
                ArrayList arrayList0 = new ArrayList(2);
                for(int v4 = 0; v4 < 2; ++v4) {
                    Object object0 = arr_object[v4];
                    Objects.requireNonNull(object0);
                    arrayList0.add(object0);
                }
                list0 = DesugarCollections.unmodifiableList(arrayList0);
            }
            b b0 = new b(handler0, 1);
            a a0 = new a(m0, b0, 4);
            if(z) {
                if(list0.size() > 1) {
                    throw new IllegalArgumentException("Fallbacks with blocking fetches are not supported for performance reasons");
                }
                D.g g1 = (D.g)list0.get(0);
                ArrayList arrayList2 = new ArrayList(1);
                Objects.requireNonNull(g1);
                arrayList2.add(g1);
                String s2 = k.a(v2, DesugarCollections.unmodifiableList(arrayList2));
                typeface2 = (Typeface)k.a.a(s2);
                if(typeface2 != null) {
                    b0.execute(new D.a(m0, typeface2, 0));
                    typeface0 = typeface2;
                }
                else if(v3 == -1) {
                    ArrayList arrayList3 = new ArrayList(1);
                    Objects.requireNonNull(g1);
                    arrayList3.add(g1);
                    D.j j0 = k.b(s2, context0, DesugarCollections.unmodifiableList(arrayList3), v2);
                    a0.v(j0);
                    typeface0 = j0.a;
                }
                else {
                    D.h h0 = new D.h(s2, context0, g1, v2, 0);
                    try {
                        future0 = k.b.submit(h0);
                    }
                    catch(InterruptedException unused_ex) {
                        goto label_68;
                    }
                    try {
                        object2 = future0.get(((long)v3), TimeUnit.MILLISECONDS);
                        goto label_65;
                    }
                    catch(ExecutionException executionException0) {
                    }
                    catch(InterruptedException interruptedException0) {
                        throw interruptedException0;
                    }
                    catch(TimeoutException unused_ex) {
                        goto label_68;
                    }
                    try {
                        throw new RuntimeException(executionException0);
                    label_65:
                        a0.v(((D.j)object2));
                        typeface0 = ((D.j)object2).a;
                    }
                    catch(InterruptedException unused_ex) {
                    label_68:
                        D.b b1 = new D.b(((m)a0.j), -3);
                        ((b)a0.k).execute(b1);
                    }
                }
            }
            else {
                String s3 = k.a(v2, list0);
                typeface2 = (Typeface)k.a.a(s3);
                if(typeface2 == null) {
                    D.i i0 = new D.i(a0, 0);
                    synchronized(k.c) {
                        j1 = k.d;
                        ArrayList arrayList4 = (ArrayList)j1.get(s3);
                        if(arrayList4 == null) {
                            goto label_87;
                        }
                        else {
                            arrayList4.add(i0);
                        }
                    }
                    goto label_109;
                label_87:
                    ArrayList arrayList5 = new ArrayList();
                    arrayList5.add(i0);
                    j1.put(s3, arrayList5);
                    D.h h1 = new D.h(s3, context0, list0, v2, 1);
                    D.i i1 = new D.i(s3, 1);
                    Handler handler1 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                    p p0 = new p();
                    p0.j = h1;
                    p0.k = i1;
                    p0.l = handler1;
                    k.b.execute(p0);
                }
                else {
                    b0.execute(new D.a(m0, typeface2, 0));
                    typeface0 = typeface2;
                }
            }
        }
        else {
            typeface0 = e.a.f(context0, ((y.e)d0), resources0, v2);
            if(typeface0 == null) {
                f0.a();
            }
            else {
                new Handler(Looper.getMainLooper()).post(new F0.j(f0, typeface0, 7));
            }
        }
    label_109:
        if(typeface0 != null) {
            String s4 = e.b(resources0, v, s, v1, v2);
            e.b.b(s4, typeface0);
        }
        return typeface0;
    }

    public static String b(Resources resources0, int v, String s, int v1, int v2) {
        return resources0.getResourcePackageName(v) + '-' + s + '-' + v1 + '-' + v + '-' + v2;
    }
}

