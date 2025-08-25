package o;

import E1.C;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.widget.ImageButton;
import android.widget.ImageView;

public final class s extends ImageButton {
    public final p i;
    public final t j;
    public boolean k;

    public s(Context context0) {
        y0.a(context0);
        super(context0, null, 0x7F03016D);  // attr:toolbarNavigationButtonStyle
        this.k = false;
        x0.a(this, this.getContext());
        p p0 = new p(this);
        this.i = p0;
        p0.b(null, 0x7F03016D);  // attr:toolbarNavigationButtonStyle
        t t0 = new t(this);
        this.j = t0;
        t0.b(0x7F03016D);  // attr:toolbarNavigationButtonStyle
    }

    @Override  // android.widget.ImageView
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        p p0 = this.i;
        if(p0 != null) {
            p0.a();
        }
        t t0 = this.j;
        if(t0 != null) {
            t0.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        p p0 = this.i;
        if(p0 != null) {
            return p0.e == null ? null : p0.e.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        p p0 = this.i;
        if(p0 != null) {
            return p0.e == null ? null : p0.e.b;
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        t t0 = this.j;
        if(t0 != null) {
            return t0.b == null ? null : t0.b.a;
        }
        return null;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        t t0 = this.j;
        if(t0 != null) {
            return t0.b == null ? null : t0.b.b;
        }
        return null;
    }

    // 去混淆评级： 低(20)
    @Override  // android.widget.ImageView
    public final boolean hasOverlappingRendering() {
        return !(this.j.a.getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override  // android.view.View
    public void setBackgroundDrawable(Drawable drawable0) {
        super.setBackgroundDrawable(drawable0);
        p p0 = this.i;
        if(p0 != null) {
            p0.c = -1;
            p0.d(null);
            p0.a();
        }
    }

    @Override  // android.view.View
    public void setBackgroundResource(int v) {
        super.setBackgroundResource(v);
        p p0 = this.i;
        if(p0 != null) {
            p0.c(v);
        }
    }

    @Override  // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap0) {
        super.setImageBitmap(bitmap0);
        t t0 = this.j;
        if(t0 != null) {
            t0.a();
        }
    }

    @Override  // android.widget.ImageView
    public void setImageDrawable(Drawable drawable0) {
        t t0 = this.j;
        if(t0 != null && drawable0 != null && !this.k) {
            t0.d = drawable0.getLevel();
        }
        super.setImageDrawable(drawable0);
        if(t0 != null) {
            t0.a();
            if(!this.k) {
                ImageView imageView0 = t0.a;
                if(imageView0.getDrawable() != null) {
                    imageView0.getDrawable().setLevel(t0.d);
                }
            }
        }
    }

    @Override  // android.widget.ImageView
    public void setImageLevel(int v) {
        super.setImageLevel(v);
        this.k = true;
    }

    @Override  // android.widget.ImageView
    public void setImageResource(int v) {
        t t0 = this.j;
        ImageView imageView0 = t0.a;
        if(v == 0) {
            imageView0.setImageDrawable(null);
        }
        else {
            Drawable drawable0 = C.A(imageView0.getContext(), v);
            if(drawable0 != null) {
                Q.a(drawable0);
            }
            imageView0.setImageDrawable(drawable0);
        }
        t0.a();
    }

    @Override  // android.widget.ImageView
    public void setImageURI(Uri uri0) {
        super.setImageURI(uri0);
        t t0 = this.j;
        if(t0 != null) {
            t0.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList0) {
        p p0 = this.i;
        if(p0 != null) {
            p0.e(colorStateList0);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode porterDuff$Mode0) {
        p p0 = this.i;
        if(p0 != null) {
            p0.f(porterDuff$Mode0);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList0) {
        t t0 = this.j;
        if(t0 != null) {
            if(t0.b == null) {
                t0.b = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            t0.b.a = colorStateList0;
            t0.b.d = true;
            t0.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode porterDuff$Mode0) {
        t t0 = this.j;
        if(t0 != null) {
            if(t0.b == null) {
                t0.b = new z0();  // 初始化器: Ljava/lang/Object;-><init>()V
            }
            z0 z00 = t0.b;
            z00.b = porterDuff$Mode0;
            z00.c = true;
            t0.a();
        }
    }
}

