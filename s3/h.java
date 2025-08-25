package s3;

import A2.z;
import C2.H;
import C2.I;
import C2.O;
import C2.q;
import C2.x;
import D1.b;
import D1.c;
import E1.C;
import H1.y0;
import K1.p;
import L2.d;
import N1.E;
import N1.e;
import N1.j;
import N1.t;
import N2.m;
import O2.n;
import Q1.B;
import Q1.L;
import Q1.N;
import Q1.U;
import T2.s;
import a2.D;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import android.net.Uri;
import android.os.Build.VERSION;
import android.text.EmojiConsistency;
import android.util.Log;
import android.view.View;
import android.widget.PopupWindow;
import com.google.protobuf.k;
import e2.l;
import e2.r;
import g2.G;
import g2.Q;
import g2.Z;
import g2.y;
import h2.a;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import l2.f;
import n1.o;
import o.v;
import z1.i;
import z1.w;

public abstract class h {
    public static g a = null;
    public static boolean b = false;
    public static Method c;
    public static boolean d;
    public static Field e;
    public static boolean f;
    public static Context g;

    public static a A(InputStream inputStream0) {
        DataInputStream dataInputStream0 = new DataInputStream(inputStream0);
        c c0 = new c(1, dataInputStream0.readInt(), 1);  // 初始化器: LD1/a;-><init>(III)V
        ArrayList arrayList0 = new ArrayList(o.u(c0));
        Iterator iterator0 = c0.iterator();
        while(((b)iterator0).k) {
            ((b)iterator0).a();
            arrayList0.add(dataInputStream0.readInt());
        }
        int v = arrayList0.size();
        int[] arr_v = new int[v];
        int v1 = 0;
        for(Object object0: arrayList0) {
            arr_v[v1] = ((Number)object0).intValue();
            ++v1;
        }
        return new a(Arrays.copyOf(arr_v, v));
    }

    public static final Q B(y y0, B b0) {
        i.e(y0, "<this>");
        i.e(b0, "typeTable");
        int v = y0.k;
        if((v & 0x20) == 0x20) {
            return y0.r;
        }
        return (v & 0x40) == 0x40 ? b0.a(y0.s) : null;
    }

    public static Intent C(Context context0, BroadcastReceiver broadcastReceiver0, IntentFilter intentFilter0) {
        return Build.VERSION.SDK_INT < 26 ? context0.registerReceiver(broadcastReceiver0, intentFilter0, null, null) : io.flutter.plugin.editing.h.b(context0, broadcastReceiver0, intentFilter0, 0);
    }

    public abstract h D(String arg1, y1.b arg2);

    public static final Q E(y y0, B b0) {
        i.e(y0, "<this>");
        i.e(b0, "typeTable");
        int v = y0.k;
        if((v & 8) == 8) {
            Q q0 = y0.o;
            i.d(q0, "returnType");
            return q0;
        }
        if((v & 16) != 16) {
            throw new IllegalStateException("No returnType in ProtoBuf.Function");
        }
        return b0.a(y0.p);
    }

    public static final Q F(G g0, B b0) {
        i.e(g0, "<this>");
        i.e(b0, "typeTable");
        int v = g0.k;
        if((v & 8) == 8) {
            Q q0 = g0.o;
            i.d(q0, "returnType");
            return q0;
        }
        if((v & 16) != 16) {
            throw new IllegalStateException("No returnType in ProtoBuf.Property");
        }
        return b0.a(g0.p);
    }

    public static void G(v v0, boolean z) {
        if(Build.VERSION.SDK_INT >= 23) {
            A.a.t(v0, z);
            return;
        }
        if(!h.f) {
            try {
                Field field0 = PopupWindow.class.getDeclaredField("mOverlapAnchor");
                h.e = field0;
                field0.setAccessible(true);
            }
            catch(NoSuchFieldException noSuchFieldException0) {
                Log.i("PopupWindowCompatApi21", "Could not fetch mOverlapAnchor field from PopupWindow", noSuchFieldException0);
            }
            h.f = true;
        }
        Field field1 = h.e;
        if(field1 != null) {
            try {
                field1.set(v0, Boolean.valueOf(z));
            }
            catch(IllegalAccessException illegalAccessException0) {
                Log.i("PopupWindowCompatApi21", "Could not set overlap anchor field in PopupWindow", illegalAccessException0);
            }
        }
    }

    public static final Object H(s s0, s s1, y1.c c0) {
        n n0;
        try {
            w.b(2, c0);
            n0 = c0.k(s1, s0);
        }
        catch(Throwable throwable0) {
            n0 = new n(false, throwable0);
        }
        r1.a a0 = r1.a.i;
        if(n0 != a0) {
            Object object0 = s0.I(n0);
            if(object0 != O2.w.d) {
                if(object0 instanceof n) {
                    throw ((n)object0).a;
                }
                return O2.w.l(object0);
            }
        }
        return a0;
    }

