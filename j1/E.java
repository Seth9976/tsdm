package j1;

import A2.m;
import a;
import c1.f;
import c1.l;
import m1.j;
import z1.i;
import z2.d;

public final class e {
    public static final e a;
    public static final j b;

    static {
        e.a = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
        e.b = new j(new a(3));
    }

    public static l a() {
        return (l)e.b.getValue();
    }

    public static void b(f f0, j1.f f1, String s) {
        i.e(f0, "binaryMessenger");
        String s1 = s.length() <= 0 ? "" : "." + s;
        d d0 = f0.A();
        m m0 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setBool" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m0.h(null);
        }
        else {
            m0.h(new j1.d(f1, 6));
        }
        m m1 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setString" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m1.h(null);
        }
        else {
            m1.h(new j1.d(f1, 12));
        }
        m m2 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setInt" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m2.h(null);
        }
        else {
            m2.h(new j1.d(f1, 13));
        }
        m m3 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDouble" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m3.h(null);
        }
        else {
            m3.h(new j1.d(f1, 14));
        }
        m m4 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setEncodedStringList" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m4.h(null);
        }
        else {
            m4.h(new j1.d(f1, 0));
        }
        m m5 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.setDeprecatedStringList" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m5.h(null);
        }
        else {
            m5.h(new j1.d(f1, 1));
        }
        m m6 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getString" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m6.h(null);
        }
        else {
            m6.h(new j1.d(f1, 2));
        }
        m m7 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getBool" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m7.h(null);
        }
        else {
            m7.h(new j1.d(f1, 3));
        }
        m m8 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getDouble" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m8.h(null);
        }
        else {
            m8.h(new j1.d(f1, 4));
        }
        m m9 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getInt" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m9.h(null);
        }
        else {
            m9.h(new j1.d(f1, 5));
        }
        m m10 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getPlatformEncodedStringList" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m10.h(null);
        }
        else {
            m10.h(new j1.d(f1, 7));
        }
        m m11 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getStringList" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m11.h(null);
        }
        else {
            m11.h(new j1.d(f1, 8));
        }
        m m12 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.clear" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m12.h(null);
        }
        else {
            m12.h(new j1.d(f1, 9));
        }
        m m13 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getAll" + s1, e.a(), d0, 9);
        if(f1 == null) {
            m13.h(null);
        }
        else {
            m13.h(new j1.d(f1, 10));
        }
        m m14 = new m(f0, "dev.flutter.pigeon.shared_preferences_android.SharedPreferencesAsyncApi.getKeys" + s1, e.a(), d0, 9);
        if(f1 != null) {
            m14.h(new j1.d(f1, 11));
            return;
        }
        m14.h(null);
    }
}

