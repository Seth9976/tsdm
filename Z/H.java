package z;

import D.m;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface.Builder;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import j..util.DesugarCollections;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import y.e;

public class h extends f {
    public final Class f;
    public final Constructor g;
    public final Method h;
    public final Method i;
    public final Method j;
    public final Method k;
    public final Method l;

    public h() {
        Method method4;
        Method method3;
        Method method2;
        Method method1;
        Method method0;
        Constructor constructor0;
        Class class0;
        try {
            class0 = Class.forName("android.graphics.FontFamily");
            constructor0 = class0.getConstructor();
            method0 = h.E(class0);
            method1 = class0.getMethod("addFontFromBuffer", ByteBuffer.class, Integer.TYPE, FontVariationAxis[].class, Integer.TYPE, Integer.TYPE);
            method2 = class0.getMethod("freeze");
            method3 = class0.getMethod("abortCreation");
            method4 = this.F(class0);
        }
        catch(ClassNotFoundException | NoSuchMethodException classNotFoundException0) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class " + classNotFoundException0.getClass().getName(), classNotFoundException0);
            class0 = null;
            method3 = null;
            constructor0 = null;
            method0 = null;
            method1 = null;
            method2 = null;
            method4 = null;
        }
        this.f = class0;
        this.g = constructor0;
        this.h = method0;
        this.i = method1;
        this.j = method2;
        this.k = method3;
        this.l = method4;
    }

    public final boolean A(Context context0, Object object0, String s, int v, int v1, int v2, FontVariationAxis[] arr_fontVariationAxis) {
        try {
            Object[] arr_object = {context0.getAssets(), s, 0, Boolean.FALSE, v, v1, v2, arr_fontVariationAxis};
            return ((Boolean)this.h.invoke(object0, arr_object)).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return false;
        }
    }

    public Typeface B(Object object0) {
        try {
            Object object1 = Array.newInstance(this.f, 1);
            Array.set(object1, 0, object0);
            return (Typeface)this.l.invoke(null, object1, -1, -1);
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return null;
        }
    }

    public final boolean C(Object object0) {
        try {
            return ((Boolean)this.j.invoke(object0)).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return false;
        }
    }

    public final Object D() {
        try {
            return this.g.newInstance();
        }
        catch(IllegalAccessException | InstantiationException | InvocationTargetException unused_ex) {
            return null;
        }
    }

    public static Method E(Class class0) {
        return class0.getMethod("addFontFromAssetManager", AssetManager.class, String.class, Integer.TYPE, Boolean.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, FontVariationAxis[].class);
    }

    public Method F(Class class0) {
        Class[] arr_class = {Array.newInstance(class0, 1).getClass(), Integer.TYPE, Integer.TYPE};
        Method method0 = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", arr_class);
        method0.setAccessible(true);
        return method0;
    }

    @Override  // z.f
    public final Typeface f(Context context0, e e0, Resources resources0, int v) {
        Method method0 = this.h;
        if(method0 == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if(method0 != null) {
            Object object0 = this.D();
            if(object0 != null) {
                y.f[] arr_f = e0.a;
                for(int v1 = 0; v1 < arr_f.length; ++v1) {
                    y.f f0 = arr_f[v1];
                    FontVariationAxis[] arr_fontVariationAxis = FontVariationAxis.fromFontVariationSettings(f0.d);
                    if(!this.A(context0, object0, f0.a, f0.e, f0.b, ((int)f0.c), arr_fontVariationAxis)) {
                        this.z(object0);
                        return null;
                    }
                }
                return this.C(object0) ? this.B(object0) : null;
            }
            return null;
        }
        return super.f(context0, e0, resources0, v);
    }

    @Override  // z.f
    public final Typeface g(Context context0, m[] arr_m, int v) {
        boolean z1;
        if(arr_m.length >= 1) {
            Method method0 = this.h;
            if(method0 == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            if(method0 == null) {
                m m2 = this.k(arr_m, v);
                ContentResolver contentResolver0 = context0.getContentResolver();
                try(ParcelFileDescriptor parcelFileDescriptor0 = contentResolver0.openFileDescriptor(m2.a, "r", null)) {
                    return parcelFileDescriptor0 != null ? new Typeface.Builder(parcelFileDescriptor0.getFileDescriptor()).setWeight(m2.c).setItalic(m2.d).build() : null;
                }
                catch(IOException unused_ex) {
                }
            }
            else {
                HashMap hashMap0 = new HashMap();
                for(int v1 = 0; v1 < arr_m.length; ++v1) {
                    m m0 = arr_m[v1];
                    if(m0.e == 0) {
                        Uri uri0 = m0.a;
                        if(!hashMap0.containsKey(uri0)) {
                            hashMap0.put(uri0, n1.m.k(context0, uri0));
                        }
                    }
                }
                Map map0 = DesugarCollections.unmodifiableMap(hashMap0);
                Object object0 = this.D();
                if(object0 != null) {
                    boolean z = false;
                    for(int v2 = 0; v2 < arr_m.length; ++v2) {
                        m m1 = arr_m[v2];
                        ByteBuffer byteBuffer0 = (ByteBuffer)map0.get(m1.a);
                        if(byteBuffer0 != null) {
                            try {
                                z1 = ((Boolean)this.i.invoke(object0, byteBuffer0, m1.b, null, m1.c, ((int)m1.d))).booleanValue();
                            }
                            catch(IllegalAccessException | InvocationTargetException unused_ex) {
                                z1 = false;
                            }
                            if(!z1) {
                                this.z(object0);
                                return null;
                            }
                            z = true;
                        }
                    }
                    if(!z) {
                        this.z(object0);
                        return null;
                    }
                    if(this.C(object0)) {
                        Typeface typeface0 = this.B(object0);
                        return typeface0 == null ? null : Typeface.create(typeface0, v);
                    }
                }
            }
        }
        return null;
    }

    @Override  // n1.j
    public final Typeface j(Context context0, Resources resources0, int v, String s, int v1) {
        Method method0 = this.h;
        if(method0 == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if(method0 != null) {
            Object object0 = this.D();
            if(object0 != null) {
                if(!this.A(context0, object0, s, 0, -1, -1, null)) {
                    this.z(object0);
                    return null;
                }
                return this.C(object0) ? this.B(object0) : null;
            }
            return null;
        }
        return super.j(context0, resources0, v, s, v1);
    }

    public final void z(Object object0) {
        try {
            this.k.invoke(object0);
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
        }
    }
}