    public static final l2.c I(l2.c c0, l2.c c1) {
        i.e(c0, "<this>");
        i.e(c1, "prefix");
        if(c0.equals(c1) || c1.d()) {
        label_6:
            if(!c1.d()) {
                if(c0.equals(c1)) {
                    i.d(l2.c.c, "ROOT");
                    return l2.c.c;
                }
                String s2 = c0.b().substring(c1.b().length() + 1);
                i.d(s2, "this as java.lang.String).substring(startIndex)");
                return new l2.c(s2);
            }
        }
        else {
            String s = c0.b();
            String s1 = c1.b();
            if(m.d0(s, s1) && s.charAt(s1.length()) == 46) {
                goto label_6;
            }
        }
        return c0;
    }

    public static b2.a J(int v, boolean z, D d0, int v1) {
        Set set0 = null;
        if((v1 & 4) != 0) {
            d0 = null;
        }
        d2.b.i(v, "<this>");
        if(d0 != null) {
            set0 = n1.B.p(d0);
        }
        return new b2.a(v, (v1 & 2) == 0, ((v1 & 1) == 0 ? z : false), set0, 34);
    }

    public static final Q K(Z z0, B b0) {
        i.e(b0, "typeTable");
        int v = z0.k;
        if((v & 4) == 4) {
            Q q0 = z0.n;
            i.d(q0, "type");
            return q0;
        }
        if((v & 8) != 8) {
            throw new IllegalStateException("No type in ProtoBuf.ValueParameter");
        }
        return b0.a(z0.o);
    }

    public static c L(int v, int v1) {
        return v1 > 0x80000000 ? new c(v, v1 - 1, 1) : c.l;  // 初始化器: LD1/a;-><init>(III)V
    }

    public static ArrayList M(Throwable throwable0) {
        ArrayList arrayList0 = new ArrayList(3);
        if(throwable0 instanceof k1.b) {
            arrayList0.add(((k1.b)throwable0).i);
            arrayList0.add(((k1.b)throwable0).getMessage());
            arrayList0.add(null);
            return arrayList0;
        }
        arrayList0.add(throwable0.toString());
        arrayList0.add(throwable0.getClass().getSimpleName());
        arrayList0.add("Cause: " + throwable0.getCause() + ", Stacktrace: " + Log.getStackTraceString(throwable0));
        return arrayList0;
    }

    public static void a(StringBuilder stringBuilder0, Object object0, y1.b b0) {
        i.e(stringBuilder0, "<this>");
        if(b0 != null) {
            stringBuilder0.append(((CharSequence)b0.l(object0)));
            return;
        }
        if((object0 == null ? true : object0 instanceof CharSequence)) {
            stringBuilder0.append(((CharSequence)object0));
            return;
        }
        if(object0 instanceof Character) {
            stringBuilder0.append(((Character)object0).charValue());
            return;
        }
        stringBuilder0.append(object0.toString());
    }

    public static final boolean b(int v, int v1, int v2, byte[] arr_b, byte[] arr_b1) {
        i.e(arr_b, "a");
        i.e(arr_b1, "b");
        for(int v3 = 0; v3 < v2; ++v3) {
            if(arr_b[v3 + v] != arr_b1[v3 + v1]) {
                return false;
            }
        }
        return true;
    }

    public static final void c(long v, long v1, long v2) {
        if((v1 | v2) < 0L || v1 > v || v - v1 < v2) {
            throw new ArrayIndexOutOfBoundsException("size=" + v + " offset=" + v1 + " byteCount=" + v2);
        }
    }

    public abstract Object d();

    public static final String e(e e0, e2.g g0) {
        i.e(e0, "klass");
        i.e(g0, "typeMappingConfiguration");
        j j0 = e0.l();
        i.d(j0, "klass.containingDeclaration");
        f f0 = e0.getName();
        if(f0 == null || f0.j) {
            f0 = l2.h.c;
        }
        String s = f0.c();
        if(j0 instanceof E) {
            l2.c c0 = ((Q1.E)(((E)j0))).m;
            return c0.d() ? s : m.Z(c0.b(), '.', '/') + '/' + s;
        }
        e e1 = j0 instanceof e ? ((e)j0) : null;
        if(e1 == null) {
            throw new IllegalArgumentException("Unexpected container: " + j0 + " for " + e0);
        }
        return h.e(e1, g0) + '$' + s;
    }

