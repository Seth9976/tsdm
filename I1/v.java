package I1;

import C2.x;
import D1.c;
import H1.p0;
import H1.y0;
import N1.j;
import N1.t;
import Q1.U;
import Q1.w;
import b.a;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o2.g;
import s3.h;
import z1.i;

public final class v implements e {
    public final e a;
    public final boolean b;
    public final u c;

    public v(e e0, t t0, boolean z) {
        i.e(t0, "descriptor");
        Method method1;
        u u0;
        Method method0;
        super();
        this.a = e0;
        this.b = z;
        x x0 = t0.o();
        i.b(x0);
        Class class0 = a.j0(x0);
        if(class0 == null) {
            method0 = null;
        }
        else {
            try {
                method0 = class0.getDeclaredMethod("box-impl", a.I(class0, t0).getReturnType());
                i.d(method0, "{\n        getDeclaredMet…riptor).returnType)\n    }");
            }
            catch(NoSuchMethodException unused_ex) {
                throw new p0("No box method found in inline class: " + class0 + " (calling " + t0 + ')', 0);
            }
        }
        int v1 = -1;
        if(g.a(t0)) {
            u0 = new u(c.l, new Method[0], method0);
        }
        else {
            if(!(e0 instanceof r)) {
                if(!(t0 instanceof N1.i)) {
                    if(t0.F() == null || e0 instanceof d) {
                        v1 = 0;
                    }
                    else {
                        j j0 = t0.l();
                        i.d(j0, "descriptor.containingDeclaration");
                        v1 = g.b(j0) ? 0 : 1;
                    }
                }
                else if(!(e0 instanceof d)) {
                    v1 = 0;
                }
            }
            ArrayList arrayList0 = new ArrayList();
            w w0 = t0.g0();
            x x1 = w0 == null ? null : w0.d();
            if(x1 != null) {
                arrayList0.add(x1);
            }
            else if(t0 instanceof N1.i) {
                N1.e e1 = ((N1.i)t0).c0();
                i.d(e1, "descriptor.constructedClass");
                if(e1.A()) {
                    j j1 = e1.l();
                    i.c(j1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    arrayList0.add(((N1.e)j1).q());
                }
            }
            else {
                j j2 = t0.l();
                i.d(j2, "descriptor.containingDeclaration");
                if(j2 instanceof N1.e && g.b(j2)) {
                    arrayList0.add(((N1.e)j2).q());
                }
            }
            List list0 = t0.y0();
            i.d(list0, "descriptor.valueParameters");
            for(Object object0: list0) {
                arrayList0.add(((U)object0).d());
            }
            int v2 = arrayList0.size() + v1 + (t0.i() + (this.b ? (arrayList0.size() + 0x1F) / 0x20 + 1 : 0));
            if(android.support.v4.media.session.a.A(this) != v2) {
                throw new p0("Inconsistent number of parameters in the descriptor and Java reflection object: " + android.support.v4.media.session.a.A(this) + " != " + v2 + "\nCalling: " + t0 + "\nParameter types: " + this.a.p() + ")\nDefault: " + this.b, 0);
            }
            c c0 = h.L(Math.max(v1, 0), arrayList0.size() + v1);
            Method[] arr_method = new Method[v2];
            for(int v = 0; v < v2; ++v) {
                if(v > c0.j || c0.i > v) {
                    method1 = null;
                }
                else {
                    Class class1 = a.j0(((x)arrayList0.get(v - v1)));
                    if(class1 != null) {
                        method1 = a.I(class1, t0);
                    }
                }
                arr_method[v] = method1;
            }
            u0 = new u(c0, arr_method, method0);
        }
        this.c = u0;
    }

    @Override  // I1.e
    public final Type o() {
        return this.a.o();
    }

    @Override  // I1.e
    public final List p() {
        return this.a.p();
    }

    @Override  // I1.e
    public final Member q() {
        return this.a.q();
    }

    @Override  // I1.e
    public final Object r(Object[] arr_object) {
        u u0 = this.c;
        c c0 = (c)u0.j;
        Object[] arr_object1 = Arrays.copyOf(arr_object, arr_object.length);
        i.d(arr_object1, "copyOf(this, size)");
        int v = c0.i;
        int v1 = c0.j;
        if(v <= v1) {
            while(true) {
                Method method0 = ((Method[])u0.k)[v];
                Object object0 = arr_object[v];
                if(method0 != null) {
                    if(object0 == null) {
                        Class class0 = method0.getReturnType();
                        i.d(class0, "method.returnType");
                        object0 = y0.e(class0);
                    }
                    else {
                        object0 = method0.invoke(object0);
                    }
                }
                arr_object1[v] = object0;
                if(v == v1) {
                    break;
                }
                ++v;
            }
        }
        Object object1 = this.a.r(arr_object1);
        Method method1 = (Method)u0.l;
        if(method1 != null) {
            Object object2 = method1.invoke(null, object1);
            return object2 == null ? object1 : object2;
        }
        return object1;
    }
}

