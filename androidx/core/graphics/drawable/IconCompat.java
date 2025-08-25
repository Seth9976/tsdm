package androidx.core.graphics.drawable;

import A.a;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources.NotFoundException;
import android.content.res.Resources;
import android.graphics.Bitmap.Config;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff.Mode;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import androidx.versionedparcelable.CustomVersionedParcelable;

public class IconCompat extends CustomVersionedParcelable {
    public int a;
    public Object b;
    public byte[] c;
    public Parcelable d;
    public int e;
    public int f;
    public ColorStateList g;
    public PorterDuff.Mode h;
    public String i;
    public String j;
    public static final PorterDuff.Mode k;

    static {
        IconCompat.k = PorterDuff.Mode.SRC_IN;
    }

    public IconCompat() {
        this.a = -1;
        this.c = null;
        this.d = null;
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.h = IconCompat.k;
        this.i = null;
    }

    public IconCompat(int v) {
        this.c = null;
        this.d = null;
        this.e = 0;
        this.f = 0;
        this.g = null;
        this.h = IconCompat.k;
        this.i = null;
        this.a = v;
    }

    public static IconCompat a(Bundle bundle0) {
        int v = bundle0.getInt("type");
        IconCompat iconCompat0 = new IconCompat(v);
        iconCompat0.e = bundle0.getInt("int1");
        iconCompat0.f = bundle0.getInt("int2");
        iconCompat0.j = bundle0.getString("string1");
        if(bundle0.containsKey("tint_list")) {
            iconCompat0.g = (ColorStateList)bundle0.getParcelable("tint_list");
        }
        if(bundle0.containsKey("tint_mode")) {
            iconCompat0.h = PorterDuff.Mode.valueOf(bundle0.getString("tint_mode"));
        }
        switch(v) {
            case 3: {
                iconCompat0.b = bundle0.getByteArray("obj");
                return iconCompat0;
            }
            case -1: 
            case 1: 
            case 5: {
                iconCompat0.b = bundle0.getParcelable("obj");
                return iconCompat0;
            }
            case 2: 
            case 4: 
            case 6: {
                iconCompat0.b = bundle0.getString("obj");
                return iconCompat0;
            }
            default: {
                Log.w("IconCompat", "Unknown type " + v);
                return null;
            }
        }
    }

    public static IconCompat b(Icon icon0) {
        icon0.getClass();
        switch(a.h(icon0)) {
            case 2: {
                return IconCompat.e(null, a.g(icon0), a.f(icon0));
            }
            case 4: {
                Uri uri0 = a.i(icon0);
                uri0.getClass();
                String s = uri0.toString();
                s.getClass();
                IconCompat iconCompat1 = new IconCompat(4);
                iconCompat1.b = s;
                return iconCompat1;
            }
            case 6: {
                Uri uri1 = a.i(icon0);
                uri1.getClass();
                String s1 = uri1.toString();
                s1.getClass();
                IconCompat iconCompat2 = new IconCompat(6);
                iconCompat2.b = s1;
                return iconCompat2;
            }
            default: {
                IconCompat iconCompat0 = new IconCompat(-1);
                iconCompat0.b = icon0;
                return iconCompat0;
            }
        }
    }

    public static Bitmap c(Bitmap bitmap0, boolean z) {
        int v = (int)(((float)Math.min(bitmap0.getWidth(), bitmap0.getHeight())) * 0.666667f);
        Bitmap bitmap1 = Bitmap.createBitmap(v, v, Bitmap.Config.ARGB_8888);
        Canvas canvas0 = new Canvas(bitmap1);
        Paint paint0 = new Paint(3);
        float f = 0.5f * ((float)v);
        if(z) {
            paint0.setColor(0);
            paint0.setShadowLayer(0.010417f * ((float)v), 0.0f, ((float)v) * 0.020833f, 0x3D000000);
            canvas0.drawCircle(f, f, 0.916667f * f, paint0);
            paint0.setShadowLayer(0.010417f * ((float)v), 0.0f, 0.0f, 0x1E000000);
            canvas0.drawCircle(f, f, 0.916667f * f, paint0);
            paint0.clearShadowLayer();
        }
        paint0.setColor(0xFF000000);
        BitmapShader bitmapShader0 = new BitmapShader(bitmap0, Shader.TileMode.CLAMP, Shader.TileMode.CLAMP);
        Matrix matrix0 = new Matrix();
        matrix0.setTranslate(((float)(-(bitmap0.getWidth() - v))) / 2.0f, ((float)(-(bitmap0.getHeight() - v))) / 2.0f);
        bitmapShader0.setLocalMatrix(matrix0);
        paint0.setShader(bitmapShader0);
        canvas0.drawCircle(f, f, 0.916667f * f, paint0);
        canvas0.setBitmap(null);
        return bitmap1;
    }

    public static IconCompat d(Bitmap bitmap0) {
        bitmap0.getClass();
        IconCompat iconCompat0 = new IconCompat(1);
        iconCompat0.b = bitmap0;
        return iconCompat0;
    }