    public static String f(t t0, int v) {
        String s;
        i.e(t0, "<this>");
        StringBuilder stringBuilder0 = new StringBuilder();
        if((v & 2) != 0) {
            if(t0 instanceof N1.i) {
                s = "<init>";
            }
            else {
                s = ((Q1.o)t0).getName().b();
                i.d(s, "name.asString()");
            }
            stringBuilder0.append(s);
        }
        stringBuilder0.append("(");
        Q1.w w0 = t0.g0();
        d d0 = d.j;
        if(w0 != null) {
            x x0 = w0.d();
            i.d(x0, "it.type");
            stringBuilder0.append(((l)h.x(x0, r.k, d0)));
        }
        for(Object object0: t0.y0()) {
            x x1 = ((U)object0).d();
            i.d(x1, "parameter.type");
            stringBuilder0.append(((l)h.x(x1, r.k, d0)));
        }
        stringBuilder0.append(")");
        if((v & 1) != 0) {
            if(t0 instanceof N1.i) {
                stringBuilder0.append("V");
            }
            else {
                x x2 = t0.o();
                i.b(x2);
                if(K1.i.D(x2, K1.n.d)) {
                    x x3 = t0.o();
                    i.b(x3);
                    if(!C2.Z.e(x3) && !(t0 instanceof L)) {
                        stringBuilder0.append("V");
                        goto label_39;
                    }
                    goto label_34;
                }
                else {
                label_34:
                    x x4 = t0.o();
                    i.b(x4);
                    stringBuilder0.append(((l)h.x(x4, r.k, d0)));
                }
            }
        }
    label_39:
        String s1 = stringBuilder0.toString();
        i.d(s1, "StringBuilder().apply(builderAction).toString()");
        return s1;
    }

    public static final String g(N1.b b0) {
        i.e(b0, "<this>");
        if(!o2.e.o(b0)) {
            j j0 = b0.l();
            e e0 = j0 instanceof e ? ((e)j0) : null;
            if(e0 != null && !e0.getName().j) {
                N1.b b1 = b0.a();
                N n0 = b1 instanceof N ? ((N)b1) : null;
                return n0 == null ? null : b.a.g0(e0, h.f(n0, 3));
            }
        }
        return null;
    }

    public static int h(Z.E e0, O1.b b0, View view0, View view1, Z.v v0, boolean z) {
        if(v0.p() != 0 && e0.a() != 0 && view0 != null && view1 != null) {
            if(z) {
                int v1 = b0.K0(view1);
                int v2 = b0.L0(view0);
                return Math.min(b0.O0(), v1 - v2);
            }
            ((Z.w)view0.getLayoutParams()).getClass();
            throw null;
        }
        return 0;
    }

    public static int i(Z.E e0, O1.b b0, View view0, View view1, Z.v v0, boolean z) {
        if(v0.p() != 0 && e0.a() != 0 && view0 != null && view1 != null) {
            if(!z) {
                return e0.a();
            }
            b0.K0(view1);
            b0.L0(view0);
            ((Z.w)view0.getLayoutParams()).getClass();
            throw null;
        }
        return 0;
    }

    public static final Collection j(Collection collection0, Collection collection1) {
        i.e(collection1, "collection");
        if(collection1.isEmpty()) {
            return collection0;
        }
        if(collection0 == null) {
            return collection1;
        }
        if(collection0 instanceof LinkedHashSet) {
            ((LinkedHashSet)collection0).addAll(collection1);
            return collection0;
        }
        Collection collection2 = new LinkedHashSet(collection0);
        ((AbstractCollection)collection2).addAll(collection1);
        return collection2;
    }

    public static S1.c k(Class class0) {
        f2.d d0;
        i.e(class0, "klass");
        f2.f f0 = new f2.f();  // 初始化器: Ljava/lang/Object;-><init>()V
        f0.a = null;
        f0.b = null;
        boolean z = false;
        f0.c = 0;
        f0.d = null;
        f0.e = null;
        f0.f = null;
        f0.g = null;
        f0.h = null;
        Annotation[] arr_annotation = class0.getDeclaredAnnotations();
        i.d(arr_annotation, "klass.declaredAnnotations");
        int v = 0;
        while(v < arr_annotation.length) {
            Annotation annotation0 = arr_annotation[v];
            i.d(annotation0, "annotation");
            Class class1 = n1.j.m(n1.j.l(annotation0));
            l2.b b0 = T1.d.a(class1);
            l2.c c0 = b0.b();
            if(c0.equals(W1.x.a)) {
                d0 = new f2.d(f0, 0);
            }
            else if(c0.equals(W1.x.o)) {
                d0 = new f2.d(f0, 1);
            }
            else {
                if(!f2.f.i && f0.g == null) {
                    f2.a a0 = (f2.a)f2.f.j.get(b0);
                    if(a0 != null) {
                        f0.g = a0;
                        d0 = new f2.d(f0, 2);
                        goto label_33;
                    }
                }
                d0 = null;
            }
        label_33:
            if(d0 != null) {
                android.support.v4.media.session.a.N(d0, annotation0, class1);
            }
            ++v;
        }
        k2.f f1 = k2.f.g;
        if(f0.g != null && f0.a != null) {
            int[] arr_v = f0.a;
            if((f0.c & 8) != 0) {
                z = true;
            }
            k2.f f2 = new k2.f(arr_v, z);
            boolean z1 = false;
            if(!f2.b(f1)) {
                z1 = true;
                f0.f = f0.d;
                f0.d = null;
            }
            else if(f0.g != f2.a.l && f0.g != f2.a.m && f0.g != f2.a.p || f0.d != null) {
                z1 = true;
            }
            if(z1) {
                String[] arr_s = f0.h;
                if(arr_s != null) {
                    k2.a.a(arr_s);
                }
                f2.b b1 = new f2.b(f0.g, f2, f0.d, f0.f, f0.e, f0.b, f0.c);
                return b1 == null ? null : new S1.c(class0, b1);
            }
        }
        return null;
    }

