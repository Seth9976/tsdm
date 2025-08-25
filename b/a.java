package b;

import A2.m;
import B2.o;
import C2.L;
import C2.O;
import C2.P;
import C2.X;
import C2.Z;
import C2.b0;
import C2.q;
import C2.x;
import E1.s;
import G.C;
import G.N;
import H1.p0;
import H1.y0;
import K.b;
import L1.e;
import N1.Q;
import N1.g;
import N1.j;
import N1.t;
import Q1.U;
import Q1.w;
import a2.B;
import android.app.Activity;
import android.content.ClipData.Item;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ContentResolver;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap.CompressFormat;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.WindowManager;
import android.view.inputmethod.EditorInfo;
import android.widget.EdgeEffect;
import e2.p;
import e2.r;
import g2.G;
import i2.f;
import io.flutter.plugins.GeneratedPluginRegistrant;
import j2.k;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import k2.h;
import l2.c;
import m2.A;
import m2.l;
import m2.n;
import n1.u;
import n1.v;
import n1.y;
import s2.d;
import z1.i;

public abstract class a {
    public static m a;
    public static long b;
    public static Method c;
    public static Method d;
    public static Method e;

    public static final Object A(l l0, n n0, int v) {
        i.e(l0, "<this>");
        i.e(n0, "extension");
        l0.m(n0);
        m2.i i0 = l0.i;
        i0.getClass();
        m2.m m0 = n0.d;
        if(!m0.k) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        A a0 = i0.a;
        Object object0 = a0.get(m0);
        if(v < (object0 == null ? 0 : ((List)object0).size())) {
            l0.m(n0);
            if(!m0.k) {
                throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
            }
            Object object1 = a0.get(m0);
            if(object1 == null) {
                throw new IndexOutOfBoundsException();
            }
            return n0.a(((List)object1).get(v));
        }
        return null;
    }

    public static final e B(g g0) {
        if(g0 instanceof N1.e && K1.i.I(g0)) {
            l2.e e0 = d.h(g0);
            if(e0.d() && !e0.a.isEmpty()) {
                String s = e0.f().b();
                i.d(s, "shortName().asString()");
                c c0 = e0.g().e();
                i.d(c0, "toSafe().parent()");
                e.k.getClass();
                L1.d d0 = z2.d.k(s, c0);
                return d0 == null ? null : d0.a;
            }
        }
        return null;
    }

