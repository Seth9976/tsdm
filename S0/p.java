package S0;

import C.b;
import G.J;
import I1.u;
import O2.K;
import O2.Q;
import O2.w;
import T0.c;
import T2.o;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings.System;
import android.text.Selection;
import android.text.format.DateFormat;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityNodeProvider;
import android.view.autofill.AutofillId;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.textservice.SpellCheckerInfo;
import android.view.textservice.SpellCheckerSession;
import android.view.textservice.TextServicesManager;
import android.widget.FrameLayout;
import e1.a;
import i0.g;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.embedding.engine.renderer.i;
import io.flutter.plugin.editing.f;
import io.flutter.view.k;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

public final class p extends FrameLayout implements z, a {
    public final i A;
    public final B2.a B;
    public final n C;
    public final e D;
    public m E;
    public r F;
    public final j i;
    public final l j;
    public h k;
    public View l;
    public View m;
    public final HashSet n;
    public boolean o;
    public c p;
    public final HashSet q;
    public L0.a r;
    public io.flutter.plugin.editing.j s;
    public f t;
    public d1.a u;
    public u v;
    public S0.a w;
    public k x;
    public TextServicesManager y;
    public B2.a z;

    public p(d d0, j j0) {
        super(d0, null);
        this.n = new HashSet();
        this.q = new HashSet();
        this.A = new i();
        this.B = new B2.a(this, 15);
        this.C = new n(this, new Handler(Looper.getMainLooper()), 0);
        this.D = new e(this, 2);
        this.F = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.i = j0;
        this.l = j0;
        this.b();
    }

    public p(d d0, l l0) {
        super(d0, null);
        this.n = new HashSet();
        this.q = new HashSet();
        this.A = new i();
        this.B = new B2.a(this, 15);
        this.C = new n(this, new Handler(Looper.getMainLooper()), 0);
        this.D = new e(this, 2);
        this.F = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.j = l0;
        this.l = l0;
        this.b();
    }

    public final void a() {
        SparseArray sparseArray2;
        if(!this.c()) {
            return;
        }
        Iterator iterator0 = this.q.iterator();
        if(!iterator0.hasNext()) {
            this.getContext().getContentResolver().unregisterContentObserver(this.C);
            io.flutter.plugin.platform.i i0 = this.p.r;
            for(int v = 0; true; ++v) {
                SparseArray sparseArray0 = i0.m;
                if(v >= sparseArray0.size()) {
                    break;
                }
                io.flutter.plugin.platform.e e0 = (io.flutter.plugin.platform.e)sparseArray0.valueAt(v);
                i0.c.removeView(e0);
            }
            for(int v1 = 0; true; ++v1) {
                SparseArray sparseArray1 = i0.k;
                if(v1 >= sparseArray1.size()) {
                    break;
                }
                if(sparseArray1.valueAt(v1) != null) {
                    throw new ClassCastException();
                }
                i0.c.removeView(null);
            }
            i0.e();
            if(i0.c == null) {
                Log.e("PlatformViewsController", "removeOverlaySurfaces called while flutter view is null");
            }
            else {
                for(int v2 = 0; true; ++v2) {
                    sparseArray2 = i0.l;
                    if(v2 >= sparseArray2.size()) {
                        break;
                    }
                    i0.c.removeView(((View)sparseArray2.valueAt(v2)));
                }
                sparseArray2.clear();
            }
            i0.c = null;
            i0.o = false;
            SparseArray sparseArray3 = i0.j;
            if(sparseArray3.size() <= 0) {
                io.flutter.plugin.platform.h h0 = this.p.s;
                for(int v3 = 0; true; ++v3) {
                    SparseArray sparseArray4 = h0.h;
                    if(v3 >= sparseArray4.size()) {
                        break;
                    }
                    if(sparseArray4.valueAt(v3) != null) {
                        throw new ClassCastException();
                    }
                    h0.c.removeView(null);
                }
                Surface surface0 = h0.k;
                if(surface0 != null) {
                    surface0.release();
                    h0.k = null;
                    h0.l = null;
                }
                h0.c = null;
                SparseArray sparseArray5 = h0.g;
                if(sparseArray5.size() <= 0) {
                    this.p.r.a();
                    this.p.s.a();
                    k k0 = this.x;
                    k0.t = true;
                    k0.e.a();
                    k0.r = null;
                    k0.c.removeAccessibilityStateChangeListener(k0.v);
                    k0.c.removeTouchExplorationStateChangeListener(k0.w);
                    k0.f.unregisterContentObserver(k0.x);
                    k0.b.l = null;
                    ((FlutterJNI)k0.b.k).setAccessibilityDelegate(null);
                    this.x = null;
                    this.s.b.restartInput(this);
                    this.s.b();
                    int v4 = ((HashSet)this.v.k).size();
                    if(v4 > 0) {
                        Log.w("KeyboardManager", "A KeyboardManager was destroyed with " + v4 + " unhandled redispatch event(s).");
                    }
                    f f0 = this.t;
                    if(f0 != null) {
                        f0.a.j = null;
                        SpellCheckerSession spellCheckerSession0 = f0.c;
                        if(spellCheckerSession0 != null) {
                            spellCheckerSession0.close();
                        }
                    }
                    L0.a a0 = this.r;
                    if(a0 != null) {
                        ((b1.e)a0.k).j = null;
                    }
                    io.flutter.embedding.engine.renderer.j j0 = this.p.b;
                    this.o = false;
                    j0.a.removeIsDisplayingFlutterUiListener(this.D);
                    j0.b();
                    j0.a.setSemanticsEnabled(false);
                    View view0 = this.m;
                    if(view0 != null && this.l == this.k) {
                        this.l = view0;
                    }
                    ((io.flutter.embedding.engine.renderer.l)this.l).c();
                    h h1 = this.k;
                    if(h1 != null) {
                        h1.i.close();
                        this.removeView(this.k);
                        this.k = null;
                    }
                    this.m = null;
                    this.p = null;
                    return;
                }
                sparseArray5.valueAt(0).getClass();
                throw new ClassCastException();
            }
            sparseArray3.valueAt(0).getClass();
            throw new ClassCastException();
        }
        Object object0 = iterator0.next();
        object0.getClass();
        throw new ClassCastException();
    }