    public static final Object l(Class class0, Map map0, List list0) {
        i.e(class0, "annotationClass");
        i.e(list0, "methods");
        m1.j j0 = new m1.j(new A2.l(map0, 13));
        m1.j j1 = new m1.j(new A2.j(class0, map0, 5));
        Object object0 = Proxy.newProxyInstance(class0.getClassLoader(), new Class[]{class0}, new I1.b(class0, map0, j1, j0, list0));
        i.c(object0, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return object0;
    }

    public static final H m(e e0, e e1) {
        i.e(e0, "from");
        i.e(e1, "to");
        e0.r().size();
        e1.r().size();
        List list0 = e0.r();
        i.d(list0, "from.declaredTypeParameters");
        ArrayList arrayList0 = new ArrayList(o.u(list0));
        for(Object object0: list0) {
            arrayList0.add(((N1.Q)object0).H());
        }
        List list1 = e1.r();
        i.d(list1, "to.declaredTypeParameters");
        ArrayList arrayList1 = new ArrayList(o.u(list1));
        for(Object object1: list1) {
            C2.B b0 = ((N1.Q)object1).q();
            i.d(b0, "it.defaultType");
            arrayList1.add(b.a.c(b0));
        }
        return new H(n1.y.t(n1.l.d0(arrayList0, arrayList1)), 1);
    }

    public static String n(Object object0, String s) {
        i.e(object0, "value");
        return s + " value: " + object0;
    }

    public static Bitmap o(ContentResolver contentResolver0, Uri uri0) {
        Bitmap bitmap1;
        if(Build.VERSION.SDK_INT >= 28) {
            ImageDecoder.Source imageDecoder$Source0 = ImageDecoder.createSource(contentResolver0, uri0);
            i.d(imageDecoder$Source0, "createSource(...)");
            Bitmap bitmap0 = ImageDecoder.decodeBitmap(imageDecoder$Source0);
            i.b(bitmap0);
            return bitmap0;
        }
        InputStream inputStream0 = contentResolver0.openInputStream(uri0);
        if(inputStream0 == null) {
            throw new IllegalStateException("Input stream is null, the provider might have recently crashed.");
        }
        try {
            bitmap1 = BitmapFactory.decodeStream(inputStream0);
            if(bitmap1 == null) {
                throw new IOException("The image could not be decoded using the `BitmapFactory.decodeStream`.");
            }
        }
        catch(Throwable throwable0) {
            n1.B.e(inputStream0, throwable0);
            throw throwable0;
        }
        inputStream0.close();
        return bitmap1;
    }

    public static String p(androidx.datastore.preferences.protobuf.g g0) {
        StringBuilder stringBuilder0 = new StringBuilder(g0.size());
        for(int v = 0; v < g0.size(); ++v) {
            int v1 = g0.d(v);
            switch(v1) {
                case 7: {
                    stringBuilder0.append("\\a");
                    break;
                }
                case 8: {
                    stringBuilder0.append("\\b");
                    break;
                }
                case 9: {
                    stringBuilder0.append("\\t");
                    break;
                }
                case 10: {
                    stringBuilder0.append("\\n");
                    break;
                }
                case 11: {
                    stringBuilder0.append("\\v");
                    break;
                }
                case 12: {
                    stringBuilder0.append("\\f");
                    break;
                }
                case 13: {
                    stringBuilder0.append("\\r");
                    break;
                }
                case 34: {
                    stringBuilder0.append("\\\"");
                    break;
                }
                case 39: {
                    stringBuilder0.append("\\\'");
                    break;
                }
                case 92: {
                    stringBuilder0.append("\\\\");
                    break;
                }
                default: {
                    if(v1 < 0x20 || v1 > 0x7E) {
                        stringBuilder0.append('\\');
                        stringBuilder0.append(((char)((v1 >>> 6 & 3) + 0x30)));
                        stringBuilder0.append(((char)((v1 >>> 3 & 7) + 0x30)));
                        stringBuilder0.append(((char)((v1 & 7) + 0x30)));
                    }
                    else {
                        stringBuilder0.append(((char)v1));
                    }
                }
            }
        }
        return stringBuilder0.toString();
    }

    public static String q(k k0) {
        StringBuilder stringBuilder0 = new StringBuilder(k0.size());
        for(int v = 0; v < k0.size(); ++v) {
            int v1 = k0.d(v);
            switch(v1) {
                case 7: {
                    stringBuilder0.append("\\a");
                    break;
                }
                case 8: {
                    stringBuilder0.append("\\b");
                    break;
                }
                case 9: {
                    stringBuilder0.append("\\t");
                    break;
                }
                case 10: {
                    stringBuilder0.append("\\n");
                    break;
                }
                case 11: {
                    stringBuilder0.append("\\v");
                    break;
                }
                case 12: {
                    stringBuilder0.append("\\f");
                    break;
                }
                case 13: {
                    stringBuilder0.append("\\r");
                    break;
                }
                case 34: {
                    stringBuilder0.append("\\\"");
                    break;
                }
                case 39: {
                    stringBuilder0.append("\\\'");
                    break;
                }
                case 92: {
                    stringBuilder0.append("\\\\");
                    break;
                }
                default: {
                    if(v1 < 0x20 || v1 > 0x7E) {
                        stringBuilder0.append('\\');
                        stringBuilder0.append(((char)((v1 >>> 6 & 3) + 0x30)));
                        stringBuilder0.append(((char)((v1 >>> 3 & 7) + 0x30)));
                        stringBuilder0.append(((char)((v1 & 7) + 0x30)));
                    }
                    else {
                        stringBuilder0.append(((char)v1));
                    }
                }
            }
        }
        return stringBuilder0.toString();
    }

    public static final T1.e r(Annotation[] arr_annotation, l2.c c0) {
        i.e(arr_annotation, "<this>");
        i.e(c0, "fqName");
        for(int v = 0; v < arr_annotation.length; ++v) {
            Annotation annotation0 = arr_annotation[v];
            if(T1.d.a(n1.j.m(n1.j.l(annotation0))).b().equals(c0)) {
                return annotation0 == null ? null : new T1.e(annotation0);
            }
        }
        return null;
    }

    public static final ArrayList s(Annotation[] arr_annotation) {
        i.e(arr_annotation, "<this>");
        ArrayList arrayList0 = new ArrayList(arr_annotation.length);
        for(int v = 0; v < arr_annotation.length; ++v) {
            arrayList0.add(new T1.e(arr_annotation[v]));
        }
        return arrayList0;
    }

    public static Set t() {
        Set set0 = EmojiConsistency.getEmojiConsistencySet();
        if(set0 == null) {
            return Collections.EMPTY_SET;
        }
        for(Object object0: set0) {
            if(!(object0 instanceof int[])) {
                return Collections.EMPTY_SET;
            }
            if(false) {
                break;
            }
        }
        return set0;
    }

    public static final boolean u(E1.b b0) {
        Member member1;
        Member member0;
        i.e(b0, "<this>");
        if(b0 instanceof E1.j) {
            Field field0 = android.support.v4.media.session.a.D(((E1.s)b0));
            if(!(field0 == null ? true : field0.isAccessible())) {
                return false;
            }
            Method method0 = android.support.v4.media.session.a.E(((E1.s)b0).b());
            if(!(method0 == null ? true : method0.isAccessible())) {
                return false;
            }
            Method method1 = android.support.v4.media.session.a.E(((E1.j)b0).e());
            return method1 == null ? true : method1.isAccessible();
        }
        if(b0 instanceof E1.s) {
            Field field1 = android.support.v4.media.session.a.D(((E1.s)b0));
            if(!(field1 == null ? true : field1.isAccessible())) {
                return false;
            }
            Method method2 = android.support.v4.media.session.a.E(((E1.s)b0).b());
            return method2 == null ? true : method2.isAccessible();
        }
        if(b0 instanceof E1.n) {
            Field field2 = android.support.v4.media.session.a.D(((E1.n)b0).a());
            if(!(field2 == null ? true : field2.isAccessible())) {
                return false;
            }
            Method method3 = android.support.v4.media.session.a.E(((E1.f)b0));
            return method3 == null ? true : method3.isAccessible();
        }
        if(b0 instanceof E1.g) {
            Field field3 = android.support.v4.media.session.a.D(((E1.g)b0).a());
            if(!(field3 == null ? true : field3.isAccessible())) {
                return false;
            }
            Method method4 = android.support.v4.media.session.a.E(((E1.f)b0));
            return method4 == null ? true : method4.isAccessible();
        }
        if(!(b0 instanceof E1.f)) {
            throw new UnsupportedOperationException("Unknown callable: " + b0 + " (" + b0.getClass() + ')');
        }
        Method method5 = android.support.v4.media.session.a.E(((E1.f)b0));
        if((method5 == null ? true : method5.isAccessible())) {
            H1.s s0 = y0.a(b0);
            Constructor constructor0 = null;
            if(s0 == null) {
                member0 = null;
            }
            else {
                I1.e e0 = s0.m();
                member0 = e0 == null ? null : e0.q();
            }
            AccessibleObject accessibleObject0 = member0 instanceof AccessibleObject ? ((AccessibleObject)member0) : null;
            if((accessibleObject0 == null ? true : accessibleObject0.isAccessible())) {
                H1.s s1 = y0.a(((E1.f)b0));
                if(s1 == null) {
                    member1 = null;
                }
                else {
                    I1.e e1 = s1.f();
                    member1 = e1 == null ? null : e1.q();
                }
                if(member1 instanceof Constructor) {
                    constructor0 = (Constructor)member1;
                }
                return constructor0 == null ? true : constructor0.isAccessible();
            }
        }
        return false;
    }

    public static final boolean v(N1.L l0) {
        i.e(l0, "<this>");
        return l0.b() == null;
    }

    public static final L2.g w(ArrayList arrayList0) {
        L2.g g0 = new L2.g();
        for(Object object0: arrayList0) {
            if(((v2.n)object0) != null && ((v2.n)object0) != v2.m.b) {
                g0.add(object0);
            }
        }
        return g0;
    }

    public static final Object x(x x0, r r0, y1.d d0) {
        e2.j j1;
        boolean z;
        e2.k k1;
        e2.g g0 = e2.g.d;
        i.e(x0, "kotlinType");
        i.e(d0, "writeGenericType");
        if(b.a.Q(x0)) {
            b.a.Q(x0);
            K1.i i0 = b.a.u(x0);
            O1.i i1 = x0.s();
            x x1 = b.a.F(x0);
            List list0 = b.a.w(x0);
            List list1 = b.a.K(x0);
            ArrayList arrayList0 = new ArrayList(o.u(list1));
            for(Object object0: list1) {
                arrayList0.add(((O)object0).b());
            }
            I.j.getClass();
            C2.L l0 = p.a.H();
            b.a.P(x0);
            x x2 = ((O)n1.l.M(x0.v0())).b();
            i.d(x2, "arguments.last().type");
            List list2 = n1.m.j(b.a.c(x2));
            ArrayList arrayList1 = n1.l.R(arrayList0, C2.d.r(I.k, l0, list2, false));
            C2.B b0 = b.a.u(x0).o();
            i.d(b0, "suspendFunType.builtIns.nullableAnyType");
            return h.x(b.a.l(i0, i1, x1, list0, arrayList1, b0, false).P0(x0.J0()), r0, d0);
        }
        C2.B b1 = D2.g.h(x0);
        if(b1 == null) {
            q q0 = D2.g.g(x0);
            if(q0 == null) {
                b1 = D2.g.h(x0);
                i.b(b1);
            }
            else {
                b1 = D2.g.N(q0);
                if(b1 == null) {
                    b1 = D2.g.h(x0);
                    i.b(b1);
                }
            }
        }
        C2.L l1 = D2.g.W(b1);
        l l2 = null;
        if(D2.g.y(l1)) {
            i.e(l1, "$receiver");
            if(!(l1 instanceof C2.L)) {
                goto label_124;
            }
            N1.g g1 = l1.i();
            i.c(g1, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            K1.k k0 = K1.i.t(((e)g1));
            if(k0 == null) {
                i.e(l1, "$receiver");
                if(!(l1 instanceof C2.L)) {
                    goto label_119;
                }
                N1.g g2 = l1.i();
                i.c(g2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                K1.k k2 = K1.i.r(((e)g2));
                if(k2 == null) {
                    i.e(l1, "$receiver");
                    if(!(l1 instanceof C2.L)) {
                        goto label_114;
                    }
                    N1.g g3 = l1.i();
                    if(g3 != null && K1.i.I(g3)) {
                        i.e(l1, "$receiver");
                        if(!(l1 instanceof C2.L)) {
                            goto label_109;
                        }
                        N1.g g4 = l1.i();
                        i.c(g4, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                        l2.b b2 = M1.d.f(s2.d.h(((e)g4)));
                        if(b2 != null) {
                            if(!r0.g) {
                                List list3 = M1.d.n;
                                if(list3 == null || !list3.isEmpty()) {
                                    for(Object object1: list3) {
                                        if(!((M1.c)object1).a.equals(b2)) {
                                            continue;
                                        }
                                        goto label_129;
                                    }
                                }
                            }
                            String s = t2.b.b(b2).e();
                            i.d(s, "byClassId(classId).internalName");
                            l2 = e2.g.d(s);
                            goto label_129;
                        label_109:
                            StringBuilder stringBuilder1 = new StringBuilder("ClassicTypeSystemContext couldn\'t handle: ");
                            stringBuilder1.append(l1);
                            stringBuilder1.append(", ");
                            Class class0 = l1.getClass();
                            throw new IllegalArgumentException(d2.b.g(z1.t.a, class0, stringBuilder1).toString());
                        label_114:
                            StringBuilder stringBuilder2 = new StringBuilder("ClassicTypeSystemContext couldn\'t handle: ");
                            stringBuilder2.append(l1);
                            stringBuilder2.append(", ");
                            Class class1 = l1.getClass();
                            throw new IllegalArgumentException(d2.b.g(z1.t.a, class1, stringBuilder2).toString());
                        label_119:
                            StringBuilder stringBuilder3 = new StringBuilder("ClassicTypeSystemContext couldn\'t handle: ");
                            stringBuilder3.append(l1);
                            stringBuilder3.append(", ");
                            Class class2 = l1.getClass();
                            throw new IllegalArgumentException(d2.b.g(z1.t.a, class2, stringBuilder3).toString());
                        label_124:
                            StringBuilder stringBuilder4 = new StringBuilder("ClassicTypeSystemContext couldn\'t handle: ");
                            stringBuilder4.append(l1);
                            stringBuilder4.append(", ");
                            Class class3 = l1.getClass();
                            throw new IllegalArgumentException(d2.b.g(z1.t.a, class3, stringBuilder4).toString());
                        }
                    }
                }
                else {
                    StringBuilder stringBuilder0 = new StringBuilder("[");
                    t2.c c0 = (t2.c)t2.c.w.get(k2);
                    if(c0 != null) {
                        stringBuilder0.append(c0.c());
                        l2 = e2.g.c(stringBuilder0.toString());
                        goto label_129;
                    }
                    t2.c.a(4);
                    throw null;
                }
            }
            else {
                switch(k0.ordinal()) {
                    case 0: {
                        k1 = l.a;
                        break;
                    }
                    case 1: {
                        k1 = l.b;
                        break;
                    }
                    case 2: {
                        k1 = l.c;
                        break;
                    }
                    case 3: {
                        k1 = l.d;
                        break;
                    }
                    case 4: {
                        k1 = l.e;
                        break;
                    }
                    case 5: {
                        k1 = l.f;
                        break;
                    }
                    case 6: {
                        k1 = l.g;
                        break;
                    }
                    case 7: {
                        k1 = l.h;
                        break;
                    }
                    default: {
                        throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                    }
                }
                if(D2.g.H(x0)) {
                    z = true;
                }
                else {
                    i.d(W1.x.p, "ENHANCED_NULLABILITY_ANNOTATION");
                    z = D2.g.u(x0, W1.x.p);
                }
                l2 = C.i(k1, z);
            }
        }
    label_129:
        if(l2 != null) {
            Object object2 = C.i(l2, r0.a);
            d0.j(x0, object2, r0);
            return object2;
        }
        C2.L l3 = x0.I0();
        if(l3 instanceof C2.w) {
            x x3 = ((C2.w)l3).a;
            if(x3 != null) {
                return h.x(b.a.Z(x3), r0, d0);
            }
            i.e(((C2.w)l3).b, "types");
            throw new AssertionError("There should be no intersection type in existing descriptors, but found: " + n1.l.K(((C2.w)l3).b, null, null, null, null, 0x3F));
        }
        N1.g g5 = l3.i();
        if(g5 == null) {
            throw new UnsupportedOperationException("no descriptor for type constructor of " + x0);
        }
        if(E2.i.f(g5)) {
            e2.j j0 = e2.g.d("error/NonExistentClass");
            e e0 = (e)g5;
            return j0;
        }
        boolean z1 = r0.c;
        if(g5 instanceof e && K1.i.y(x0)) {
            if(x0.v0().size() != 1) {
                throw new UnsupportedOperationException("arrays must have one type argument");
            }
            O o0 = (O)x0.v0().get(0);
            x x4 = o0.b();
            i.d(x4, "memberProjection.type");
            if(o0.a() == 2) {
                return e2.g.c("[Ljava/lang/Object;");
            }
            int v = o0.a();
            d2.b.k(v, "memberProjection.projectionKind");
            if(!z1) {
                switch(P.i.b(v)) {
                    case 0: {
                        return r0.i == null ? e2.g.c(("[" + e2.g.h(h.x(x4, r0, d0)))) : e2.g.c(("[" + e2.g.h(h.x(x4, r0.i, d0))));
                    }
                    case 1: {
                        return r0.h == null ? e2.g.c(("[" + e2.g.h(h.x(x4, r0, d0)))) : e2.g.c(("[" + e2.g.h(h.x(x4, r0.h, d0))));
                    }
                    default: {
                        return r0.f == null ? e2.g.c(("[" + e2.g.h(h.x(x4, r0, d0)))) : e2.g.c(("[" + e2.g.h(h.x(x4, r0.f, d0))));
                    }
                }
            }
            return e2.g.c(("[" + e2.g.h(h.x(x4, r0, d0))));
        }
        if(g5 instanceof e) {
            if(o2.g.b(g5) && !r0.b) {
                x x5 = (x)C2.c.d(x0, new HashSet());
                if(x5 != null) {
                    return h.x(x5, new r(r0.a, true, r0.c, r0.d, r0.e, r0.f, r0.g, r0.h, r0.i, 0x200), d0);
                }
            }
            if(!z1 || !K1.i.b(((e)g5), K1.n.P)) {
                e e1 = (e)g5;
                i.d(e1.a(), "descriptor.original");
                if(e1.L() == 4) {
                    j j2 = e1.l();
                    i.c(j2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                    e1 = (e)j2;
                }
                e e2 = e1.a();
                i.d(e2, "enumClassIfEnumEntry.original");
                j1 = e2.g.d(h.e(e2, g0));
            }
            else {
                j1 = e2.g.d("java/lang/Class");
            }
            d0.j(x0, j1, r0);
            return j1;
        }
        if(g5 instanceof N1.Q) {
            x x6 = b.a.G(((N1.Q)g5));
            if(x0.J0()) {
                x6 = b.a.S(x6);
            }
            return h.x(x6, r0, d.j);
        }
        if(!(g5 instanceof z) || !r0.j) {
            throw new UnsupportedOperationException("Unknown type " + x0);
        }
        return h.x(((z)g5).T0(), r0, d0);
    }

    public static final Q y(Q q0, B b0) {
        i.e(q0, "<this>");
        int v = q0.k;
        if((v & 0x100) == 0x100) {
            return q0.u;
        }
        return (v & 0x200) == 0x200 ? b0.a(q0.v) : null;
    }

    public static f z(f f0, String s, String s1, int v) {
        if((v & 8) != 0) {
            s1 = null;
        }
        if(!f0.j) {
            String s2 = f0.c();
            if(m.d0(s2, s) && s2.length() != s.length()) {
                int v1 = s2.charAt(s.length());
                if(97 > v1 || v1 >= 0x7B) {
                    if(s1 != null) {
                        return f.e((s1 + m.Y(s2, s)));
                    }
                    if((v & 4) == 0) {
                        return f0;
                    }
                    String s3 = m.Y(s2, s);
                    if(s3.length() != 0 && android.support.v4.media.session.a.J(0, s3)) {
                        if(s3.length() != 1 && android.support.v4.media.session.a.J(1, s3)) {
                            Object object0 = null;
                            Iterator iterator0 = new c(0, s3.length() - 1, 1).iterator();  // 初始化器: LD1/a;-><init>(III)V
                            while(((b)iterator0).k) {
                                Object object1 = ((b)iterator0).next();
                                if(!android.support.v4.media.session.a.J(((Number)object1).intValue(), s3)) {
                                    object0 = object1;
                                    break;
                                }
                            }
                            if(((Integer)object0) != null) {
                                int v2 = (int)(((Integer)object0));
                                String s4 = s3.substring(0, v2 - 1);
                                i.d(s4, "this as java.lang.String…ing(startIndex, endIndex)");
                                String s5 = android.support.v4.media.session.a.T(s4);
                                String s6 = s3.substring(v2 - 1);
                                i.d(s6, "this as java.lang.String).substring(startIndex)");
                                s3 = s5 + s6;
                                return f.f(s3) ? f.e(s3) : null;
                            }
                            s3 = android.support.v4.media.session.a.T(s3);
                            return f.f(s3) ? f.e(s3) : null;
                        }
                        if(s3.length() != 0) {
                            int v3 = s3.charAt(0);
                            if(65 <= v3 && v3 < 91) {
                                String s7 = s3.substring(1);
                                i.d(s7, "this as java.lang.String).substring(startIndex)");
                                s3 = Character.toLowerCase(((char)v3)) + s7;
                            }
                        }
                    }
                    return f.f(s3) ? f.e(s3) : null;
                }
            }
        }
        return null;
    }
}

