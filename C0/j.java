package c0;

import android.content.res.ColorStateList;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Join;

public final class j extends m {
    public G0.j d;
    public float e;
    public G0.j f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public Paint.Cap l;
    public Paint.Join m;
    public float n;

    // 去混淆评级： 低(20)
    @Override  // c0.l
    public final boolean a() {
        return this.f.d() || this.d.d();
    }

    @Override  // c0.l
    public final boolean b(int[] arr_v) {
        int v2;
        G0.j j0 = this.f;
        int v = 0;
        if(j0.d()) {
            ColorStateList colorStateList0 = (ColorStateList)j0.c;
            int v1 = colorStateList0.getColorForState(arr_v, colorStateList0.getDefaultColor());
            if(v1 == j0.a) {
                v2 = 0;
            }
            else {
                j0.a = v1;
                v2 = 1;
            }
        }
        else {
            v2 = 0;
        }
        G0.j j1 = this.d;
        if(j1.d()) {
            ColorStateList colorStateList1 = (ColorStateList)j1.c;
            int v3 = colorStateList1.getColorForState(arr_v, colorStateList1.getDefaultColor());
            if(v3 != j1.a) {
                j1.a = v3;
                v = 1;
            }
        }
        return v2 | v;
    }

    public float getFillAlpha() {
        return this.h;
    }

    public int getFillColor() {
        return this.f.a;
    }

    public float getStrokeAlpha() {
        return this.g;
    }

    public int getStrokeColor() {
        return this.d.a;
    }

    public float getStrokeWidth() {
        return this.e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.k;
    }

    public float getTrimPathStart() {
        return this.i;
    }

    public void setFillAlpha(float f) {
        this.h = f;
    }

    public void setFillColor(int v) {
        this.f.a = v;
    }

    public void setStrokeAlpha(float f) {
        this.g = f;
    }

    public void setStrokeColor(int v) {
        this.d.a = v;
    }

    public void setStrokeWidth(float f) {
        this.e = f;
    }

    public void setTrimPathEnd(float f) {
        this.j = f;
    }

    public void setTrimPathOffset(float f) {
        this.k = f;
    }

    public void setTrimPathStart(float f) {
        this.i = f;
    }
}

