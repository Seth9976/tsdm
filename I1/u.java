package I1;

import A2.m;
import B2.a;
import C2.L;
import C2.O;
import C2.P;
import C2.Z;
import C2.b0;
import D.l;
import D1.c;
import E1.C;
import F0.j;
import N1.Q;
import N1.y;
import R.q;
import R.r;
import R2.d;
import S0.p;
import S0.s;
import S0.w;
import S0.x;
import S0.z;
import T1.B;
import T1.E;
import T1.o;
import Z.b;
import Z.n;
import android.app.Activity;
import android.app.ActivityOptions;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.ColorStateList;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import androidx.recyclerview.widget.RecyclerView;
import b1.e;
import c1.h;
import c1.v;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.plugins.urllauncher.WebViewActivity;
import j..util.concurrent.ConcurrentHashMap;
import j1.I;
import j1.J;
import j1.K;
import j1.M;
import j1.f;
import j1.g;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import l0.k;
import org.xmlpull.v1.XmlPullParserException;
import z1.i;

public final class u implements d, c1.d, f {
    public final int i;
    public Object j;
    public Object k;
    public Object l;
    public static u m;

    public u(int v) {
        this.i = v;
        switch(v) {
            case 9: {
                super();
                this.j = new ConcurrentLinkedQueue();
                return;
            }
            case 19: {
                super();
                this.j = new ReentrantReadWriteLock(false);
                this.k = new HashMap();
                this.l = new AtomicInteger();
                new ArrayList();
                return;
            }
            case 21: {
                n n0 = new n(25);
                n n1 = new n(24);
                super();
                this.j = new HashSet();
                this.k = n0;
                this.l = n1;
                return;
            }
            default: {
                super();
            }
        }
    }

    public u(m m0, z2.d d0, R.d d1, Set set0) {
        this.i = 2;
        super();
        this.j = d0;
        this.k = m0;
        this.l = d1;
        if(!set0.isEmpty()) {
            for(Object object0: set0) {
                String s = new String(((int[])object0), 0, ((int[])object0).length);
                this.N(s, 0, s.length(), 1, true, new y(s, 1));
            }
        }
    }

    public u(a a0) {
        this.i = 7;
        super();
        this.j = a0;
        this.k = new b();
        this.l = new ArrayList();
    }

    public u(c c0, Method[] arr_method, Method method0) {
        this.i = 0;
        i.e(c0, "argumentRange");
        super();
        this.j = c0;
        this.k = arr_method;
        this.l = method0;
    }

    public u(u u0, h h0) {
        this.i = 11;
        super();
        this.l = u0;
        this.k = new AtomicReference(null);
        this.j = h0;
    }

    public u(K0.c c0, Z1.f f0) {
        this.i = 10;
        i.e(c0, "c");
        i.e(f0, "typeParameterResolver");
        super();
        this.j = c0;
        this.k = f0;
        this.l = new L0.a(new n(8));
    }

    public u(N1.h h0, List list0, u u0) {
        this.i = 1;
        i.e(h0, "classifierDescriptor");
        i.e(list0, "arguments");
        super();
        this.j = h0;
        this.k = list0;
        this.l = u0;
    }

    public u(z z0) {
        this.i = 4;
        super();
        this.k = new HashSet();
        this.l = z0;
        this.j = new S0.y[]{new w(((p)z0).getBinaryMessenger()), new L0.a(new b1.c(((p)z0).getBinaryMessenger()))};
        new a(((p)z0).getBinaryMessenger()).j = this;
    }

    public u(S1.b b0, e2.f f0) {
        this.i = 5;
        super();
        this.j = f0;
        this.k = b0;
        this.l = new ConcurrentHashMap();
    }

    public u(U0.b b0, FlutterJNI flutterJNI0) {
        this.i = 8;
        super();
        a a0 = new a(this, 27);
        m m0 = new m(b0, "flutter/accessibility", v.a, null, 9);
        this.j = m0;
        m0.h(a0);
        this.k = flutterJNI0;
    }

    public u(n n0) {
        this.i = 6;
        super();
        this.j = new l(30);
        this.k = new ArrayList();
        this.l = new ArrayList();
        new n(this, 0);
    }

    public u(Context context0) {
        this.i = 16;
        s s0 = new s(context0, 3);
        super();
        this.j = context0;
        this.k = s0;
    }

    public u(Context context0, TypedArray typedArray0) {
        this.i = 18;
        super();
        this.j = context0;
        this.k = typedArray0;
    }

    public u(e e0) {
        this.i = 17;
        super();
        this.j = e0;
        this.k = new ReentrantLock();
        this.l = new WeakHashMap();
    }

    public u(c1.f f0, Context context0, n n0) {
        this.i = 14;
        i.e(f0, "messenger");
        i.e(context0, "context");
        super();
        this.j = f0;
        this.k = context0;
        this.l = n0;
        try {
            f.h.getClass();
            j1.e.b(f0, this, "shared_preferences");
        }
        catch(Exception exception0) {
            Log.e("SharedPreferencesPlugin", "Received exception while setting up SharedPreferencesBackend", exception0);
        }
    }

    public u(c1.f f0, String s) {
        this.i = 12;
        super();
        this.j = f0;
        this.k = s;
        this.l = c1.w.a;
    }

    public u(Object object0, Object object1, Object object2, int v) {
        this.i = v;
        this.j = object0;
        this.k = object1;
        this.l = object2;
        super();
    }

    public u(Method method0, Method method1, Method method2) {
        this.i = 20;
        super();
        this.l = method0;
        this.j = method1;
        this.k = method2;
    }

    public Drawable A(int v) {
        TypedArray typedArray0 = (TypedArray)this.k;
        if(typedArray0.hasValue(v)) {
            int v1 = typedArray0.getResourceId(v, 0);
            return v1 == 0 ? typedArray0.getDrawable(v) : C.A(((Context)this.j), v1);
        }
        return typedArray0.getDrawable(v);
    }

