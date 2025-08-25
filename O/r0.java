package o;

import E1.C;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff.Mode;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable.ConstantState;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import c0.q;
import e2.d;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;
import s.g;
import s.h;
import s.j;
import s.k;
import t.a;

public final class r0 {
    public WeakHashMap a;
    public j b;
    public k c;
    public final WeakHashMap d;
    public TypedValue e;
    public boolean f;
    public d g;
    public static final PorterDuff.Mode h;
    public static r0 i;
    public static final p0 j;

    static {
        r0.h = PorterDuff.Mode.SRC_IN;
        r0.j = new p0(6);  // 初始化器: Ls/i;-><init>(I)V
    }

    public r0() {
        this.d = new WeakHashMap(0);
    }

    public final void a(String s, q0 q00) {
        if(this.b == null) {
            this.b = new j(0);
        }
        this.b.put(s, q00);
    }

    public final void b(Context context0, long v, Drawable drawable0) {
        synchronized(this) {
            Drawable.ConstantState drawable$ConstantState0 = drawable0.getConstantState();
            if(drawable$ConstantState0 != null) {
                g g0 = (g)this.d.get(context0);
                if(g0 == null) {
                    g0 = new g();
                    this.d.put(context0, g0);
                }
                g0.d(v, new WeakReference(drawable$ConstantState0));
            }
        }
    }

    public final Drawable c(Context context0, int v) {
        if(this.e == null) {
            this.e = new TypedValue();
        }
        Drawable drawable0 = null;
        TypedValue typedValue0 = this.e;
        context0.getResources().getValue(v, typedValue0, true);
        long v1 = ((long)typedValue0.assetCookie) << 0x20 | ((long)typedValue0.data);
        Drawable drawable1 = this.e(context0, v1);
        if(drawable1 != null) {
            return drawable1;
        }
        if(this.g != null) {
            switch(v) {
                case 0x7F070010: {  // drawable:abc_cab_background_top_material
                    drawable0 = new LayerDrawable(new Drawable[]{this.f(context0, 0x7F07000F), this.f(context0, 0x7F070011)});  // drawable:abc_cab_background_internal_bg
                    break;
                }
                case 0x7F070032: {  // drawable:abc_ratingbar_indicator_material
                    drawable0 = d.j(this, context0, 0x7F06003C);  // dimen:abc_star_medium
                    break;
                }
                case 0x7F070033: {  // drawable:abc_ratingbar_material
                    drawable0 = d.j(this, context0, 0x7F06003B);  // dimen:abc_star_big
                    break;
                }
                case 0x7F070034: {  // drawable:abc_ratingbar_small_material
                    drawable0 = d.j(this, context0, 0x7F06003D);  // dimen:abc_star_small
                }
            }
        }
        if(drawable0 != null) {
            drawable0.setChangingConfigurations(typedValue0.changingConfigurations);
            this.b(context0, v1, drawable0);
        }
        return drawable0;
    }

    public static r0 d() {
        synchronized(r0.class) {
            if(r0.i == null) {
                r0 r00 = new r0();
                r0.i = r00;
                r0.j(r00);
            }
            return r0.i;
        }
    }

    public final Drawable e(Context context0, long v) {
        Object object0;
        synchronized(this) {
            g g0 = (g)this.d.get(context0);
            if(g0 == null) {
                return null;
            }
            int v2 = a.b(g0.j, g0.l, v);
            if(v2 >= 0) {
                object0 = g0.k[v2];
                if(object0 == h.a) {
                    object0 = null;
                }
            }
            else {
                object0 = null;
            }
            if(((WeakReference)object0) != null) {
                Drawable.ConstantState drawable$ConstantState0 = (Drawable.ConstantState)((WeakReference)object0).get();
                if(drawable$ConstantState0 != null) {
                    return drawable$ConstantState0.newDrawable(context0.getResources());
                }
                int v3 = a.b(g0.j, g0.l, v);
                if(v3 >= 0) {
                    Object[] arr_object = g0.k;
                    Object object1 = h.a;
                    if(arr_object[v3] != object1) {
                        arr_object[v3] = object1;
                        g0.i = true;
                    }
                }
            }
            return null;
        }
    }

    public final Drawable f(Context context0, int v) {
        synchronized(this) {
            return this.g(context0, v);
        }
    }

