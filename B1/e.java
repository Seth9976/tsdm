package b1;

import C2.X;
import C2.x;
import E1.s;
import G.h;
import N1.K;
import N1.L;
import N1.N;
import N1.l;
import N1.t;
import Q1.C;
import Q1.E;
import Q1.I;
import Q1.M;
import Q1.U;
import Q1.y;
import R2.d;
import S0.A;
import U0.b;
import android.app.ActivityManager.TaskDescription;
import android.content.ClipData.Item;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.LongSparseArray;
import android.view.MotionEvent.PointerCoords;
import android.view.MotionEvent.PointerProperties;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import c1.k;
import c1.n;
import c1.p;
import c1.w;
import e2.c;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.editing.j;
import io.flutter.plugin.platform.o;
import j..util.Map.-EL;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Stack;
import m1.m;
import m2.z;
import n2.f;
import n2.g;
import o.k0;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import r1.a;
import z1.i;

public final class e implements N, l, d, n, n.n, k0 {
    public final int i;
    public Object j;

    public e() {
        this.i = 26;
        super();
        this.j = new Stack();
    }

    public e(b b0, int v) {
        this.i = v;
        switch(v) {
            case 6: {
                super();
                e e1 = new e(this, 5);
                new p(b0, "flutter/platform_views_2", w.a, null).b(e1);
                return;
            }
            case 7: {
                super();
                e e2 = new e(this, 4);
                new p(b0, "flutter/platform_views", w.a, null).b(e2);
                return;
            }
            case 11: {
                super();
                e e3 = new e(this, 10);
                new p(b0, "flutter/scribe", k.a, null).b(e3);
                return;
            }
            case 13: {
                super();
                e e4 = new e(this, 12);
                new p(b0, "flutter/spellcheck", w.a, null).b(e4);
                return;
            }
            default: {
                super();
                e e0 = new e(this, 1);
                new p(b0, "flutter/mousecursor", w.a, null).b(e0);
            }
        }
    }

    public e(a2.p p0) {
        this.i = 18;
        i.e(p0, "packageFragment");
        super();
        this.j = p0;
    }

    public e(Object object0, int v) {
        this.i = v;
        this.j = object0;
        super();
    }

    public void A(b1.i i0) {
        io.flutter.plugin.platform.i i1 = (io.flutter.plugin.platform.i)this.j;
        i1.h(i0.b);
        i1.h(i0.c);
        int v = i0.a;
        if(i1.c(v)) {
            i1.b.getResources().getDisplayMetrics();
            o o0 = (o)i1.h.get(v);
            j j0 = i1.e;
            if(j0 != null) {
                if(j0.e.b == 3) {
                    j0.p = true;
                }
                o0.getClass();
            }
            o0.getClass();
            throw null;
        }
        if(i1.j.get(v) != null) {
            throw new ClassCastException();
        }
        io.flutter.plugin.platform.e e0 = (io.flutter.plugin.platform.e)i1.m.get(v);
        Log.e("PlatformViewsController", "Resizing unknown platform view with id: " + v);
    }

    public void B(int v, b1.n n0) {
        j j0 = (j)this.j;
        j0.c();
        j0.f = n0;
        j0.e = new h(2, v);
        j0.h.e(j0);
        j0.h = new io.flutter.plugin.editing.e((n0.j == null ? null : ((b1.p)n0.j.l)), j0.a);
        j0.d(n0);
        j0.i = true;
        if(j0.e.b == 3) {
            j0.p = false;
        }
        j0.m = null;
        j0.h.a(j0);
    }

    public void C(int v, int v1) {
        if(v1 != 0 && v1 != 1) {
            throw new IllegalStateException("Trying to set unknown direction value: " + v1 + "(view id: " + v + ")");
        }
        io.flutter.plugin.platform.i i0 = (io.flutter.plugin.platform.i)this.j;
        if(i0.c(v)) {
            ((o)i0.h.get(v)).getClass();
            Log.e("PlatformViewsController", "Setting direction to a null view with id: " + v);
            return;
        }
        if(i0.j.get(v) != null) {
            throw new ClassCastException();
        }
        Log.e("PlatformViewsController", "Setting direction to an unknown view with id: " + v);
    }

    @Override  // N1.l
    public Object D(E e0, Object object0) {
        g g0 = (g)this.j;
        g0.getClass();
        g0.T(e0.m, "package-fragment", ((StringBuilder)object0));
        if(g0.a.n()) {
            ((StringBuilder)object0).append(" in ");
            g0.P(e0.S0(), ((StringBuilder)object0), false);
        }
        return m.a;
    }

    public void E(double f, double f1, double[] arr_f) {
        j j0 = (j)this.j;
        j0.getClass();
        double[] arr_f1 = new double[4];
        boolean z = arr_f[3] == 0.0 && arr_f[7] == 0.0 && arr_f[15] == 1.0;
        double f2 = arr_f[12];
        double f3 = arr_f[15];
        double f4 = f2 / f3;
        arr_f1[1] = f4;
        arr_f1[0] = f4;
        double f5 = arr_f[13] / f3;
        arr_f1[3] = f5;
        arr_f1[2] = f5;
        io.flutter.plugin.editing.i i0 = new io.flutter.plugin.editing.i(z, arr_f, arr_f1);
        i0.b(f, 0.0);
        i0.b(f, f1);
        i0.b(0.0, f1);
        DisplayMetrics displayMetrics0 = j0.a.getContext().getResources().getDisplayMetrics();
        j0.m = new Rect(((int)(arr_f1[0] * ((double)displayMetrics0.density))), ((int)(arr_f1[2] * ((double)displayMetrics0.density))), ((int)Math.ceil(arr_f1[1] * ((double)displayMetrics0.density))), ((int)Math.ceil(arr_f1[3] * ((double)displayMetrics0.density))));
    }

    @Override  // N1.l
    public Object F(y y0, Object object0) {
        g g0 = (g)this.j;
        g0.getClass();
        g0.T(y0.l, "package", ((StringBuilder)object0));
        if(g0.a.n()) {
            ((StringBuilder)object0).append(" in context of ");
            g0.P(y0.k, ((StringBuilder)object0), false);
        }
        return m.a;
    }

    @Override  // N1.l
    public Object G(Q1.j j0, Object object0) {
        ((g)this.j).b0(j0, ((StringBuilder)object0), true);
        return m.a;
    }

    public void H(b1.p p0) {
        j j0 = (j)this.j;
        View view0 = j0.a;
        if(!j0.i) {
            b1.p p1 = j0.o;
            if(p1 != null) {
                int v = p1.d;
                if(v >= 0) {
                    int v1 = p1.e;
                    if(v1 > v) {
                        int v2 = v1 - v;
                        int v3 = p0.d;
                        boolean z = true;
                        if(v2 == p0.e - v3) {
                            for(int v4 = 0; true; ++v4) {
                                if(v4 >= v2) {
                                    z = false;
                                    break;
                                }
                                if(p1.a.charAt(v4 + v) != p0.a.charAt(v4 + v3)) {
                                    break;
                                }
                            }
                        }
                        j0.i = z;
                    }
                }
            }
        }
        j0.o = p0;
        j0.h.f(p0);
        if(j0.i) {
            j0.b.restartInput(view0);
            j0.i = false;
        }
    }

    public void I(ArrayList arrayList0) {
        Z1.e e0 = (Z1.e)this.j;
        e0.getClass();
        int v = arrayList0.size() == 0 ? 0x1706 : 0x706;
        for(int v1 = 0; v1 < arrayList0.size(); ++v1) {
            switch(((b1.g)arrayList0.get(v1)).ordinal()) {
                case 0: {
                    v &= -5;
                    break;
                }
                case 1: {
                    v &= 0xFFFFFDFD;
                }
            }
        }
        e0.a = v;
        e0.e();
    }

    public void J(int v) {
        View view0 = ((S0.d)((Z1.e)this.j).b).getWindow().getDecorView();
        int v1 = P.i.b(v);
        switch(v1) {
            case 0: {
                view0.performHapticFeedback(0);
                return;
            }
            case 1: {
                view0.performHapticFeedback(1);
                return;
            }
            case 2: {
                view0.performHapticFeedback(3);
                return;
            label_10:
                if(v1 == 4) {
                    view0.performHapticFeedback(4);
                    return;
                }
                break;
            }
            case 3: {
                if(Build.VERSION.SDK_INT >= 23) {
                    view0.performHapticFeedback(6);
                }
                break;
            }
            default: {
                goto label_10;
            }
        }
    }