    public Typeface B(int v, int v1, m2.f f0) {
        XmlPullParserException xmlPullParserException1;
        IOException iOException1;
        int v2 = ((TypedArray)this.k).getResourceId(v, 0);
        if(v2 != 0) {
            if(((TypedValue)this.l) == null) {
                this.l = new TypedValue();
            }
            TypedValue typedValue0 = (TypedValue)this.l;
            Context context0 = (Context)this.j;
            if(!context0.isRestricted()) {
                Resources resources0 = context0.getResources();
                resources0.getValue(v2, typedValue0, true);
                CharSequence charSequence0 = typedValue0.string;
                if(charSequence0 == null) {
                    throw new Resources.NotFoundException("Resource \"" + resources0.getResourceName(v2) + "\" (" + Integer.toHexString(v2) + ") is not a Font: " + typedValue0);
                }
                String s = charSequence0.toString();
                if(!s.startsWith("res/")) {
                    f0.a();
                    return null;
                }
                s.i i0 = z.e.b;
                Typeface typeface0 = (Typeface)i0.a(z.e.b(resources0, v2, s, typedValue0.assetCookie, v1));
                if(typeface0 != null) {
                    new Handler(Looper.getMainLooper()).post(new j(f0, typeface0, 7));
                    return typeface0;
                }
                try {
                    if(!s.toLowerCase().endsWith(".xml")) {
                        int v3 = typedValue0.assetCookie;
                        Typeface typeface1 = z.e.a.j(context0, resources0, v2, s, v1);
                        if(typeface1 != null) {
                            i0.b(z.e.b(resources0, v2, s, v3, v1), typeface1);
                        }
                        if(typeface1 != null) {
                            new Handler(Looper.getMainLooper()).post(new j(f0, typeface1, 7));
                            return typeface1;
                        }
                        f0.a();
                        return null;
                    }
                    y.d d0 = y.b.h(resources0.getXml(v2), resources0);
                    if(d0 != null) {
                        return z.e.a(context0, d0, resources0, v2, s, typedValue0.assetCookie, v1, f0);
                    }
                }
                catch(XmlPullParserException xmlPullParserException0) {
                    xmlPullParserException1 = xmlPullParserException0;
                    Log.e("ResourcesCompat", "Failed to parse xml resource " + s, xmlPullParserException1);
                    f0.a();
                    return null;
                }
                catch(IOException iOException0) {
                    iOException1 = iOException0;
                    Log.e("ResourcesCompat", "Failed to read xml resource " + s, iOException1);
                    f0.a();
                    return null;
                }
                try {
                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                    f0.a();
                    return null;
                }
                catch(XmlPullParserException xmlPullParserException2) {
                    xmlPullParserException1 = xmlPullParserException2;
                    Log.e("ResourcesCompat", "Failed to parse xml resource " + s, xmlPullParserException1);
                    f0.a();
                    return null;
                }
                catch(IOException iOException2) {
                    iOException1 = iOException2;
                }
                Log.e("ResourcesCompat", "Failed to read xml resource " + s, iOException1);
                f0.a();
                return null;
            }
        }
        return null;
    }

    public View C(int v) {
        return ((RecyclerView)((a)this.j).j).getChildAt(v);
    }

    public int D() {
        return ((RecyclerView)((a)this.j).j).getChildCount();
    }

    // 去混淆评级： 低(20)
    public File E(Context context0) {
        ((n)this.k).getClass();
        return new File(context0.getDir("lib", 0), "flutter.dll");
    }

    public boolean F(KeyEvent keyEvent0) {
        if(((HashSet)this.k).remove(keyEvent0)) {
            return false;
        }
        S0.y[] arr_y = (S0.y[])this.j;
        if(arr_y.length > 0) {
            x x0 = new x(this, keyEvent0);
            for(int v = 0; v < arr_y.length; ++v) {
                arr_y[v].a(keyEvent0, new B2.m(x0));
            }
            return true;
        }
        this.K(keyEvent0);
        return true;
    }

    public boolean G(CharSequence charSequence0, int v, int v1, R.x x0) {
        boolean z;
        if((x0.c & 3) == 0) {
            R.d d0 = (R.d)this.l;
            S.a a0 = x0.b();
            int v2 = a0.a(8);
            int v3 = v2 == 0 ? 0 : ((ByteBuffer)a0.l).getShort(v2 + a0.i);
            d0.getClass();
            if(Build.VERSION.SDK_INT < 23 && v3 > Build.VERSION.SDK_INT) {
                z = false;
            }
            else {
                ThreadLocal threadLocal0 = R.d.b;
                if(threadLocal0.get() == null) {
                    threadLocal0.set(new StringBuilder());
                }
                StringBuilder stringBuilder0 = (StringBuilder)threadLocal0.get();
                stringBuilder0.setLength(0);
                while(v < v1) {
                    stringBuilder0.append(charSequence0.charAt(v));
                    ++v;
                }
                TextPaint textPaint0 = d0.a;
                String s = stringBuilder0.toString();
                if(Build.VERSION.SDK_INT >= 23) {
                    z = A.a.j(textPaint0, s);
                }
                else {
                    int v4 = s.length();
                    if(v4 == 1 && Character.isWhitespace(s.charAt(0))) {
                        z = true;
                    }
                    else {
                        float f = textPaint0.measureText("\uDB3F\uDFFD");
                        float f1 = textPaint0.measureText("m");
                        float f2 = textPaint0.measureText(s);
                        float f3 = 0.0f;
                        if(f2 == 0.0f) {
                            z = false;
                        }
                        else if(s.codePointCount(0, s.length()) <= 1) {
                        label_41:
                            if(f2 == f) {
                                ThreadLocal threadLocal1 = z.c.a;
                                F.b b0 = (F.b)threadLocal1.get();
                                if(b0 == null) {
                                    b0 = new F.b(new Rect(), new Rect());
                                    threadLocal1.set(b0);
                                }
                                else {
                                    b0.a.setEmpty();
                                    b0.b.setEmpty();
                                }
                                textPaint0.getTextBounds("\uDB3F\uDFFD", 0, 2, b0.a);
                                textPaint0.getTextBounds(s, 0, v4, b0.b);
                                z = !b0.a.equals(b0.b);
                            }
                            else {
                                z = true;
                            }
                        }
                        else if(f2 <= f1 * 2.0f) {
                            for(int v5 = 0; v5 < v4; v5 = v6) {
                                int v6 = Character.charCount(s.codePointAt(v5)) + v5;
                                f3 += textPaint0.measureText(s, v5, v6);
                            }
                            if(f2 >= f3) {
                                z = false;
                            }
                            else {
                                goto label_41;
                            }
                        }
                        else {
                            z = false;
                        }
                    }
                }
            }
            int v7 = x0.c & 4;
            x0.c = z ? v7 | 2 : v7 | 1;
        }
        return (x0.c & 3) == 2;
    }

