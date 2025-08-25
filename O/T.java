package o;

import E1.C;
import G.x;
import I1.u;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.widget.ImageView;
import h.a;

public final class t {
    public final ImageView a;
    public z0 b;
    public z0 c;
    public int d;

    public t(ImageView imageView0) {
        this.d = 0;
        this.a = imageView0;
    }

    public final void a() {
        ImageView imageView0 = this.a;
        Drawable drawable0 = imageView0.getDrawable();
        if(drawable0 != null) {
            Q.a(drawable0);
        }
        if(drawable0 != null) {
            if(Build.VERSION.SDK_INT <= 21 && Build.VERSION.SDK_INT == 21) {
                if(this.c == null) {
                    this.c = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
                }
                z0 z00 = this.c;
                z00.a = null;
                z00.d = false;
                z00.b = null;
                z00.c = false;
                ColorStateList colorStateList0 = imageView0.getImageTintList();
                if(colorStateList0 != null) {
                    z00.d = true;
                    z00.a = colorStateList0;
                }
                PorterDuff.Mode porterDuff$Mode0 = imageView0.getImageTintMode();
                if(porterDuff$Mode0 != null) {
                    z00.c = true;
                    z00.b = porterDuff$Mode0;
                }
                if(z00.d || z00.c) {
                    q.c(drawable0, z00, imageView0.getDrawableState());
                    return;
                }
            }
            z0 z01 = this.b;
            if(z01 != null) {
                q.c(drawable0, z01, imageView0.getDrawableState());
            }
        }
    }

    public final void b(int v) {
        Drawable drawable0;
        ImageView imageView0 = this.a;
        u u0 = u.J(imageView0.getContext(), null, a.e, v);
        x.c(imageView0, imageView0.getContext(), a.e, null, ((TypedArray)u0.k), v);
        try {
            drawable0 = imageView0.getDrawable();
        }
        catch(Throwable throwable0) {
            u0.P();
            throw throwable0;
        }
        TypedArray typedArray0 = (TypedArray)u0.k;
        try {
            if(drawable0 == null) {
                int v1 = typedArray0.getResourceId(1, -1);
                if(v1 != -1) {
                    drawable0 = C.A(imageView0.getContext(), v1);
                    if(drawable0 != null) {
                        imageView0.setImageDrawable(drawable0);
                    }
                }
            }
            if(drawable0 != null) {
                Q.a(drawable0);
            }
            if(typedArray0.hasValue(2)) {
                ColorStateList colorStateList0 = u0.z(2);
                int v2 = Build.VERSION.SDK_INT;
                imageView0.setImageTintList(colorStateList0);
                if(v2 == 21) {
                    Drawable drawable1 = imageView0.getDrawable();
                    if(drawable1 != null && imageView0.getImageTintList() != null) {
                        if(drawable1.isStateful()) {
                            drawable1.setState(imageView0.getDrawableState());
                        }
                        imageView0.setImageDrawable(drawable1);
                    }
                }
            }
            if(typedArray0.hasValue(3)) {
                PorterDuff.Mode porterDuff$Mode0 = Q.c(typedArray0.getInt(3, -1), null);
                int v3 = Build.VERSION.SDK_INT;
                imageView0.setImageTintMode(porterDuff$Mode0);
                if(v3 == 21) {
                    Drawable drawable2 = imageView0.getDrawable();
                    if(drawable2 != null && imageView0.getImageTintList() != null) {
                        if(drawable2.isStateful()) {
                            drawable2.setState(imageView0.getDrawableState());
                        }
                        imageView0.setImageDrawable(drawable2);
                    }
                }
            }
        }
        catch(Throwable throwable0) {
            u0.P();
            throw throwable0;
        }
        u0.P();
    }
}