    public final Drawable g(Context context0, int v) {
        synchronized(this) {
            if(!this.f) {
                this.f = true;
                Drawable drawable0 = this.f(context0, 0x7F07004E);  // drawable:abc_vector_test
                if(drawable0 == null || !(drawable0 instanceof q) && !"android.graphics.drawable.VectorDrawable".equals(drawable0.getClass().getName())) {
                    this.f = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            Drawable drawable1 = this.k(context0, v);
            if(drawable1 == null) {
                drawable1 = this.c(context0, v);
            }
            if(drawable1 == null) {
                drawable1 = context0.getDrawable(v);
            }
            if(drawable1 != null) {
                drawable1 = this.m(context0, v, drawable1);
            }
            if(drawable1 != null) {
                Q.a(drawable1);
            }
            return drawable1;
        }
    }

    public static PorterDuffColorFilter h(int v, PorterDuff.Mode porterDuff$Mode0) {
        synchronized(r0.class) {
            p0 p00 = r0.j;
            p00.getClass();
            int v2 = (v + 0x1F) * 0x1F;
            PorterDuffColorFilter porterDuffColorFilter0 = (PorterDuffColorFilter)p00.a(((int)(porterDuff$Mode0.hashCode() + v2)));
            if(porterDuffColorFilter0 == null) {
                porterDuffColorFilter0 = new PorterDuffColorFilter(v, porterDuff$Mode0);
                PorterDuffColorFilter porterDuffColorFilter1 = (PorterDuffColorFilter)p00.b(((int)(porterDuff$Mode0.hashCode() + v2)), porterDuffColorFilter0);
            }
            return porterDuffColorFilter0;
        }
    }

    public final ColorStateList i(Context context0, int v) {
        ColorStateList colorStateList1;
        Object object0;
        synchronized(this) {
            WeakHashMap weakHashMap0 = this.a;
            ColorStateList colorStateList0 = null;
            if(weakHashMap0 == null) {
                colorStateList1 = null;
            }
            else {
                k k0 = (k)weakHashMap0.get(context0);
                if(k0 == null) {
                    colorStateList1 = null;
                }
                else {
                    int v2 = a.a(k0.k, v, k0.i);
                    if(v2 >= 0) {
                        object0 = k0.j[v2];
                        if(object0 == h.b) {
                            object0 = null;
                        }
                    }
                    else {
                        object0 = null;
                    }
                    colorStateList1 = (ColorStateList)object0;
                }
            }
            if(colorStateList1 == null) {
                d d0 = this.g;
                if(d0 != null) {
                    colorStateList0 = d0.l(context0, v);
                }
                if(colorStateList0 != null) {
                    if(this.a == null) {
                        this.a = new WeakHashMap();
                    }
                    k k1 = (k)this.a.get(context0);
                    if(k1 == null) {
                        k1 = new k();
                        this.a.put(context0, k1);
                    }
                    k1.a(v, colorStateList0);
                }
                colorStateList1 = colorStateList0;
            }
            return colorStateList1;
        }
    }

    public static void j(r0 r00) {
        if(Build.VERSION.SDK_INT < 24) {
            r00.a("vector", new q0(3));
            r00.a("animated-vector", new q0(2));
            r00.a("animated-selector", new q0(1));
            r00.a("drawable", new q0(0));
        }
    }

    public final Drawable k(Context context0, int v) {
        Object object0;
        if(this.b != null && !this.b.isEmpty()) {
            k k0 = this.c;
            if(k0 == null) {
                this.c = new k();
            }
            else {
                int v1 = a.a(k0.k, v, k0.i);
                if(v1 >= 0) {
                    object0 = k0.j[v1];
                    if(object0 == h.b) {
                        object0 = null;
                    }
                }
                else {
                    object0 = null;
                }
                if("appcompat_skip_skip".equals(((String)object0)) || ((String)object0) != null && this.b.get(((String)object0)) == null) {
                    return null;
                }
            }
            if(this.e == null) {
                this.e = new TypedValue();
            }
            TypedValue typedValue0 = this.e;
            Resources resources0 = context0.getResources();
            resources0.getValue(v, typedValue0, true);
            long v2 = ((long)typedValue0.assetCookie) << 0x20 | ((long)typedValue0.data);
            Drawable drawable0 = this.e(context0, v2);
            if(drawable0 != null) {
                return drawable0;
            }
            if(typedValue0.string != null && typedValue0.string.toString().endsWith(".xml")) {
                try {
                    XmlResourceParser xmlResourceParser0 = resources0.getXml(v);
                    AttributeSet attributeSet0 = Xml.asAttributeSet(xmlResourceParser0);
                    do {
                        int v3 = xmlResourceParser0.next();
                    }
                    while(v3 != 1 && v3 != 2);
                    if(v3 != 2) {
                        throw new XmlPullParserException("No start tag found");
                    }
                    String s = xmlResourceParser0.getName();
                    this.c.a(v, s);
                    q0 q00 = (q0)this.b.get(s);
                    if(q00 != null) {
                        drawable0 = q00.a(context0, xmlResourceParser0, attributeSet0, context0.getTheme());
                    }
                    if(drawable0 != null) {
                        drawable0.setChangingConfigurations(typedValue0.changingConfigurations);
                        this.b(context0, v2, drawable0);
                    }
                    goto label_40;
                }
                catch(Exception exception0) {
                }
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", exception0);
            }
        label_40:
            if(drawable0 == null) {
                this.c.a(v, "appcompat_skip_skip");
            }
            return drawable0;
        }
        return null;
    }

    public final void l(d d0) {
        synchronized(this) {
            this.g = d0;
        }
    }

    public final Drawable m(Context context0, int v, Drawable drawable0) {
        PorterDuffColorFilter porterDuffColorFilter0;
        int v2;
        ColorStateList colorStateList0 = this.i(context0, v);
        if(colorStateList0 != null) {
            Drawable drawable1 = C.k0(drawable0.mutate());
            drawable1.setTintList(colorStateList0);
            PorterDuff.Mode porterDuff$Mode0 = this.g == null || v != 0x7F070041 ? null : PorterDuff.Mode.MULTIPLY;  // drawable:abc_switch_thumb_material
            if(porterDuff$Mode0 != null) {
                drawable1.setTintMode(porterDuff$Mode0);
            }
            return drawable1;
        }
        if(this.g != null) {
            switch(v) {
                case 0x7F070032:   // drawable:abc_ratingbar_indicator_material
                case 0x7F070033:   // drawable:abc_ratingbar_material
                case 0x7F070034: {  // drawable:abc_ratingbar_small_material
                    d.t(((LayerDrawable)drawable0).findDrawableByLayerId(0x1020000), x0.b(context0, 0x7F030060), o.q.b);  // attr:colorControlNormal
                    d.t(((LayerDrawable)drawable0).findDrawableByLayerId(0x102000F), x0.c(context0, 0x7F03005E), o.q.b);  // attr:colorControlActivated
                    d.t(((LayerDrawable)drawable0).findDrawableByLayerId(0x102000D), x0.c(context0, 0x7F03005E), o.q.b);  // attr:colorControlActivated
                    return drawable0;
                }
                case 0x7F07003C: {  // drawable:abc_seekbar_track_material
                    d.t(((LayerDrawable)drawable0).findDrawableByLayerId(0x1020000), x0.c(context0, 0x7F030060), o.q.b);  // attr:colorControlNormal
                    d.t(((LayerDrawable)drawable0).findDrawableByLayerId(0x102000F), x0.c(context0, 0x7F030060), o.q.b);  // attr:colorControlNormal
                    d.t(((LayerDrawable)drawable0).findDrawableByLayerId(0x102000D), x0.c(context0, 0x7F03005E), o.q.b);  // attr:colorControlActivated
                    return drawable0;
                }
            }
        }
        d d0 = this.g;
        boolean z = false;
        if(d0 != null) {
            int v1 = 0x1010031;
            PorterDuff.Mode porterDuff$Mode1 = o.q.b;
            if(d.c(((int[])d0.i), v)) {
                v2 = -1;
                z = true;
                v1 = 0x7F030060;  // attr:colorControlNormal
            }
            else if(d.c(((int[])d0.k), v)) {
                v2 = -1;
                z = true;
                v1 = 0x7F03005E;  // attr:colorControlActivated
            }
            else if(d.c(((int[])d0.l), v)) {
                porterDuff$Mode1 = PorterDuff.Mode.MULTIPLY;
                v2 = -1;
                z = true;
            }
            else {
                switch(v) {
                    case 0x7F070013: {  // drawable:abc_dialog_material_background
                        v2 = -1;
                        z = true;
                        break;
                    }
                    case 0x7F070025: {  // drawable:abc_list_divider_mtrl_alpha
                        v2 = 41;
                        z = true;
                        v1 = 0x1010030;
                        break;
                    }
                    default: {
                        v2 = -1;
                        v1 = 0;
                    }
                }
            }
            if(z) {
                Drawable drawable2 = drawable0.mutate();
                int v3 = x0.c(context0, v1);
                synchronized(o.q.class) {
                    porterDuffColorFilter0 = r0.h(v3, porterDuff$Mode1);
                }
                drawable2.setColorFilter(porterDuffColorFilter0);
                if(v2 != -1) {
                    drawable2.setAlpha(v2);
                    return drawable0;
                }
            }
        }
        return drawable0;
    }
}