    public static u H() {
        if(u.m == null) {
            z2.d d0 = new z2.d(17);
            R0.a a0 = new R0.a();  // 初始化器: Ljava/lang/Object;-><init>()V
            a0.a = 0;
            ExecutorService executorService0 = Executors.newCachedThreadPool(a0);
            FlutterJNI flutterJNI0 = new FlutterJNI();
            W0.e e0 = new W0.e();  // 初始化器: Ljava/lang/Object;-><init>()V
            e0.a = false;
            e0.e = flutterJNI0;
            e0.f = executorService0;
            u u0 = new u(3);
            u0.j = e0;
            u0.k = d0;
            u0.l = executorService0;
            u.m = u0;
        }
        return u.m;
    }

    public static void I(String s, Object[] arr_object) {
    }

    public static u J(Context context0, AttributeSet attributeSet0, int[] arr_v, int v) {
        return new u(context0, context0.obtainStyledAttributes(attributeSet0, arr_v, v, 0));
    }

    public void K(KeyEvent keyEvent0) {
        z z0 = (z)this.l;
        if(z0 != null) {
            io.flutter.plugin.editing.j j0 = ((p)z0).s;
            boolean z1 = false;
            if(j0.b.isAcceptingText()) {
                io.flutter.plugin.editing.b b0 = j0.j;
                if(b0 != null) {
                    b0.getClass();
                    if(keyEvent0.getAction() == 0) {
                        switch(keyEvent0.getKeyCode()) {
                            case 19: {
                                z1 = b0.e(true, keyEvent0.isShiftPressed());
                                break;
                            }
                            case 20: {
                                z1 = b0.e(false, keyEvent0.isShiftPressed());
                                break;
                            }
                            case 21: {
                                z1 = b0.d(true, keyEvent0.isShiftPressed());
                                break;
                            }
                            case 22: {
                                z1 = b0.d(false, keyEvent0.isShiftPressed());
                                break;
                            }
                            case 66: 
                            case 0xA0: {
                                EditorInfo editorInfo0 = b0.e;
                                if((editorInfo0.inputType & 0x20000) == 0) {
                                    b0.performEditorAction(editorInfo0.imeOptions & 0xFF);
                                    z1 = true;
                                }
                                else {
                                label_24:
                                    io.flutter.plugin.editing.e e0 = b0.d;
                                    int v = Selection.getSelectionStart(e0);
                                    int v1 = Selection.getSelectionEnd(e0);
                                    int v2 = keyEvent0.getUnicodeChar();
                                    if(v >= 0 && v1 >= 0 && v2 != 0) {
                                        int v3 = Math.min(v, v1);
                                        int v4 = Math.max(v, v1);
                                        b0.beginBatchEdit();
                                        if(v3 != v4) {
                                            e0.delete(v3, v4);
                                        }
                                        e0.insert(v3, String.valueOf(((char)v2)));
                                        b0.setSelection(v3 + 1, v3 + 1);
                                        b0.endBatchEdit();
                                        z1 = true;
                                    }
                                }
                                break;
                            }
                            default: {
                                goto label_24;
                            }
                        }
                    }
                }
            }
            if(!z1) {
                HashSet hashSet0 = (HashSet)this.k;
                hashSet0.add(keyEvent0);
                ((p)z0).getRootView().dispatchKeyEvent(keyEvent0);
                if(hashSet0.remove(keyEvent0)) {
                    Log.w("KeyboardManager", "A redispatched key event was consumed before reaching KeyboardManager");
                }
            }
        }
    }

    public void L(Activity activity0, i0.j j0) {
        i.e(activity0, "activity");
        ReentrantLock reentrantLock0 = (ReentrantLock)this.k;
        reentrantLock0.lock();
        WeakHashMap weakHashMap0 = (WeakHashMap)this.l;
        try {
            if(j0.equals(((i0.j)weakHashMap0.get(activity0)))) {
                return;
            }
            i0.j j1 = (i0.j)weakHashMap0.put(activity0, j0);
        }
        finally {
            reentrantLock0.unlock();
        }
        for(Object object0: ((k)((e)this.j).j).b) {
            l0.j j2 = (l0.j)object0;
            if(j2.a.equals(activity0)) {
                j2.c = j0;
                j2.b.accept(j0);
            }
        }
    }

