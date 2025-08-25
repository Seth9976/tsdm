package T1;

import C2.f;
import M2.g;
import M2.l;
import b.a;
import c2.b;
import c2.e;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import l2.c;
import n1.u;
import s3.h;
import z1.i;

public final class o extends s implements b, e {
    public final Class a;

    public o(Class class0) {
        i.e(class0, "klass");
        super();
        this.a = class0;
    }

    @Override  // c2.b
    public final T1.e a(c c0) {
        i.e(c0, "fqName");
        Class class0 = this.a;
        if(class0 != null) {
            Annotation[] arr_annotation = class0.getDeclaredAnnotations();
            return arr_annotation == null ? null : h.r(arr_annotation, c0);
        }
        return null;
    }

    public final List b() {
        Field[] arr_field = this.a.getDeclaredFields();
        i.d(arr_field, "klass.declaredFields");
        return l.t0(l.r0(new g(n1.i.y(arr_field), false, T1.l.q), m.q));
    }

    public final c c() {
        return d.a(this.a).b();
    }

    public final List d() {
        Method[] arr_method = this.a.getDeclaredMethods();
        i.d(arr_method, "klass.declaredMethods");
        return l.t0(l.r0(new g(n1.i.y(arr_method), true, new f(this, 10)), n.q));
    }

    public final ArrayList e() {
        i.e(this.a, "clazz");
        Method method0 = (Method)a.O().m;
        Object[] arr_object = method0 == null ? null : ((Object[])method0.invoke(this.a));
        if(arr_object == null) {
            arr_object = new Object[0];
        }
        ArrayList arrayList0 = new ArrayList(arr_object.length);
        for(int v = 0; v < arr_object.length; ++v) {
            arrayList0.add(new A(arr_object[v]));
        }
        return arrayList0;
    }

    // 去混淆评级： 低(20)
    @Override
    public final boolean equals(Object object0) {
        return object0 instanceof o && i.a(this.a, ((o)object0).a);
    }

    public final boolean f() {
        Class class0 = this.a;
        i.e(class0, "clazz");
        Method method0 = (Method)a.O().l;
        if(method0 == null) {
            throw new NullPointerException();
        }
        Object object0 = method0.invoke(class0);
        i.c(object0, "null cannot be cast to non-null type kotlin.Boolean");
        Boolean boolean0 = (Boolean)object0;
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    public final boolean g() {
        Class class0 = this.a;
        i.e(class0, "clazz");
        Method method0 = (Method)a.O().j;
        if(method0 == null) {
            throw new NullPointerException();
        }
        Object object0 = method0.invoke(class0);
        i.c(object0, "null cannot be cast to non-null type kotlin.Boolean");
        Boolean boolean0 = (Boolean)object0;
        return boolean0 == null ? false : boolean0.booleanValue();
    }

    @Override
    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override  // c2.b
    public final Collection s() {
        Class class0 = this.a;
        if(class0 != null) {
            Annotation[] arr_annotation = class0.getDeclaredAnnotations();
            if(arr_annotation != null) {
                return h.s(arr_annotation);
            }
        }
        return u.i;
    }

    @Override  // c2.e
    public final ArrayList t() {
        TypeVariable[] arr_typeVariable = this.a.getTypeParameters();
        i.d(arr_typeVariable, "klass.typeParameters");
        ArrayList arrayList0 = new ArrayList(arr_typeVariable.length);
        for(int v = 0; v < arr_typeVariable.length; ++v) {
            arrayList0.add(new C(arr_typeVariable[v]));
        }
        return arrayList0;
    }

    @Override
    public final String toString() {
        return o.class.getName() + ": " + this.a;
    }
}

