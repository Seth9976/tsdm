package j;

import E1.C;
import android.content.Context;
import android.content.res.Resources.Theme;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import c0.q;
import k.a;
import o.r0;
import org.xmlpull.v1.XmlPullParserException;

public final class e extends f implements A.e {
    public int A;
    public boolean B;
    public b v;
    public boolean w;
    public b x;
    public C y;
    public int z;

    public e(b b0, Resources resources0) {
        this.m = 0xFF;
        this.o = -1;
        this.z = -1;
        this.A = -1;
        this.d(new b(b0, this, resources0));
        this.onStateChange(this.getState());
        this.jumpToCurrentState();
    }

    @Override  // j.f
    public final void applyTheme(Resources.Theme resources$Theme0) {
        super.applyTheme(resources$Theme0);
        this.onStateChange(this.getState());
    }

    @Override  // j.f
    public final void d(b b0) {
        this.i = b0;
        int v = this.o;
        if(v >= 0) {
            Drawable drawable0 = b0.d(v);
            this.k = drawable0;
            if(drawable0 != null) {
                this.b(drawable0);
            }
        }
        this.l = null;
        this.v = b0;
        this.x = b0;
    }

    public static e e(Context context0, Resources resources0, XmlResourceParser xmlResourceParser0, AttributeSet attributeSet0, Resources.Theme resources$Theme0) {
        String s = xmlResourceParser0.getName();
        if(!s.equals("animated-selector")) {
            throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": invalid animated-selector tag " + s);
        }
        e e0 = new e(null, null);
        TypedArray typedArray0 = y.b.g(resources0, resources$Theme0, attributeSet0, k.b.a);
        e0.setVisible(typedArray0.getBoolean(1, true), true);
        b b0 = e0.x;
        b0.d |= a.b(typedArray0);
        b0.i = typedArray0.getBoolean(2, b0.i);
        b0.l = typedArray0.getBoolean(3, b0.l);
        b0.y = typedArray0.getInt(4, b0.y);
        b0.z = typedArray0.getInt(5, b0.z);
        e0.setDither(typedArray0.getBoolean(0, b0.w));
        b b1 = e0.i;
        if(resources0 == null) {
            b1.getClass();
        }
        else {
            b1.b = resources0;
            int v = resources0.getDisplayMetrics().densityDpi;
            if(v == 0) {
                v = 0xA0;
            }
            int v1 = b1.c;
            b1.c = v;
            if(v1 != v) {
                b1.m = false;
                b1.j = false;
            }
        }
        typedArray0.recycle();
        int v2 = xmlResourceParser0.getDepth();
        while(true) {
            int v3 = xmlResourceParser0.next();
            if(v3 == 1) {
                e0.onStateChange(e0.getState());
                return e0;
            }
            int v4 = xmlResourceParser0.getDepth();
            if(v4 < v2 + 1 && v3 == 3) {
                e0.onStateChange(e0.getState());
                return e0;
            }
            if(v3 != 2 || v4 > v2 + 1) {
            }
            else if(xmlResourceParser0.getName().equals("item")) {
                TypedArray typedArray1 = y.b.g(resources0, resources$Theme0, attributeSet0, k.b.b);
                int v5 = typedArray1.getResourceId(0, 0);
                int v6 = typedArray1.getResourceId(1, -1);
                Drawable drawable0 = v6 <= 0 ? null : r0.d().f(context0, v6);
                typedArray1.recycle();
                int v7 = attributeSet0.getAttributeCount();
                int[] arr_v = new int[v7];
                int v8 = 0;
                for(int v9 = 0; v9 < v7; ++v9) {
                    int v10 = attributeSet0.getAttributeNameResource(v9);
                    if(v10 != 0 && v10 != 0x10100D0 && v10 != 0x1010199) {
                        if(!attributeSet0.getAttributeBooleanValue(v9, false)) {
                            v10 = -v10;
                        }
                        arr_v[v8] = v10;
                        ++v8;
                    }
                }
                int[] arr_v1 = StateSet.trimStateSet(arr_v, v8);
                if(drawable0 == null) {
                alab1:
                    while(true) {
                        switch(xmlResourceParser0.next()) {
                            case 2: {
                                if(xmlResourceParser0.getName().equals("vector")) {
                                    drawable0 = new q();
                                    ((q)drawable0).inflate(resources0, xmlResourceParser0, attributeSet0, resources$Theme0);
                                }
                                else {
                                    drawable0 = a.a(resources0, xmlResourceParser0, attributeSet0, resources$Theme0);
                                }
                                break alab1;
                            }
                            case 4: {
                                break;
                            }
                            default: {
                                throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": <item> tag requires a \'drawable\' attribute or child tag defining a drawable");
                            }
                        }
                    }
                }
                if(drawable0 == null) {
                    throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": <item> tag requires a \'drawable\' attribute or child tag defining a drawable");
                }
                b b2 = e0.x;
                int v11 = b2.a(drawable0);
                b2.H[v11] = arr_v1;
                b2.J.c(v11, v5);
            }
            else if(xmlResourceParser0.getName().equals("transition")) {
                TypedArray typedArray2 = y.b.g(resources0, resources$Theme0, attributeSet0, k.b.c);
                int v12 = typedArray2.getResourceId(2, -1);
                int v13 = typedArray2.getResourceId(1, -1);
                int v14 = typedArray2.getResourceId(0, -1);
                Drawable drawable1 = v14 <= 0 ? null : r0.d().f(context0, v14);
                boolean z = typedArray2.getBoolean(3, false);
                typedArray2.recycle();
                if(drawable1 == null) {
                alab2:
                    while(true) {
                        switch(xmlResourceParser0.next()) {
                            case 2: {
                                if(xmlResourceParser0.getName().equals("animated-vector")) {
                                    drawable1 = new c0.e(context0);
                                    ((c0.e)drawable1).inflate(resources0, xmlResourceParser0, attributeSet0, resources$Theme0);
                                }
                                else {
                                    drawable1 = a.a(resources0, xmlResourceParser0, attributeSet0, resources$Theme0);
                                }
                                break alab2;
                            }
                            case 4: {
                                break;
                            }
                            default: {
                                throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": <transition> tag requires a \'drawable\' attribute or child tag defining a drawable");
                            }
                        }
                    }
                }
                if(drawable1 == null) {
                    throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": <transition> tag requires a \'drawable\' attribute or child tag defining a drawable");
                }
                if(v12 == -1 || v13 == -1) {
                    break;
                }
                b b3 = e0.x;
                int v15 = b3.a(drawable1);
                b3.I.a(((long)v12) << 0x20 | ((long)v13), ((long)(((long)v15) | (z ? 0x200000000L : 0L))));
                if(z) {
                    b3.I.a(((long)v13) << 0x20 | ((long)v12), ((long)(((long)v15) | 0x300000000L)));
                }
            }
        }
        throw new XmlPullParserException(xmlResourceParser0.getPositionDescription() + ": <transition> tag requires \'fromId\' & \'toId\' attributes");
    }

    public final Drawable f() {
        if(!this.w) {
            super.mutate();
            b b0 = this.v;
            b0.I = b0.I.b();
            b0.J = b0.J.b();
            this.w = true;
        }
        return this;
    }

    @Override  // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return true;
    }

    @Override  // j.f
    public final void jumpToCurrentState() {
        super.jumpToCurrentState();
        C c0 = this.y;
        if(c0 != null) {
            c0.i0();
            this.y = null;
            this.c(this.z);
            this.z = -1;
            this.A = -1;
        }
    }

    @Override  // j.f
    public final Drawable mutate() {
        if(!this.B) {
            this.f();
            b b0 = this.x;
            b0.I = b0.I.b();
            b0.J = b0.J.b();
            this.B = true;
        }
        return this;
    }

    @Override  // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] arr_v) {
        c c1;
        b b0 = this.x;
        int v = b0.f(arr_v);
        if(v < 0) {
            v = b0.f(StateSet.WILD_CARD);
        }
        int v1 = this.o;
        boolean z = false;
        if(v != v1) {
            C c0 = this.y;
            if(c0 == null) {
            label_21:
                this.y = null;
                this.A = -1;
                this.z = -1;
                b b1 = this.x;
                int v2 = b1.e(v1);
                int v3 = b1.e(v);
                if(v3 == 0 || v2 == 0) {
                label_50:
                    if(this.c(v)) {
                        z = true;
                    }
                }
                else {
                    long v4 = ((long)v3) | ((long)v2) << 0x20;
                    int v5 = (int)(((long)(((Long)b1.I.c(v4)))));
                    if(v5 >= 0) {
                        boolean z1 = (((long)(((Long)b1.I.c(v4)))) & 0x200000000L) != 0L;
                        this.c(v5);
                        Drawable drawable0 = this.k;
                        if(drawable0 instanceof AnimationDrawable) {
                            if((((long)(((Long)b1.I.c(v4)))) & 0x100000000L) != 0L) {
                                z = true;
                            }
                            c1 = new c(((AnimationDrawable)drawable0), z, z1);
                            goto label_44;
                        }
                        else if(drawable0 instanceof c0.e) {
                            c1 = new j.a(((c0.e)drawable0), 1);
                            goto label_44;
                        }
                        else {
                            if(drawable0 instanceof Animatable) {
                                c1 = new j.a(((Animatable)drawable0), 0);
                            label_44:
                                c1.h0();
                                this.y = c1;
                                this.A = v1;
                                this.z = v;
                                z = true;
                                goto label_52;
                            }
                            goto label_50;
                        }
                    }
                    else {
                        goto label_50;
                    }
                }
            }
            else if(v == this.z) {
                z = true;
            }
            else if(v == this.A && c0.j()) {
                c0.X();
                this.z = this.A;
                this.A = v;
                z = true;
            }
            else {
                v1 = this.z;
                c0.i0();
                goto label_21;
            }
        }
    label_52:
        Drawable drawable1 = this.k;
        return drawable1 != null ? drawable1.setState(arr_v) | z : z;
    }

    @Override  // j.f
    public final boolean setVisible(boolean z, boolean z1) {
        boolean z2 = super.setVisible(z, z1);
        C c0 = this.y;
        if(c0 != null && (z2 || z1)) {
            if(z) {
                c0.h0();
                return z2;
            }
            this.jumpToCurrentState();
        }
        return z2;
    }
}