    public Boolean M(String s, Boolean boolean0, k1.e e0, k1.a a0) {
        ActivityOptions activityOptions0;
        if(((S0.d)this.l) != null) {
            Bundle bundle0 = u.x(e0.c);
            if(boolean0.booleanValue()) {
                for(Object object0: e0.c.keySet()) {
                    String s1 = ((String)object0).toLowerCase(Locale.US);
                    s1.getClass();
                    int v = -1;
                    switch(s1) {
                        case "accept": {
                            v = 0;
                            break;
                        }
                        case "accept-language": {
                            v = 3;
                            break;
                        }
                        case "content-language": {
                            v = 1;
                            break;
                        }
                        case "content-type": {
                            v = 2;
                        }
                    }
                    if(v == 0 || v == 1 || v == 2 || v == 3) {
                        continue;
                    }
                    goto label_51;
                }
                Uri uri0 = Uri.parse(s);
                S0.d d0 = (S0.d)this.l;
                Intent intent0 = new Intent("android.intent.action.VIEW");
                intent0.putExtra("android.support.customtabs.extra.TITLE_VISIBILITY", ((int)a0.a.booleanValue()));
                Bundle bundle1 = null;
                if(!intent0.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putBinder("android.support.customtabs.extra.SESSION", null);
                    intent0.putExtras(bundle2);
                }
                intent0.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent0.putExtras(new Bundle());
                intent0.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                int v1 = Build.VERSION.SDK_INT;
                if(v1 >= 24) {
                    String s2 = r.b.a();
                    if(!TextUtils.isEmpty(s2)) {
                        Bundle bundle3 = intent0.hasExtra("com.android.browser.headers") ? intent0.getBundleExtra("com.android.browser.headers") : new Bundle();
                        if(!bundle3.containsKey("Accept-Language")) {
                            bundle3.putString("Accept-Language", s2);
                            intent0.putExtra("com.android.browser.headers", bundle3);
                        }
                    }
                }
                if(v1 >= 34) {
                    activityOptions0 = r.a.a();
                    r.c.a(activityOptions0, false);
                }
                else {
                    activityOptions0 = null;
                }
                if(activityOptions0 != null) {
                    bundle1 = activityOptions0.toBundle();
                }
                intent0.putExtra("com.android.browser.headers", bundle0);
                try {
                    intent0.setData(uri0);
                    d0.startActivity(intent0, bundle1);
                    return true;
                }
                catch(ActivityNotFoundException unused_ex) {
                }
            }
        label_51:
            S0.d d1 = (S0.d)this.l;
            boolean z = e0.a.booleanValue();
            boolean z1 = e0.b.booleanValue();
            Intent intent1 = new Intent(d1, WebViewActivity.class).putExtra("url", s).putExtra("enableJavaScript", z).putExtra("enableDomStorage", z1).putExtra("com.android.browser.headers", bundle0);
            try {
                ((S0.d)this.l).startActivity(intent1);
                return true;
            }
            catch(ActivityNotFoundException unused_ex) {
                return false;
            }
        }
        throw new k1.b();
    }

    // This method was un-flattened
    public Object N(CharSequence charSequence0, int v, int v1, int v2, boolean z, q q0) {
        r r0 = new r(((R.u)((m)this.k).l));
        int v3 = v;
        int v4 = Character.codePointAt(charSequence0, v);
        int v5 = 0;
        boolean z1 = true;
        int v6 = v3;
        while(v6 < v1 && v5 < v2 && z1) {
            SparseArray sparseArray0 = r0.c.a;
            R.u u0 = sparseArray0 == null ? null : ((R.u)sparseArray0.get(v4));
            if(r0.a == 2) {
            label_18:
                if(u0 != null) {
                    r0.c = u0;
                    ++r0.f;
                }
                else if(v4 == 0xFE0E) {
                    r0.a();
                    r0.e = 0xFE0E;
                    goto label_46;
                }
                else if(v4 != 0xFE0F) {
                    R.u u1 = r0.c;
                    if(u1.b == null) {
                        r0.a();
                        r0.e = v4;
                    label_46:
                        v6 = Character.charCount(Character.codePointAt(charSequence0, v3)) + v3;
                        if(v6 < v1) {
                            v4 = Character.codePointAt(charSequence0, v6);
                        }
                    }
                    else {
                        if(r0.f == 1) {
                            if(r0.b()) {
                                r0.d = r0.c;
                                r0.a();
                                goto label_39;
                            }
                            else {
                                r0.a();
                                r0.e = v4;
                                goto label_46;
                            }
                            goto label_37;
                        }
                        else {
                        label_37:
                            r0.d = u1;
                            r0.a();
                        }
                    label_39:
                        r0.e = v4;
                        if(z || !this.G(charSequence0, v3, v6, r0.d.b)) {
                            z1 = q0.d(charSequence0, v3, v6, r0.d.b);
                            ++v5;
                        }
                    }
                    v3 = v6;
                    continue;
                }
            }
            else {
                if(u0 == null) {
                    r0.a();
                    r0.e = v4;
                    goto label_46;
                }
                else {
                    r0.a = 2;
                    r0.c = u0;
                    r0.f = 1;
                    goto label_51;
                }
                goto label_18;
            }
        label_51:
            r0.e = v4;
            int v7 = Character.charCount(v4) + v6;
            if(v7 < v1) {
                v4 = Character.codePointAt(charSequence0, v7);
            }
            v6 = v7;
        }
        if(r0.a == 2 && r0.c.b != null && (r0.f > 1 || r0.b()) && v5 < v2 && z1 && (z || !this.G(charSequence0, v3, v6, r0.c.b))) {
            q0.d(charSequence0, v3, v6, r0.c.b);
        }
        return q0.b();
    }

    public void O(String s, boolean z) {
        ReentrantReadWriteLock reentrantReadWriteLock0 = (ReentrantReadWriteLock)this.j;
        reentrantReadWriteLock0.readLock().lock();
        HashMap hashMap0 = (HashMap)this.k;
        try {
            o3.a a0 = (o3.a)hashMap0.get(s);
        }
        catch(Throwable throwable0) {
            reentrantReadWriteLock0.readLock().unlock();
            throw throwable0;
        }
        AtomicInteger atomicInteger0 = (AtomicInteger)this.l;
        if(a0 == null) {
            reentrantReadWriteLock0.readLock().unlock();
            reentrantReadWriteLock0.writeLock().lock();
            try {
                o3.a a1 = (o3.a)hashMap0.get(s);
                if(a1 != null) {
                label_16:
                    if(!a1.a(((int)z))) {
                        atomicInteger0.incrementAndGet();
                    }
                }
                else if(hashMap0.size() >= 0x100) {
                    atomicInteger0.incrementAndGet();
                }
                else {
                    a1 = new o3.a(1, s);
                    hashMap0.put(s, a1);
                    goto label_16;
                }
            }
            finally {
                reentrantReadWriteLock0.writeLock().unlock();
            }
            return;
        }
        try {
            if(!a0.a(((int)z))) {
                atomicInteger0.incrementAndGet();
            }
        }
        catch(Throwable throwable0) {
            reentrantReadWriteLock0.readLock().unlock();
            throw throwable0;
        }
        reentrantReadWriteLock0.readLock().unlock();
    }

    public void P() {
        ((TypedArray)this.k).recycle();
    }

