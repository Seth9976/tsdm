package o;

import G.r;
import G.x;
import I1.u;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import h.a;

public final class p {
    public final View a;
    public final q b;
    public int c;
    public z0 d;
    public z0 e;
    public z0 f;

    public p(View view0) {
        this.c = -1;
        this.a = view0;
        synchronized(q.class) {
            if(q.c == null) {
                q.b();
            }
        }
        this.b = q.c;
    }

    public final void a() {
        View view0 = this.a;
        Drawable drawable0 = view0.getBackground();
        if(drawable0 != null) {
            int v = Build.VERSION.SDK_INT;
            if(v <= 21) {
                if(v == 21) {
                label_8:
                    if(this.f == null) {
                        this.f = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
                    }
                    z0 z00 = this.f;
                    z00.a = null;
                    z00.d = false;
                    z00.b = null;
                    z00.c = false;
                    ColorStateList colorStateList0 = r.c(view0);
                    if(colorStateList0 != null) {
                        z00.d = true;
                        z00.a = colorStateList0;
                    }
                    PorterDuff.Mode porterDuff$Mode0 = r.d(view0);
                    if(porterDuff$Mode0 != null) {
                        z00.c = true;
                        z00.b = porterDuff$Mode0;
                    }
                    if(z00.d || z00.c) {
                        q.c(drawable0, z00, view0.getDrawableState());
                        return;
                    }
                }
            }
            else if(this.d != null) {
                goto label_8;
            }
            z0 z01 = this.e;
            if(z01 != null) {
                q.c(drawable0, z01, view0.getDrawableState());
                return;
            }
            z0 z02 = this.d;
            if(z02 != null) {
                q.c(drawable0, z02, view0.getDrawableState());
            }
        }
    }

    public final void b(AttributeSet attributeSet0, int v) {
        ColorStateList colorStateList0;
        View view0 = this.a;
        u u0 = u.J(view0.getContext(), attributeSet0, a.t, v);
        TypedArray typedArray0 = (TypedArray)u0.k;
        Context context0 = this.a.getContext();
        x.c(this.a, context0, a.t, attributeSet0, ((TypedArray)u0.k), v);
        boolean z = false;
        try {
            if(typedArray0.hasValue(0)) {
                this.c = typedArray0.getResourceId(0, -1);
                q q0 = this.b;
                Context context1 = view0.getContext();
                synchronized(q0) {
                    colorStateList0 = q0.a.i(context1, this.c);
                }
                if(colorStateList0 != null) {
                    this.d(colorStateList0);
                }
            }
            if(typedArray0.hasValue(1)) {
                ColorStateList colorStateList1 = u0.z(1);
                int v2 = Build.VERSION.SDK_INT;
                r.f(view0, colorStateList1);
                if(v2 == 21) {
                    Drawable drawable0 = view0.getBackground();
                    if(drawable0 != null && (r.c(view0) != null || r.d(view0) != null)) {
                        if(drawable0.isStateful()) {
                            drawable0.setState(view0.getDrawableState());
                        }
                        view0.setBackground(drawable0);
                    }
                }
            }
            if(typedArray0.hasValue(2)) {
                PorterDuff.Mode porterDuff$Mode0 = Q.c(typedArray0.getInt(2, -1), null);
                int v3 = Build.VERSION.SDK_INT;
                r.g(view0, porterDuff$Mode0);
                if(v3 == 21) {
                    Drawable drawable1 = view0.getBackground();
                    if(r.c(view0) != null || r.d(view0) != null) {
                        z = true;
                    }
                    if(drawable1 != null && z) {
                        if(drawable1.isStateful()) {
                            drawable1.setState(view0.getDrawableState());
                        }
                        view0.setBackground(drawable1);
                    }
                }
            }
        }
        finally {
            u0.P();
        }
    }

    public final void c(int v) {
        ColorStateList colorStateList0;
        this.c = v;
        q q0 = this.b;
        if(q0 == null) {
            colorStateList0 = null;
        }
        else {
            Context context0 = this.a.getContext();
            synchronized(q0) {
                colorStateList0 = q0.a.i(context0, v);
            }
        }
        this.d(colorStateList0);
        this.a();
    }

    public final void d(ColorStateList colorStateList0) {
        if(colorStateList0 == null) {
            this.d = null;
        }
        else {
            if(this.d == null) {
                this.d = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            this.d.a = colorStateList0;
            this.d.d = true;
        }
        this.a();
    }

    public final void e(ColorStateList colorStateList0) {
        if(this.e == null) {
            this.e = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        this.e.a = colorStateList0;
        this.e.d = true;
        this.a();
    }

    public final void f(PorterDuff.Mode porterDuff$Mode0) {
        if(this.e == null) {
            this.e = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        this.e.b = porterDuff$Mode0;
        this.e.c = true;
        this.a();
    }
}

