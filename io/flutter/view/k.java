package io.flutter.view;

import A2.m;
import B2.a;
import I1.u;
import S0.n;
import android.content.ContentResolver;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings.Global;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo.CollectionInfo;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugin.platform.f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class k extends AccessibilityNodeProvider {
    public final View a;
    public final u b;
    public final AccessibilityManager c;
    public final AccessibilityViewEmbedder d;
    public final f e;
    public final ContentResolver f;
    public final HashMap g;
    public final HashMap h;
    public g i;
    public Integer j;
    public int k;
    public g l;
    public g m;
    public g n;
    public final ArrayList o;
    public int p;
    public Integer q;
    public a r;
    public boolean s;
    public boolean t;
    public final io.flutter.view.a u;
    public final b v;
    public final c w;
    public final n x;
    public static final int y;

    public k(View view0, u u0, AccessibilityManager accessibilityManager0, ContentResolver contentResolver0, f f0) {
        AccessibilityViewEmbedder accessibilityViewEmbedder0 = new AccessibilityViewEmbedder(view0, 0x10000);
        super();
        this.g = new HashMap();
        this.h = new HashMap();
        this.k = 0;
        this.o = new ArrayList();
        this.p = 0;
        this.q = 0;
        this.s = false;
        this.t = false;
        this.u = new io.flutter.view.a(this);
        b b0 = new b(this);
        this.v = b0;
        n n0 = new n(this, new Handler(), 1);
        this.x = n0;
        this.a = view0;
        this.b = u0;
        this.c = accessibilityManager0;
        this.f = contentResolver0;
        this.d = accessibilityViewEmbedder0;
        this.e = f0;
        b0.onAccessibilityStateChanged(accessibilityManager0.isEnabled());
        accessibilityManager0.addAccessibilityStateChangeListener(b0);
        c c0 = new c(this, accessibilityManager0);
        this.w = c0;
        c0.onTouchExplorationStateChanged(accessibilityManager0.isTouchExplorationEnabled());
        accessibilityManager0.addTouchExplorationStateChangeListener(c0);
        n0.onChange(false, null);
        contentResolver0.registerContentObserver(Settings.Global.getUriFor("transition_animation_scale"), false, n0);
        if(Build.VERSION.SDK_INT >= 0x1F && view0 != null && view0.getResources() != null) {
            int v = view0.getResources().getConfiguration().fontWeightAdjustment;
            if(v == 0x7FFFFFFF || v < 300) {
                this.k &= -9;
            }
            else {
                this.k |= 8;
            }
            ((FlutterJNI)u0.k).setAccessibilityFeatures(this.k);
        }
        f0.b(this);
    }

    public final e a(int v) {
        HashMap hashMap0 = this.h;
        e e0 = (e)hashMap0.get(v);
        if(e0 == null) {
            e0 = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
            e0.c = -1;
            e0.b = v;
            e0.a = v + 0xFF00001;
            hashMap0.put(v, e0);
        }
        return e0;
    }

    public final g b(int v) {
        HashMap hashMap0 = this.g;
        g g0 = (g)hashMap0.get(v);
        if(g0 == null) {
            g0 = new g(this);
            g0.b = v;
            hashMap0.put(v, g0);
        }
        return g0;
    }

    public final AccessibilityEvent c(int v, int v1) {
        AccessibilityEvent accessibilityEvent0 = AccessibilityEvent.obtain(v1);
        accessibilityEvent0.setPackageName("kzs.th000.tsdm_client");
        accessibilityEvent0.setSource(this.a, v);
        return accessibilityEvent0;
    }

    @Override  // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int v) {
        int v4;
        boolean z;
        this.h(true);
        if(v >= 0x10000) {
            return this.d.createAccessibilityNodeInfo(v);
        }
        HashMap hashMap0 = this.g;
        View view0 = this.a;
        if(v == -1) {
            AccessibilityNodeInfo accessibilityNodeInfo0 = AccessibilityNodeInfo.obtain(view0);
            view0.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
            if(hashMap0.containsKey(0)) {
                accessibilityNodeInfo0.addChild(view0, 0);
            }
            if(Build.VERSION.SDK_INT >= 24) {
                E.c.o(accessibilityNodeInfo0);
            }
            return accessibilityNodeInfo0;
        }
        g g0 = (g)hashMap0.get(v);
        if(g0 == null) {
            return null;
        }
        f f0 = this.e;
        if(g0.i != -1 && f0.c(g0.i)) {
            f0.d(g0.i);
            return null;
        }
        AccessibilityNodeInfo accessibilityNodeInfo1 = AccessibilityNodeInfo.obtain(view0, v);
        int v1 = Build.VERSION.SDK_INT;
        if(v1 >= 24) {
            if(g0.h(12)) {
                z = false;
            }
            else if(g.b(g0) != null) {
                z = true;
            }
            else if(g0.d != 0) {
                z = true;
            }
            else {
                z = false;
            }
            accessibilityNodeInfo1.setImportantForAccessibility(z);
        }
        CharSequence charSequence0 = "";
        accessibilityNodeInfo1.setViewIdResourceName("");
        String s = g0.o;
        if(s != null) {
            accessibilityNodeInfo1.setViewIdResourceName(s);
        }
        accessibilityNodeInfo1.setPackageName("kzs.th000.tsdm_client");
        accessibilityNodeInfo1.setClassName("android.view.View");
        accessibilityNodeInfo1.setSource(view0, v);
        accessibilityNodeInfo1.setFocusable(g0.j());
        g g1 = this.l;
        if(g1 != null) {
            accessibilityNodeInfo1.setFocused(g1.b == v);
        }
        g g2 = this.i;
        if(g2 != null) {
            accessibilityNodeInfo1.setAccessibilityFocused(g2.b == v);
        }
        if(g0.h(5)) {
            accessibilityNodeInfo1.setPassword(g0.h(11));
            if(!g0.h(21)) {
                accessibilityNodeInfo1.setClassName("android.widget.EditText");
            }
            accessibilityNodeInfo1.setEditable(!g0.h(21));
            int v2 = g0.g;
            if(v2 != -1) {
                int v3 = g0.h;
                if(v3 != -1) {
                    accessibilityNodeInfo1.setTextSelection(v2, v3);
                }
            }
            if(this.i != null && this.i.b == v) {
                accessibilityNodeInfo1.setLiveRegion(1);
            }
            if(g.a(g0, d.s)) {
                accessibilityNodeInfo1.addAction(0x100);
                v4 = 1;
            }
            else {
                v4 = 0;
            }
            if(g.a(g0, d.t)) {
                accessibilityNodeInfo1.addAction(0x200);
                v4 = 1;
            }
            if(g.a(g0, d.C)) {
                accessibilityNodeInfo1.addAction(0x100);
                v4 |= 2;
            }
            if(g.a(g0, d.D)) {
                accessibilityNodeInfo1.addAction(0x200);
                v4 |= 2;
            }
            accessibilityNodeInfo1.setMovementGranularities(v4);
            if(g0.e >= 0) {
                accessibilityNodeInfo1.setMaxTextLength((g0.r == null ? 0 : g0.r.length()) - g0.f + g0.e);
            }
        }
        if(g.a(g0, d.u)) {
            accessibilityNodeInfo1.addAction(0x20000);
        }
        if(g.a(g0, d.v)) {
            accessibilityNodeInfo1.addAction(0x4000);
        }
        if(g.a(g0, d.w)) {
            accessibilityNodeInfo1.addAction(0x10000);
        }
        if(g.a(g0, d.x)) {
            accessibilityNodeInfo1.addAction(0x8000);
        }
        if(g.a(g0, d.E)) {
            accessibilityNodeInfo1.addAction(0x200000);
        }
        if(g0.h(4)) {
            accessibilityNodeInfo1.setClassName("android.widget.Button");
        }
        if(g0.h(15)) {
            accessibilityNodeInfo1.setClassName("android.widget.ImageView");
        }
        if(g.a(g0, d.B)) {
            accessibilityNodeInfo1.setDismissable(true);
            accessibilityNodeInfo1.addAction(0x100000);
        }
        g g3 = g0.P;
        if(g3 == null) {
            accessibilityNodeInfo1.setParent(view0);
        }
        else {
            accessibilityNodeInfo1.setParent(view0, g3.b);
        }
        int v5 = g0.B;
        if(v5 != -1 && v1 >= 22) {
            K0.a.b(accessibilityNodeInfo1, v5, view0);
        }
        Rect rect0 = g0.Z;
        g g4 = g0.P;
        if(g4 == null) {
            accessibilityNodeInfo1.setBoundsInParent(rect0);
        }
        else {
            Rect rect1 = g4.Z;
            Rect rect2 = new Rect(rect0);
            rect2.offset(-rect1.left, -rect1.top);
            accessibilityNodeInfo1.setBoundsInParent(rect2);
        }
        Rect rect3 = new Rect(rect0);
        int[] arr_v = new int[2];
        view0.getLocationOnScreen(arr_v);
        rect3.offset(arr_v[0], arr_v[1]);
        accessibilityNodeInfo1.setBoundsInScreen(rect3);
        accessibilityNodeInfo1.setVisibleToUser(true);
        accessibilityNodeInfo1.setEnabled(!g0.h(7) || g0.h(8));
        if(!g.a(g0, d.j)) {
            if(g0.h(24)) {
                accessibilityNodeInfo1.addAction(16);
                accessibilityNodeInfo1.setClickable(true);
            }
        }
        else if(g0.T != null) {
            accessibilityNodeInfo1.addAction(new AccessibilityNodeInfo.AccessibilityAction(16, g0.T.e));
            accessibilityNodeInfo1.setClickable(true);
        }
        else {
            accessibilityNodeInfo1.addAction(16);
            accessibilityNodeInfo1.setClickable(true);
        }
        if(g.a(g0, d.k)) {
            if(g0.U == null) {
                accessibilityNodeInfo1.addAction(0x20);
            }
            else {
                accessibilityNodeInfo1.addAction(new AccessibilityNodeInfo.AccessibilityAction(0x20, g0.U.e));
            }
            accessibilityNodeInfo1.setLongClickable(true);
        }
        d d0 = d.l;
        d d1 = d.o;
        d d2 = d.n;
        d d3 = d.m;
        if(g.a(g0, d0) || g.a(g0, d2) || g.a(g0, d3) || g.a(g0, d1)) {
            accessibilityNodeInfo1.setScrollable(true);
            if(g0.h(19)) {
                if(g.a(g0, d0) || g.a(g0, d3)) {
                    if(this.i(g0)) {
                        accessibilityNodeInfo1.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(0, g0.j, false));
                    }
                    else {
                        accessibilityNodeInfo1.setClassName("android.widget.HorizontalScrollView");
                    }
                }
                else if(this.i(g0)) {
                    accessibilityNodeInfo1.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(g0.j, 0, false));
                }
                else {
                    accessibilityNodeInfo1.setClassName("android.widget.ScrollView");
                }
            }
            if(g.a(g0, d0) || g.a(g0, d2)) {
                accessibilityNodeInfo1.addAction(0x1000);
            }
            if(g.a(g0, d3) || g.a(g0, d1)) {
                accessibilityNodeInfo1.addAction(0x2000);
            }
        }
        d d4 = d.p;
        d d5 = d.q;
        if(g.a(g0, d4) || g.a(g0, d5)) {
            accessibilityNodeInfo1.setClassName("android.widget.SeekBar");
            if(g.a(g0, d4)) {
                accessibilityNodeInfo1.addAction(0x1000);
            }
            if(g.a(g0, d5)) {
                accessibilityNodeInfo1.addAction(0x2000);
            }
        }
        if(g0.h(16)) {
            accessibilityNodeInfo1.setLiveRegion(1);
        }
        if(g0.h(5)) {
            accessibilityNodeInfo1.setText(g.d(g0.r, g0.s));
            if(v1 >= 28) {
                CharSequence[] arr_charSequence = {g0.e(), g.d(g0.x, g0.y)};
                CharSequence charSequence1 = null;
                for(int v6 = 0; v6 < 2; ++v6) {
                    CharSequence charSequence2 = arr_charSequence[v6];
                    if(charSequence2 != null && charSequence2.length() > 0) {
                        charSequence1 = charSequence1 != null && charSequence1.length() != 0 ? TextUtils.concat(new CharSequence[]{charSequence1, ", ", charSequence2}) : charSequence2;
                    }
                }
                accessibilityNodeInfo1.setHintText(charSequence1);
            }
        }
        else if(!g0.h(12)) {
            CharSequence charSequence3 = g.b(g0);
            if(v1 < 28 && g0.z != null) {
                if(charSequence3 != null) {
                    charSequence0 = charSequence3;
                }
                charSequence3 = charSequence0 + "\n" + g0.z;
            }
            if(charSequence3 != null) {
                accessibilityNodeInfo1.setContentDescription(charSequence3);
            }
        }
        int v7 = Build.VERSION.SDK_INT;
        if(v7 >= 28) {
            String s1 = g0.z;
            if(s1 != null) {
                accessibilityNodeInfo1.setTooltipText(s1);
            }
        }
        boolean z1 = true;
        boolean z2 = g0.h(1);
        boolean z3 = g0.h(17);
        if(!z2 && !z3) {
            z1 = false;
        }
        accessibilityNodeInfo1.setCheckable(z1);
        if(z2) {
            accessibilityNodeInfo1.setChecked(g0.h(2));
            if(g0.h(9)) {
                accessibilityNodeInfo1.setClassName("android.widget.RadioButton");
            }
            else {
                accessibilityNodeInfo1.setClassName("android.widget.CheckBox");
            }
        }
        else if(z3) {
            accessibilityNodeInfo1.setChecked(g0.h(18));
            accessibilityNodeInfo1.setClassName("android.widget.Switch");
        }
        accessibilityNodeInfo1.setSelected(g0.h(3));
        if(v7 >= 28) {
            accessibilityNodeInfo1.setHeading(g0.h(10));
        }
        if(this.i == null || this.i.b != v) {
            accessibilityNodeInfo1.addAction(0x40);
        }
        else {
            accessibilityNodeInfo1.addAction(0x80);
        }
        ArrayList arrayList0 = g0.S;
        if(arrayList0 != null) {
            for(Object object0: arrayList0) {
                accessibilityNodeInfo1.addAction(new AccessibilityNodeInfo.AccessibilityAction(((e)object0).a, ((e)object0).d));
            }
        }
        for(Object object1: g0.Q) {
            g g5 = (g)object1;
            if(!g5.h(14)) {
                int v8 = g5.i;
                if(v8 != -1) {
                    f0.d(v8);
                    if(!f0.c(g5.i)) {
                        accessibilityNodeInfo1.addChild(null);
                        continue;
                    }
                }
                accessibilityNodeInfo1.addChild(view0, g5.b);
            }
        }
        return accessibilityNodeInfo1;
    }

    public final boolean d(MotionEvent motionEvent0, boolean z) {
        if(this.c.isTouchExplorationEnabled()) {
            HashMap hashMap0 = this.g;
            if(!hashMap0.isEmpty()) {
                g g0 = ((g)hashMap0.get(0)).i(new float[]{motionEvent0.getX(), motionEvent0.getY(), 0.0f, 1.0f}, z);
                if(g0 != null && g0.i != -1) {
                    return z ? false : this.d.onAccessibilityHoverEvent(g0.b, motionEvent0);
                }
                switch(motionEvent0.getAction()) {
                    case 7: 
                    case 9: {
                        float f = motionEvent0.getX();
                        float f1 = motionEvent0.getY();
                        if(!hashMap0.isEmpty()) {
                            g g1 = ((g)hashMap0.get(0)).i(new float[]{f, f1, 0.0f, 1.0f}, z);
                            if(g1 != this.n) {
                                if(g1 != null) {
                                    this.f(g1.b, 0x80);
                                }
                                g g2 = this.n;
                                if(g2 != null) {
                                    this.f(g2.b, 0x100);
                                }
                                this.n = g1;
                                return true;
                            }
                        }
                        break;
                    }
                    case 10: {
                        g g3 = this.n;
                        if(g3 != null) {
                            this.f(g3.b, 0x100);
                            this.n = null;
                            return true;
                        }
                        break;
                    }
                    default: {
                        return false;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final boolean e(g g0, int v, Bundle bundle0, boolean z) {
        int v1 = bundle0.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        boolean z1 = bundle0.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        int v2 = g0.g;
        int v3 = g0.h;
        if(v3 >= 0 && v2 >= 0) {
            switch(v1) {
                case 1: {
                    if(z && v3 < g0.r.length()) {
                        ++g0.h;
                    }
                    else if(!z) {
                        int v6 = g0.h;
                        if(v6 > 0) {
                            g0.h = v6 - 1;
                        }
                    }
                    break;
                }
                case 2: {
                    if(z && v3 < g0.r.length()) {
                        Matcher matcher2 = Pattern.compile("\\p{L}(\\b)").matcher(g0.r.substring(g0.h));
                        matcher2.find();
                        if(matcher2.find()) {
                            int v5 = matcher2.start(1);
                            g0.h += v5;
                        }
                        else {
                            g0.h = g0.r.length();
                        }
                    }
                    else if(!z && g0.h > 0) {
                        Matcher matcher3 = Pattern.compile("(?s:.*)(\\b)\\p{L}").matcher(g0.r.substring(0, g0.h));
                        if(matcher3.find()) {
                            g0.h = matcher3.start(1);
                        }
                    }
                    break;
                }
                case 4: {
                    if(z && v3 < g0.r.length()) {
                        Matcher matcher0 = Pattern.compile("(?!^)(\\n)").matcher(g0.r.substring(g0.h));
                        if(matcher0.find()) {
                            int v4 = matcher0.start(1);
                            g0.h += v4;
                        }
                        else {
                            g0.h = g0.r.length();
                        }
                    }
                    else if(!z && g0.h > 0) {
                        Matcher matcher1 = Pattern.compile("(?s:.*)(\\n)").matcher(g0.r.substring(0, g0.h));
                        g0.h = matcher1.find() ? matcher1.start(1) : 0;
                    }
                    break;
                }
                case 8: 
                case 16: {
                    g0.h = z ? g0.r.length() : 0;
                }
            }
            if(!z1) {
                g0.g = g0.h;
            }
        }
        if(v2 != g0.g || v3 != g0.h) {
            String s = g0.r == null ? "" : g0.r;
            AccessibilityEvent accessibilityEvent0 = this.c(g0.b, 0x2000);
            accessibilityEvent0.getText().add(s);
            accessibilityEvent0.setFromIndex(g0.g);
            accessibilityEvent0.setToIndex(g0.h);
            accessibilityEvent0.setItemCount(s.length());
            this.g(accessibilityEvent0);
        }
        u u0 = this.b;
        switch(v1) {
            case 1: {
                if(z) {
                    d d2 = d.s;
                    if(g.a(g0, d2)) {
                        u0.w(v, d2, Boolean.valueOf(z1));
                        return true;
                    }
                }
                if(!z) {
                    d d3 = d.t;
                    if(g.a(g0, d3)) {
                        u0.w(v, d3, Boolean.valueOf(z1));
                        return true;
                    }
                }
                break;
            }
            case 2: {
                if(z) {
                    d d0 = d.C;
                    if(g.a(g0, d0)) {
                        u0.w(v, d0, Boolean.valueOf(z1));
                        return true;
                    }
                }
                if(!z) {
                    d d1 = d.D;
                    if(g.a(g0, d1)) {
                        u0.w(v, d1, Boolean.valueOf(z1));
                        return true;
                    }
                }
                break;
            }
            case 4: 
            case 8: 
            case 16: {
                return true;
            }
            default: {
                return false;
            }
        }
        return false;
    }

    public final void f(int v, int v1) {
        if(!this.c.isEnabled()) {
            return;
        }
        this.g(this.c(v, v1));
    }

    @Override  // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int v) {
        if(v == 1) {
            g g0 = this.l;
            if(g0 != null) {
                return this.createAccessibilityNodeInfo(g0.b);
            }
        }
        else if(v != 2) {
            return null;
        }
        g g1 = this.i;
        if(g1 != null) {
            return this.createAccessibilityNodeInfo(g1.b);
        }
        return this.j == null ? null : this.createAccessibilityNodeInfo(((int)this.j));
    }

    public final void g(AccessibilityEvent accessibilityEvent0) {
        if(!this.c.isEnabled()) {
            return;
        }
        this.a.getParent().requestSendAccessibilityEvent(this.a, accessibilityEvent0);
    }

    public final void h(boolean z) {
        if(this.s == z) {
            return;
        }
        this.s = z;
        if(z) {
            this.k |= 1;
        }
        else {
            this.k &= -2;
        }
        ((FlutterJNI)this.b.k).setAccessibilityFeatures(this.k);
    }

    public final boolean i(g g0) {
        if(g0.j > 0) {
            g g1 = this.i;
            if(g1 == null) {
            label_11:
                g g3 = this.i;
                if(g3 != null) {
                    for(g g4 = g3.P; g4 != null; g4 = g4.P) {
                        if(g4.h(19)) {
                            return g4 == null;
                        }
                    }
                    return true;
                }
            }
            else {
                g g2;
                for(g2 = g1.P; true; g2 = g2.P) {
                    if(g2 == null) {
                        g2 = null;
                        break;
                    }
                    if(g2 == g0) {
                        break;
                    }
                }
                if(g2 == null) {
                    goto label_11;
                }
            }
            return true;
        }
        return false;
    }

    @Override  // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int v, int v1, Bundle bundle0) {
        if(v >= 0x10000) {
            boolean z = this.d.performAction(v, v1, bundle0);
            if(z && v1 == 0x80) {
                this.j = null;
            }
            return z;
        }
        HashMap hashMap0 = this.g;
        g g0 = (g)hashMap0.get(v);
        if(g0 != null) {
            d d0 = d.p;
            d d1 = d.q;
            u u0 = this.b;
            switch(v1) {
                case 16: {
                    u0.v(v, d.j);
                    return true;
                }
                case 0x20: {
                    u0.v(v, d.k);
                    return true;
                }
                case 0x40: {
                    if(this.i == null) {
                        this.a.invalidate();
                    }
                    this.i = g0;
                    u0.v(v, d.y);
                    HashMap hashMap1 = new HashMap();
                    hashMap1.put("type", "didGainFocus");
                    hashMap1.put("nodeId", g0.b);
                    ((m)u0.j).g(hashMap1, null);
                    this.f(v, 0x8000);
                    if(!g.a(g0, d0) && !g.a(g0, d1)) {
                        return true;
                    }
                    this.f(v, 4);
                    return true;
                }
                case 0x80: {
                    if(this.i != null && this.i.b == v) {
                        this.i = null;
                    }
                    if(this.j != null && ((int)this.j) == v) {
                        this.j = null;
                    }
                    u0.v(v, d.z);
                    this.f(v, 0x10000);
                    return true;
                }
                case 0x100: {
                    return this.e(g0, v, bundle0, true);
                }
                case 0x200: {
                    return this.e(g0, v, bundle0, false);
                }
                case 0x1000: {
                    d d2 = d.n;
                    if(g.a(g0, d2)) {
                        u0.v(v, d2);
                        return true;
                    }
                    d d3 = d.l;
                    if(g.a(g0, d3)) {
                        u0.v(v, d3);
                        return true;
                    }
                    if(g.a(g0, d0)) {
                        g0.r = g0.t;
                        g0.s = g0.u;
                        this.f(v, 4);
                        u0.v(v, d0);
                        return true;
                    }
                    break;
                }
                case 0x2000: {
                    d d4 = d.o;
                    if(g.a(g0, d4)) {
                        u0.v(v, d4);
                        return true;
                    }
                    d d5 = d.m;
                    if(g.a(g0, d5)) {
                        u0.v(v, d5);
                        return true;
                    }
                    if(g.a(g0, d1)) {
                        g0.r = g0.v;
                        g0.s = g0.w;
                        this.f(v, 4);
                        u0.v(v, d1);
                        return true;
                    }
                    break;
                }
                case 0x4000: {
                    u0.v(v, d.v);
                    return true;
                }
                case 0x8000: {
                    u0.v(v, d.x);
                    return true;
                }
                case 0x10000: {
                    u0.v(v, d.w);
                    return true;
                }
                case 0x20000: {
                    HashMap hashMap2 = new HashMap();
                    if(bundle0 == null || !bundle0.containsKey("ACTION_ARGUMENT_SELECTION_START_INT") || !bundle0.containsKey("ACTION_ARGUMENT_SELECTION_END_INT")) {
                        hashMap2.put("base", g0.h);
                        hashMap2.put("extent", g0.h);
                    }
                    else {
                        hashMap2.put("base", bundle0.getInt("ACTION_ARGUMENT_SELECTION_START_INT"));
                        hashMap2.put("extent", bundle0.getInt("ACTION_ARGUMENT_SELECTION_END_INT"));
                    }
                    u0.w(v, d.u, hashMap2);
                    g g1 = (g)hashMap0.get(v);
                    g1.g = (int)(((Integer)hashMap2.get("base")));
                    g1.h = (int)(((Integer)hashMap2.get("extent")));
                    return true;
                }
                case 0x100000: {
                    u0.v(v, d.B);
                    return true;
                }
                case 0x200000: {
                    String s = bundle0 == null || !bundle0.containsKey("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE") ? "" : bundle0.getString("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
                    u0.w(v, d.E, s);
                    g0.r = s;
                    g0.s = null;
                    return true;
                }
                case 0x1020036: {
                    u0.v(v, d.r);
                    return true;
                label_66:
                    e e0 = (e)this.h.get(((int)(v1 - 0xFF00001)));
                    if(e0 != null) {
                        u0.w(v, d.A, e0.b);
                        return true;
                    }
                    break;
                }
                default: {
                    goto label_66;
                }
            }
        }
        return false;
    }
}