    public void Q(ArrayList arrayList0) {
        Object[] arr_object;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            Z.a a0 = (Z.a)arrayList0.get(v1);
            a0.getClass();
            l l0 = (l)this.j;
            l0.getClass();
            i.e(a0, "instance");
            int v2 = l0.a;
            for(int v3 = 0; true; ++v3) {
                arr_object = (Object[])l0.b;
                if(v3 >= v2) {
                    break;
                }
                if(arr_object[v3] == a0) {
                    throw new IllegalStateException("Already in the pool!");
                }
            }
            int v4 = l0.a;
            if(v4 < arr_object.length) {
                arr_object[v4] = a0;
                l0.a = v4 + 1;
            }
        }
        arrayList0.clear();
    }

    public void R(h h0) {
        u u0 = h0 == null ? null : new u(this, h0);
        ((c1.f)this.j).c(((String)this.k), u0);
    }

    public Boolean S() {
        String s1;
        List list0 = Collections.EMPTY_LIST;
        PackageManager packageManager0 = ((Context)this.j).getPackageManager();
        List list1 = list0 == null ? new ArrayList() : list0;
        boolean z = false;
        ResolveInfo resolveInfo0 = packageManager0.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if(resolveInfo0 != null) {
            String s = resolveInfo0.activityInfo.packageName;
            ArrayList arrayList0 = new ArrayList(list1.size() + 1);
            arrayList0.add(s);
            if(list0 != null) {
                arrayList0.addAll(list0);
            }
            list1 = arrayList0;
        }
        Intent intent0 = new Intent("android.support.customtabs.action.CustomTabsService");
        for(Object object0: list1) {
            s1 = (String)object0;
            intent0.setPackage(s1);
            if(packageManager0.resolveService(intent0, 0) == null) {
                continue;
            }
            goto label_26;
        }
        if(Build.VERSION.SDK_INT >= 30) {
            Log.w("CustomTabsClient", "Unable to find any Custom Tabs packages, you may need to add a <queries> element to your manifest. See the docs for CustomTabsClient#getPackageName.");
        }
        s1 = null;
    label_26:
        if(s1 != null) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public b0 T(T1.i i0, b2.a a0, boolean z) {
        K1.k k0;
        int v = 1;
        i.e(i0, "arrayType");
        B b0 = i0.b;
        T1.z z1 = b0 instanceof T1.z ? ((T1.z)b0) : null;
        if(z1 == null) {
            k0 = null;
        }
        else {
            Class class0 = z1.a;
            k0 = i.a(class0, Void.TYPE) ? null : t2.c.b(class0.getName()).d();
        }
        K0.c c0 = (K0.c)this.j;
        Z1.c c1 = new Z1.c(c0, i0, true);
        Z1.a a1 = (Z1.a)c0.i;
        boolean z2 = a0.d;
        if(k0 != null) {
            C2.B b1 = a1.o.l.q(k0);
            C2.x x0 = b.a.Y(b1, new O1.j(new O1.i[]{b1.s(), c1}));
            i.c(x0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            return z2 ? ((C2.B)x0) : C2.d.j(((C2.B)x0), ((C2.B)x0).P0(true));
        }
        C2.x x1 = this.V(b0, s3.h.J(2, z2, null, 6));
        if(z2) {
            if(z) {
                v = 3;
            }
            return a1.o.l.g(v, x1, c1);
        }
        return C2.d.j(a1.o.l.g(1, x1, c1), a1.o.l.g(3, x1, c1).P0(true));
    }

    @Override  // R2.d
    public Object U(R2.e e0, q1.d d0) {
        R2.l l0 = new R2.l(e0, ((Q.d)this.k), ((I)this.l));
        Object object0 = ((d)this.j).U(l0, d0);
        return object0 == r1.a.i ? object0 : m1.m.a;
    }

    public C2.x V(c2.d d0, b2.a a0) {
        boolean z = false;
        K1.k k0 = null;
        K0.c c0 = (K0.c)this.j;
        if(d0 instanceof T1.z) {
            Class class0 = ((T1.z)d0).a;
            if(!i.a(class0, Void.TYPE)) {
                k0 = t2.c.b(class0.getName()).d();
            }
            return k0 == null ? ((Z1.a)c0.i).o.l.w() : ((Z1.a)c0.i).o.l.s(k0);
        }
        if(d0 instanceof T1.q) {
            if(!a0.d && a0.a != 1) {
                z = true;
            }
            boolean z1 = ((T1.q)d0).d();
            E2.h h0 = E2.h.k;
            Type type0 = ((T1.q)d0).a;
            if(!z1 && !z) {
                C2.x x0 = this.s(((T1.q)d0), a0, null);
                return x0 != null ? x0 : E2.i.c(h0, new String[]{type0.toString()});
            }
            C2.B b0 = this.s(((T1.q)d0), a0.b(3), null);
            if(b0 == null) {
                return E2.i.c(h0, new String[]{type0.toString()});
            }
            C2.B b1 = this.s(((T1.q)d0), a0.b(2), b0);
            if(b1 == null) {
                return E2.i.c(h0, new String[]{type0.toString()});
            }
            return z1 ? new b2.f(b0, b1) : C2.d.j(b0, b1);
        }
        if(d0 instanceof T1.i) {
            return this.T(((T1.i)d0), a0, false);
        }
        if(d0 instanceof E) {
            B b2 = ((E)d0).c();
            return b2 != null ? this.V(b2, a0) : ((Z1.a)c0.i).o.l.m();
        }
        if(d0 != null) {
            throw new UnsupportedOperationException("Unsupported type: " + d0);
        }
        return ((Z1.a)c0.i).o.l.m();
    }

    @Override  // j1.f
    public void a(String s, String s1, g g0) {
        this.t(g0).edit().putString(s, s1).apply();
    }

    @Override  // j1.f
    public M b(String s, g g0) {
        SharedPreferences sharedPreferences0 = this.t(g0);
        if(sharedPreferences0.contains(s)) {
            String s1 = sharedPreferences0.getString(s, "");
            i.b(s1);
            if(N2.m.d0(s1, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                return new M(s1, K.l);
            }
            return N2.m.d0(s1, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") ? new M(null, K.k) : new M(null, K.m);
        }
        return null;
    }

    @Override  // j1.f
    public void c(String s, long v, g g0) {
        this.t(g0).edit().putLong(s, v).apply();
    }

    @Override  // j1.f
    public List d(List list0, g g0) {
        Map map0 = this.t(g0).getAll();
        i.d(map0, "getAll(...)");
        LinkedHashMap linkedHashMap0 = new LinkedHashMap();
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            Object object1 = map$Entry0.getKey();
            i.d(object1, "<get-key>(...)");
            if(J.b(((String)object1), map$Entry0.getValue(), (list0 == null ? null : n1.l.b0(list0)))) {
                linkedHashMap0.put(map$Entry0.getKey(), map$Entry0.getValue());
            }
        }
        return n1.l.Z(linkedHashMap0.keySet());
    }

    @Override  // j1.f
    public void e(String s, List list0, g g0) {
        String s1 = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu" + ((n)this.l).h(list0);
        this.t(g0).edit().putString(s, s1).apply();
    }

    @Override  // j1.f
    public Boolean f(String s, g g0) {
        SharedPreferences sharedPreferences0 = this.t(g0);
        return sharedPreferences0.contains(s) ? Boolean.valueOf(sharedPreferences0.getBoolean(s, true)) : null;
    }

    @Override  // j1.f
    public String g(String s, g g0) {
        SharedPreferences sharedPreferences0 = this.t(g0);
        return sharedPreferences0.contains(s) ? sharedPreferences0.getString(s, "") : null;
    }

    @Override  // j1.f
    public Map h(List list0, g g0) {
        Map map0 = this.t(g0).getAll();
        i.d(map0, "getAll(...)");
        Map map1 = new HashMap();
        for(Object object0: map0.entrySet()) {
            Map.Entry map$Entry0 = (Map.Entry)object0;
            if(J.b(((String)map$Entry0.getKey()), map$Entry0.getValue(), (list0 == null ? null : n1.l.b0(list0)))) {
                Object object1 = map$Entry0.getValue();
                if(object1 != null) {
                    Object object2 = map$Entry0.getKey();
                    Object object3 = J.c(object1, ((n)this.l));
                    i.c(object3, "null cannot be cast to non-null type kotlin.Any");
                    ((HashMap)map1).put(object2, object3);
                }
            }
        }
        return map1;
    }

    @Override  // j1.f
    public Long i(String s, g g0) {
        SharedPreferences sharedPreferences0 = this.t(g0);
        if(sharedPreferences0.contains(s)) {
            try {
                return sharedPreferences0.getLong(s, 0L);
            }
            catch(ClassCastException unused_ex) {
                return (long)sharedPreferences0.getInt(s, 0);
            }
        }
        return null;
    }

    @Override  // j1.f
    public ArrayList j(String s, g g0) {
        SharedPreferences sharedPreferences0 = this.t(g0);
        if(sharedPreferences0.contains(s)) {
            String s1 = sharedPreferences0.getString(s, "");
            i.b(s1);
            if(N2.m.d0(s1, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu") && !N2.m.d0(s1, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!")) {
                List list0 = (List)J.c(sharedPreferences0.getString(s, ""), ((n)this.l));
                if(list0 != null) {
                    ArrayList arrayList0 = new ArrayList();
                    for(Object object0: list0) {
                        if(object0 instanceof String) {
                            arrayList0.add(object0);
                        }
                    }
                    return arrayList0;
                }
            }
        }
        return null;
    }

    @Override  // j1.f
    public void k(String s, boolean z, g g0) {
        this.t(g0).edit().putBoolean(s, z).apply();
    }

    @Override  // j1.f
    public Double l(String s, g g0) {
        SharedPreferences sharedPreferences0 = this.t(g0);
        if(sharedPreferences0.contains(s)) {
            Object object0 = J.c(sharedPreferences0.getString(s, ""), ((n)this.l));
            i.c(object0, "null cannot be cast to non-null type kotlin.Double");
            return (Double)object0;
        }
        return null;
    }

    @Override  // c1.d
    public void m(ByteBuffer byteBuffer0, U0.g g0) {
        u u0 = (u)this.l;
        String s = ((c1.w)u0.l).c(byteBuffer0).a;
        AtomicReference atomicReference0 = (AtomicReference)this.k;
        String s1 = (String)u0.k;
        c1.w w0 = (c1.w)u0.l;
        h h0 = (h)this.j;
        if(s.equals("listen")) {
            c1.g g1 = new c1.g(this);
            if(((c1.g)atomicReference0.getAndSet(g1)) != null) {
                try {
                    h0.K();
                }
                catch(RuntimeException runtimeException0) {
                    Log.e(("EventChannel#" + s1), "Failed to close existing event stream", runtimeException0);
                }
            }
            try {
                h0.N(g1);
                g0.a(w0.b(null));
            }
            catch(RuntimeException runtimeException1) {
                atomicReference0.set(null);
                Log.e(("EventChannel#" + s1), "Failed to open event stream", runtimeException1);
                g0.a(w0.f("error", runtimeException1.getMessage(), null));
            }
            return;
        }
        if(s.equals("cancel")) {
            if(((c1.g)atomicReference0.getAndSet(null)) != null) {
                try {
                    h0.K();
                    g0.a(w0.b(null));
                }
                catch(RuntimeException runtimeException2) {
                    Log.e(("EventChannel#" + s1), "Failed to close event stream", runtimeException2);
                    g0.a(w0.f("error", runtimeException2.getMessage(), null));
                }
                return;
            }
            g0.a(w0.f("error", "No active stream to cancel", null));
            return;
        }
        g0.a(null);
    }

    @Override  // j1.f
    public void n(String s, double f, g g0) {
        this.t(g0).edit().putString(s, "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu" + f).apply();
    }

    @Override  // j1.f
    public void p(String s, String s1, g g0) {
        this.t(g0).edit().putString(s, s1).apply();
    }

    @Override  // j1.f
    public void q(List list0, g g0) {
        SharedPreferences sharedPreferences0 = this.t(g0);
        SharedPreferences.Editor sharedPreferences$Editor0 = sharedPreferences0.edit();
        i.d(sharedPreferences$Editor0, "edit(...)");
        Map map0 = sharedPreferences0.getAll();
        i.d(map0, "getAll(...)");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: map0.keySet()) {
            String s = (String)object0;
            if(J.b(s, map0.get(s), (list0 == null ? null : n1.l.b0(list0)))) {
                arrayList0.add(s);
            }
        }
        Iterator iterator1 = arrayList0.iterator();
        i.d(iterator1, "iterator(...)");
        while(iterator1.hasNext()) {
            Object object1 = iterator1.next();
            i.d(object1, "next(...)");
            sharedPreferences$Editor0.remove(((String)object1));
        }
        sharedPreferences$Editor0.apply();
    }

    public Boolean r(String s) {
        Intent intent0 = new Intent("android.intent.action.VIEW");
        intent0.setData(Uri.parse(s));
        ComponentName componentName0 = intent0.resolveActivity(((Context)((s)this.k).j).getPackageManager());
        String s1 = componentName0 == null ? null : componentName0.toShortString();
        return s1 == null ? false : Boolean.valueOf(!"{com.android.fallback/com.android.fallback.Fallback}".equals(s1));
    }

    public C2.B s(T1.q q0, b2.a a0, C2.B b0) {
        O o1;
        Object object2;
        L l1;
        O o0;
        boolean z3;
        boolean z2;
        L l0;
        N1.e e1;
        boolean z1;
        C2.I i0;
        K0.c c0 = (K0.c)this.j;
        if(b0 == null) {
            i0 = C2.c.w(new Z1.c(c0, q0, false));
        }
        else {
            i0 = b0.H0();
            if(i0 == null) {
                i0 = C2.c.w(new Z1.c(c0, q0, false));
            }
        }
        T1.s s0 = q0.b;
        if(s0 != null) {
            Class class0 = Object.class;
            int v = a0.a;
            int v1 = a0.b;
            boolean z = a0.d;
            if(s0 instanceof o) {
                l2.c c1 = ((o)s0).c();
                if(!z || !c1.equals(b2.c.a)) {
                    z1 = z;
                    e1 = M1.e.b(c1, ((Z1.a)c0.i).o.l);
                    if(e1 == null) {
                        e1 = null;
                    }
                    else {
                        l2.e e2 = o2.e.g(e1);
                        HashMap hashMap0 = M1.d.k;
                        if(hashMap0.containsKey(e2)) {
                            if(v1 == 3 || v == 1) {
                                e1 = M1.e.a(e1);
                            }
                            else {
                                c2.d d0 = (c2.d)n1.l.N(q0.c());
                                E e3 = d0 instanceof E ? ((E)d0) : null;
                                if(e3 != null && e3.c() != null) {
                                    Type[] arr_type = e3.a.getUpperBounds();
                                    i.d(arr_type, "reflectType.upperBounds");
                                    if(i.a(n1.i.G(arr_type), class0)) {
                                        l2.c c2 = (l2.c)hashMap0.get(o2.e.g(e1));
                                        if(c2 == null) {
                                            throw new IllegalArgumentException("Given class " + e1 + " is not a read-only collection");
                                        }
                                        List list1 = s2.d.e(e1).i(c2).H().k();
                                        i.d(list1, "JavaToKotlinClassMapper.…ypeConstructor.parameters");
                                        Q q1 = (Q)n1.l.N(list1);
                                        if(q1 != null) {
                                            switch(q1.B()) {
                                                case 0: 
                                                case 3: {
                                                    break;
                                                }
                                                default: {
                                                    e1 = M1.e.a(e1);
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                else {
                    K1.m m0 = ((Z1.a)c0.i).p;
                    m0.getClass();
                    E1.s s1 = K1.m.e[0];
                    m0.c.getClass();
                    i.e(s1, "property");
                    l2.f f0 = l2.f.e(android.support.v4.media.session.a.e(s1.getName()));
                    z1 = true;
                    N1.g g0 = ((v2.n)((m1.d)m0.b).getValue()).d(f0, V1.b.j);
                    N1.e e0 = g0 instanceof N1.e ? ((N1.e)g0) : null;
                    if(e0 == null) {
                        l2.b b1 = new l2.b(K1.o.h, f0);
                        List list0 = n1.m.j(1);
                        e1 = m0.a.c(b1, list0);
                    }
                    else {
                        e1 = e0;
                    }
                }
                if(e1 == null) {
                    ((Z1.a)c0.i).k.getClass();
                    o.m m1 = (o.m)((Z1.a)c0.i).k.j;
                    if(m1 != null) {
                        e1 = m1.e(((o)s0));
                        goto label_66;
                    }
                    i.h("resolver");
                    throw null;
                }
            label_66:
                if(e1 != null) {
                    l0 = e1.H();
                    if(l0 == null) {
                        q0.getClass();
                        throw new UnsupportedOperationException("Type not found: " + q0.a);
                    }
                    goto label_75;
                }
                q0.getClass();
                throw new UnsupportedOperationException("Type not found: " + q0.a);
            }
            z1 = z;
            if(!(s0 instanceof T1.C)) {
                throw new IllegalStateException("Unknown classifier kind: " + s0);
            }
            Q q2 = ((Z1.f)this.k).a(((T1.C)s0));
            l0 = q2 == null ? null : q2.H();
        label_75:
            if(l0 == null) {
                return null;
            }
            if(v1 == 3) {
                z2 = false;
            }
            else if(!z1 && v != 1) {
                z2 = true;
            }
            else {
                z2 = false;
            }
            if(i.a((b0 == null ? null : b0.I0()), l0) && !q0.d() && z2) {
                return b0.P0(true);
            }
            if(q0.d()) {
                z3 = true;
            }
            else if(q0.c().isEmpty()) {
                List list2 = l0.k();
                i.d(list2, "constructor.parameters");
                z3 = list2.isEmpty() ? false : true;
            }
            else {
                z3 = false;
            }
            List list3 = l0.k();
            i.d(list3, "constructor.parameters");
            if(z3) {
                List list4 = new ArrayList(n1.o.u(list3));
                for(Object object0: list3) {
                    Q q3 = (Q)object0;
                    if(b.a.N(q3, null, a0.e)) {
                        o0 = Z.k(q3, a0);
                        l1 = l0;
                    }
                    else {
                        b2.b b2 = new b2.b(this, q3, a0, l0, q0);
                        l1 = l0;
                        C2.z z4 = new C2.z(((Z1.a)c0.i).a, b2);
                        o0 = n.e(q3, b2.a.a(a0, 0, q0.d(), null, null, 59), ((L0.a)this.l), z4);
                    }
                    ((ArrayList)list4).add(o0);
                    l0 = l1;
                }
                return C2.d.r(i0, l0, list4, z2);
            }
            if(list3.size() != q0.c().size()) {
                ArrayList arrayList0 = new ArrayList(n1.o.u(list3));
                for(Object object1: list3) {
                    String s2 = ((Q)object1).getName().b();
                    i.d(s2, "p.name.asString()");
                    arrayList0.add(new P(1, E2.i.c(E2.h.A, new String[]{s2})));
                }
                return C2.d.r(i0, l0, n1.l.Z(arrayList0), z2);
            }
            M2.q q4 = n1.l.c0(q0.c());
            ArrayList arrayList1 = new ArrayList(n1.o.u(q4));
            Iterator iterator2 = q4.iterator();
            while(((M2.b)iterator2).j.hasNext()) {
                n1.x x0 = (n1.x)((M2.b)iterator2).next();
                c2.d d1 = (c2.d)x0.b;
                Q q5 = (Q)list3.get(x0.a);
                b2.a a1 = s3.h.J(2, false, null, 7);
                i.d(q5, "parameter");
                if(d1 instanceof E) {
                    B b3 = ((E)d1).c();
                    Type[] arr_type1 = ((E)d1).a.getUpperBounds();
                    i.d(arr_type1, "reflectType.upperBounds");
                    int v2 = i.a(n1.i.G(arr_type1), class0) ? 2 : 3;
                    if(b3 == null || q5.B() != 1 && v2 != q5.B()) {
                        o1 = Z.k(q5, a1);
                    }
                    else {
                        i.e(c0, "c");
                        i.e(((E)d1), "wildcardType");
                        if(((E)d1).c() == null) {
                            throw new IllegalArgumentException("Nullability annotations on unbounded wildcards aren\'t supported");
                        }
                        Iterator iterator3 = new Z1.c(c0, ((E)d1), false).iterator();
                    alab1:
                        while(true) {
                            object2 = null;
                            if(!((M2.f)iterator3).hasNext()) {
                                break;
                            }
                            Object object3 = ((M2.f)iterator3).next();
                            O1.c c3 = (O1.c)object3;
                            l2.c[] arr_c = W1.q.b;
                            object2 = object3;
                            for(int v3 = 0; v3 < arr_c.length; ++v3) {
                                l2.c c4 = arr_c[v3];
                                if(i.a(c3.a(), c4)) {
                                    break alab1;
                                }
                            }
                        }
                        C2.x x1 = this.V(b3, s3.h.J(2, false, null, 7));
                        if(((O1.c)object2) != null) {
                            ArrayList arrayList2 = n1.l.P(x1.s(), ((O1.c)object2));
                            O1.g g1 = arrayList2.isEmpty() ? O1.h.a : new O1.j(0, arrayList2);
                            x1 = b.a.Y(x1, g1);
                        }
                        o1 = b.a.n(x1, v2, q5);
                    }
                }
                else {
                    o1 = new P(1, this.V(d1, a1));
                }
                arrayList1.add(o1);
            }
            return C2.d.r(i0, l0, n1.l.Z(arrayList1), z2);
        }
        q0.getClass();
        throw new UnsupportedOperationException("Type not found: " + q0.a);
    }

    public SharedPreferences t(g g0) {
        String s = g0.a;
        Context context0 = (Context)this.k;
        if(s == null) {
            SharedPreferences sharedPreferences0 = context0.getSharedPreferences("kzs.th000.tsdm_client_preferences", 0);
            i.b(sharedPreferences0);
            return sharedPreferences0;
        }
        SharedPreferences sharedPreferences1 = context0.getSharedPreferences(s, 0);
        i.b(sharedPreferences1);
        return sharedPreferences1;
    }

    // 去混淆评级： 低(20)
    @Override
    public String toString() {
        return this.i == 7 ? "0" + ", hidden list:" + ((ArrayList)this.l).size() : super.toString();
    }

    public static boolean u(Editable editable0, KeyEvent keyEvent0, boolean z) {
        if(KeyEvent.metaStateHasNoModifiers(keyEvent0.getMetaState())) {
            int v = Selection.getSelectionStart(editable0);
            int v1 = Selection.getSelectionEnd(editable0);
            if(v != -1 && v1 != -1 && v == v1) {
                R.y[] arr_y = (R.y[])editable0.getSpans(v, v1, R.y.class);
                if(arr_y != null && arr_y.length > 0) {
                    for(int v2 = 0; v2 < arr_y.length; ++v2) {
                        R.y y0 = arr_y[v2];
                        int v3 = editable0.getSpanStart(y0);
                        int v4 = editable0.getSpanEnd(y0);
                        if(z && v3 == v || !z && v4 == v || v > v3 && v < v4) {
                            editable0.delete(v3, v4);
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public void v(int v, io.flutter.view.d d0) {
        ((FlutterJNI)this.k).dispatchSemanticsAction(v, d0);
    }

    public void w(int v, io.flutter.view.d d0, Serializable serializable0) {
        ((FlutterJNI)this.k).dispatchSemanticsAction(v, d0, serializable0);
    }

    public static Bundle x(Map map0) {
        Bundle bundle0 = new Bundle();
        for(Object object0: map0.keySet()) {
            bundle0.putString(((String)object0), ((String)map0.get(((String)object0))));
        }
        return bundle0;
    }

    public int y(int v, int v1) {
        ArrayList arrayList0 = (ArrayList)this.l;
        int v2 = arrayList0.size();
        while(v1 < v2) {
            ((Z.a)arrayList0.get(v1)).getClass();
            ++v1;
        }
        return v;
    }

    public ColorStateList z(int v) {
        TypedArray typedArray0 = (TypedArray)this.k;
        if(typedArray0.hasValue(v)) {
            int v1 = typedArray0.getResourceId(v, 0);
            if(v1 != 0) {
                ColorStateList colorStateList0 = C.z(((Context)this.j), v1);
                return colorStateList0 == null ? typedArray0.getColorStateList(v) : colorStateList0;
            }
        }
        return typedArray0.getColorStateList(v);
    }
}