    public void K(t t0, StringBuilder stringBuilder0) {
        boolean z2;
        g g0 = (g)this.j;
        boolean z = g0.r();
        n2.k k0 = g0.a;
        if(!z) {
            s[] arr_s = n2.k.W;
            if(!((Boolean)k0.g.a(arr_s[5], k0)).booleanValue()) {
                g0.y(stringBuilder0, t0, null);
                List list0 = t0.w0();
                i.d(list0, "function.contextReceiverParameters");
                g0.C(stringBuilder0, list0);
                N1.n n0 = t0.c();
                i.d(n0, "function.visibility");
                g0.h0(n0, stringBuilder0);
                g0.M(t0, stringBuilder0);
                if(((Boolean)k0.R.a(arr_s[42], k0)).booleanValue()) {
                    g0.K(t0, stringBuilder0);
                }
                boolean z1 = false;
                g0.S(t0, stringBuilder0);
                if(((Boolean)k0.R.a(arr_s[42], k0)).booleanValue()) {
                    if(t0.R()) {
                        z2 = true;
                        Collection collection0 = t0.p();
                        i.d(collection0, "functionDescriptor.overriddenDescriptors");
                        if(!collection0.isEmpty()) {
                            for(Object object0: collection0) {
                                if(((t)object0).R()) {
                                    if(((Boolean)k0.N.a(n2.k.W[38], k0)).booleanValue()) {
                                        break;
                                    }
                                    z2 = false;
                                    break;
                                }
                            }
                        }
                    }
                    else {
                        z2 = false;
                    }
                    if(t0.z0()) {
                        Collection collection1 = t0.p();
                        i.d(collection1, "functionDescriptor.overriddenDescriptors");
                        if(!collection1.isEmpty()) {
                            for(Object object1: collection1) {
                                if(!((t)object1).z0()) {
                                    continue;
                                }
                                if(((Boolean)k0.N.a(n2.k.W[38], k0)).booleanValue()) {
                                    z1 = true;
                                }
                                goto label_46;
                            }
                        }
                        z1 = true;
                    }
                label_46:
                    g0.N(stringBuilder0, t0.P(), "tailrec");
                    g0.N(stringBuilder0, t0.i(), "suspend");
                    g0.N(stringBuilder0, t0.k(), "inline");
                    g0.N(stringBuilder0, z1, "infix");
                    g0.N(stringBuilder0, z2, "operator");
                }
                else {
                    g0.N(stringBuilder0, t0.i(), "suspend");
                }
                g0.J(t0, stringBuilder0);
                if(g0.u()) {
                    if(t0.I()) {
                        stringBuilder0.append("/*isHiddenToOvercomeSignatureClash*/ ");
                    }
                    if(t0.e0()) {
                        stringBuilder0.append("/*isHiddenForResolutionEverywhereBesideSupercalls*/ ");
                    }
                }
            }
            stringBuilder0.append(g0.I("fun"));
            stringBuilder0.append(" ");
            List list1 = t0.t();
            i.d(list1, "function.typeParameters");
            g0.d0(stringBuilder0, list1, true);
            g0.V(t0, stringBuilder0);
        }
        g0.P(t0, stringBuilder0, true);
        List list2 = t0.y0();
        i.d(list2, "function.valueParameters");
        g0.g0(stringBuilder0, list2, t0.r0());
        g0.W(t0, stringBuilder0);
        x x0 = t0.o();
        if(!((Boolean)k0.l.a(n2.k.W[10], k0)).booleanValue() && (((Boolean)k0.k.a(n2.k.W[9], k0)).booleanValue() || x0 == null || !K1.i.D(x0, K1.n.d))) {
            stringBuilder0.append(": ");
            stringBuilder0.append((x0 == null ? "[NULL]" : g0.Y(x0)));
        }
        List list3 = t0.t();
        i.d(list3, "function.typeParameters");
        g0.i0(stringBuilder0, list3);
    }

    public void L(K k0, StringBuilder stringBuilder0, String s) {
        g g0 = (g)this.j;
        switch(((n2.p)g0.a.G.a(n2.k.W[0x1F], g0.a)).ordinal()) {
            case 0: {
                g0.K(k0, stringBuilder0);
                stringBuilder0.append(s + " for ");
                L l0 = ((I)k0).S0();
                i.d(l0, "descriptor.correspondingProperty");
                g.n(g0, l0, stringBuilder0);
                return;
            }
            case 1: {
                this.K(k0, stringBuilder0);
            }
        }
    }

    @Override  // N1.l
    public Object Q(t t0, Object object0) {
        this.K(t0, ((StringBuilder)object0));
        return m.a;
    }

    @Override  // R2.d
    public Object U(R2.e e0, q1.d d0) {
        M.s s0 = new M.s(e0, 1);
        Object object0 = ((d)this.j).U(s0, d0);
        return object0 == a.i ? object0 : m.a;
    }

    @Override  // n.n
    public void a(n.i i0, boolean z) {
        if(i0 instanceof n.s) {
            ((n.s)i0).v.j().c(false);
        }
        n.n n0 = ((o.j)this.j).m;
        if(n0 != null) {
            n0.a(i0, z);
        }
    }

    @Override  // N1.l
    public Object b(U u0, Object object0) {
        ((g)this.j).f0(u0, true, ((StringBuilder)object0), true);
        return m.a;
    }

    @Override  // n.n
    public boolean c(n.i i0) {
        o.j j0 = (o.j)this.j;
        if(i0 == j0.k) {
            return false;
        }
        ((n.s)i0).w.getClass();
        j0.getClass();
        return j0.m == null ? false : j0.m.c(i0);
    }

    @Override  // N1.l
    public Object d(Q1.k k0, Object object0) {
        boolean z;
        g g0 = (g)this.j;
        g0.getClass();
        g0.y(((StringBuilder)object0), k0, null);
        n2.k k1 = g0.a;
        s[] arr_s = n2.k.W;
        if(!((Boolean)k1.o.a(arr_s[13], k1)).booleanValue() && k0.c0().j() == 2) {
            z = false;
        }
        else {
            N1.n n0 = k0.c();
            i.d(n0, "constructor.visibility");
            z = g0.h0(n0, ((StringBuilder)object0));
        }
        g0.J(k0, ((StringBuilder)object0));
        boolean z1 = ((Boolean)k1.O.a(arr_s[39], k1)).booleanValue();
        boolean z2 = k0.L;
        boolean z3 = z1 || !z2 || z;
        if(z3) {
            ((StringBuilder)object0).append(g0.I("constructor"));
        }
        N1.e e0 = k0.e1();
        i.d(e0, "constructor.containingDeclaration");
        if(((Boolean)k1.z.a(arr_s[24], k1)).booleanValue()) {
            if(z3) {
                ((StringBuilder)object0).append(" ");
            }
            g0.P(e0, ((StringBuilder)object0), true);
            g0.d0(((StringBuilder)object0), k0.t(), false);
        }
        List list0 = k0.y0();
        i.d(list0, "constructor.valueParameters");
        g0.g0(((StringBuilder)object0), list0, k0.r0());
        if(((Boolean)k1.q.a(arr_s[15], k1)).booleanValue() && !z2) {
            Q1.k k2 = e0.a0();
            if(k2 != null) {
                List list1 = k2.y0();
                i.d(list1, "primaryConstructor.valueParameters");
                ArrayList arrayList0 = new ArrayList();
                for(Object object1: list1) {
                    if(!((U)object1).T0() && ((U)object1).r == null) {
                        arrayList0.add(object1);
                    }
                }
                if(!arrayList0.isEmpty()) {
                    ((StringBuilder)object0).append(" : ");
                    ((StringBuilder)object0).append(g0.I("this"));
                    ((StringBuilder)object0).append(n1.l.K(arrayList0, ", ", "(", ")", f.k, 24));
                }
            }
        }
        if(((Boolean)k1.z.a(n2.k.W[24], k1)).booleanValue()) {
            g0.i0(((StringBuilder)object0), k0.t());
        }
        return m.a;
    }