    @Override  // android.view.View
    public final void autofill(SparseArray sparseArray0) {
        io.flutter.plugin.editing.j j0 = this.s;
        if(Build.VERSION.SDK_INT < 26) {
            j0.getClass();
            return;
        }
        b1.n n0 = j0.f;
        if(n0 != null && j0.g != null) {
            A2.m m0 = n0.j;
            if(m0 != null) {
                HashMap hashMap0 = new HashMap();
                for(int v = 0; v < sparseArray0.size(); ++v) {
                    int v1 = sparseArray0.keyAt(v);
                    b1.n n1 = (b1.n)j0.g.get(v1);
                    if(n1 != null) {
                        A2.m m1 = n1.j;
                        if(m1 != null) {
                            String s = com.dexterous.flutterlocalnotifications.a.i(sparseArray0.valueAt(v)).getTextValue().toString();
                            b1.p p0 = new b1.p(s, s.length(), s.length(), -1, -1);
                            String s1 = (String)m1.j;
                            if(s1.equals(((String)m0.j))) {
                                j0.h.f(p0);
                            }
                            else {
                                hashMap0.put(s1, p0);
                            }
                        }
                    }
                }
                int v2 = j0.e.c;
                L0.a a0 = j0.d;
                a0.getClass();
                HashMap hashMap1 = new HashMap();
                for(Object object0: hashMap0.entrySet()) {
                    b1.p p1 = (b1.p)((Map.Entry)object0).getValue();
                    hashMap1.put(((String)((Map.Entry)object0).getKey()), L0.a.l(p1.a, p1.b, p1.c, -1, -1));
                }
                List list0 = Arrays.asList(new Serializable[]{v2, hashMap1});
                ((c1.p)a0.j).a("TextInputClient.updateEditingStateWithTag", list0, null);
            }
        }
    }

    public final void b() {
        j j0 = this.i;
        if(j0 == null) {
            l l0 = this.j;
            if(l0 == null) {
                this.addView(this.k);
            }
            else {
                this.addView(l0);
            }
        }
        else {
            this.addView(j0);
        }
        this.setFocusable(true);
        this.setFocusableInTouchMode(true);
        if(Build.VERSION.SDK_INT >= 26) {
            E.e.n(this);
        }
    }

