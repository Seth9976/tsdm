package z;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import jeb.synthetic.TWR;
import n1.j;
import n1.m;
import y.e;

public class f extends j {
    public static Class a = null;
    public static Constructor b = null;
    public static Method c = null;
    public static Method d = null;
    public static boolean e = false;

    @Override  // n1.j
    public Typeface f(Context context0, e e0, Resources resources0, int v) {
        int v1;
        y.f[] arr_f;
        Object object0;
        f.y();
        try {
            object0 = f.b.newInstance();
            arr_f = e0.a;
            v1 = 0;
        }
        catch(IllegalAccessException | InstantiationException | InvocationTargetException illegalAccessException0) {
            throw new RuntimeException(illegalAccessException0);
        }
        while(v1 < arr_f.length) {
            y.f f0 = arr_f[v1];
            File file0 = m.i(context0);
            if(file0 == null) {
                return null;
            }
            try {
                if(!m.d(file0, resources0, f0.f)) {
                    return null;
                }
                if(!f.x(object0, file0.getPath(), f0.b, f0.c)) {
                    return null;
                }
            }
            catch(RuntimeException unused_ex) {
                return null;
            }
            finally {
                file0.delete();
            }
            ++v1;
        }
        f.y();
        try {
            Object object1 = Array.newInstance(f.a, 1);
            Array.set(object1, 0, object0);
            return (Typeface)f.d.invoke(null, object1);
        }
        catch(IllegalAccessException | InvocationTargetException illegalAccessException1) {
            throw new RuntimeException(illegalAccessException1);
        }
    }

    @Override  // n1.j
    public Typeface g(Context context0, D.m[] arr_m, int v) {
        File file0;
        if(arr_m.length >= 1) {
            D.m m0 = this.k(arr_m, v);
            ContentResolver contentResolver0 = context0.getContentResolver();
            try(ParcelFileDescriptor parcelFileDescriptor0 = contentResolver0.openFileDescriptor(m0.a, "r", null)) {
                if(parcelFileDescriptor0 != null) {
                    try {
                        String s = Os.readlink(("/proc/self/fd/" + parcelFileDescriptor0.getFd()));
                        file0 = null;
                        if(OsConstants.S_ISREG(Os.stat(s).st_mode)) {
                            file0 = new File(s);
                        }
                    }
                    catch(ErrnoException unused_ex) {
                    }
                    if(file0 != null && file0.canRead()) {
                        return Typeface.createFromFile(file0);
                    }
                    FileInputStream fileInputStream0 = new FileInputStream(parcelFileDescriptor0.getFileDescriptor());
                    TWR.declareResource(fileInputStream0);
                    TWR.useResource$NT(fileInputStream0);
                    return this.i(context0, fileInputStream0);
                }
            }
            catch(IOException unused_ex) {
            }
        }
        return null;
    }

    public static boolean x(Object object0, String s, int v, boolean z) {
        f.y();
        try {
            return ((Boolean)f.c.invoke(object0, s, v, Boolean.valueOf(z))).booleanValue();
        }
        catch(IllegalAccessException | InvocationTargetException exception0) {
            throw new RuntimeException(exception0);
        }
    }

    public static void y() {
        Method method1;
        Method method0;
        Constructor constructor0;
        Class class0;
        if(f.e) {
            return;
        }
        try {
            f.e = true;
            class0 = Class.forName("android.graphics.FontFamily");
            constructor0 = class0.getConstructor();
            method0 = class0.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            Class class1 = Array.newInstance(class0, 1).getClass();
            method1 = Typeface.class.getMethod("createFromFamiliesWithDefault", class1);
        }
        catch(ClassNotFoundException | NoSuchMethodException exception0) {
            Log.e("TypefaceCompatApi21Impl", exception0.getClass().getName(), exception0);
            class0 = null;
            method1 = null;
            constructor0 = null;
            method0 = null;
        }
        f.b = constructor0;
        f.a = class0;
        f.c = method0;
        f.d = method1;
    }
}