    @Override  // o.k0
    public void e(n.i i0, n.j j0) {
        n.f f0 = (n.f)this.j;
        n.e e0 = null;
        f0.n.removeCallbacksAndMessages(null);
        ArrayList arrayList0 = f0.p;
        int v = arrayList0.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            if(v1 >= v) {
                v1 = -1;
                break;
            }
            if(i0 == ((n.e)arrayList0.get(v1)).b) {
                break;
            }
        }
        if(v1 == -1) {
            return;
        }
        if(v1 + 1 < arrayList0.size()) {
            e0 = (n.e)arrayList0.get(v1 + 1);
        }
        G0.n n0 = new G0.n(this, e0, j0, i0, 1);
        long v2 = SystemClock.uptimeMillis();
        f0.n.postAtTime(n0, i0, v2 + 200L);
    }

    @Override  // o.k0
    public void f(n.i i0, n.j j0) {
        ((n.f)this.j).n.removeCallbacksAndMessages(i0);
    }

    public void g(String s) {
        L0.a a0 = (L0.a)this.j;
        e1.a a1 = (e1.a)a0.j;
        if(L0.a.m == null) {
            A a2 = new A();  // 初始化器: Ljava/util/HashMap;-><init>()V
            a2.put("alias", 1010);
            a2.put("allScroll", 0x3F5);
            a2.put("basic", 1000);
            a2.put("cell", 1006);
            a2.put("click", 1002);
            a2.put("contextMenu", 1001);
            a2.put("copy", 0x3F3);
            a2.put("forbidden", 0x3F4);
            a2.put("grab", 1020);
            a2.put("grabbing", 0x3FD);
            a2.put("help", 1003);
            a2.put("move", 0x3F5);
            a2.put("none", 0);
            a2.put("noDrop", 0x3F4);
            a2.put("precise", 1007);
            a2.put("text", 0x3F0);
            a2.put("resizeColumn", 0x3F6);
            a2.put("resizeDown", 0x3F7);
            a2.put("resizeUpLeft", 0x3F8);
            a2.put("resizeDownRight", 0x3F9);
            a2.put("resizeLeft", 0x3F6);
            a2.put("resizeLeftRight", 0x3F6);
            a2.put("resizeRight", 0x3F6);
            a2.put("resizeRow", 0x3F7);
            a2.put("resizeUp", 0x3F7);
            a2.put("resizeUpDown", 0x3F7);
            a2.put("resizeUpLeft", 0x3F9);
            a2.put("resizeUpRight", 0x3F8);
            a2.put("resizeUpLeftDownRight", 0x3F9);
            a2.put("resizeUpRightDownLeft", 0x3F8);
            a2.put("verticalText", 1009);
            a2.put("wait", 1004);
            a2.put("zoomIn", 0x3FA);
            a2.put("zoomOut", 0x3FB);
            L0.a.m = a2;
        }
        int v = (int)(((Integer)Map.-EL.getOrDefault(L0.a.m, s, 1000)));
        a1.setPointerIcon(PointerIcon.getSystemIcon(((S0.p)(((e1.a)a0.j))).getContext(), v));
    }

    @Override  // N1.l
    public Object h(Q1.A a0, Object object0) {
        String s;
        StringBuilder stringBuilder0 = (StringBuilder)object0;
        g g0 = (g)this.j;
        g0.getClass();
        boolean z = a0.L() == 4;
        if(!g0.r()) {
            g0.y(stringBuilder0, a0, null);
            List list0 = a0.u0();
            i.d(list0, "klass.contextReceivers");
            g0.C(stringBuilder0, list0);
            if(!z) {
                N1.n n0 = a0.c();
                i.d(n0, "klass.visibility");
                g0.h0(n0, stringBuilder0);
            }
            if((a0.L() != 2 || a0.j() != 4) && (!X.d(a0.L()) || a0.j() != 1)) {
                int v = a0.j();
                d2.b.k(v, "klass.modality");
                g0.L(v, stringBuilder0, g.v(a0));
            }
            g0.K(a0, stringBuilder0);
            g0.N(stringBuilder0, g0.q().contains(n2.h.p) && a0.A(), "inner");
            g0.N(stringBuilder0, g0.q().contains(n2.h.r) && a0.E0(), "data");
            g0.N(stringBuilder0, g0.q().contains(n2.h.s) && a0.k(), "inline");
            g0.N(stringBuilder0, g0.q().contains(n2.h.y) && a0.u(), "value");
            g0.N(stringBuilder0, g0.q().contains(n2.h.x) && a0.k0(), "fun");
            if(a0.N()) {
                s = "companion object";
            }
            else {
                int v1 = P.i.b(a0.L());
                switch(v1) {
                    case 0: {
                        s = "class";
                        break;
                    }
                    case 1: {
                        s = "interface";
                        break;
                    }
                    case 2: {
                        s = "enum class";
                        break;
                    }
                    case 3: {
                        s = "enum entry";
                        break;
                    }
                    case 4: {
                        s = "annotation class";
                        break;
                    }
                    default: {
                        if(v1 != 5) {
                            throw new O2.p();  // 初始化器: Ljava/lang/RuntimeException;-><init>()V
                        }
                        s = "object";
                        break;
                    }
                }
            }
            stringBuilder0.append(g0.I(s));
        }
        boolean z1 = o2.e.l(a0);
        n2.k k0 = g0.a;
        if(z1) {
            if(((Boolean)k0.F.a(n2.k.W[30], k0)).booleanValue()) {
                if(g0.r()) {
                    stringBuilder0.append("companion object");
                }
                g.X(stringBuilder0);
                N1.j j0 = a0.l();
                if(j0 != null) {
                    stringBuilder0.append("of ");
                    l2.f f0 = j0.getName();
                    i.d(f0, "containingDeclaration.name");
                    stringBuilder0.append(g0.O(f0, false));
                }
            }
            if(g0.u() || !i.a(a0.getName(), l2.h.b)) {
                if(!g0.r()) {
                    g.X(stringBuilder0);
                }
                l2.f f1 = a0.getName();
                i.d(f1, "descriptor.name");
                stringBuilder0.append(g0.O(f1, true));
            }
        }
        else {
            if(!g0.r()) {
                g.X(stringBuilder0);
            }
            g0.P(a0, stringBuilder0, true);
        }
        if(!z) {
            List list1 = a0.r();
            i.d(list1, "klass.declaredTypeParameters");
            g0.d0(stringBuilder0, list1, false);
            g0.A(a0, stringBuilder0);
            if(!X.d(a0.L()) && ((Boolean)k0.i.a(n2.k.W[7], k0)).booleanValue()) {
                Q1.k k1 = a0.a0();
                if(k1 != null) {
                    stringBuilder0.append(" ");
                    g0.y(stringBuilder0, k1, null);
                    N1.n n1 = k1.c();
                    i.d(n1, "primaryConstructor.visibility");
                    g0.h0(n1, stringBuilder0);
                    stringBuilder0.append(g0.I("constructor"));
                    List list2 = k1.y0();
                    i.d(list2, "primaryConstructor.valueParameters");
                    g0.g0(stringBuilder0, list2, k1.r0());
                }
            }
            if(!((Boolean)k0.w.a(n2.k.W[21], k0)).booleanValue() && !K1.i.E(a0.q())) {
                Collection collection0 = a0.H().j();
                i.d(collection0, "klass.typeConstructor.supertypes");
                if(!collection0.isEmpty()) {
                    if(collection0.size() == 1) {
                        Object object1 = collection0.iterator().next();
                        if(!K1.i.x(((x)object1))) {
                            goto label_89;
                        }
                    }
                    else {
                    label_89:
                        g.X(stringBuilder0);
                        stringBuilder0.append(": ");
                        n1.l.J(collection0, stringBuilder0, ", ", null, null, new n2.e(g0, 2), 60);
                    }
                }
            }
            g0.i0(stringBuilder0, list1);
        }
        return m.a;
    }

    public void i(int v) {
        io.flutter.plugin.platform.i i0 = (io.flutter.plugin.platform.i)this.j;
        if(i0.c(v)) {
            ((o)i0.h.get(v)).getClass();
            Log.e("PlatformViewsController", "Clearing focus on a null view with id: " + v);
            return;
        }
        if(i0.j.get(v) != null) {
            throw new ClassCastException();
        }
        Log.e("PlatformViewsController", "Clearing focus on an unknown view with id: " + v);
    }

    public void j(b1.h h0) {
        io.flutter.plugin.platform.i i0 = (io.flutter.plugin.platform.i)this.j;
        i0.getClass();
        int v = h0.a;
        int v1 = h0.c;
        if(v1 != 0 && v1 != 1) {
            throw new IllegalStateException("Trying to create a view with unknown direction value: " + v1 + "(view id: " + v + ")");
        }
        if(i0.m.get(v) != null) {
            throw new IllegalStateException("Trying to create an already created platform view, view id: " + v);
        }
        if(i0.d == null) {
            throw new IllegalStateException("Texture registry is null. This means that platform views controller was detached, view id: " + v);
        }
        if(i0.c == null) {
            throw new IllegalStateException("Flutter view is null. This means the platform views controller doesn\'t have an attached view, view id: " + v);
        }
        String s = h0.b;
        if(i0.a.a.get(s) == null) {
            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + s);
        }
        throw new ClassCastException();
    }

    @Override  // N1.l
    public Object k(Q1.L l0, Object object0) {
        this.L(l0, ((StringBuilder)object0), "getter");
        return m.a;
    }

    public void l(int v) {
        if(this.i != 22) {
            if(((io.flutter.plugin.platform.h)this.j).g.get(v) != null) {
                throw new ClassCastException();
            }
            Log.e("PlatformViewsController2", "Disposing unknown platform view with id: " + v);
            return;
        }
        if(((io.flutter.plugin.platform.i)this.j).j.get(v) != null) {
            throw new ClassCastException();
        }
        Log.e("PlatformViewsController", "Disposing unknown platform view with id: " + v);
    }

    public void m(m2.d d0) {
        if(d0.o()) {
            int[] arr_v = z.p;
            int v = Arrays.binarySearch(arr_v, d0.size());
            if(v < 0) {
                v = -(v + 1) - 1;
            }
            int v1 = arr_v[v + 1];
            Stack stack0 = (Stack)this.j;
            if(!stack0.isEmpty() && ((m2.d)stack0.peek()).size() < v1) {
                int v2 = arr_v[v];
                m2.d d1;
                for(d1 = (m2.d)stack0.pop(); !stack0.isEmpty() && ((m2.d)stack0.peek()).size() < v2; d1 = new z(((m2.d)stack0.pop()), d1)) {
                }
                z z0;
                for(z0 = new z(d1, d0); !stack0.isEmpty(); z0 = new z(((m2.d)stack0.pop()), z0)) {
                    int[] arr_v1 = z.p;
                    int v3 = Arrays.binarySearch(arr_v1, z0.j);
                    if(v3 < 0) {
                        v3 = -(v3 + 1) - 1;
                    }
                    int v4 = arr_v1[v3 + 1];
                    if(((m2.d)stack0.peek()).size() >= v4) {
                        break;
                    }
                }
                stack0.push(z0);
                return;
            }
            stack0.push(d0);
            return;
        }
        if(d0 instanceof z) {
            this.m(((z)d0).k);
            this.m(((z)d0).l);
            return;
        }
        String s = String.valueOf(d0.getClass());
        throw new IllegalArgumentException(d2.b.f(new StringBuilder(s.length() + 49), "Has a new type of ByteString been created? Found ", s));
    }

    public CharSequence n(b1.f f0) {
        CharSequence charSequence2;
        AssetFileDescriptor assetFileDescriptor0;
        S0.d d0 = (S0.d)((Z1.e)this.j).b;
        ClipboardManager clipboardManager0 = (ClipboardManager)d0.getSystemService("clipboard");
        CharSequence charSequence0 = null;
        if(clipboardManager0.hasPrimaryClip()) {
            try {
                ClipData clipData0 = clipboardManager0.getPrimaryClip();
                if(clipData0 != null && (f0 == null || f0 == b1.f.i)) {
                    ClipData.Item clipData$Item0 = clipData0.getItemAt(0);
                    CharSequence charSequence1 = clipData$Item0.getText();
                    if(charSequence1 != null) {
                        return charSequence1;
                    }
                    Uri uri0 = clipData$Item0.getUri();
                    if(uri0 == null) {
                        Log.w("PlatformPlugin", "Clipboard item contained no textual content nor a URI to retrieve it from.");
                        return null;
                    }
                    String s = uri0.getScheme();
                    if(!s.equals("content")) {
                        Log.w("PlatformPlugin", "Clipboard item contains a Uri with scheme \'" + s + "\'that is unhandled.");
                        return null;
                    }
                    assetFileDescriptor0 = d0.getContentResolver().openTypedAssetFileDescriptor(uri0, "text/*", null);
                    charSequence2 = clipData$Item0.coerceToText(d0);
                    if(assetFileDescriptor0 != null) {
                        goto label_21;
                    }
                    return charSequence2;
                }
                return null;
            }
            catch(SecurityException securityException0) {
                Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", securityException0);
                return null;
            }
            catch(FileNotFoundException unused_ex) {
                Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                return null;
            }
            catch(IOException iOException0) {
                Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", iOException0);
                return charSequence0;
            }
            try {
            label_21:
                assetFileDescriptor0.close();
                return charSequence2;
            }
            catch(SecurityException securityException0) {
                Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", securityException0);
                return null;
            }
            catch(FileNotFoundException unused_ex) {
                Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                return null;
            }
            catch(IOException iOException1) {
            }
            charSequence0 = charSequence2;
            iOException0 = iOException1;
        }
        else {
            try {
                return null;
            }
            catch(SecurityException securityException0) {
            }
            catch(FileNotFoundException unused_ex) {
                Log.w("PlatformPlugin", "Clipboard text was unable to be received from content URI.");
                return null;
            }
            catch(IOException iOException0) {
                Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", iOException0);
                return charSequence0;
            }
            Log.w("PlatformPlugin", "Attempted to get clipboard data that requires additional permission(s).\nSee the exception details for which permission(s) are required, and consider adding them to your Android Manifest as described in:\nhttps://developer.android.com/guide/topics/permissions/overview", securityException0);
            return null;
        }
        Log.w("PlatformPlugin", "Failed to close AssetFileDescriptor while trying to read text from URI.", iOException0);
        return charSequence0;
    }

    @Override  // c1.n
    public void onMethodCall(c1.m m0, c1.o o0) {
        Bundle bundle0;
        String s5;
        int v = 0;
        switch(this.i) {
            case 0: {
                L0.a a1 = (L0.a)this.j;
                if(((e)a1.k) != null) {
                    m0.a.getClass();
                    if(!m0.a.equals("Localization.getStringResource")) {
                        ((F0.l)o0).c();
                        return;
                    }
                    JSONObject jSONObject1 = (JSONObject)m0.b;
                    try {
                        String s3 = jSONObject1.getString("key");
                        String s4 = jSONObject1.has("locale") ? jSONObject1.getString("locale") : null;
                        ((F0.l)o0).b(((e)a1.k).q(s3, s4));
                        return;
                    }
                    catch(JSONException jSONException5) {
                    }
                    ((F0.l)o0).a("error", jSONException5.getMessage(), null);
                }
                return;
            }
            case 1: {
                e e1 = (e)this.j;
                if(((e)e1.j) != null) {
                    try {
                        if(m0.a.hashCode() == -1307105544 && m0.a.equals("activateSystemCursor")) {
                            s5 = (String)((HashMap)m0.b).get("kind");
                            goto label_144;
                        }
                        return;
                    }
                    catch(Exception exception0) {
                        goto label_152;
                    }
                    try {
                    label_144:
                        ((e)e1.j).g(s5);
                        goto label_149;
                    }
                    catch(Exception exception1) {
                        try {
                            ((F0.l)o0).a("error", "Error when setting cursors: " + exception1.getMessage(), null);
                            return;
                        label_149:
                            ((F0.l)o0).b(Boolean.TRUE);
                            return;
                        }
                        catch(Exception exception0) {
                        }
                    }
                label_152:
                    ((F0.l)o0).a("error", "Unhandled error: " + exception0.getMessage(), null);
                }
                return;
            }
            case 3: {
                this.u(m0, o0);
                return;
            }
            case 4: {
                e e2 = (e)this.j;
                if(((e)e2.j) != null) {
                    m0.a.getClass();
                    Object object1 = m0.b;
                    switch(m0.a) {
                        case "clearFocus": {
                            int v8 = (int)(((Integer)object1));
                            try {
                                ((e)e2.j).i(v8);
                                ((F0.l)o0).b(null);
                            }
                            catch(IllegalStateException illegalStateException3) {
                                ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException3), null);
                            }
                            return;
                        }
                        case "create": {
                            Map map0 = (Map)object1;
                            boolean z2 = map0.containsKey("hybrid") && ((Boolean)map0.get("hybrid")).booleanValue();
                            ByteBuffer byteBuffer0 = map0.containsKey("params") ? ByteBuffer.wrap(((byte[])map0.get("params"))) : null;
                            try {
                                if(!z2) {
                                    int v4 = !map0.containsKey("hybridFallback") || !((Boolean)map0.get("hybridFallback")).booleanValue() ? 1 : 2;
                                    int v5 = (int)(((Integer)map0.get("id")));
                                    Object object2 = map0.get("viewType");
                                    double f2 = 0.0;
                                    double f3 = map0.containsKey("top") ? ((double)(((Double)map0.get("top")))) : 0.0;
                                    if(map0.containsKey("left")) {
                                        f2 = (double)(((Double)map0.get("left")));
                                    }
                                    b1.h h0 = new b1.h(v5, ((String)object2), f3, f2, ((double)(((Double)map0.get("width")))), ((double)(((Double)map0.get("height")))), ((int)(((Integer)map0.get("direction")))), v4, byteBuffer0);
                                    ((e)e2.j).j(h0);
                                    throw null;
                                }
                                int v6 = (int)(((Integer)map0.get("id")));
                                String s6 = (String)map0.get("viewType");
                                int v7 = (int)(((Integer)map0.get("direction")));
                                io.flutter.plugin.platform.i i0 = (io.flutter.plugin.platform.i)((e)e2.j).j;
                                i0.getClass();
                                if(v7 != 0 && v7 != 1) {
                                    throw new IllegalStateException("Trying to create a view with unknown direction value: " + v7 + "(view id: " + v6 + ")");
                                }
                                if(i0.a.a.get(s6) != null) {
                                    throw new ClassCastException();
                                }
                                throw new IllegalStateException("Trying to create a platform view of unregistered type: " + s6);
                            }
                            catch(IllegalStateException illegalStateException0) {
                            }
                            ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException0), null);
                            return;
                        }
                        case "dispose": {
                            int v11 = (int)(((Integer)((Map)object1).get("id")));
                            try {
                                ((e)e2.j).l(v11);
                                ((F0.l)o0).b(null);
                            }
                            catch(IllegalStateException illegalStateException7) {
                                ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException7), null);
                            }
                            return;
                        }
                        case "offset": {
                            Map map1 = (Map)object1;
                            try {
                                ((e)e2.j).s(((int)(((Integer)map1.get("id")))), ((double)(((Double)map1.get("top")))), ((double)(((Double)map1.get("left")))));
                                ((F0.l)o0).b(null);
                            }
                            catch(IllegalStateException illegalStateException1) {
                                ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException1), null);
                            }
                            return;
                        }
                        case "resize": {
                            b1.i i1 = new b1.i(((int)(((Integer)((Map)object1).get("id")))), ((double)(((Double)((Map)object1).get("width")))), ((double)(((Double)((Map)object1).get("height")))));
                            try {
                                ((e)e2.j).A(i1);
                            }
                            catch(IllegalStateException illegalStateException2) {
                                ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException2), null);
                            }
                            return;
                        }
                        case "setDirection": {
                            int v9 = (int)(((Integer)((Map)object1).get("id")));
                            int v10 = (int)(((Integer)((Map)object1).get("direction")));
                            try {
                                ((e)e2.j).C(v9, v10);
                                ((F0.l)o0).b(null);
                            }
                            catch(IllegalStateException illegalStateException6) {
                                ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException6), null);
                            }
                            return;
                        }
                        case "synchronizeToNativeViewHierarchy": {
                            boolean z3 = ((Boolean)object1).booleanValue();
                            try {
                                ((io.flutter.plugin.platform.i)((e)e2.j).j).p = z3;
                                ((F0.l)o0).b(null);
                            }
                            catch(IllegalStateException illegalStateException4) {
                                ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException4), null);
                            }
                            return;
                        }
                        case "touch": {
                            b1.j j6 = new b1.j(((int)(((Integer)((List)object1).get(0)))), ((Number)((List)object1).get(1)), ((Number)((List)object1).get(2)), ((int)(((Integer)((List)object1).get(3)))), ((int)(((Integer)((List)object1).get(4)))), ((List)object1).get(5), ((List)object1).get(6), ((int)(((Integer)((List)object1).get(7)))), ((int)(((Integer)((List)object1).get(8)))), ((float)(((double)(((Double)((List)object1).get(9)))))), ((float)(((double)(((Double)((List)object1).get(10)))))), ((int)(((Integer)((List)object1).get(11)))), ((int)(((Integer)((List)object1).get(12)))), ((int)(((Integer)((List)object1).get(13)))), ((int)(((Integer)((List)object1).get(14)))), ((Number)((List)object1).get(15)).longValue());
                            try {
                                ((e)e2.j).w(j6);
                                ((F0.l)o0).b(null);
                            }
                            catch(IllegalStateException illegalStateException5) {
                                ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException5), null);
                            }
                            return;
                        }
                        default: {
                            ((F0.l)o0).c();
                            return;
                        }
                    }
                }
                return;
            }
            case 5: {
                this.v(m0, o0);
                return;
            }
            case 8: {
                L0.a a2 = (L0.a)this.j;
                if(((f1.a)a2.k) != null) {
                    String s7 = m0.a;
                    Object object3 = m0.b;
                    s7.getClass();
                    if(!s7.equals("ProcessText.processTextAction")) {
                        if(!s7.equals("ProcessText.queryTextActions")) {
                            ((F0.l)o0).c();
                            return;
                        }
                        try {
                            ((F0.l)o0).b(((f1.a)a2.k).b());
                        }
                        catch(IllegalStateException illegalStateException8) {
                            ((F0.l)o0).a("error", illegalStateException8.getMessage(), null);
                        }
                        return;
                    }
                    try {
                        String s8 = (String)((ArrayList)object3).get(0);
                        String s9 = (String)((ArrayList)object3).get(1);
                        boolean z4 = ((Boolean)((ArrayList)object3).get(2)).booleanValue();
                        ((f1.a)a2.k).a(s8, s9, z4, ((F0.l)o0));
                        return;
                    }
                    catch(IllegalStateException illegalStateException9) {
                        ((F0.l)o0).a("error", illegalStateException9.getMessage(), null);
                    }
                }
                return;
            }
            case 9: {
                String s10 = m0.a;
                s10.getClass();
                b1.k k0 = (b1.k)this.j;
                if(!s10.equals("get")) {
                    if(!s10.equals("put")) {
                        ((F0.l)o0).c();
                        return;
                    }
                    k0.b = (byte[])m0.b;
                    ((F0.l)o0).b(null);
                    return;
                }
                k0.f = true;
                if(!k0.e && k0.a) {
                    k0.d = (F0.l)o0;
                    return;
                }
                ((F0.l)o0).b(b1.k.a(k0.b));
                return;
            }
            case 10: {
                e e3 = (e)this.j;
                if(((c)e3.j) != null) {
                    m0.a.getClass();
                    switch(m0.a) {
                        case "Scribe.isFeatureAvailable": {
                            try {
                                c c0 = (c)e3.j;
                                if(Build.VERSION.SDK_INT < 34) {
                                    c0.getClass();
                                }
                                else if(((InputMethodManager)c0.j).isStylusHandwritingAvailable()) {
                                    v = 1;
                                }
                                ((F0.l)o0).b(Boolean.valueOf(((boolean)v)));
                            }
                            catch(IllegalStateException illegalStateException10) {
                                ((F0.l)o0).a("error", illegalStateException10.getMessage(), null);
                            }
                            return;
                        }
                        case "Scribe.isStylusHandwritingAvailable": {
                            if(Build.VERSION.SDK_INT < 34) {
                                ((F0.l)o0).a("error", "Requires API level 34 or higher.", null);
                                return;
                            }
                            try {
                                ((F0.l)o0).b(Boolean.valueOf(((InputMethodManager)((c)e3.j).j).isStylusHandwritingAvailable()));
                            }
                            catch(IllegalStateException illegalStateException12) {
                                ((F0.l)o0).a("error", illegalStateException12.getMessage(), null);
                            }
                            return;
                        }
                        case "Scribe.startStylusHandwriting": {
                            if(Build.VERSION.SDK_INT < 33) {
                                ((F0.l)o0).a("error", "Requires API level 33 or higher.", null);
                                return;
                            }
                            try {
                                c c1 = (c)e3.j;
                                ((InputMethodManager)c1.j).startStylusHandwriting(((View)c1.k));
                                ((F0.l)o0).b(null);
                            }
                            catch(IllegalStateException illegalStateException11) {
                                ((F0.l)o0).a("error", illegalStateException11.getMessage(), null);
                            }
                            return;
                        }
                        default: {
                            ((F0.l)o0).c();
                            return;
                        }
                    }
                }
                return;
            }
            case 12: {
                e e4 = (e)this.j;
                if(((io.flutter.plugin.editing.f)e4.j) != null) {
                    Object object4 = m0.b;
                    m0.a.getClass();
                    if(!m0.a.equals("SpellCheck.initiateSpellCheck")) {
                        ((F0.l)o0).c();
                        return;
                    }
                    try {
                        String s11 = (String)((ArrayList)object4).get(0);
                        String s12 = (String)((ArrayList)object4).get(1);
                        ((io.flutter.plugin.editing.f)e4.j).a(s11, s12, ((F0.l)o0));
                        return;
                    }
                    catch(IllegalStateException illegalStateException13) {
                        ((F0.l)o0).a("error", illegalStateException13.getMessage(), null);
                    }
                }
                return;
            }
            default: {
                L0.a a0 = (L0.a)this.j;
                if(((e)a0.k) != null) {
                    m0.a.getClass();
                    Object object0 = m0.b;
                    switch(m0.a) {
                        case "TextInput.clearClient": {
                            j j4 = (j)((e)a0.k).j;
                            if(j4.e.b != 3) {
                                j4.h.e(j4);
                                j4.c();
                                j4.f = null;
                                j4.d(null);
                                j4.e = new h(1, 0);
                                j4.m = null;
                            }
                            ((F0.l)o0).b(null);
                            return;
                        }
                        case "TextInput.finishAutofillContext": {
                            e e0 = (e)a0.k;
                            boolean z1 = ((Boolean)object0).booleanValue();
                            if(Build.VERSION.SDK_INT >= 26) {
                                AutofillManager autofillManager0 = ((j)e0.j).c;
                                if(autofillManager0 != null) {
                                    if(z1) {
                                        autofillManager0.commit();
                                    }
                                    else {
                                        autofillManager0.cancel();
                                    }
                                }
                            }
                            else {
                                e0.getClass();
                            }
                            ((F0.l)o0).b(null);
                            return;
                        }
                        case "TextInput.hide": {
                            j j1 = (j)((e)a0.k).j;
                            if(j1.e.b == 4) {
                                j1.c();
                            }
                            else {
                                j1.c();
                                IBinder iBinder0 = j1.a.getApplicationWindowToken();
                                j1.b.hideSoftInputFromWindow(iBinder0, 0);
                            }
                            ((F0.l)o0).b(null);
                            return;
                        }
                        case "TextInput.requestAutofill": {
                            int v3 = Build.VERSION.SDK_INT;
                            j j5 = (j)((e)a0.k).j;
                            if(v3 < 26) {
                                j5.getClass();
                            }
                            else if(j5.c != null && j5.g != null) {
                                String s2 = (String)j5.f.j.j;
                                int[] arr_v = new int[2];
                                j5.a.getLocationOnScreen(arr_v);
                                Rect rect0 = new Rect(j5.m);
                                rect0.offset(arr_v[0], arr_v[1]);
                                j5.c.notifyViewEntered(j5.a, s2.hashCode(), rect0);
                            }
                            ((F0.l)o0).b(null);
                            return;
                        }
                        case "TextInput.sendAppPrivateCommand": {
                            try {
                                String s = ((JSONObject)object0).getString("action");
                                String s1 = ((JSONObject)object0).getString("data");
                                if(s1 == null || s1.isEmpty()) {
                                    bundle0 = null;
                                }
                                else {
                                    bundle0 = new Bundle();
                                    bundle0.putString("data", s1);
                                }
                                j j3 = (j)((e)a0.k).j;
                                j3.b.sendAppPrivateCommand(j3.a, s, bundle0);
                                ((F0.l)o0).b(null);
                                return;
                            }
                            catch(JSONException jSONException3) {
                            }
                            ((F0.l)o0).a("error", jSONException3.getMessage(), null);
                            return;
                        }
                        case "TextInput.setClient": {
                            try {
                                int v2 = ((JSONArray)object0).getInt(0);
                                JSONObject jSONObject0 = ((JSONArray)object0).getJSONObject(1);
                                ((e)a0.k).B(v2, b1.n.a(jSONObject0));
                                ((F0.l)o0).b(null);
                            }
                            catch(JSONException | NoSuchFieldException jSONException2) {
                                ((F0.l)o0).a("error", jSONException2.getMessage(), null);
                            }
                            return;
                        }
                        case "TextInput.setEditableSizeAndTransform": {
                            try {
                                double f = ((JSONObject)object0).getDouble("width");
                                double f1 = ((JSONObject)object0).getDouble("height");
                                JSONArray jSONArray0 = ((JSONObject)object0).getJSONArray("transform");
                                double[] arr_f = new double[16];
                                while(v < 16) {
                                    arr_f[v] = jSONArray0.getDouble(v);
                                    ++v;
                                }
                                ((e)a0.k).E(f, f1, arr_f);
                                ((F0.l)o0).b(null);
                                return;
                            }
                            catch(JSONException jSONException4) {
                            }
                            ((F0.l)o0).a("error", jSONException4.getMessage(), null);
                            return;
                        }
                        case "TextInput.setEditingState": {
                            try {
                                ((e)a0.k).H(b1.p.a(((JSONObject)object0)));
                                ((F0.l)o0).b(null);
                            }
                            catch(JSONException jSONException1) {
                                ((F0.l)o0).a("error", jSONException1.getMessage(), null);
                            }
                            return;
                        }
                        case "TextInput.setPlatformViewClient": {
                            try {
                                int v1 = ((JSONObject)object0).getInt("platformViewId");
                                boolean z = ((JSONObject)object0).optBoolean("usesVirtualDisplay", false);
                                j j0 = (j)((e)a0.k).j;
                                if(z) {
                                    j0.a.requestFocus();
                                    j0.e = new h(3, v1);
                                    j0.b.restartInput(j0.a);
                                    j0.i = false;
                                }
                                else {
                                    j0.getClass();
                                    j0.e = new h(4, v1);
                                    j0.j = null;
                                }
                                ((F0.l)o0).b(null);
                            }
                            catch(JSONException jSONException0) {
                                ((F0.l)o0).a("error", jSONException0.getMessage(), null);
                            }
                            return;
                        }
                        case "TextInput.show": {
                            j j2 = (j)((e)a0.k).j;
                            View view0 = j2.a;
                            InputMethodManager inputMethodManager0 = j2.b;
                            if(j2.f == null || j2.f.g.a != 11) {
                                view0.requestFocus();
                                inputMethodManager0.showSoftInput(view0, 0);
                            }
                            else {
                                j2.c();
                                inputMethodManager0.hideSoftInputFromWindow(view0.getApplicationWindowToken(), 0);
                            }
                            ((F0.l)o0).b(null);
                            return;
                        }
                        default: {
                            ((F0.l)o0).c();
                            return;
                        }
                    }
                }
                return;
            }
        }
    }

    @Override  // N1.l
    public Object p(Q1.K k0, Object object0) {
        i.e(k0, "descriptor");
        g.n(((g)this.j), k0, ((StringBuilder)object0));
        return m.a;
    }

    public String q(String s, String s1) {
        d1.a a0 = (d1.a)this.j;
        Context context0 = a0.b;
        if(s1 != null) {
            Locale locale0 = d1.a.a(s1);
            Configuration configuration0 = new Configuration(a0.b.getResources().getConfiguration());
            configuration0.setLocale(locale0);
            context0 = a0.b.createConfigurationContext(configuration0);
        }
        int v = context0.getResources().getIdentifier(s, "string", "kzs.th000.tsdm_client");
        return v == 0 ? null : context0.getResources().getString(v);
    }

    public static boolean r(int v) {
        return 0x30 <= v && v <= 57 || (v == 35 || v == 42);
    }

    public void s(int v, double f, double f1) {
        io.flutter.plugin.platform.i i0 = (io.flutter.plugin.platform.i)this.j;
        if(i0.c(v)) {
            return;
        }
        io.flutter.plugin.platform.e e0 = (io.flutter.plugin.platform.e)i0.m.get(v);
        Log.e("PlatformViewsController", "Setting offset for unknown platform view with id: " + v);
    }

    @Override  // N1.l
    public Object t(A2.z z0, Object object0) {
        g g0 = (g)this.j;
        g0.getClass();
        g0.y(((StringBuilder)object0), z0, null);
        i.d(z0.m, "typeAlias.visibility");
        g0.h0(z0.m, ((StringBuilder)object0));
        g0.K(z0, ((StringBuilder)object0));
        ((StringBuilder)object0).append(g0.I("typealias"));
        ((StringBuilder)object0).append(" ");
        g0.P(z0, ((StringBuilder)object0), true);
        g0.d0(((StringBuilder)object0), z0.r(), false);
        g0.A(z0, ((StringBuilder)object0));
        ((StringBuilder)object0).append(" = ");
        ((StringBuilder)object0).append(g0.Y(z0.U0()));
        return m.a;
    }

    @Override
    public String toString() {
        if(this.i != 18) {
            return super.toString();
        }
        a2.p p0 = (a2.p)this.j;
        return p0 + ": " + ((Map)b.a.J(p0.q, a2.p.u[0])).keySet();
    }

    private final void u(c1.m m0, c1.o o0) {
        b1.f f0;
        Object object0;
        int v;
        boolean z;
        L0.a a0 = (L0.a)this.j;
        if(((e)a0.k) != null) {
            try {
                z = false;
                switch(m0.a) {
                    case "Clipboard.getData": {
                        v = 11;
                        break;
                    }
                    case "Clipboard.hasStrings": {
                        v = 13;
                        break;
                    }
                    case "Clipboard.setData": {
                        v = 12;
                        break;
                    }
                    case "HapticFeedback.vibrate": {
                        v = 1;
                        break;
                    }
                    case "Share.invoke": {
                        v = 14;
                        break;
                    }
                    case "SystemChrome.restoreSystemUIOverlays": {
                        v = 7;
                        break;
                    }
                    case "SystemChrome.setApplicationSwitcherDescription": {
                        v = 3;
                        break;
                    }
                    case "SystemChrome.setEnabledSystemUIMode": {
                        v = 5;
                        break;
                    }
                    case "SystemChrome.setEnabledSystemUIOverlays": {
                        v = 4;
                        break;
                    }
                    case "SystemChrome.setPreferredOrientations": {
                        v = 2;
                        break;
                    }
                    case "SystemChrome.setSystemUIChangeListener": {
                        v = 6;
                        break;
                    }
                    case "SystemChrome.setSystemUIOverlayStyle": {
                        v = 8;
                        break;
                    }
                    case "SystemNavigator.pop": {
                        v = 10;
                        break;
                    }
                    case "SystemNavigator.setFrameworkHandlesBack": {
                        v = 9;
                        break;
                    }
                    case "SystemSound.play": {
                        v = 0;
                        break;
                    }
                    default: {
                        v = -1;
                    }
                }
                object0 = m0.b;
                switch(v) {
                    case 0: {
                        try {
                            int v1 = X.c(((String)object0));
                            Z1.e e0 = (Z1.e)((e)a0.k).j;
                            if(v1 == 1) {
                                ((S0.d)e0.b).getWindow().getDecorView().playSoundEffect(0);
                            }
                            else {
                                e0.getClass();
                            }
                            ((F0.l)o0).b(null);
                        }
                        catch(NoSuchFieldException noSuchFieldException0) {
                            ((F0.l)o0).a("error", noSuchFieldException0.getMessage(), null);
                        }
                        return;
                    }
                    case 1: {
                        try {
                            int v2 = X.b(((String)object0));
                            ((e)a0.k).J(v2);
                            ((F0.l)o0).b(null);
                        }
                        catch(NoSuchFieldException noSuchFieldException1) {
                            ((F0.l)o0).a("error", noSuchFieldException1.getMessage(), null);
                        }
                        return;
                    }
                    case 2: {
                        break;
                    }
                    case 3: {
                        goto label_64;
                    }
                    case 4: {
                        goto label_79;
                    }
                    case 5: {
                        goto label_86;
                    }
                    case 6: {
                        goto label_109;
                    }
                    case 7: {
                        goto label_114;
                    }
                    case 8: {
                        goto label_117;
                    }
                    case 9: {
                        goto label_124;
                    }
                    case 10: {
                        goto label_130;
                    }
                    case 11: {
                        goto label_133;
                    }
                    case 12: {
                        goto label_147;
                    }
                    case 13: {
                        goto label_151;
                    }
                    case 14: {
                        goto label_160;
                    }
                    default: {
                        ((F0.l)o0).c();
                        return;
                    }
                }
            }
            catch(JSONException jSONException0) {
                ((F0.l)o0).a("error", "JSON error: " + jSONException0.getMessage(), null);
                return;
            }
            try {
                int v3 = L0.a.e(a0, ((JSONArray)object0));
                ((S0.d)((Z1.e)((e)a0.k).j).b).setRequestedOrientation(v3);
                ((F0.l)o0).b(null);
            }
            catch(JSONException | NoSuchFieldException jSONException1) {
                try {
                    ((F0.l)o0).a("error", jSONException1.getMessage(), null);
                }
                catch(JSONException jSONException0) {
                    ((F0.l)o0).a("error", "JSON error: " + jSONException0.getMessage(), null);
                }
            }
            return;
            try {
            label_64:
                int v4 = ((JSONObject)object0).getInt("primaryColor");
                if(v4 != 0) {
                    v4 |= 0xFF000000;
                }
                String s = ((JSONObject)object0).getString("label");
                int v5 = Build.VERSION.SDK_INT;
                S0.d d0 = (S0.d)((Z1.e)((e)a0.k).j).b;
                if(v5 < 28) {
                    d0.setTaskDescription(new ActivityManager.TaskDescription(s, null, v4));
                }
                else {
                    d0.setTaskDescription(i0.n.e(v4, s));
                }
                ((F0.l)o0).b(null);
            }
            catch(JSONException jSONException2) {
                try {
                    ((F0.l)o0).a("error", jSONException2.getMessage(), null);
                }
                catch(JSONException jSONException0) {
                    ((F0.l)o0).a("error", "JSON error: " + jSONException0.getMessage(), null);
                }
            }
            return;
            try {
            label_79:
                ArrayList arrayList0 = L0.a.f(a0, ((JSONArray)object0));
                ((e)a0.k).I(arrayList0);
                ((F0.l)o0).b(null);
            }
            catch(JSONException | NoSuchFieldException jSONException3) {
                try {
                    ((F0.l)o0).a("error", jSONException3.getMessage(), null);
                }
                catch(JSONException jSONException0) {
                    ((F0.l)o0).a("error", "JSON error: " + jSONException0.getMessage(), null);
                }
            }
            return;
            try {
            label_86:
                int v6 = L0.a.g(a0, ((String)object0));
                Z1.e e1 = (Z1.e)((e)a0.k).j;
                e1.getClass();
                if(v6 == 1) {
                    e1.a = 0x706;
                    e1.e();
                }
                else if(v6 == 2) {
                    e1.a = 0xF06;
                    e1.e();
                }
                else if(v6 == 3) {
                    e1.a = 0x1706;
                    e1.e();
                }
                else if(v6 == 4 && Build.VERSION.SDK_INT >= 29) {
                    e1.a = 0x700;
                    e1.e();
                }
                ((F0.l)o0).b(null);
            }
            catch(JSONException | NoSuchFieldException jSONException4) {
                try {
                    ((F0.l)o0).a("error", jSONException4.getMessage(), null);
                    return;
                label_109:
                    Z1.e e2 = (Z1.e)((e)a0.k).j;
                    View view0 = ((S0.d)e2.b).getWindow().getDecorView();
                    view0.setOnSystemUiVisibilityChangeListener(new io.flutter.plugin.platform.c(e2, view0));
                    ((F0.l)o0).b(null);
                    return;
                label_114:
                    ((Z1.e)((e)a0.k).j).e();
                    ((F0.l)o0).b(null);
                }
                catch(JSONException jSONException0) {
                    ((F0.l)o0).a("error", "JSON error: " + jSONException0.getMessage(), null);
                }
            }
            return;
            try {
            label_117:
                G0.i i0 = L0.a.h(a0, ((JSONObject)object0));
                ((Z1.e)((e)a0.k).j).d(i0);
                ((F0.l)o0).b(null);
                return;
            }
            catch(JSONException | NoSuchFieldException jSONException5) {
                try {
                    ((F0.l)o0).a("error", jSONException5.getMessage(), null);
                    return;
                label_124:
                    boolean z1 = ((Boolean)object0).booleanValue();
                    S0.d d1 = (S0.d)((Z1.e)((e)a0.k).j).d;
                    if(d1 != null) {
                        d1.h(z1);
                    }
                    ((F0.l)o0).b(null);
                    return;
                label_130:
                    ((S0.d)((Z1.e)((e)a0.k).j).b).finish();
                    ((F0.l)o0).b(null);
                    return;
                label_133:
                    String s1 = (String)object0;
                    if(s1 == null) {
                        f0 = null;
                    }
                    else {
                        try {
                            f0 = b1.f.a(s1);
                        }
                        catch(NoSuchFieldException unused_ex) {
                            ((F0.l)o0).a("error", "No such clipboard content format: " + s1, null);
                            f0 = null;
                        }
                    }
                    CharSequence charSequence0 = ((e)a0.k).n(f0);
                    if(charSequence0 != null) {
                        JSONObject jSONObject0 = new JSONObject();
                        jSONObject0.put("text", charSequence0);
                        ((F0.l)o0).b(jSONObject0);
                        return;
                    }
                    ((F0.l)o0).b(null);
                    return;
                label_147:
                    String s2 = ((JSONObject)object0).getString("text");
                    ((ClipboardManager)((S0.d)((Z1.e)((e)a0.k).j).b).getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("text label?", s2));
                    ((F0.l)o0).b(null);
                    return;
                label_151:
                    ClipboardManager clipboardManager0 = (ClipboardManager)((S0.d)((Z1.e)((e)a0.k).j).b).getSystemService("clipboard");
                    if(clipboardManager0.hasPrimaryClip()) {
                        ClipDescription clipDescription0 = clipboardManager0.getPrimaryClipDescription();
                        if(clipDescription0 != null) {
                            z = clipDescription0.hasMimeType("text/*");
                        }
                    }
                    JSONObject jSONObject1 = new JSONObject();
                    jSONObject1.put("value", z);
                    ((F0.l)o0).b(jSONObject1);
                    return;
                label_160:
                    Z1.e e3 = (Z1.e)((e)a0.k).j;
                    e3.getClass();
                    Intent intent0 = new Intent();
                    intent0.setAction("android.intent.action.SEND");
                    intent0.setType("text/plain");
                    intent0.putExtra("android.intent.extra.TEXT", ((String)object0));
                    Intent intent1 = Intent.createChooser(intent0, null);
                    ((S0.d)e3.b).startActivity(intent1);
                    ((F0.l)o0).b(null);
                    return;
                }
                catch(JSONException jSONException0) {
                }
            }
            ((F0.l)o0).a("error", "JSON error: " + jSONException0.getMessage(), null);
        }
    }

    private final void v(c1.m m0, c1.o o0) {
        boolean z = false;
        e e0 = (e)this.j;
        if(((e)e0.j) != null) {
            m0.a.getClass();
            Object object0 = m0.b;
            switch(m0.a) {
                case "clearFocus": {
                    int v = (int)(((Integer)object0));
                    try {
                        if(((io.flutter.plugin.platform.h)((e)e0.j).j).g.get(v) != null) {
                            throw new ClassCastException();
                        }
                        Log.e("PlatformViewsController2", "Clearing focus on an unknown view with id: " + v);
                        ((F0.l)o0).b(null);
                        return;
                    }
                    catch(IllegalStateException illegalStateException1) {
                    }
                    ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException1), null);
                    return;
                }
                case "create": {
                    Map map0 = (Map)object0;
                    if(map0.containsKey("params")) {
                        ByteBuffer.wrap(((byte[])map0.get("params")));
                    }
                    try {
                        ((Integer)map0.get("id")).getClass();
                        String s = (String)map0.get("viewType");
                        ((Integer)map0.get("direction")).getClass();
                        if(((io.flutter.plugin.platform.h)((e)e0.j).j).a.a.get(s) == null) {
                            throw new IllegalStateException("Trying to create a platform view of unregistered type: " + s);
                        }
                        throw new ClassCastException();
                    }
                    catch(IllegalStateException illegalStateException0) {
                        ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException0), null);
                        return;
                    }
                }
                case "dispose": {
                    int v3 = (int)(((Integer)((Map)object0).get("id")));
                    try {
                        ((e)e0.j).l(v3);
                        ((F0.l)o0).b(null);
                    }
                    catch(IllegalStateException illegalStateException4) {
                        ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException4), null);
                    }
                    return;
                }
                case "isSurfaceControlEnabled": {
                    FlutterJNI flutterJNI0 = ((io.flutter.plugin.platform.h)((e)e0.j).j).d;
                    if(flutterJNI0 != null) {
                        z = flutterJNI0.IsSurfaceControlEnabled();
                    }
                    ((F0.l)o0).b(Boolean.valueOf(z));
                    return;
                }
                case "setDirection": {
                    int v2 = (int)(((Integer)((Map)object0).get("id")));
                    ((Integer)((Map)object0).get("direction")).getClass();
                    try {
                        if(((io.flutter.plugin.platform.h)((e)e0.j).j).g.get(v2) != null) {
                            throw new ClassCastException();
                        }
                        Log.e("PlatformViewsController2", "Setting direction to an unknown view with id: " + v2);
                        ((F0.l)o0).b(null);
                        return;
                    }
                    catch(IllegalStateException illegalStateException3) {
                    }
                    ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException3), null);
                    return;
                }
                case "touch": {
                    int v1 = (int)(((Integer)((List)object0).get(0)));
                    Number number0 = (Number)((List)object0).get(1);
                    Number number1 = (Number)((List)object0).get(2);
                    ((Integer)((List)object0).get(3)).getClass();
                    ((Integer)((List)object0).get(4)).getClass();
                    ((List)object0).get(5);
                    ((List)object0).get(6);
                    ((Integer)((List)object0).get(7)).getClass();
                    ((Integer)((List)object0).get(8)).getClass();
                    ((Double)((List)object0).get(9)).getClass();
                    ((Double)((List)object0).get(10)).getClass();
                    ((Integer)((List)object0).get(11)).getClass();
                    ((Integer)((List)object0).get(12)).getClass();
                    ((Integer)((List)object0).get(13)).getClass();
                    ((Integer)((List)object0).get(14)).getClass();
                    ((Number)((List)object0).get(15)).longValue();
                    try {
                        e e1 = (e)e0.j;
                        e1.getClass();
                        io.flutter.plugin.platform.h h0 = (io.flutter.plugin.platform.h)e1.j;
                        h0.b.getResources().getDisplayMetrics();
                        if(h0.g.get(v1) != null) {
                            throw new ClassCastException();
                        }
                        Log.e("PlatformViewsController2", "Sending touch to an unknown view with id: " + v1);
                        ((F0.l)o0).b(null);
                        return;
                    }
                    catch(IllegalStateException illegalStateException2) {
                    }
                    ((F0.l)o0).a("error", Log.getStackTraceString(illegalStateException2), null);
                    return;
                }
                default: {
                    ((F0.l)o0).c();
                    return;
                }
            }
        }
        return;
    }

    public void w(b1.j j0) {
        long v1;
        LongSparseArray longSparseArray0;
        PriorityQueue priorityQueue0;
        io.flutter.plugin.platform.i i0 = (io.flutter.plugin.platform.i)this.j;
        float f = i0.b.getResources().getDisplayMetrics().density;
        int v = j0.a;
        if(i0.c(v)) {
            o o0 = (o)i0.h.get(v);
            S0.E e0 = new S0.E(j0.p);
            while(true) {
                priorityQueue0 = (PriorityQueue)i0.s.k;
                longSparseArray0 = (LongSparseArray)i0.s.j;
                v1 = e0.a;
                if(priorityQueue0.isEmpty() || ((long)(((Long)priorityQueue0.peek()))) >= v1) {
                    break;
                }
                longSparseArray0.remove(((long)(((Long)priorityQueue0.poll()))));
            }
            if(!priorityQueue0.isEmpty() && ((long)(((Long)priorityQueue0.peek()))) == v1) {
                priorityQueue0.poll();
            }
            MotionEvent motionEvent0 = (MotionEvent)longSparseArray0.get(v1);
            longSparseArray0.remove(v1);
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: ((List)j0.g)) {
                MotionEvent.PointerCoords motionEvent$PointerCoords0 = new MotionEvent.PointerCoords();
                motionEvent$PointerCoords0.orientation = (float)(((double)(((Double)((List)object0).get(0)))));
                motionEvent$PointerCoords0.pressure = (float)(((double)(((Double)((List)object0).get(1)))));
                motionEvent$PointerCoords0.size = (float)(((double)(((Double)((List)object0).get(2)))));
                motionEvent$PointerCoords0.toolMajor = (float)(((double)(((Double)((List)object0).get(3)))) * ((double)f));
                motionEvent$PointerCoords0.toolMinor = (float)(((double)(((Double)((List)object0).get(4)))) * ((double)f));
                motionEvent$PointerCoords0.touchMajor = (float)(((double)(((Double)((List)object0).get(5)))) * ((double)f));
                motionEvent$PointerCoords0.touchMinor = (float)(((double)(((Double)((List)object0).get(6)))) * ((double)f));
                motionEvent$PointerCoords0.x = (float)(((double)(((Double)((List)object0).get(7)))) * ((double)f));
                motionEvent$PointerCoords0.y = (float)(((double)(((Double)((List)object0).get(8)))) * ((double)f));
                arrayList0.add(motionEvent$PointerCoords0);
            }
            int v2 = j0.e;
            Object[] arr_object = arrayList0.toArray(new MotionEvent.PointerCoords[v2]);
            ArrayList arrayList1 = new ArrayList();
            for(Object object1: ((List)j0.f)) {
                MotionEvent.PointerProperties motionEvent$PointerProperties0 = new MotionEvent.PointerProperties();
                motionEvent$PointerProperties0.id = (int)(((Integer)((List)object1).get(0)));
                motionEvent$PointerProperties0.toolType = (int)(((Integer)((List)object1).get(1)));
                arrayList1.add(motionEvent$PointerProperties0);
            }
            Object[] arr_object1 = arrayList1.toArray(new MotionEvent.PointerProperties[v2]);
            MotionEvent.obtain(j0.b.longValue(), j0.c.longValue(), j0.d, j0.e, ((MotionEvent.PointerProperties[])arr_object1), ((MotionEvent.PointerCoords[])arr_object), j0.h, j0.i, j0.j, j0.k, j0.l, j0.m, j0.n, j0.o);
            o0.getClass();
            return;
        }
        if(i0.j.get(v) != null) {
            throw new ClassCastException();
        }
        Log.e("PlatformViewsController", "Sending touch to an unknown view with id: " + v);
    }

    @Override  // N1.l
    public Object x(M m0, Object object0) {
        this.L(m0, ((StringBuilder)object0), "setter");
        return m.a;
    }

    @Override  // N1.l
    public Object y(C c0, Object object0) {
        ((g)this.j).P(c0, ((StringBuilder)object0), true);
        return m.a;
    }

    @Override  // N1.l
    public Object z(Q1.w w0, Object object0) {
        i.e(w0, "descriptor");
        ((StringBuilder)object0).append(w0.getName());
        return m.a;
    }
}