    public final boolean c() {
        c c0 = this.p;
        if(c0 != null) {
            io.flutter.embedding.engine.renderer.j j0 = ((io.flutter.embedding.engine.renderer.l)this.l).getAttachedRenderer();
            return c0.b == j0;
        }
        return false;
    }

    @Override  // android.view.View
    public final boolean checkInputConnectionProxy(View view0) {
        c c0 = this.p;
        if(c0 != null) {
            io.flutter.plugin.platform.i i0 = c0.r;
            if(view0 == null) {
                i0.getClass();
                return false;
            }
            HashMap hashMap0 = i0.i;
            if(!hashMap0.containsKey(view0.getContext())) {
                return false;
            }
            View view1 = (View)hashMap0.get(view0.getContext());
            return view1 == view0 ? true : view1.checkInputConnectionProxy(view0);
        }
        return super.checkInputConnectionProxy(view0);
    }

    public final void d() {
        String s;
        boolean z2;
        boolean z = true;
        int v = (this.getResources().getConfiguration().uiMode & 0x30) == 0x20 ? 2 : 1;
        TextServicesManager textServicesManager0 = this.y;
        if(textServicesManager0 == null) {
            z2 = false;
        }
        else if(Build.VERSION.SDK_INT >= 0x1F) {
            boolean z1 = false;
            for(Object object0: textServicesManager0.getEnabledSpellCheckerInfos()) {
                if(((SpellCheckerInfo)object0).getPackageName().equals("com.google.android.inputmethod.latin")) {
                    z1 = true;
                    break;
                }
            }
            z2 = !this.y.isSpellCheckerEnabled() || !z1 ? false : true;
        }
        else {
            z2 = true;
        }
        A2.m m0 = this.p.n.a;
        HashMap hashMap0 = new HashMap();
        hashMap0.put("textScaleFactor", this.getResources().getConfiguration().fontScale);
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        hashMap0.put("nativeSpellCheckServiceDefined", Boolean.valueOf(z2));
        hashMap0.put("brieflyShowPassword", Boolean.valueOf(Settings.System.getInt(this.getContext().getContentResolver(), "show_password", 1) == 1));
        hashMap0.put("alwaysUse24HourFormat", Boolean.valueOf(DateFormat.is24HourFormat(this.getContext())));
        switch(v) {
            case 1: {
                s = "light";
                break;
            }
            case 2: {
                s = "dark";
                break;
            }
            default: {
                throw null;
            }
        }
        hashMap0.put("platformBrightness", s);
        hashMap0.get("textScaleFactor");
        hashMap0.get("alwaysUse24HourFormat");
        hashMap0.get("platformBrightness");
        if(Build.VERSION.SDK_INT < 34) {
            z = false;
        }
        L0.a a0 = null;
        if(z && displayMetrics0 != null) {
            b1.l l0 = new b1.l(displayMetrics0);
            u u0 = b1.m.b;
            ((ConcurrentLinkedQueue)u0.j).add(l0);
            b1.l l1 = (b1.l)u0.l;
            u0.l = l0;
            if(l1 != null) {
                a0 = new L0.a(u0, l1, 22, false);
            }
            hashMap0.put("configurationId", l0.a);
            m0.g(hashMap0, a0);
            return;
        }
        m0.g(hashMap0, null);
    }

