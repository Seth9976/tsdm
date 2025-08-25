package d2;

import A2.m;
import c1.f;
import h1.j;
import h1.p;
import h1.t;
import i1.a;
import k1.c;
import k1.d;
import z1.i;
import z1.u;

public abstract class b {
    public static boolean a(q3.b b0, int v) {
        switch(v) {
            case 1: {
                return b0.w();
            }
            case 2: {
                return b0.e();
            }
            case 3: {
                return b0.b();
            }
            case 4: {
                return b0.f();
            }
            case 5: {
                return b0.k();
            }
            default: {
                throw null;
            }
        }
    }

    public static int b(int v) {
        switch(v) {
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            case 3: {
                return 4;
            }
            case 4: {
                return 8;
            }
            case 5: {
                return 16;
            }
            case 6: {
                return 0x20;
            }
            case 7: {
                return 0x40;
            }
            case 8: {
                return 0x80;
            }
            case 9: {
                return 0x100;
            }
            case 10: {
                return 0x200;
            }
            case 11: {
                return 0x400;
            }
            case 12: {
                return 0x800;
            }
            case 13: {
                return 0x1000;
            }
            case 14: {
                return 0x2000;
            }
            case 15: {
                return 0x4000;
            }
            case 16: {
                return 0x8000;
            }
            case 17: {
                return 0x10000;
            }
            case 18: {
                return 0x20000;
            }
            case 19: {
                return 0x40000;
            }
            case 20: {
                return 0x80000;
            }
            case 21: {
                return 0x100000;
            }
            case 22: {
                return 0x200000;
            }
            case 23: {
                return 0x400000;
            }
            case 24: {
                return 0x800000;
            }
            case 25: {
                return 0x1000000;
            }
            case 26: {
                return 0x2000000;
            }
            case 27: {
                return 0x4000000;
            }
            case 28: {
                return 0x8000000;
            }
            case 29: {
                return 0x10000000;
            }
            case 30: {
                return 0x20000000;
            }
            case 0x1F: {
                return 0x40000000;
            }
            default: {
                throw null;
            }
        }
    }

    public static String c(int v, String s) [...] // Inlined contents

    public static String d(String s, String s1) [...] // Inlined contents

    public static String e(String s, String s1, String s2) [...] // Inlined contents

    public static String f(StringBuilder stringBuilder0, String s, String s1) {
        stringBuilder0.append(s);
        stringBuilder0.append(s1);
        return stringBuilder0.toString();
    }

    public static String g(u u0, Class class0, StringBuilder stringBuilder0) {
        stringBuilder0.append(u0.b(class0));
        return stringBuilder0.toString();
    }

