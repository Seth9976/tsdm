package com.dexterous.flutterlocalnotifications;

import D0.a;
import D0.b;
import O2.p;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import v0.e;
import v0.i;
import v0.j;
import v0.k;
import v0.l;
import v0.s;
import x0.d;
import x0.m;
import x0.n;
import y0.B;
import y0.i0;
import y0.o;
import y0.q;
import y0.w;

public final class h extends s {
    public final int a;
    public final Object b;
    public final Object c;
    public final Object d;

    public h(RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0, LinkedHashMap linkedHashMap0, LinkedHashMap linkedHashMap1) {
        this.a = 0;
        super();
        this.d = runtimeTypeAdapterFactory0;
        this.b = linkedHashMap0;
        this.c = linkedHashMap1;
    }

    public h(e e0, s s0, Type type0) {
        this.a = 1;
        super();
        this.b = e0;
        this.c = s0;
        this.d = type0;
    }

    @Override  // v0.s
    public final Object b(a a0) {
        if(this.a != 0) {
            return ((s)this.c).b(a0);
        }
        v0.h h0 = d.i(a0);
        k k0 = h0.k();
        RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0 = (RuntimeTypeAdapterFactory)this.d;
        v0.h h1 = (v0.h)k0.i.remove(runtimeTypeAdapterFactory0.typeFieldName);
        if(h1 == null) {
            throw new p("cannot deserialize " + runtimeTypeAdapterFactory0.baseType + " because it does not define a field named " + runtimeTypeAdapterFactory0.typeFieldName);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        String s = h1.l();
        s s1 = (s)((LinkedHashMap)this.b).get(s);
        if(s1 != null) {
            try {
                o o0 = new o(o.B);  // 初始化器: LD0/a;-><init>(Ljava/io/Reader;)V
                o0.x = new Object[0x20];
                o0.y = 0;
                o0.z = new String[0x20];
                o0.A = new int[0x20];
                o0.N(h0);
                return s1.b(o0);
            }
            catch(IOException iOException0) {
                throw new i(iOException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
            }
        }
        throw new p("cannot deserialize " + runtimeTypeAdapterFactory0.baseType + " subtype named " + s + "; did you forget to register a subtype?");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
    }

    @Override  // v0.s
    public final void c(b b0, Object object0) {
        q q0;
        if(this.a != 0) {
            Type type0 = (Type)this.d;
            Type type1 = object0 == null || !(type0 instanceof Class) && !(type0 instanceof TypeVariable) ? type0 : object0.getClass();
            s s0 = (s)this.c;
            if(type1 != type0) {
                C0.a a0 = new C0.a(type1);
                s s1 = ((e)this.b).c(a0);
                if(s1 instanceof w) {
                    s s2;
                    for(s2 = s0; s2 instanceof B; s2 = s3) {
                        s s3 = ((B)s2).d();
                        if(s3 == s2) {
                            break;
                        }
                    }
                    if(s2 instanceof w) {
                        s0 = s1;
                    }
                }
                else {
                    s0 = s1;
                }
            }
            s0.c(b0, object0);
            return;
        }
        Class class0 = object0.getClass();
        RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0 = (RuntimeTypeAdapterFactory)this.d;
        String s4 = (String)runtimeTypeAdapterFactory0.subtypeToLabel.get(class0);
        s s5 = (s)((LinkedHashMap)this.c).get(class0);
        if(s5 == null) {
            throw new p("cannot serialize " + class0.getName() + "; did you forget to register a subtype?");  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        s5.getClass();
        try {
            q0 = new q();
            s5.c(q0, object0);
            ArrayList arrayList0 = q0.w;
            if(!arrayList0.isEmpty()) {
                throw new IllegalStateException("Expected one JSON element but was " + arrayList0);
            }
        }
        catch(IOException iOException0) {
            throw new i(iOException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
        }
        n n0 = q0.y.k().i;
        if(n0.containsKey(runtimeTypeAdapterFactory0.typeFieldName)) {
            throw new p("cannot serialize " + class0.getName() + " because it already defines a field named " + runtimeTypeAdapterFactory0.typeFieldName);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
        }
        k k0 = new k();
        l l0 = new l(s4);
        n n1 = k0.i;
        n1.put(runtimeTypeAdapterFactory0.typeFieldName, l0);
        Iterator iterator0 = ((x0.l)n0.entrySet()).iterator();
        while(((x0.k)iterator0).hasNext()) {
            m m0 = ((x0.k)iterator0).b();
            String s6 = (String)m0.getKey();
            v0.h h0 = (v0.h)m0.getValue();
            if(h0 == null) {
                h0 = j.i;
            }
            n1.put(s6, h0);
        }
        i0.z.getClass();
        y0.m.e(b0, k0);
    }
}

