package z;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel.MapMode;
import java.nio.channels.FileChannel;
import java.util.List;
import jeb.synthetic.FIN;
import n1.j;
import n1.m;
import y.e;
import y.f;

public final class g extends j {
    public static final Class a;
    public static final Constructor b;
    public static final Method c;
    public static final Method d;

    static {
        Method method1;
        Method method0;
        Constructor constructor0;
        Class class0;
        try {
            class0 = Class.forName("android.graphics.FontFamily");
            constructor0 = class0.getConstructor();
            method0 = class0.getMethod("addFontWeightStyle", ByteBuffer.class, Integer.TYPE, List.class, Integer.TYPE, Boolean.TYPE);
            Class class1 = Array.newInstance(class0, 1).getClass();
            method1 = Typeface.class.getMethod("createFromFamiliesWithDefault", class1);
        }
        catch(ClassNotFoundException | NoSuchMethodException exception0) {
            Log.e("TypefaceCompatApi24Impl", exception0.getClass().getName(), exception0);
            class0 = null;
            method1 = null;
            constructor0 = null;
            method0 = null;
        }
        g.b = constructor0;
        g.a = class0;
        g.c = method0;
        g.d = method1;
    }

    @Override  // n1.j
    public final Typeface f(Context context0, e e0, Resources resources0, int v) {
        ByteBuffer byteBuffer0;
        Throwable throwable2;
        Object object0;
        try {
            object0 = g.b.newInstance();
        }
        catch(IllegalAccessException | InstantiationException | InvocationTargetException unused_ex) {
            object0 = null;
        }
        if(object0 != null) {
            f[] arr_f = e0.a;
            for(int v1 = 0; v1 < arr_f.length; ++v1) {
                f f0 = arr_f[v1];
                int v2 = f0.f;
                File file0 = m.i(context0);
                if(file0 == null) {
                    byteBuffer0 = null;
                }
                else {
                    int v3 = FIN.finallyOpen$NT();
                    if(m.d(file0, resources0, v2)) {
                        try {
                            FileInputStream fileInputStream0 = new FileInputStream(file0);
                            try {
                                FileChannel fileChannel0 = fileInputStream0.getChannel();
                                long v4 = fileChannel0.size();
                                byteBuffer0 = fileChannel0.map(FileChannel.MapMode.READ_ONLY, 0L, v4);
                            }
                            catch(Throwable throwable0) {
                                try {
                                    throwable2 = throwable0;
                                    fileInputStream0.close();
                                }
                                catch(Throwable throwable1) {
                                    throwable2.addSuppressed(throwable1);
                                }
                                FIN.finallyExec$NT(v3);
                                throw throwable2;
                            }
                            fileInputStream0.close();
                        }
                        catch(IOException unused_ex) {
                            byteBuffer0 = null;
                        }
                        FIN.finallyCodeBegin$NT(v3);
                        file0.delete();
                        FIN.finallyCodeEnd$NT(v3);
                    }
                    else {
                        FIN.finallyExec$NT(v3);
                        byteBuffer0 = null;
                    }
                }
                if(byteBuffer0 == null || !g.x(object0, byteBuffer0, f0.e, f0.b, f0.c)) {
                    return null;
                }
            }
            return g.y(object0);
        }
        return null;
    }

    @Override  // n1.j
    public final Typeface g(Context context0, D.m[] arr_m, int v) {
        Object object0;
        try {
            object0 = g.b.newInstance();
        }
        catch(IllegalAccessException | InstantiationException | InvocationTargetException unused_ex) {
            object0 = null;
        }
        if(object0 != null) {
            s.j j0 = new s.j(0);
            for(int v1 = 0; v1 < arr_m.length; ++v1) {
                D.m m0 = arr_m[v1];
                Uri uri0 = m0.a;
                ByteBuffer byteBuffer0 = (ByteBuffer)j0.get(uri0);
                if(byteBuffer0 == null) {
                    byteBuffer0 = m.k(context0, uri0);
                    j0.put(uri0, byteBuffer0);
                }
                if(byteBuffer0 == null || !g.x(object0, byteBuffer0, m0.b, m0.c, m0.d)) {
                    return null;
                }
            }
            Typeface typeface0 = g.y(object0);
            return typeface0 == null ? null : Typeface.create(typeface0, v);
        }
        return null;
    }

    public static boolean x(Object object0, ByteBuffer byteBuffer0, int v, int v1, boolean z) {
        try {
            return ((Boolean)g.c.invoke(object0, byteBuffer0, v, null, v1, Boolean.valueOf(z))).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return false;
        }
    }

    public static Typeface y(Object object0) {
        try {
            Object object1 = Array.newInstance(g.a, 1);
            Array.set(object1, 0, object0);
            return (Typeface)g.d.invoke(null, object1);
        }
        catch(IllegalAccessException | InvocationTargetException unused_ex) {
            return null;
        }
    }
}

