package z1;

import E1.c;
import H1.e;
import N2.m;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import m1.f;
import n1.j;
import n1.n;
import n1.o;
import n1.y;
import y1.a;
import y1.b;

public final class d implements c, z1.c {
    public final Class i;
    public static final Map j;
    public static final HashMap k;
    public static final LinkedHashMap l;

    static {
        int v = 0;
        List list0 = n.q(new Class[]{a.class, b.class, y1.c.class, y1.d.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class, e.class});
        ArrayList arrayList0 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            if(v >= 0) {
                arrayList0.add(new f(((Class)object0), v));
                ++v;
                continue;
            }
            n.t();
            throw null;
        }
        d.j = y.t(arrayList0);
        HashMap hashMap0 = new HashMap();
        hashMap0.put("boolean", "kotlin.Boolean");
        hashMap0.put("char", "kotlin.Char");
        hashMap0.put("byte", "kotlin.Byte");
        hashMap0.put("short", "kotlin.Short");
        hashMap0.put("int", "kotlin.Int");
        hashMap0.put("float", "kotlin.Float");
        hashMap0.put("long", "kotlin.Long");
        hashMap0.put("double", "kotlin.Double");
        HashMap hashMap1 = new HashMap();
        hashMap1.put("java.lang.Boolean", "kotlin.Boolean");
        hashMap1.put("java.lang.Character", "kotlin.Char");
        hashMap1.put("java.lang.Byte", "kotlin.Byte");
        hashMap1.put("java.lang.Short", "kotlin.Short");
        hashMap1.put("java.lang.Integer", "kotlin.Int");
        hashMap1.put("java.lang.Float", "kotlin.Float");
        hashMap1.put("java.lang.Long", "kotlin.Long");
        hashMap1.put("java.lang.Double", "kotlin.Double");
        HashMap hashMap2 = new HashMap();
        hashMap2.put("java.lang.Object", "kotlin.Any");
        hashMap2.put("java.lang.String", "kotlin.String");
        hashMap2.put("java.lang.CharSequence", "kotlin.CharSequence");
        hashMap2.put("java.lang.Throwable", "kotlin.Throwable");
        hashMap2.put("java.lang.Cloneable", "kotlin.Cloneable");
        hashMap2.put("java.lang.Number", "kotlin.Number");
        hashMap2.put("java.lang.Comparable", "kotlin.Comparable");
        hashMap2.put("java.lang.Enum", "kotlin.Enum");
        hashMap2.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        hashMap2.put("java.lang.Iterable", "kotlin.collections.Iterable");
        hashMap2.put("java.util.Iterator", "kotlin.collections.Iterator");
        hashMap2.put("java.util.Collection", "kotlin.collections.Collection");
        hashMap2.put("java.util.List", "kotlin.collections.List");
        hashMap2.put("java.util.Set", "kotlin.collections.Set");
        hashMap2.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        hashMap2.put("java.util.Map", "kotlin.collections.Map");
        hashMap2.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        hashMap2.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        hashMap2.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        hashMap2.putAll(hashMap0);
        hashMap2.putAll(hashMap1);
        Collection collection0 = hashMap0.values();
        i.d(collection0, "<get-values>(...)");
        Iterator iterator1 = collection0.iterator();
        while(iterator1.hasNext()) {
            i.b("kotlin.Long");
            hashMap2.put("kotlin.jvm.internal.LongCompanionObject", "kotlin.Long.Companion");
        }
        for(Object object1: d.j.entrySet()) {
            hashMap2.put("H1.e", "kotlin.Function" + ((Number)((Map.Entry)object1).getValue()).intValue());
        }
        d.k = hashMap2;
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(y.n(hashMap2.size()));
        Iterator iterator3 = hashMap2.entrySet().iterator();
        while(iterator3.hasNext()) {
            iterator3.next();
            i.b("kotlin.Function0");
            linkedHashMap0.put("y1.a", "Function0");
        }
        d.l = linkedHashMap0;
    }

    public d(Class class0) {
        i.e(class0, "jClass");
        super();
        this.i = class0;
    }

    @Override  // E1.c
    public final String a() {
        Class class0 = this.i;
        i.e(class0, "jClass");
        String s = null;
        if(class0.isAnonymousClass() || class0.isLocalClass()) {
            return null;
        }
        HashMap hashMap0 = d.k;
        if(class0.isArray()) {
            Class class1 = class0.getComponentType();
            if(class1.isPrimitive()) {
                String s1 = (String)hashMap0.get(class1.getName());
                if(s1 != null) {
                    s = s1 + "Array";
                }
            }
            return s == null ? "kotlin.Array" : s;
        }
        String s2 = (String)hashMap0.get(class0.getName());
        return s2 == null ? class0.getCanonicalName() : s2;
    }

    @Override  // E1.c
    public final String b() {
        Class class0 = this.i;
        i.e(class0, "jClass");
        String s = null;
        if(class0.isAnonymousClass()) {
            return null;
        }
        if(class0.isLocalClass()) {
            String s1 = class0.getSimpleName();
            Method method0 = class0.getEnclosingMethod();
            if(method0 != null) {
                return m.e0(s1, method0.getName() + '$', s1);
            }
            Constructor constructor0 = class0.getEnclosingConstructor();
            return constructor0 == null ? m.f0(s1) : m.e0(s1, constructor0.getName() + '$', s1);
        }
        LinkedHashMap linkedHashMap0 = d.l;
        if(class0.isArray()) {
            Class class1 = class0.getComponentType();
            if(class1.isPrimitive()) {
                String s2 = (String)linkedHashMap0.get(class1.getName());
                if(s2 != null) {
                    s = s2 + "Array";
                }
            }
            return s == null ? "Array" : s;
        }
        String s3 = (String)linkedHashMap0.get(class0.getName());
        return s3 == null ? class0.getSimpleName() : s3;
    }

    @Override  // z1.c
    public final Class c() {
        return this.i;
    }

    @Override  // E1.c
    public final boolean d(Object object0) {
        Class class0 = this.i;
        i.e(class0, "jClass");
        i.c(d.j, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.get, V of kotlin.collections.MapsKt__MapsKt.get>");
        Integer integer0 = (Integer)d.j.get(class0);
        if(integer0 != null) {
            return w.c(integer0.intValue(), object0);
        }
        if(class0.isPrimitive()) {
            class0 = j.n(j.p(class0));
        }
        return class0.isInstance(object0);
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof d && j.n(this).equals(j.n(((c)object0)));
    }

    @Override
    public final int hashCode() {
        return j.n(this).hashCode();
    }

    @Override
    public final String toString() {
        return this.i + " (Kotlin reflection is not available)";
    }
}

