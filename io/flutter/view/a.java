package io.flutter.view;

import T0.j;
import T0.k;
import android.app.Activity;
import android.opengl.Matrix;
import android.os.Build.VERSION;
import android.view.View;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import d2.b;
import io.flutter.plugin.platform.f;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map.Entry;

public final class a implements j, k {
    public final Object a;

    public a(Object object0) {
        this.a = object0;
        super();
    }

    public void a(ByteBuffer byteBuffer0, String[] arr_s, ByteBuffer[] arr_byteBuffer) {
        float f4;
        float f3;
        ArrayList arrayList5;
        io.flutter.view.k k1;
        f f0;
        byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
        for(int v = 0; v < arr_byteBuffer.length; ++v) {
            arr_byteBuffer[v].order(ByteOrder.LITTLE_ENDIAN);
        }
        io.flutter.view.k k0 = (io.flutter.view.k)this.a;
        k0.getClass();
        ArrayList arrayList0 = new ArrayList();
        while(true) {
            boolean z = byteBuffer0.hasRemaining();
            f0 = k0.e;
            if(!z) {
                break;
            }
            g g0 = k0.b(byteBuffer0.getInt());
            g0.C = true;
            g0.I = g0.r;
            g0.J = g0.p;
            g0.D = g0.c;
            g0.E = g0.d;
            g0.F = g0.g;
            g0.G = g0.h;
            g0.H = g0.l;
            g0.c = byteBuffer0.getInt();
            g0.d = byteBuffer0.getInt();
            g0.e = byteBuffer0.getInt();
            g0.f = byteBuffer0.getInt();
            g0.g = byteBuffer0.getInt();
            g0.h = byteBuffer0.getInt();
            g0.i = byteBuffer0.getInt();
            g0.j = byteBuffer0.getInt();
            g0.k = byteBuffer0.getInt();
            g0.l = byteBuffer0.getFloat();
            g0.m = byteBuffer0.getFloat();
            g0.n = byteBuffer0.getFloat();
            int v1 = byteBuffer0.getInt();
            g0.o = v1 == -1 ? null : arr_s[v1];
            int v2 = byteBuffer0.getInt();
            g0.p = v2 == -1 ? null : arr_s[v2];
            g0.q = g.g(byteBuffer0, arr_byteBuffer);
            int v3 = byteBuffer0.getInt();
            g0.r = v3 == -1 ? null : arr_s[v3];
            g0.s = g.g(byteBuffer0, arr_byteBuffer);
            int v4 = byteBuffer0.getInt();
            g0.t = v4 == -1 ? null : arr_s[v4];
            g0.u = g.g(byteBuffer0, arr_byteBuffer);
            int v5 = byteBuffer0.getInt();
            g0.v = v5 == -1 ? null : arr_s[v5];
            g0.w = g.g(byteBuffer0, arr_byteBuffer);
            int v6 = byteBuffer0.getInt();
            g0.x = v6 == -1 ? null : arr_s[v6];
            g0.y = g.g(byteBuffer0, arr_byteBuffer);
            int v7 = byteBuffer0.getInt();
            g0.z = v7 == -1 ? null : arr_s[v7];
            int v8 = byteBuffer0.getInt();
            g0.A = v8 == -1 ? null : arr_s[v8];
            byteBuffer0.getInt();
            g0.K = byteBuffer0.getFloat();
            g0.L = byteBuffer0.getFloat();
            g0.M = byteBuffer0.getFloat();
            g0.N = byteBuffer0.getFloat();
            if(g0.O == null) {
                g0.O = new float[16];
            }
            for(int v9 = 0; v9 < 16; ++v9) {
                float[] arr_f = g0.O;
                arr_f[v9] = byteBuffer0.getFloat();
            }
            g0.V = true;
            g0.X = true;
            int v10 = byteBuffer0.getInt();
            ArrayList arrayList1 = g0.Q;
            arrayList1.clear();
            ArrayList arrayList2 = g0.R;
            arrayList2.clear();
            for(int v11 = 0; true; ++v11) {
                k1 = g0.a;
                if(v11 >= v10) {
                    break;
                }
                g g1 = k1.b(byteBuffer0.getInt());
                g1.P = g0;
                arrayList1.add(g1);
            }
            for(int v12 = 0; v12 < v10; ++v12) {
                g g2 = k1.b(byteBuffer0.getInt());
                g2.P = g0;
                arrayList2.add(g2);
            }
            int v13 = byteBuffer0.getInt();
            if(v13 == 0) {
                g0.S = null;
            }
            else {
                ArrayList arrayList3 = g0.S;
                if(arrayList3 == null) {
                    g0.S = new ArrayList(v13);
                }
                else {
                    arrayList3.clear();
                }
                for(int v14 = 0; v14 < v13; ++v14) {
                    e e0 = k1.a(byteBuffer0.getInt());
                    int v15 = e0.c;
                    if(v15 == 1) {
                        g0.T = e0;
                    }
                    else if(v15 == 2) {
                        g0.U = e0;
                    }
                    else {
                        g0.S.add(e0);
                    }
                    g0.S.add(e0);
                }
            }
            if(!g0.h(14)) {
                if(g0.h(6)) {
                    k0.l = g0;
                }
                if(g0.C) {
                    arrayList0.add(g0);
                }
                if(g0.i != -1 && !f0.c(g0.i)) {
                    f0.d(g0.i);
                }
            }
        }
        HashSet hashSet0 = new HashSet();
        HashMap hashMap0 = k0.g;
        g g3 = (g)hashMap0.get(0);
        ArrayList arrayList4 = new ArrayList();
        View view0 = k0.a;
        if(g3 != null) {
            float[] arr_f1 = new float[16];
            Matrix.setIdentityM(arr_f1, 0);
            int v16 = Build.VERSION.SDK_INT;
            if(v16 >= 23) {
                if(v16 >= 28) {
                    Activity activity0 = b.a.s(view0.getContext());
                    if(activity0 != null && activity0.getWindow() != null) {
                        switch(activity0.getWindow().getAttributes().layoutInDisplayCutoutMode) {
                            case 0: 
                            case 2: {
                                goto label_135;
                            }
                        }
                    }
                }
                else {
                label_135:
                    WindowInsets windowInsets0 = view0.getRootWindowInsets();
                    if(windowInsets0 != null) {
                        if(!k0.q.equals(windowInsets0.getSystemWindowInsetLeft())) {
                            g3.X = true;
                            g3.V = true;
                        }
                        int v17 = windowInsets0.getSystemWindowInsetLeft();
                        k0.q = v17;
                        Matrix.translateM(arr_f1, 0, ((float)v17), 0.0f, 0.0f);
                    }
                }
            }
            g3.l(arr_f1, hashSet0, false);
            g3.c(arrayList4);
        }
        Iterator iterator0 = arrayList4.iterator();
        g g4 = null;
        while(true) {
            boolean z1 = iterator0.hasNext();
            arrayList5 = k0.o;
            if(!z1) {
                break;
            }
            Object object0 = iterator0.next();
            g g5 = (g)object0;
            if(!arrayList5.contains(g5.b)) {
                g4 = g5;
            }
        }
        if(g4 == null && arrayList4.size() > 0) {
            g4 = (g)arrayList4.get(arrayList4.size() - 1);
        }
        if(g4 != null && (g4.b != k0.p || arrayList4.size() != arrayList5.size())) {
            k0.p = g4.b;
            String s = g4.f();
            if(s == null) {
                s = " ";
            }
            if(Build.VERSION.SDK_INT >= 28) {
                view0.setAccessibilityPaneTitle(s);
            }
            else {
                AccessibilityEvent accessibilityEvent0 = k0.c(g4.b, 0x20);
                accessibilityEvent0.getText().add(s);
                k0.g(accessibilityEvent0);
            }
        }
        arrayList5.clear();
        for(Object object1: arrayList4) {
            arrayList5.add(((g)object1).b);
        }
        Iterator iterator2 = hashMap0.entrySet().iterator();
        while(iterator2.hasNext()) {
            Object object2 = iterator2.next();
            g g6 = (g)((Map.Entry)object2).getValue();
            if(!hashSet0.contains(g6)) {
                g6.P = null;
                if(g6.i != -1) {
                    Integer integer0 = k0.j;
                    if(integer0 != null) {
                        View view1 = k0.d.platformViewOfNode(((int)integer0));
                        f0.d(g6.i);
                        if(view1 == null) {
                            k0.f(((int)k0.j), 0x10000);
                            k0.j = null;
                        }
                    }
                }
                int v18 = g6.i;
                if(v18 != -1) {
                    f0.d(v18);
                }
                g g7 = k0.i;
                if(g7 == g6) {
                    k0.f(g7.b, 0x10000);
                    k0.i = null;
                }
                if(k0.l == g6) {
                    k0.l = null;
                }
                if(k0.n == g6) {
                    k0.n = null;
                }
                iterator2.remove();
            }
        }
        AccessibilityEvent accessibilityEvent1 = k0.c(0, 0x800);
        accessibilityEvent1.setContentChangeTypes(1);
        k0.g(accessibilityEvent1);
        for(Object object3: arrayList0) {
            g g8 = (g)object3;
            if(!Float.isNaN(g8.l) && !Float.isNaN(g8.H) && g8.H != g8.l) {
                AccessibilityEvent accessibilityEvent2 = k0.c(g8.b, 0x1000);
                float f1 = g8.l;
                float f2 = g8.m;
                if(Float.isInfinite(f2)) {
                    if(f1 > 70000.0f) {
                        f1 = 70000.0f;
                    }
                    f2 = 100000.0f;
                }
                if(Float.isInfinite(g8.n)) {
                    f3 = f2 + 100000.0f;
                    if(f1 < -70000.0f) {
                        f1 = -70000.0f;
                    }
                    f4 = f1 + 100000.0f;
                }
                else {
                    f3 = f2 - g8.n;
                    f4 = f1 - g8.n;
                }
                int v19 = g8.E;
                if((v19 & 16) != 0 || (v19 & 0x20) != 0) {
                    accessibilityEvent2.setScrollY(((int)f4));
                    accessibilityEvent2.setMaxScrollY(((int)f3));
                }
                else if((v19 & 4) != 0 || (v19 & 8) != 0) {
                    accessibilityEvent2.setScrollX(((int)f4));
                    accessibilityEvent2.setMaxScrollX(((int)f3));
                }
                int v20 = g8.j;
                if(v20 > 0) {
                    accessibilityEvent2.setItemCount(v20);
                    accessibilityEvent2.setFromIndex(g8.k);
                    int v21 = 0;
                    for(Object object4: g8.R) {
                        if(!((g)object4).h(14)) {
                            ++v21;
                        }
                    }
                    accessibilityEvent2.setToIndex(g8.k + v21 - 1);
                }
                k0.g(accessibilityEvent2);
            }
            if(g8.h(16) && ((g8.p != null || g8.J != null) && (g8.p == null || (g8.J == null || !g8.p.equals(g8.J))))) {
                AccessibilityEvent accessibilityEvent3 = k0.c(g8.b, 0x800);
                accessibilityEvent3.setContentChangeTypes(1);
                k0.g(accessibilityEvent3);
            }
            if(k0.i != null && k0.i.b == g8.b && (g8.D & b.b(3)) == 0 && g8.h(3)) {
                AccessibilityEvent accessibilityEvent4 = k0.c(g8.b, 4);
                accessibilityEvent4.getText().add(g8.p);
                k0.g(accessibilityEvent4);
            }
            g g9 = k0.l;
            if(g9 != null) {
                int v22 = g8.b;
                if(g9.b == v22 && (k0.m == null || k0.m.b != g9.b)) {
                    k0.m = g9;
                    k0.g(k0.c(v22, 8));
                }
            }
            else if(g9 == null) {
                k0.m = null;
            }
            if(k0.l != null && k0.l.b == g8.b && (g8.D & b.b(5)) != 0 && g8.h(5) && (k0.i == null || k0.i.b == k0.l.b)) {
                String s1 = g8.I;
                String s2 = "";
                if(s1 == null) {
                    s1 = "";
                }
                String s3 = g8.r;
                if(s3 != null) {
                    s2 = s3;
                }
                AccessibilityEvent accessibilityEvent5 = k0.c(g8.b, 16);
                accessibilityEvent5.setBeforeText(s1);
                accessibilityEvent5.getText().add(s2);
                int v23;
                for(v23 = 0; v23 < s1.length() && v23 < s2.length() && s1.charAt(v23) == s2.charAt(v23); ++v23) {
                }
                if(v23 < s1.length() || v23 < s2.length()) {
                    accessibilityEvent5.setFromIndex(v23);
                    int v24 = s1.length() - 1;
                    int v25;
                    for(v25 = s2.length() - 1; v24 >= v23 && v25 >= v23 && s1.charAt(v24) == s2.charAt(v25); --v25) {
                        --v24;
                    }
                    accessibilityEvent5.setRemovedCount(v24 - v23 + 1);
                    accessibilityEvent5.setAddedCount(v25 - v23 + 1);
                }
                else {
                    accessibilityEvent5 = null;
                }
                if(accessibilityEvent5 != null) {
                    k0.g(accessibilityEvent5);
                }
                if(g8.F != g8.g || g8.G != g8.h) {
                    AccessibilityEvent accessibilityEvent6 = k0.c(g8.b, 0x2000);
                    accessibilityEvent6.getText().add(s2);
                    accessibilityEvent6.setFromIndex(g8.g);
                    accessibilityEvent6.setToIndex(g8.h);
                    accessibilityEvent6.setItemCount(s2.length());
                    k0.g(accessibilityEvent6);
                }
            }
        }
    }
}