    public static final B C(N1.e e0) {
        B b0;
        N1.e e1 = null;
        i.e(e0, "<this>");
        Iterator iterator0 = e0.q().I0().j().iterator();
    alab1:
        while(true) {
            while(true) {
                b0 = null;
                if(!iterator0.hasNext()) {
                    break alab1;
                }
                Object object0 = iterator0.next();
                x x0 = (x)object0;
                if(K1.i.x(x0)) {
                    break;
                }
                g g0 = x0.I0().i();
                if(!o2.e.n(g0, 1) && !o2.e.n(g0, 3)) {
                    break;
                }
                i.c(g0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                e1 = (N1.e)g0;
                break alab1;
            }
        }
        if(e1 == null) {
            return null;
        }
        v2.n n0 = e1.b0();
        if(n0 instanceof B) {
            b0 = (B)n0;
        }
        return b0 == null ? a.C(e1) : b0;
    }

    public static final p D(G g0, f f0, Q1.B b0, boolean z, boolean z1, boolean z2) {
        i.e(g0, "proto");
        i.e(f0, "nameResolver");
        i.d(k.d, "propertySignature");
        j2.e e0 = (j2.e)a.z(g0, k.d);
        if(e0 != null) {
            if(z) {
                k2.d d0 = h.b(g0, f0, b0, z2);
                return d0 == null ? null : android.support.v4.media.session.a.y(d0);
            }
            if(z1 && (e0.j & 2) == 2) {
                j2.c c0 = e0.l;
                i.d(c0, "signature.syntheticMethod");
                return new p(f0.p(c0.k) + f0.p(c0.l));
            }
        }
        return null;
    }

    public static p E(G g0, f f0, Q1.B b0, int v) {
        boolean z = (v & 8) == 0;
        return (v & 16) == 0 ? a.D(g0, f0, b0, z, true, true) : a.D(g0, f0, b0, z, false, true);
    }

    public static final x F(x x0) {
        i.e(x0, "<this>");
        a.P(x0);
        if(x0.s().c(K1.n.p) != null) {
            int v = a.i(x0);
            return ((O)x0.v0().get(v)).b();
        }
        return null;
    }

    public static final x G(Q q0) {
        N1.e e0;
        List list0 = q0.getUpperBounds();
        i.d(list0, "upperBounds");
        list0.isEmpty();
        List list1 = q0.getUpperBounds();
        i.d(list1, "upperBounds");
        Iterator iterator0 = list1.iterator();
        while(true) {
            e0 = null;
            if(!iterator0.hasNext()) {
                break;
            }
            Object object0 = iterator0.next();
            g g0 = ((x)object0).I0().i();
            if(g0 instanceof N1.e) {
                e0 = (N1.e)g0;
            }
            if(e0 != null && e0.L() != 2 && e0.L() != 5) {
                e0 = object0;
                break;
            }
        }
        if(((x)e0) == null) {
            List list2 = q0.getUpperBounds();
            i.d(list2, "upperBounds");
            Object object1 = n1.l.E(list2);
            i.d(object1, "upperBounds.first()");
            return (x)object1;
        }
        return (x)e0;
    }

    public static ResolveInfo H(Activity activity0) {
        i.e(activity0, "context");
        return activity0.getPackageManager().resolveActivity(new Intent("androidx.activity.result.contract.action.PICK_IMAGES"), 0x110000);
    }

    public static final Method I(Class class0, N1.c c0) {
        i.e(c0, "descriptor");
        try {
            Method method0 = class0.getDeclaredMethod("unbox-impl");
            i.d(method0, "{\n        getDeclaredMet…LINE_CLASS_MEMBERS)\n    }");
            return method0;
        }
        catch(NoSuchMethodException unused_ex) {
            throw new p0("No unbox method found in inline class: " + class0 + " (calling " + c0 + ')', 0);
        }
    }

    public static final Object J(o o0, s s0) {
        i.e(o0, "<this>");
        i.e(s0, "p");
        return o0.d();
    }

    public static final List K(x x0) {
        i.e(x0, "<this>");
        a.P(x0);
        List list0 = x0.v0();
        int v = a.i(x0);
        return !a.P(x0) || x0.s().c(K1.n.p) == null ? list0.subList(v, list0.size() - 1) : list0.subList(v + 1, list0.size() - 1);
    }

    public static String L(f.f f0) {
        i.e(f0, "input");
        if(f0 instanceof f.d) {
            return "image/*";
        }
        if(f0 instanceof f.e) {
            return "video/*";
        }
        if(!(f0 instanceof f.c)) {
            throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        return null;
    }

    public static void M(String s, Exception exception0) {
        if(exception0 instanceof InvocationTargetException) {
            Throwable throwable0 = exception0.getCause();
            throw throwable0 instanceof RuntimeException ? ((RuntimeException)throwable0) : new RuntimeException(throwable0);
        }
        Log.v("Trace", "Unable to call " + s + " via reflection", exception0);
    }

    public static final boolean N(Q q0, L l0, Set set0) {
        i.e(q0, "typeParameter");
        List list0 = q0.getUpperBounds();
        i.d(list0, "typeParameter.upperBounds");
        if(!list0.isEmpty()) {
            for(Object object0: list0) {
                i.d(((x)object0), "upperBound");
                if(a.h(((x)object0), q0.q().I0(), set0) && (l0 == null || i.a(((x)object0).I0(), l0))) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public static m O() {
        m m1;
        m m0 = a.a;
        if(m0 == null) {
            try {
                m1 = new m(Class.class.getMethod("isSealed"), Class.class.getMethod("getPermittedSubclasses"), Class.class.getMethod("isRecord"), Class.class.getMethod("getRecordComponents"), 7);
            }
            catch(NoSuchMethodException unused_ex) {
                m1 = new m(null, null, null, null, 7);
            }
            a.a = m1;
            return m1;
        }
        return m0;
    }

    public static final boolean P(x x0) {
        i.e(x0, "<this>");
        g g0 = x0.I0().i();
        if(g0 != null) {
            e e0 = a.B(g0);
            return e0 == e.l || e0 == e.m;
        }
        return false;
    }

    public static final boolean Q(x x0) {
        i.e(x0, "<this>");
        g g0 = x0.I0().i();
        return (g0 == null ? null : a.B(g0)) == e.m;
    }

    // 去混淆评级： 低(20)
    public static boolean R(char c) {
        return Character.isWhitespace(c) || Character.isSpaceChar(c);
    }

    public static final b0 S(x x0) {
        i.e(x0, "<this>");
        b0 b00 = Z.g(x0, true);
        i.d(b00, "makeNullable(this)");
        return b00;
    }

    public static e2.l T(t t0, U u0) {
        i.e(t0, "f");
        boolean z = i.a(((Q1.o)t0).getName().b(), "remove");
        L2.d d0 = L2.d.j;
        N1.e e0 = null;
        if(z && t0.y0().size() == 1 && !(d.k(t0).l() instanceof Y1.c) && !K1.i.z(t0)) {
            List list0 = t0.a().y0();
            i.d(list0, "f.original.valueParameters");
            x x0 = ((U)n1.l.T(list0)).d();
            i.d(x0, "f.original.valueParameters.single().type");
            r r0 = r.k;
            e2.l l0 = (e2.l)s3.h.x(x0, r0, d0);
            e2.k k0 = l0 instanceof e2.k ? ((e2.k)l0) : null;
            if((k0 == null ? null : k0.i) == t2.c.q) {
                t t1 = W1.f.a(t0);
                if(t1 != null) {
                    List list1 = t1.a().y0();
                    i.d(list1, "overridden.original.valueParameters");
                    x x1 = ((U)n1.l.T(list1)).d();
                    i.d(x1, "overridden.original.valueParameters.single().type");
                    e2.l l1 = (e2.l)s3.h.x(x1, r0, d0);
                    j j0 = t1.l();
                    i.d(j0, "overridden.containingDeclaration");
                    if(!d.h(j0).equals(K1.n.J.i()) || !(l1 instanceof e2.j) || !i.a(((e2.j)l1).i, "java/lang/Object")) {
                        goto label_23;
                    }
                    goto label_33;
                }
            }
        }
    label_23:
        if(t0.y0().size() == 1) {
            j j1 = t0.l();
            N1.e e1 = j1 instanceof N1.e ? ((N1.e)j1) : null;
            if(e1 != null) {
                List list2 = t0.y0();
                i.d(list2, "f.valueParameters");
                g g0 = ((U)n1.l.T(list2)).d().I0().i();
                if(g0 instanceof N1.e) {
                    e0 = (N1.e)g0;
                }
                if(e0 != null && K1.i.t(e1) != null && d.g(e1).equals(d.g(e0))) {
                label_33:
                    x x2 = u0.d();
                    i.d(x2, "valueParameterDescriptor.type");
                    return (e2.l)s3.h.x(a.S(x2), r.k, d0);
                }
            }
        }
        x x3 = u0.d();
        i.d(x3, "valueParameterDescriptor.type");
        return (e2.l)s3.h.x(x3, r.k, d0);
    }

    public abstract void U(Throwable arg1);

    public abstract void V(m arg1);

    public static float W(EdgeEffect edgeEffect0, float f, float f1) {
        if(Build.VERSION.SDK_INT >= 0x1F) {
            return K.c.c(edgeEffect0, f, f1);
        }
        b.a(edgeEffect0, f, f1);
        return f;
    }

    public static void X(T0.c c0) {
        try {
            GeneratedPluginRegistrant.registerWith(c0);
        }
        catch(Exception exception0) {
            Log.e("GeneratedPluginsRegister", "Tried to automatically register plugins with FlutterEngine (" + c0 + ") but could not find or invoke the GeneratedPluginRegistrant.");
            Log.e("GeneratedPluginsRegister", "Received exception while registering", exception0);
        }
    }

    public static final x Y(x x0, O1.i i0) {
        return x0.s().isEmpty() && i0.isEmpty() ? x0 : x0.L0().O0(C2.c.q(x0.H0(), i0));
    }

    public static final b0 Z(x x0) {
        i.e(x0, "<this>");
        b0 b00 = x0.L0();
        if(b00 instanceof q) {
            C2.B b0 = ((q)b00).j;
            if(!b0.I0().k().isEmpty() && b0.I0().i() != null) {
                List list0 = b0.I0().k();
                i.d(list0, "constructor.parameters");
                ArrayList arrayList0 = new ArrayList(n1.o.u(list0));
                for(Object object0: list0) {
                    arrayList0.add(new C2.G(((Q)object0)));
                }
                b0 = C2.c.p(b0, arrayList0, null, 2);
            }
            C2.B b1 = ((q)b00).k;
            if(!b1.I0().k().isEmpty() && b1.I0().i() != null) {
                List list1 = b1.I0().k();
                i.d(list1, "constructor.parameters");
                ArrayList arrayList1 = new ArrayList(n1.o.u(list1));
                for(Object object1: list1) {
                    arrayList1.add(new C2.G(((Q)object1)));
                }
                b1 = C2.c.p(b1, arrayList1, null, 2);
            }
            return C2.c.g(C2.d.j(b0, b1), b00);
        }
        if(!(b00 instanceof C2.B)) {
            throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
        }
        b0 b01 = (C2.B)b00;
        if(!b01.I0().k().isEmpty() && b01.I0().i() != null) {
            List list2 = b01.I0().k();
            i.d(list2, "constructor.parameters");
            ArrayList arrayList2 = new ArrayList(n1.o.u(list2));
            for(Object object2: list2) {
                arrayList2.add(new C2.G(((Q)object2)));
            }
            b01 = C2.c.p(((C2.B)b01), arrayList2, null, 2);
        }
        return C2.c.g(b01, b00);
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 18 ? 2 : 3)];
        switch(v) {
            case 1: 
            case 7: 
            case 13: {
                arr_object[0] = "membersFromSupertypes";
                break;
            }
            case 2: 
            case 8: 
            case 14: {
                arr_object[0] = "membersFromCurrent";
                break;
            }
            case 3: 
            case 9: 
            case 15: {
                arr_object[0] = "classDescriptor";
                break;
            }
            case 4: 
            case 10: 
            case 16: {
                arr_object[0] = "errorReporter";
                break;
            }
            case 5: 
            case 11: 
            case 17: {
                arr_object[0] = "overridingUtil";
                break;
            }
            case 18: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
                break;
            }
            case 20: {
                arr_object[0] = "annotationClass";
                break;
            }
            default: {
                arr_object[0] = "name";
            }
        }
        arr_object[1] = v == 18 ? "resolveOverrides" : "kotlin/reflect/jvm/internal/impl/load/java/components/DescriptorResolverUtils";
        switch(v) {
            case 6: 
            case 7: 
            case 8: 
            case 9: 
            case 10: 
            case 11: {
                arr_object[2] = "resolveOverridesForStaticMembers";
                break;
            }
            case 12: 
            case 13: 
            case 14: 
            case 15: 
            case 16: 
            case 17: {
                arr_object[2] = "resolveOverrides";
                break;
            }
            case 18: {
                break;
            }
            case 19: 
            case 20: {
                arr_object[2] = "getAnnotationParameterByName";
                break;
            }
            default: {
                arr_object[2] = "resolveOverridesForNonStaticMembers";
            }
        }
        String s = String.format((v == 18 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 18 ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalArgumentException0;
    }

    public static LinkedHashSet a0(l2.f f0, Collection collection0, Collection collection1, N1.e e0, y2.l l0, o2.l l1, boolean z) {
        if(f0 != null) {
            if(collection0 != null) {
                if(e0 != null) {
                    if(l0 != null) {
                        if(l1 != null) {
                            LinkedHashSet linkedHashSet0 = new LinkedHashSet();
                            l1.h(f0, collection0, collection1, e0, new X1.a(l0, linkedHashSet0, z));
                            return linkedHashSet0;
                        }
                        a.a(17);
                        throw null;
                    }
                    a.a(16);
                    throw null;
                }
                a.a(15);
                throw null;
            }
            a.a(13);
            throw null;
        }
        a.a(12);
        throw null;
    }

    public static final List b(Throwable throwable0) {
        return n1.n.q(new String[]{throwable0.getClass().getSimpleName(), throwable0.toString(), "Cause: " + throwable0.getCause() + ", Stacktrace: " + Log.getStackTraceString(throwable0)});
    }

    public static LinkedHashSet b0(l2.f f0, AbstractCollection abstractCollection0, Collection collection0, N1.e e0, y2.l l0, o2.l l1) {
        if(f0 != null) {
            if(e0 != null) {
                if(l0 != null) {
                    if(l1 != null) {
                        return a.a0(f0, abstractCollection0, collection0, e0, l0, l1, false);
                    }
                    a.a(5);
                    throw null;
                }
                a.a(4);
                throw null;
            }
            a.a(3);
            throw null;
        }
        a.a(0);
        throw null;
    }

    public static final P c(x x0) {
        i.e(x0, "<this>");
        return new P(1, x0);
    }

    public static LinkedHashSet c0(l2.f f0, Collection collection0, AbstractCollection abstractCollection0, a2.i i0, S1.e e0, o2.l l0) {
        if(f0 != null) {
            if(collection0 != null) {
                if(i0 != null) {
                    if(e0 != null) {
                        if(l0 != null) {
                            return a.a0(f0, collection0, abstractCollection0, i0, e0, l0, true);
                        }
                        a.a(11);
                        throw null;
                    }
                    a.a(10);
                    throw null;
                }
                a.a(9);
                throw null;
            }
            a.a(7);
            throw null;
        }
        a.a(6);
        throw null;
    }

    public static void d(Context context0, l1.b b0) {
        N n0;
        Rect rect0;
        Activity activity0 = a.s(context0);
        if(activity0 != null) {
            i0.m.a.getClass();
            int v = Build.VERSION.SDK_INT;
            if(v >= 30) {
                rect0 = ((WindowManager)H.b.j(activity0)).getMaximumWindowMetrics().getBounds();
                i.d(rect0, "wm.maximumWindowMetrics.bounds");
            }
            else {
                Object object0 = activity0.getSystemService("window");
                i.c(object0, "null cannot be cast to non-null type android.view.WindowManager");
                Display display0 = ((WindowManager)object0).getDefaultDisplay();
                i.d(display0, "display");
                Point point0 = new Point();
                display0.getRealSize(point0);
                rect0 = new Rect(0, 0, point0.x, point0.y);
            }
            if(v >= 30) {
                n0 = m0.a.a.a(activity0);
            }
            else {
                C c0 = v >= 29 ? new C() : new G.A();
                n0 = c0.b();
                i.d(n0, "{\n            WindowInse…ilder().build()\n        }");
            }
            int v1 = rect0.left;
            int v2 = rect0.top;
            int v3 = rect0.right;
            int v4 = rect0.bottom;
            if(v1 > v3) {
                throw new IllegalArgumentException(("Left must be less than or equal to right, left: " + v1 + ", right: " + v3).toString());
            }
            if(v2 > v4) {
                throw new IllegalArgumentException(("top must be less than or equal to bottom, top: " + v2 + ", bottom: " + v4).toString());
            }
            i.e(n0, "_windowInsetsCompat");
            float f = (float)new Rect(v1, v2, v3, v4).width();
            float f1 = (float)new Rect(v1, v2, v3, v4).height();
            DisplayMetrics displayMetrics0 = context0.getResources().getDisplayMetrics();
            ((T0.c)b0).a.updateDisplayMetrics(0, f, f1, displayMetrics0.density);
        }
    }

    public void d0(boolean z) {
    }

    public static void e(int v) {
        if(2 <= v && v < 37) {
            return;
        }
        StringBuilder stringBuilder0 = X.j("radix ", v, " was not in valid range ");
        stringBuilder0.append(new D1.c(2, 36, 1));  // 初始化器: LD1/a;-><init>(III)V
        throw new IllegalArgumentException(stringBuilder0.toString());
    }

    public void e0(boolean z) {
    }

    public static final Object f(Object object0, N1.c c0) {
        if(!(c0 instanceof N1.L) || !o2.g.d(((N1.U)c0))) {
            x x0 = a.y(c0);
            if(x0 != null) {
                Class class0 = a.j0(x0);
                return class0 == null ? object0 : a.I(class0, c0).invoke(object0);
            }
        }
        return object0;
    }

    public static void f0(EditorInfo editorInfo0, CharSequence charSequence0, int v, int v1) {
        if(editorInfo0.extras == null) {
            editorInfo0.extras = new Bundle();
        }
        SpannableStringBuilder spannableStringBuilder0 = charSequence0 == null ? null : new SpannableStringBuilder(charSequence0);
        editorInfo0.extras.putCharSequence("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SURROUNDING_TEXT", spannableStringBuilder0);
        editorInfo0.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_HEAD", v);
        editorInfo0.extras.putInt("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_SELECTION_END", v1);
    }

    public static final O1.i g(O1.i i0, O1.i i1) {
        i.e(i0, "first");
        i.e(i1, "second");
        if(i0.isEmpty()) {
            return i1;
        }
        return i1.isEmpty() ? i0 : new O1.j(new O1.i[]{i0, i1});
    }

    public static final String g0(N1.e e0, String s) {
        String s1;
        i.e(e0, "classDescriptor");
        l2.e e1 = d.g(e0).i();
        i.d(e1, "fqNameSafe.toUnsafe()");
        l2.b b0 = M1.d.f(e1);
        if(b0 == null) {
            s1 = s3.h.e(e0, e2.g.d);
        }
        else {
            s1 = t2.b.b(b0).e();
            i.d(s1, "byClassId(it).internalName");
        }
        i.e(s1, "internalName");
        return s1 + '.' + s;
    }

    public static final boolean h(x x0, L l0, Set set0) {
        boolean z;
        if(!i.a(x0.I0(), l0)) {
            g g0 = x0.I0().i();
            N1.h h0 = g0 instanceof N1.h ? ((N1.h)g0) : null;
            List list0 = h0 == null ? null : h0.r();
            M2.q q0 = n1.l.c0(x0.v0());
            if(!(q0 instanceof Collection) || !((Collection)q0).isEmpty()) {
                Iterator iterator0 = q0.iterator();
                while(((M2.b)iterator0).j.hasNext()) {
                    n1.x x1 = (n1.x)((M2.b)iterator0).next();
                    O o0 = (O)x1.b;
                    Q q1 = list0 == null ? null : ((Q)n1.l.H(x1.a, list0));
                    if((q1 == null || set0 == null || !set0.contains(q1)) && !o0.c()) {
                        x x2 = o0.b();
                        i.d(x2, "argument.type");
                        z = a.h(x2, l0, set0);
                    }
                    else {
                        z = false;
                    }
                    if(!z) {
                        continue;
                    }
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public static void h0(y1.c c0, O2.a a0, O2.a a1) {
        try {
            q1.d d0 = n1.j.q(((s1.b)c0).c(a0, a1));
            T2.a.g(m1.m.a, d0);
        }
        catch(Throwable throwable0) {
            a1.resumeWith(a.k(throwable0));
            throw throwable0;
        }
    }

    public static final int i(x x0) {
        i.e(x0, "<this>");
        O1.c c0 = x0.s().c(K1.n.q);
        if(c0 == null) {
            return 0;
        }
        q2.g g0 = (q2.g)y.k(c0.b(), K1.o.d);
        i.c(g0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.constants.IntValue");
        return ((Number)((q2.k)g0).a).intValue();
    }

    public static final void i0(Object object0) {
        if(object0 instanceof m1.g) {
            throw ((m1.g)object0).i;
        }
    }

    public static final ArrayList j(List list0, List list1, t t0) {
        i.e(list1, "oldValueParameters");
        list0.size();
        list1.size();
        ArrayList arrayList0 = n1.l.d0(list0, list1);
        ArrayList arrayList1 = new ArrayList(n1.o.u(arrayList0));
        for(Object object0: arrayList0) {
            U u0 = (U)((m1.f)object0).j;
            O1.i i0 = u0.s();
            l2.f f0 = u0.getName();
            i.d(f0, "oldParameter.name");
            boolean z = u0.T0();
            x x0 = u0.r == null ? null : d.j(t0).g().f(((x)((m1.f)object0).i));
            N1.N n0 = u0.n();
            i.d(n0, "oldParameter.source");
            arrayList1.add(new U(t0, null, u0.n, i0, f0, ((x)((m1.f)object0).i), z, u0.p, u0.q, x0, n0));
        }
        return arrayList1;
    }

    public static final Class j0(x x0) {
        i.e(x0, "<this>");
        Class class0 = a.k0(x0.I0().i());
        if(class0 != null) {
            if(Z.e(x0)) {
                C2.B b0 = o2.g.f(x0);
                return b0 == null || Z.e(b0) || K1.i.F(b0) ? null : class0;
            }
            return class0;
        }
        return null;
    }

    public static final m1.g k(Throwable throwable0) {
        i.e(throwable0, "exception");
        return new m1.g(throwable0);
    }

    public static final Class k0(j j0) {
        if(j0 instanceof N1.e && o2.g.b(j0)) {
            Class class0 = y0.j(((N1.e)j0));
            if(class0 == null) {
                throw new p0("Class object for the class " + ((N1.e)j0).getName() + " cannot be found (classId=" + d.f(((g)j0)) + ')', 0);
            }
            return class0;
        }
        return null;
    }

    public static final C2.B l(K1.i i0, O1.i i1, x x0, List list0, ArrayList arrayList0, x x1, boolean z) {
        O1.g g0;
        int v = 1;
        ArrayList arrayList1 = new ArrayList(list0.size() + arrayList0.size() + (x0 == null ? 0 : 1) + 1);
        ArrayList arrayList2 = new ArrayList(n1.o.u(list0));
        for(Object object0: list0) {
            arrayList2.add(a.c(((x)object0)));
        }
        arrayList1.addAll(arrayList2);
        L2.l.a(arrayList1, (x0 == null ? null : a.c(x0)));
        Iterator iterator1 = arrayList0.iterator();
        int v1 = 0;
        while(true) {
            boolean z1 = iterator1.hasNext();
            g0 = O1.h.a;
            if(!z1) {
                break;
            }
            Object object1 = iterator1.next();
            if(v1 >= 0) {
                arrayList1.add(a.c(((x)object1)));
                ++v1;
                continue;
            }
            n1.n.t();
            throw null;
        }
        arrayList1.add(a.c(x1));
        int v2 = arrayList0.size();
        int v3 = list0.size();
        if(x0 == null) {
            v = 0;
        }
        int v4 = v3 + v2 + v;
        N1.e e0 = z ? i0.v(v4) : i0.j("Function" + v4);
        if(x0 != null) {
            c c0 = K1.n.p;
            if(!i1.h(c0)) {
                ArrayList arrayList3 = n1.l.P(i1, new O1.k(i0, c0, v.i));
                i1 = arrayList3.isEmpty() ? g0 : new O1.j(0, arrayList3);
            }
        }
        if(!list0.isEmpty()) {
            int v5 = list0.size();
            c c1 = K1.n.q;
            if(!i1.h(c1)) {
                q2.k k0 = new q2.k(v5);
                ArrayList arrayList4 = n1.l.P(i1, new O1.k(i0, c1, y.o(new m1.f(K1.o.d, k0))));
                if(!arrayList4.isEmpty()) {
                    g0 = new O1.j(0, arrayList4);
                }
                i1 = g0;
            }
        }
        return C2.d.q(C2.c.w(i1), e0, arrayList1);
    }

    public static String l0(String s) [...] // 潜在的解密器

    public static final I1.e m(I1.e e0, t t0, boolean z) {
        i.e(t0, "descriptor");
        if(!o2.g.a(t0)) {
            List list0 = t0.y0();
            i.d(list0, "descriptor.valueParameters");
            if(!list0.isEmpty()) {
                for(Object object0: list0) {
                    x x0 = ((U)object0).d();
                    i.d(x0, "it.type");
                    if(o2.g.c(x0)) {
                        return new I1.v(e0, t0, z);
                    }
                    if(false) {
                        break;
                    }
                }
            }
            x x1 = t0.o();
            if(x1 == null || !o2.g.c(x1)) {
                if(e0 instanceof I1.d) {
                    return e0;
                }
                x x2 = a.y(t0);
                if(x2 == null || !o2.g.c(x2)) {
                    return e0;
                }
            }
        }
        return new I1.v(e0, t0, z);
    }

    public static final Class m0(String s, ClassLoader classLoader0) {
        i.e(s, "fqName");
        try {
            return Class.forName(s, false, classLoader0);
        }
        catch(ClassNotFoundException unused_ex) {
            return null;
        }
    }

    public static final P n(x x0, int v, Q q0) {
        i.e(x0, "type");
        d2.b.i(v, "projectionKind");
        if((q0 == null ? 0 : q0.B()) == v) {
            v = 1;
        }
        return new P(v, x0);
    }

    public static byte[] n0(Context context0, Uri uri0) {
        byte[] arr_b;
        InputStream inputStream0 = context0.getContentResolver().openInputStream(uri0);
        if(inputStream0 == null) {
            throw new IllegalStateException("Input stream is null, the provider might have recently crashed.");
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream(Math.max(0x2000, inputStream0.available()));
            y.a(inputStream0, byteArrayOutputStream0);
            arr_b = byteArrayOutputStream0.toByteArray();
            i.d(arr_b, "toByteArray(...)");
        }
        catch(Throwable throwable0) {
            n1.B.e(inputStream0, throwable0);
            throw throwable0;
        }
        inputStream0.close();
        return arr_b;
    }

    public static boolean o(N1.b b0, N1.b b1) {
        i.e(b0, "superDescriptor");
        i.e(b1, "subDescriptor");
        if(b1 instanceof Y1.f && b0 instanceof t) {
            ((Y1.f)b1).y0().size();
            ((t)b0).y0().size();
            List list0 = ((Y1.f)b1).e1().y0();
            i.d(list0, "subDescriptor.original.valueParameters");
            List list1 = ((t)b0).a().y0();
            i.d(list1, "superDescriptor.original.valueParameters");
            for(Object object0: n1.l.d0(list0, list1)) {
                i.d(((U)((m1.f)object0).i), "subParameter");
                e2.l l0 = a.T(((t)b1), ((U)((m1.f)object0).i));
                i.d(((U)((m1.f)object0).j), "superParameter");
                if(l0 instanceof e2.k != a.T(((t)b0), ((U)((m1.f)object0).j)) instanceof e2.k) {
                    return true;
                }
                if(false) {
                    break;
                }
            }
        }
        return false;
    }

    public static ArrayList o0(Throwable throwable0) {
        ArrayList arrayList0 = new ArrayList(3);
        if(throwable0 instanceof h1.n) {
            arrayList0.add(((h1.n)throwable0).i);
            arrayList0.add(((h1.n)throwable0).getMessage());
            arrayList0.add(null);
            return arrayList0;
        }
        arrayList0.add(throwable0.toString());
        arrayList0.add(throwable0.getClass().getSimpleName());
        arrayList0.add("Cause: " + throwable0.getCause() + ", Stacktrace: " + Log.getStackTraceString(throwable0));
        return arrayList0;
    }

    public static final boolean p(char c, char c1, boolean z) {
        if(c == c1) {
            return true;
        }
        if(!z) {
            return false;
        }
        int v = Character.toUpperCase(c);
        int v1 = Character.toUpperCase(c1);
        return v == v1 || Character.toLowerCase(((char)v)) == Character.toLowerCase(((char)v1));
    }

    public abstract void p0(byte[] arg1, int arg2, int arg3);

    public static final l2.f q(x x0) {
        O1.c c0 = x0.s().c(K1.n.r);
        if(c0 != null) {
            Object object0 = n1.l.U(c0.b().values());
            q2.v v0 = object0 instanceof q2.v ? ((q2.v)object0) : null;
            if(v0 != null) {
                String s = (String)v0.a;
                if(s != null) {
                    if(!l2.f.f(s)) {
                        s = null;
                    }
                    return s == null ? null : l2.f.e(s);
                }
            }
        }
        return null;
    }

    public static final void r(x x0, C2.B b0, LinkedHashSet linkedHashSet0, Set set0) {
        g g0 = x0.I0().i();
        if(g0 instanceof Q) {
            if(!i.a(x0.I0(), b0.I0())) {
                linkedHashSet0.add(g0);
                return;
            }
            for(Object object0: ((Q)g0).getUpperBounds()) {
                i.d(((x)object0), "upperBound");
                a.r(((x)object0), b0, linkedHashSet0, set0);
            }
            return;
        }
        g g1 = x0.I0().i();
        N1.h h0 = g1 instanceof N1.h ? ((N1.h)g1) : null;
        List list0 = h0 == null ? null : h0.r();
        int v = 0;
        for(Object object1: x0.v0()) {
            O o0 = (O)object1;
            Q q0 = list0 == null ? null : ((Q)n1.l.H(v, list0));
            if((q0 == null || set0 == null || !set0.contains(q0)) && !o0.c() && !linkedHashSet0.contains(o0.b().I0().i()) && !i.a(o0.b().I0(), b0.I0())) {
                x x1 = o0.b();
                i.d(x1, "argument.type");
                a.r(x1, b0, linkedHashSet0, set0);
            }
            ++v;
        }
    }

    public static Activity s(Context context0) {
        if(context0 == null) {
            return null;
        }
        if(context0 instanceof Activity) {
            return (Activity)context0;
        }
        return context0 instanceof ContextWrapper ? a.s(((ContextWrapper)context0).getBaseContext()) : null;
    }

    public static U t(l2.f f0, N1.e e0) {
        if(f0 != null) {
            if(e0 != null) {
                Collection collection0 = e0.T();
                if(collection0.size() != 1) {
                    return null;
                }
                Object object0 = collection0.iterator().next();
                for(Object object1: ((Q1.k)object0).y0()) {
                    U u0 = (U)object1;
                    if(u0.getName().equals(f0)) {
                        return u0;
                    }
                    if(false) {
                        break;
                    }
                }
                return null;
            }
            a.a(20);
            throw null;
        }
        a.a(19);
        throw null;
    }

    public static final K1.i u(x x0) {
        i.e(x0, "<this>");
        K1.i i0 = x0.I0().g();
        i.d(i0, "constructor.builtIns");
        return i0;
    }

    public static byte[] v(Context context0, M0.a a0) {
        byte[] arr_b;
        ClipData clipData0;
        i.e(context0, "context");
        Object object0 = context0.getSystemService("clipboard");
        i.c(object0, "null cannot be cast to non-null type android.content.ClipboardManager");
        if(((ClipboardManager)object0).hasPrimaryClip()) {
            clipData0 = ((ClipboardManager)object0).getPrimaryClip();
            if(clipData0 == null || clipData0.getItemCount() <= 0) {
                clipData0 = null;
            }
        }
        else {
            clipData0 = null;
        }
        if(clipData0 != null) {
            boolean z = false;
            ClipData.Item clipData$Item0 = clipData0.getItemAt(0);
            Uri uri0 = clipData$Item0.getUri();
            switch(a0.ordinal()) {
                case 0: {
                    z = clipData0.getDescription().hasMimeType("image/png");
                    break;
                }
                case 1: {
                    z = clipData0.getDescription().hasMimeType("image/jpeg");
                    break;
                }
                case 2: {
                    if(clipData0.getDescription().hasMimeType("image/*") && !clipData0.getDescription().hasMimeType("image/gif")) {
                        z = true;
                    }
                    break;
                }
                case 3: {
                    z = clipData0.getDescription().hasMimeType("image/gif");
                    break;
                }
                default: {
                    throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                }
            }
            if(uri0 == null || !z) {
                CharSequence charSequence0 = clipData$Item0.getText();
                if(charSequence0 == null) {
                    uri0 = null;
                }
                else if(N2.m.c0(charSequence0, "file://")) {
                    uri0 = Uri.parse(charSequence0.toString());
                }
                else {
                    uri0 = null;
                }
            }
            if(uri0 != null) {
                try {
                    InputStream inputStream0 = context0.getContentResolver().openInputStream(uri0);
                    if(inputStream0 != null) {
                        inputStream0.close();
                    }
                    switch(a0.ordinal()) {
                        case 0: 
                        case 1: 
                        case 2: {
                            goto label_43;
                        }
                        case 3: {
                            goto label_60;
                        }
                    }
                }
                catch(Exception exception0) {
                    if(!(exception0 instanceof SecurityException)) {
                        throw exception0 instanceof FileNotFoundException ? new N0.a("FILE_NOT_FOUND", "The image file can\'t be found, the provided URI could not be opened: " + exception0.getMessage(), exception0.toString()) : new N0.a("UNKNOWN_ERROR_READING_FILE", "An unknown occurred while reading the image file URI: " + exception0.getMessage(), exception0.toString());
                    }
                    throw new N0.a("FILE_READ_PERMISSION_DENIED", "An image exists on the clipboard, but the app no longer has permission to access it. This may be due to the app\'s lifecycle or a recent app restart: " + exception0.getMessage(), exception0.toString());
                }
                throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                try {
                label_43:
                    ContentResolver contentResolver0 = context0.getContentResolver();
                    i.d(contentResolver0, "getContentResolver(...)");
                    Bitmap bitmap0 = s3.h.o(contentResolver0, uri0);
                }
                catch(IOException iOException0) {
                    throw new N0.a("COULD_NOT_DECODE_IMAGE", d2.b.j("Could not decode bitmap from Uri: ", iOException0.getMessage()), iOException0.toString());
                }
                ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
                try {
                    if(!bitmap0.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream0)) {
                        throw new N0.a("COULD_NOT_COMPRESS_IMAGE", "Unknown error while compressing the image", null);
                    }
                    arr_b = byteArrayOutputStream0.toByteArray();
                }
                catch(Throwable throwable0) {
                    n1.B.e(byteArrayOutputStream0, throwable0);
                    throw throwable0;
                }
                byteArrayOutputStream0.close();
                i.b(arr_b);
                return arr_b;
                try {
                label_60:
                    return a.n0(context0, uri0);
                }
                catch(Exception exception1) {
                    throw new N0.a("COULD_NOT_CONVERT_URI_TO_BYTES", d2.b.j("Could not convert Image URI to ByteArray: ", exception1.getMessage()), exception1.toString());
                }
            }
        }
        return null;
    }

    public static final List w(x x0) {
        i.e(x0, "<this>");
        a.P(x0);
        int v = a.i(x0);
        if(v == 0) {
            return u.i;
        }
        List list0 = x0.v0().subList(0, v);
        List list1 = new ArrayList(n1.o.u(list0));
        for(Object object0: list0) {
            x x1 = ((O)object0).b();
            i.d(x1, "it.type");
            ((ArrayList)list1).add(x1);
        }
        return list1;
    }

    public static float x(EdgeEffect edgeEffect0) {
        return Build.VERSION.SDK_INT < 0x1F ? 0.0f : K.c.b(edgeEffect0);
    }

    public static final x y(N1.c c0) {
        w w0 = c0.g0();
        w w1 = c0.F();
        if(w0 != null) {
            return w0.d();
        }
        if(w1 != null) {
            if(c0 instanceof N1.i) {
                return w1.d();
            }
            j j0 = c0.l();
            N1.e e0 = j0 instanceof N1.e ? ((N1.e)j0) : null;
            if(e0 != null) {
                return e0.q();
            }
        }
        return null;
    }

    public static final Object z(l l0, n n0) {
        i.e(l0, "<this>");
        i.e(n0, "extension");
        return l0.j(n0) ? l0.i(n0) : null;
    }
}