    public static StringBuilder h(String s, String s1, String s2) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(s1);
        stringBuilder0.append(s2);
        return stringBuilder0;
    }

    public static void i(int v, String s) {
        if(v == 0) {
            StackTraceElement[] arr_stackTraceElement = Thread.currentThread().getStackTrace();
            Class class0 = i.class;
            int v1;
            for(v1 = 0; !arr_stackTraceElement[v1].getClassName().equals("z1.i"); ++v1) {
            }
            while(arr_stackTraceElement[v1].getClassName().equals("z1.i")) {
                ++v1;
            }
            StackTraceElement stackTraceElement0 = arr_stackTraceElement[v1];
            NullPointerException nullPointerException0 = new NullPointerException("Parameter specified as non-null is null: method " + stackTraceElement0.getClassName() + "." + stackTraceElement0.getMethodName() + ", parameter " + s);
            i.g(nullPointerException0, class0.getName());
            throw nullPointerException0;
        }
    }

    public static String j(String s, String s1) [...] // Inlined contents

    public static void k(int v, String s) {
        if(v != 0) {
            return;
        }
        NullPointerException nullPointerException0 = new NullPointerException(s + " must not be null");
        i.g(nullPointerException0, "z1.i");
        throw nullPointerException0;
    }

    public static void l(f f0, I1.u u0) {
        m m0 = new m(f0, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.canLaunchUrl", c.d, null, 9);
        c c0 = c.d;
        if(u0 == null) {
            m0.h(null);
        }
        else {
            m0.h(new d(u0, 0));
        }
        m m1 = new m(f0, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.launchUrl", c0, null, 9);
        if(u0 == null) {
            m1.h(null);
        }
        else {
            m1.h(new d(u0, 1));
        }
        m m2 = new m(f0, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.openUrlInApp", c0, null, 9);
        if(u0 == null) {
            m2.h(null);
        }
        else {
            m2.h(new d(u0, 2));
        }
        m m3 = new m(f0, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.supportsCustomTabs", c0, null, 9);
        if(u0 == null) {
            m3.h(null);
        }
        else {
            m3.h(new d(u0, 3));
        }
        m m4 = new m(f0, "dev.flutter.pigeon.url_launcher_android.UrlLauncherApi.closeWebView", c0, null, 9);
        if(u0 != null) {
            m4.h(new d(u0, 4));
            return;
        }
        m4.h(null);
    }

    public static void m(f f0, j j0) {
        z2.d d0 = f0.A();
        t t0 = t.d;
        m m0 = new m(f0, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickImages", t0, d0, 9);
        if(j0 == null) {
            m0.h(null);
        }
        else {
            m0.h(new p(j0, 0));
        }
        m m1 = new m(f0, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickVideos", t0, d0, 9);
        if(j0 == null) {
            m1.h(null);
        }
        else {
            m1.h(new p(j0, 1));
        }
        m m2 = new m(f0, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.pickMedia", t0, null, 9);
        if(j0 == null) {
            m2.h(null);
        }
        else {
            m2.h(new p(j0, 2));
        }
        m m3 = new m(f0, "dev.flutter.pigeon.image_picker_android.ImagePickerApi.retrieveLostResults", t0, d0, 9);
        if(j0 != null) {
            m3.h(new p(j0, 3));
            return;
        }
        m3.h(null);
    }

    public static void n(f f0, i1.d d0) {
        z2.d d1 = f0.A();
        i1.b b0 = i1.b.d;
        m m0 = new m(f0, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getTemporaryPath", b0, d1, 9);
        if(d0 == null) {
            m0.h(null);
        }
        else {
            m0.h(new a(d0, 0));
        }
        m m1 = new m(f0, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationSupportPath", b0, f0.A(), 9);
        if(d0 == null) {
            m1.h(null);
        }
        else {
            m1.h(new a(d0, 1));
        }
        m m2 = new m(f0, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationDocumentsPath", b0, f0.A(), 9);
        if(d0 == null) {
            m2.h(null);
        }
        else {
            m2.h(new a(d0, 2));
        }
        m m3 = new m(f0, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getApplicationCachePath", b0, f0.A(), 9);
        if(d0 == null) {
            m3.h(null);
        }
        else {
            m3.h(new a(d0, 3));
        }
        m m4 = new m(f0, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePath", b0, f0.A(), 9);
        if(d0 == null) {
            m4.h(null);
        }
        else {
            m4.h(new a(d0, 4));
        }
        m m5 = new m(f0, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalCachePaths", b0, f0.A(), 9);
        if(d0 == null) {
            m5.h(null);
        }
        else {
            m5.h(new a(d0, 5));
        }
        m m6 = new m(f0, "dev.flutter.pigeon.path_provider_android.PathProviderApi.getExternalStoragePaths", b0, f0.A(), 9);
        if(d0 != null) {
            m6.h(new a(d0, 6));
            return;
        }
        m6.h(null);
    }

    public static void o(f f0, j1.a a0) {
        z2.d d0 = f0.A();
        j1.b b0 = j1.b.e;
        m m0 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.remove", b0, d0, 9);
        if(a0 == null) {
            m0.h(null);
        }
        else {
            m0.h(new j1.c(a0, 0));
        }
        m m1 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setBool", b0, d0, 9);
        if(a0 == null) {
            m1.h(null);
        }
        else {
            m1.h(new j1.c(a0, 1));
        }
        m m2 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setString", b0, d0, 9);
        if(a0 == null) {
            m2.h(null);
        }
        else {
            m2.h(new j1.c(a0, 2));
        }
        m m3 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setInt", b0, d0, 9);
        if(a0 == null) {
            m3.h(null);
        }
        else {
            m3.h(new j1.c(a0, 3));
        }
        m m4 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDouble", b0, d0, 9);
        if(a0 == null) {
            m4.h(null);
        }
        else {
            m4.h(new j1.c(a0, 4));
        }
        m m5 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setEncodedStringList", b0, d0, 9);
        if(a0 == null) {
            m5.h(null);
        }
        else {
            m5.h(new j1.c(a0, 5));
        }
        m m6 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.setDeprecatedStringList", b0, d0, 9);
        if(a0 == null) {
            m6.h(null);
        }
        else {
            m6.h(new j1.c(a0, 6));
        }
        m m7 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.clear", b0, d0, 9);
        if(a0 == null) {
            m7.h(null);
        }
        else {
            m7.h(new j1.c(a0, 7));
        }
        m m8 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesApi.getAll", b0, d0, 9);
        if(a0 != null) {
            m8.h(new j1.c(a0, 8));
            return;
        }
        m8.h(null);
    }
}