    public static IconCompat e(Resources resources0, String s, int v) {
        s.getClass();
        if(v == 0) {
            throw new IllegalArgumentException("Drawable resource ID must not be 0");
        }
        IconCompat iconCompat0 = new IconCompat(2);
        iconCompat0.e = v;
        if(resources0 == null) {
            iconCompat0.b = s;
        }
        else {
            try {
                iconCompat0.b = resources0.getResourceName(v);
            }
            catch(Resources.NotFoundException unused_ex) {
                throw new IllegalArgumentException("Icon resource cannot be found");
            }
        }
        iconCompat0.j = s;
        return iconCompat0;
    }

    public final Bitmap f() {
        int v = this.a;
        if(v == -1 && Build.VERSION.SDK_INT >= 23) {
            return this.b instanceof Bitmap ? ((Bitmap)this.b) : null;
        }
        switch(v) {
            case 1: {
                return (Bitmap)this.b;
            }
            case 5: {
                return IconCompat.c(((Bitmap)this.b), true);
            }
            default: {
                throw new IllegalStateException("called getBitmap() on " + this);
            }
        }
    }

    public final int g() {
        int v = this.a;
        if(v == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.f(this.b);
        }
        if(v != 2) {
            throw new IllegalStateException("called getResId() on " + this);
        }
        return this.e;
    }

    public final int h() {
        return this.a != -1 || Build.VERSION.SDK_INT < 23 ? this.a : a.h(this.b);
    }

    public final Uri i() {
        int v = this.a;
        if(v == -1 && Build.VERSION.SDK_INT >= 23) {
            return a.i(this.b);
        }
        if(v != 4 && v != 6) {
            throw new IllegalStateException("called getUri() on " + this);
        }
        return Uri.parse(((String)this.b));
    }

    public final Bundle j() {
        Bundle bundle0 = new Bundle();
        switch(this.a) {
            case -1: {
                bundle0.putParcelable("obj", ((Parcelable)this.b));
                break;
            }
            case 3: {
                bundle0.putByteArray("obj", ((byte[])this.b));
                break;
            }
            case 1: 
            case 5: {
                bundle0.putParcelable("obj", ((Bitmap)this.b));
                break;
            }
            case 2: 
            case 4: 
            case 6: {
                bundle0.putString("obj", ((String)this.b));
                break;
            }
            default: {
                throw new IllegalArgumentException("Invalid icon");
            }
        }
        bundle0.putInt("type", this.a);
        bundle0.putInt("int1", this.e);
        bundle0.putInt("int2", this.f);
        bundle0.putString("string1", this.j);
        ColorStateList colorStateList0 = this.g;
        if(colorStateList0 != null) {
            bundle0.putParcelable("tint_list", colorStateList0);
        }
        PorterDuff.Mode porterDuff$Mode0 = this.h;
        if(porterDuff$Mode0 != IconCompat.k) {
            bundle0.putString("tint_mode", porterDuff$Mode0.name());
        }
        return bundle0;
    }

    public final Icon k(Context context0) {
        if(Build.VERSION.SDK_INT < 23) {
            throw new UnsupportedOperationException("This method is only supported on API level 23+");
        }
        return a.y(this, context0);
    }

    @Override
    public final String toString() {
        String s;
        if(this.a == -1) {
            return String.valueOf(this.b);
        }
        StringBuilder stringBuilder0 = new StringBuilder("Icon(typ=");
        switch(this.a) {
            case 1: {
                s = "BITMAP";
                break;
            }
            case 2: {
                s = "RESOURCE";
                break;
            }
            case 3: {
                s = "DATA";
                break;
            }
            case 4: {
                s = "URI";
                break;
            }
            case 5: {
                s = "BITMAP_MASKABLE";
                break;
            }
            case 6: {
                s = "URI_MASKABLE";
                break;
            }
            default: {
                s = "UNKNOWN";
            }
        }
        stringBuilder0.append(s);
        switch(this.a) {
            case 2: {
                stringBuilder0.append(" pkg=");
                stringBuilder0.append(this.j);
                stringBuilder0.append(" id=");
                stringBuilder0.append(String.format("0x%08x", this.g()));
                break;
            }
            case 3: {
                stringBuilder0.append(" len=");
                stringBuilder0.append(this.e);
                if(this.f != 0) {
                    stringBuilder0.append(" off=");
                    stringBuilder0.append(this.f);
                }
                break;
            }
            case 1: 
            case 5: {
                stringBuilder0.append(" size=");
                stringBuilder0.append(((Bitmap)this.b).getWidth());
                stringBuilder0.append("x");
                stringBuilder0.append(((Bitmap)this.b).getHeight());
                break;
            }
            case 4: 
            case 6: {
                stringBuilder0.append(" uri=");
                stringBuilder0.append(this.b);
            }
        }
        if(this.g != null) {
            stringBuilder0.append(" tint=");
            stringBuilder0.append(this.g);
        }
        if(this.h != IconCompat.k) {
            stringBuilder0.append(" mode=");
            stringBuilder0.append(this.h);
        }
        stringBuilder0.append(")");
        return stringBuilder0.toString();
    }
}