    @Override  // android.view.ViewGroup
    public final boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        if(keyEvent0.getAction() == 0 && keyEvent0.getRepeatCount() == 0) {
            this.getKeyDispatcherState().startTracking(keyEvent0, this);
            return this.c() && this.v.F(keyEvent0) || super.dispatchKeyEvent(keyEvent0);
        }
        if(keyEvent0.getAction() == 1) {
            this.getKeyDispatcherState().handleUpEvent(keyEvent0);
        }
        return this.c() && this.v.F(keyEvent0) || super.dispatchKeyEvent(keyEvent0);
    }

    public final void e() {
        if(!this.c()) {
            Log.w("FlutterView", "Tried to send viewport metrics from Android to Flutter but this FlutterView was not attached to a FlutterEngine.");
            return;
        }
        DisplayMetrics displayMetrics0 = this.getResources().getDisplayMetrics();
        i i0 = this.A;
        i0.a = displayMetrics0.density;
        i0.p = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
        io.flutter.embedding.engine.renderer.j j0 = this.p.b;
        j0.getClass();
        if(i0.b > 0 && i0.c > 0 && i0.a > 0.0f) {
            ArrayList arrayList0 = i0.q;
            arrayList0.size();
            ArrayList arrayList1 = i0.r;
            arrayList1.size();
            int v = arrayList1.size() + arrayList0.size();
            int[] arr_v = new int[v * 4];
            int[] arr_v1 = new int[v];
            int[] arr_v2 = new int[v];
            for(int v2 = 0; v2 < arrayList0.size(); ++v2) {
                io.flutter.embedding.engine.renderer.c c0 = (io.flutter.embedding.engine.renderer.c)arrayList0.get(v2);
                arr_v[v2 * 4] = c0.a.left;
                arr_v[v2 * 4 + 1] = c0.a.top;
                arr_v[v2 * 4 + 2] = c0.a.right;
                arr_v[v2 * 4 + 3] = c0.a.bottom;
                arr_v1[v2] = P.i.b(c0.b);
                arr_v2[v2] = P.i.b(c0.c);
            }
            int v3 = arrayList0.size();
            for(int v1 = 0; v1 < arrayList1.size(); ++v1) {
                io.flutter.embedding.engine.renderer.c c1 = (io.flutter.embedding.engine.renderer.c)arrayList1.get(v1);
                int v4 = v1 * 4 + v3 * 4;
                arr_v[v4] = c1.a.left;
                arr_v[v4 + 1] = c1.a.top;
                arr_v[v4 + 2] = c1.a.right;
                arr_v[v4 + 3] = c1.a.bottom;
                arr_v1[arrayList0.size() + v1] = P.i.b(c1.b);
                arr_v2[arrayList0.size() + v1] = P.i.b(c1.c);
            }
            j0.a.setViewportMetrics(i0.a, i0.b, i0.c, i0.d, i0.e, i0.f, i0.g, i0.h, i0.i, i0.j, i0.k, i0.l, i0.m, i0.n, i0.o, i0.p, arr_v, arr_v1, arr_v2);
        }
    }

    @Override  // android.view.View
    public AccessibilityNodeProvider getAccessibilityNodeProvider() {
        return this.x != null && this.x.c.isEnabled() ? this.x : null;
    }

    public c getAttachedFlutterEngine() {
        return this.p;
    }

    public c1.f getBinaryMessenger() {
        return this.p.c;
    }

    public h getCurrentImageSurface() {
        return this.k;
    }

    public i getViewportMetrics() {
        return this.A;
    }

    @Override  // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets0) {
        int v4;
        int v2;
        WindowInsets windowInsets1 = super.onApplyWindowInsets(windowInsets0);
        int v = Build.VERSION.SDK_INT;
        i i0 = this.A;
        if(v == 29) {
            Insets insets0 = windowInsets0.getSystemGestureInsets();
            i0.l = insets0.top;
            i0.m = insets0.right;
            i0.n = insets0.bottom;
            i0.o = insets0.left;
        }
        boolean z = (this.getWindowSystemUiVisibility() & 4) == 0;
        boolean z1 = (this.getWindowSystemUiVisibility() & 2) == 0;
        if(v >= 30) {
            Insets insets1 = windowInsets0.getInsets(J.B());
            i0.d = insets1.top;
            i0.e = insets1.right;
            i0.f = insets1.bottom;
            i0.g = insets1.left;
            Insets insets2 = windowInsets0.getInsets(J.v());
            i0.h = insets2.top;
            i0.i = insets2.right;
            i0.j = insets2.bottom;
            i0.k = insets2.left;
            Insets insets3 = windowInsets0.getInsets(J.x());
            i0.l = insets3.top;
            i0.m = insets3.right;
            i0.n = insets3.bottom;
            i0.o = insets3.left;
            DisplayCutout displayCutout0 = windowInsets0.getDisplayCutout();
            if(displayCutout0 != null) {
                Insets insets4 = displayCutout0.getWaterfallInsets();
                i0.d = Math.max(Math.max(i0.d, insets4.top), displayCutout0.getSafeInsetTop());
                i0.e = Math.max(Math.max(i0.e, insets4.right), displayCutout0.getSafeInsetRight());
                i0.f = Math.max(Math.max(i0.f, insets4.bottom), displayCutout0.getSafeInsetBottom());
                i0.g = Math.max(Math.max(i0.g, insets4.left), displayCutout0.getSafeInsetLeft());
            }
        }
        else {
            if(z1) {
                v2 = 1;
            }
            else {
                Context context0 = this.getContext();
                if(context0.getResources().getConfiguration().orientation == 2) {
                    int v1 = ((DisplayManager)context0.getSystemService("display")).getDisplay(0).getRotation();
                    switch(v1) {
                        case 1: {
                            v2 = 3;
                            break;
                        }
                        case 3: {
                            v2 = v >= 23 ? 2 : 3;
                            break;
                        }
                        default: {
                            v2 = v1 != 0 && v1 != 2 ? 1 : 4;
                        }
                    }
                }
                else {
                    v2 = 1;
                }
            }
            i0.d = z ? windowInsets0.getSystemWindowInsetTop() : 0;
            i0.e = v2 == 3 || v2 == 4 ? 0 : windowInsets0.getSystemWindowInsetRight();
            if(z1) {
                int v3 = this.getRootView().getHeight();
                v4 = (((double)windowInsets0.getSystemWindowInsetBottom()) < ((double)v3) * 0.18 ? 0 : windowInsets0.getSystemWindowInsetBottom()) == 0 ? windowInsets0.getSystemWindowInsetBottom() : 0;
            }
            else {
                v4 = 0;
            }
            i0.f = v4;
            i0.g = v2 == 2 || v2 == 4 ? 0 : windowInsets0.getSystemWindowInsetLeft();
            i0.h = 0;
            i0.i = 0;
            int v5 = this.getRootView().getHeight();
            i0.j = ((double)windowInsets0.getSystemWindowInsetBottom()) < ((double)v5) * 0.18 ? 0 : windowInsets0.getSystemWindowInsetBottom();
            i0.k = 0;
        }
        ArrayList arrayList0 = new ArrayList();
        if(v >= 28) {
            DisplayCutout displayCutout1 = windowInsets0.getDisplayCutout();
            if(displayCutout1 != null) {
                for(Object object0: displayCutout1.getBoundingRects()) {
                    ((Rect)object0).toString();
                    arrayList0.add(new io.flutter.embedding.engine.renderer.c(((Rect)object0), 4, 1));
                }
            }
        }
        i0.r.clear();
        i0.r.addAll(arrayList0);
        if(Build.VERSION.SDK_INT >= 35) {
            r r0 = this.F;
            Context context1 = this.getContext();
            r0.getClass();
            Activity activity0 = b.a.s(context1);
            WindowInsets windowInsets2 = null;
            if(activity0 != null) {
                Window window0 = activity0.getWindow();
                if(window0 != null) {
                    windowInsets2 = window0.getDecorView().getRootWindowInsets();
                }
            }
            List list0 = windowInsets2 == null ? Collections.EMPTY_LIST : windowInsets2.getBoundingRects(J.t());
            int v6 = i0.d;
            for(Object object1: list0) {
                v6 = Math.max(v6, ((Rect)object1).bottom);
            }
            i0.d = v6;
        }
        this.e();
        return windowInsets1;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        B2.a a0;
        super.onAttachedToWindow();
        try {
            Context context0 = this.getContext();
            i0.h.g.getClass();
            a0 = null;
            a0 = new B2.a(new e2.c(g.a(context0)), 16);
        }
        catch(NoClassDefFoundError unused_ex) {
        }
        this.z = a0;
        Activity activity0 = b.a.s(this.getContext());
        B2.a a1 = this.z;
        if(a1 != null && activity0 != null) {
            this.E = new m(this, 0);
            Context context1 = this.getContext();
            Executor executor0 = Build.VERSION.SDK_INT >= 28 ? A.c.d(context1) : new b(new Handler(context1.getMainLooper()), 0);
            m m0 = this.E;
            e2.c c0 = (e2.c)a1.j;
            z1.i.e(executor0, "executor");
            z1.i.e(m0, "consumer");
            i0.b b0 = (i0.b)c0.j;
            b0.getClass();
            i0.i i0 = new i0.i(b0, activity0, null);
            q1.j j0 = q1.j.i;
            R2.d d0 = new R2.c(i0, j0, -2, 1);
            P2.c c1 = o.a;
            if(c1.e(O2.u.j) != null) {
                throw new IllegalArgumentException(("Flow context cannot contain job in it. Had " + c1).toString());
            }
            if(!c1.equals(j0)) {
                d0 = S2.l.a(((S2.j)d0), c1, 0, 0, 6);
            }
            e2.c c2 = (e2.c)c0.k;
            c2.getClass();
            z1.i.e(d0, "flow");
            ReentrantLock reentrantLock0 = (ReentrantLock)c2.j;
            reentrantLock0.lock();
            LinkedHashMap linkedHashMap0 = (LinkedHashMap)c2.k;
            try {
                if(linkedHashMap0.get(m0) == null) {
                    linkedHashMap0.put(m0, w.g(w.a(new K(executor0)), new g0.a(d0, m0, null)));
                }
            }
            finally {
                reentrantLock0.unlock();
            }
        }
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        if(this.p != null) {
            this.u.b(configuration0);
            this.d();
            b.a.d(this.getContext(), this.p);
        }
    }

    @Override  // android.view.View
    public final InputConnection onCreateInputConnection(EditorInfo editorInfo0) {
        int v2;
        if(!this.c()) {
            return super.onCreateInputConnection(editorInfo0);
        }
        int v = 4;
        io.flutter.plugin.editing.j j0 = this.s;
        u u0 = this.v;
        G.h h0 = j0.e;
        int v1 = h0.b;
        if(v1 == 1) {
            j0.j = null;
            return null;
        }
        switch(v1) {
            case 3: {
                if(j0.p) {
                    return j0.j;
                }
                j0.k.d(h0.c);
                throw null;
            }
            case 4: {
                return null;
            }
            default: {
                b1.n n0 = j0.f;
                b1.o o0 = n0.g;
                switch(o0.a) {
                    case 2: {
                        break;
                    }
                    case 3: {
                        v2 = 97;
                        goto label_35;
                    }
                    case 4: {
                        v2 = 0x71;
                        goto label_35;
                    }
                    case 5: {
                        v = o0.b ? 0x1002 : 2;
                        if(o0.c) {
                            v |= 0x2000;
                        }
                        break;
                    }
                    case 6: {
                        v = 3;
                        break;
                    }
                    case 7: {
                        v2 = 0x20001;
                        goto label_35;
                    }
                    case 10: {
                        v2 = 0x91;
                        goto label_35;
                    }
                    case 11: {
                        v = 0;
                        break;
                    }
                    case 9: 
                    case 12: {
                        v2 = 17;
                        goto label_35;
                    }
                    case 8: 
                    case 13: {
                        v2 = 33;
                    label_35:
                        if(n0.a) {
                            v2 |= 0x80080;
                        }
                        else {
                            if(n0.b) {
                                v2 |= 0x8000;
                            }
                            if(!n0.c) {
                                v2 |= 0x80090;
                            }
                        }
                        v = v2;
                        int v3 = n0.f;
                        if(v3 == 1) {
                            v |= 0x1000;
                        }
                        else {
                            switch(v3) {
                                case 2: {
                                    v |= 0x2000;
                                    break;
                                }
                                case 3: {
                                    v |= 0x4000;
                                }
                            }
                        }
                        break;
                    }
                    default: {
                        v2 = 1;
                        goto label_35;
                    }
                }
                editorInfo0.inputType = v;
                editorInfo0.imeOptions = 0x2000000;
                int v4 = Build.VERSION.SDK_INT;
                if(v4 >= 26 && !n0.d) {
                    editorInfo0.imeOptions = 0x3000000;
                }
                int v5 = (int)n0.h;
                b1.n n1 = j0.f;
                String s = n1.i;
                if(s != null) {
                    editorInfo0.actionLabel = s;
                    editorInfo0.actionId = v5;
                }
                editorInfo0.imeOptions |= v5;
                String[] arr_s = n1.k;
                if(arr_s != null) {
                    if(v4 >= 25) {
                        editorInfo0.contentMimeTypes = arr_s;
                    }
                    else {
                        if(editorInfo0.extras == null) {
                            editorInfo0.extras = new Bundle();
                        }
                        editorInfo0.extras.putStringArray("androidx.core.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", arr_s);
                        editorInfo0.extras.putStringArray("android.support.v13.view.inputmethod.EditorInfoCompat.CONTENT_MIME_TYPES", arr_s);
                    }
                }
                if(v4 >= 34) {
                    if(C.a.c()) {
                        I.b.b(editorInfo0);
                    }
                    if(editorInfo0.extras == null) {
                        editorInfo0.extras = new Bundle();
                    }
                    editorInfo0.extras.putBoolean("androidx.core.view.inputmethod.EditorInfoCompat.STYLUS_HANDWRITING_ENABLED", true);
                }
                io.flutter.plugin.editing.b b0 = new io.flutter.plugin.editing.b(this, j0.e.c, j0.d, u0, j0.h, editorInfo0);
                io.flutter.plugin.editing.e e0 = j0.h;
                e0.getClass();
                editorInfo0.initialSelStart = Selection.getSelectionStart(e0);
                io.flutter.plugin.editing.e e1 = j0.h;
                e1.getClass();
                editorInfo0.initialSelEnd = Selection.getSelectionEnd(e1);
                j0.j = b0;
                return b0;
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        B2.a a0 = this.z;
        if(a0 != null) {
            m m0 = this.E;
            if(m0 != null) {
                e2.c c0 = (e2.c)((e2.c)a0.j).k;
                c0.getClass();
                ReentrantLock reentrantLock0 = (ReentrantLock)c0.j;
                reentrantLock0.lock();
                LinkedHashMap linkedHashMap0 = (LinkedHashMap)c0.k;
                try {
                    Q q0 = (Q)linkedHashMap0.get(m0);
                    if(q0 != null) {
                        q0.a(null);
                    }
                    Q q1 = (Q)linkedHashMap0.remove(m0);
                }
                finally {
                    reentrantLock0.unlock();
                }
            }
        }
        this.E = null;
        this.z = null;
        super.onDetachedFromWindow();
    }

    @Override  // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent0) {
        boolean z1;
        if(this.c()) {
            S0.a a0 = this.w;
            Context context0 = this.getContext();
            a0.getClass();
            boolean z = motionEvent0.isFromSource(2);
            switch(motionEvent0.getActionMasked()) {
                case 7: 
                case 8: {
                    z1 = true;
                    break;
                }
                default: {
                    z1 = false;
                }
            }
            if(z && z1) {
                int v = S0.a.b(motionEvent0.getActionMasked());
                ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(motionEvent0.getPointerCount() * 0x120);
                byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
                a0.a(motionEvent0, motionEvent0.getActionIndex(), v, 0, S0.a.f, byteBuffer0, context0);
                if(byteBuffer0.position() % 0x120 != 0) {
                    throw new AssertionError("Packet position is not on field boundary.");
                }
                a0.a.a.dispatchPointerDataPacket(byteBuffer0, byteBuffer0.position());
                return true;
            }
        }
        return super.onGenericMotionEvent(motionEvent0);
    }

    @Override  // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent0) {
        return this.c() ? this.x.d(motionEvent0, false) : super.onHoverEvent(motionEvent0);
    }

    @Override  // android.view.View
    public final void onProvideAutofillVirtualStructure(ViewStructure viewStructure0, int v) {
        super.onProvideAutofillVirtualStructure(viewStructure0, v);
        io.flutter.plugin.editing.j j0 = this.s;
        if(Build.VERSION.SDK_INT >= 26) {
            if(j0.g != null) {
                String s = (String)j0.f.j.j;
                AutofillId autofillId0 = viewStructure0.getAutofillId();
                for(int v1 = 0; v1 < j0.g.size(); ++v1) {
                    int v2 = j0.g.keyAt(v1);
                    A2.m m0 = ((b1.n)j0.g.valueAt(v1)).j;
                    if(m0 != null) {
                        viewStructure0.addChildCount(1);
                        ViewStructure viewStructure1 = viewStructure0.newChild(v1);
                        viewStructure1.setAutofillId(autofillId0, v2);
                        String[] arr_s = (String[])m0.k;
                        if(arr_s.length > 0) {
                            viewStructure1.setAutofillHints(arr_s);
                        }
                        viewStructure1.setAutofillType(1);
                        viewStructure1.setVisibility(0);
                        String s1 = (String)m0.m;
                        if(s1 != null) {
                            viewStructure1.setHint(s1);
                        }
                        if(s.hashCode() == v2) {
                            Rect rect0 = j0.m;
                            if(rect0 != null) {
                                viewStructure1.setDimens(rect0.left, rect0.top, 0, 0, rect0.width(), j0.m.height());
                                viewStructure1.setAutofillValue(AutofillValue.forText(j0.h));
                                continue;
                            }
                        }
                        viewStructure1.setDimens(0, 0, 0, 0, 1, 1);
                        viewStructure1.setAutofillValue(AutofillValue.forText(((b1.p)m0.l).a));
                    }
                }
            }
            return;
        }
        j0.getClass();
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        this.A.b = v;
        this.A.c = v1;
        this.e();
    }

    @Override  // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        ByteBuffer byteBuffer1;
        if(!this.c()) {
            return super.onTouchEvent(motionEvent0);
        }
        this.requestUnbufferedDispatch(motionEvent0);
        S0.a a0 = this.w;
        Matrix matrix0 = S0.a.f;
        a0.getClass();
        int v = motionEvent0.getActionMasked();
        int v1 = S0.a.b(motionEvent0.getActionMasked());
        int v2 = 5;
        boolean z = v == 0 || v == 5;
        boolean z1 = !z && (v == 1 || v == 6);
        switch(motionEvent0.getToolType(motionEvent0.getActionIndex())) {
            case 1: {
                v2 = 0;
                break;
            }
            case 2: {
                v2 = 2;
                break;
            }
            case 3: {
                v2 = 1;
                break;
            }
            case 4: {
                v2 = 3;
            }
        }
        int v3 = !z1 || v2 != 0 ? 0 : 1;
        int v4 = motionEvent0.getPointerCount();
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect((v4 + v3) * 0x120);
        byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
        if(z) {
            byteBuffer1 = byteBuffer0;
            a0.a(motionEvent0, motionEvent0.getActionIndex(), v1, 0, matrix0, byteBuffer1, null);
        }
        else {
            byteBuffer1 = byteBuffer0;
            if(z1) {
                for(int v5 = 0; v5 < v4; ++v5) {
                    if(v5 != motionEvent0.getActionIndex() && motionEvent0.getToolType(v5) == 1) {
                        a0.a(motionEvent0, v5, 5, 1, matrix0, byteBuffer1, null);
                    }
                }
                a0.a(motionEvent0, motionEvent0.getActionIndex(), v1, 0, matrix0, byteBuffer1, null);
                if(v3 != 0) {
                    a0.a(motionEvent0, motionEvent0.getActionIndex(), 2, 0, matrix0, byteBuffer1, null);
                }
            }
            else {
                for(int v6 = 0; v6 < v4; ++v6) {
                    a0.a(motionEvent0, v6, v1, 0, matrix0, byteBuffer1, null);
                }
            }
        }
        if(byteBuffer1.position() % 0x120 != 0) {
            throw new AssertionError("Packet position is not on field boundary");
        }
        a0.a.a.dispatchPointerDataPacket(byteBuffer1, byteBuffer1.position());
        return true;
    }

    public void setDelegate(r r0) {
        this.F = r0;
    }

    @Override  // android.view.View
    public void setVisibility(int v) {
        super.setVisibility(v);
        View view0 = this.l;
        if(view0 instanceof j) {
            ((j)view0).setVisibility(v);
        }
    }

    @TargetApi(28)
    public void setWindowInfoListenerDisplayFeatures(i0.j j0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: ((List)j0.a)) {
            ((i0.c)object0).a.a().toString();
            f0.b b0 = ((i0.c)object0).a;
            int v = 2;
            int v1 = (b0.c - b0.a == 0 || b0.d - b0.b == 0 ? i0.b.k : i0.b.l) == i0.b.l ? 3 : 2;
            i0.b b1 = ((i0.c)object0).c;
            if(b1 != i0.b.m) {
                v = b1 == i0.b.n ? 3 : 1;
            }
            arrayList0.add(new io.flutter.embedding.engine.renderer.c(b0.a(), v1, v));
        }
        this.A.q.clear();
        this.A.q.addAll(arrayList0);
        this.e();
    }
}

