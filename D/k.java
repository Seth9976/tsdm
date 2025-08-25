package D;

import android.content.Context;
import android.content.pm.PackageManager.NameNotFoundException;
import android.graphics.Typeface;
import android.os.Build.VERSION;
import android.os.Trace;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import s.i;
import s.j;
import z.e;

public abstract class k {
    public static final i a;
    public static final ThreadPoolExecutor b;
    public static final Object c;
    public static final j d;

    static {
        k.a = new i(16);
        o o0 = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
        ThreadPoolExecutor threadPoolExecutor0 = new ThreadPoolExecutor(0, 1, 10000L, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), o0);
        threadPoolExecutor0.allowCoreThreadTimeOut(true);
        k.b = threadPoolExecutor0;
        k.c = new Object();
        k.d = new j(0);
    }

    public static String a(int v, List list0) {
        StringBuilder stringBuilder0 = new StringBuilder();
        for(int v1 = 0; v1 < list0.size(); ++v1) {
            stringBuilder0.append(((g)list0.get(v1)).e);
            stringBuilder0.append("-");
            stringBuilder0.append(v);
            if(v1 < list0.size() - 1) {
                stringBuilder0.append(";");
            }
        }
        return stringBuilder0.toString();
    }

    public static D.j b(String s, Context context0, List list0, int v) {
        D.j j4;
        D.j j3;
        D.j j2;
        m[] arr_m1;
        Typeface typeface1;
        int v2;
        D.j j1;
        l l0;
        D.j j0;
        Trace.beginSection("getFontSync");
        i i0 = k.a;
        try {
            Typeface typeface0 = (Typeface)i0.a(s);
            if(typeface0 != null) {
                j0 = new D.j(typeface0);
                goto label_5;
            }
            l0 = f.a(context0, list0);
            goto label_12;
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
    label_5:
        Trace.endSection();
        return j0;
        try {
            try {
                l0 = f.a(context0, list0);
                goto label_12;
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
            }
            j1 = new D.j(-1);
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
        Trace.endSection();
        return j1;
        try {
        label_12:
            int v1 = l0.a;
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
        List list1 = (List)l0.b;
        switch(v1) {
            case 0: {
                goto label_17;
            }
            case 1: {
                goto label_33;
            }
            default: {
                try {
                    v2 = -3;
                    goto label_34;
                label_17:
                    m[] arr_m = (m[])list1.get(0);
                    if(arr_m == null || arr_m.length == 0) {
                        v2 = 1;
                        goto label_34;
                    label_33:
                        v2 = -2;
                    }
                    else {
                        v2 = 0;
                        for(int v3 = 0; v3 < arr_m.length; ++v3) {
                            int v4 = arr_m[v3].e;
                            if(v4 != 0) {
                                v2 = v4 >= 0 ? v4 : -3;
                                break;
                            }
                        }
                    }
                label_34:
                    if(v2 == 0) {
                        if(list1.size() <= 1 || Build.VERSION.SDK_INT < 29) {
                            goto label_42;
                        }
                        else {
                            Trace.beginSection("TypefaceCompat.createFromFontInfoWithFallback");
                            break;
                        }
                        goto label_49;
                    }
                    goto label_58;
                }
                catch(Throwable throwable0) {
                    Trace.endSection();
                    throw throwable0;
                }
            }
        }
        try {
            typeface1 = e.a.h(context0, list1, v);
            goto label_49;
        }
        catch(Throwable throwable1) {
            try {
                Trace.endSection();
                throw throwable1;
            label_42:
                arr_m1 = (m[])list1.get(0);
                Trace.beginSection("TypefaceCompat.createFromFontInfo");
            }
            catch(Throwable throwable0) {
                Trace.endSection();
                throw throwable0;
            }
        }
        try {
            typeface1 = e.a.g(context0, arr_m1, v);
            goto label_49;
        }
        catch(Throwable throwable2) {
            try {
                Trace.endSection();
                throw throwable2;
            label_49:
                Trace.endSection();
                if(typeface1 != null) {
                    i0.b(s, typeface1);
                    j2 = new D.j(typeface1);
                    goto label_53;
                }
                goto label_55;
            }
            catch(Throwable throwable0) {
                Trace.endSection();
                throw throwable0;
            }
        }
    label_53:
        Trace.endSection();
        return j2;
        try {
        label_55:
            j3 = new D.j(-3);
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
        Trace.endSection();
        return j3;
        try {
        label_58:
            j4 = new D.j(v2);
        }
        catch(Throwable throwable0) {
            Trace.endSection();
            throw throwable0;
        }
        Trace.endSection();
        return j4;
    }
}

