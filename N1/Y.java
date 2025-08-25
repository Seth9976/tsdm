package n1;

import A2.l;
import B2.n;
import C2.I;
import C2.O;
import C2.P;
import C2.S;
import C2.T;
import C2.t;
import F0.f;
import N1.Q;
import N1.o;
import N1.z;
import S0.d;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build.VERSION;
import android.os.Environment;
import android.util.Log;
import g2.E;
import g2.f0;
import h2.a;
import h2.b;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import m2.e;
import m2.r;
import s3.h;
import y2.x;
import z1.i;
import z2.c;

public abstract class y {
    public static final long a(InputStream inputStream0, OutputStream outputStream0) {
        byte[] arr_b = new byte[0x2000];
        int v = inputStream0.read(arr_b);
        long v1 = 0L;
        while(v >= 0) {
            outputStream0.write(arr_b, 0, v);
            v1 += (long)v;
            v = inputStream0.read(arr_b);
        }
        return v1;
    }

    public static c b(l2.c c0, n n0, z z0, InputStream inputStream0) {
        E e0;
        a a1;
        a a0;
        i.e(c0, "fqName");
        i.e(z0, "module");
        try {
            a0 = h.A(inputStream0);
            a1 = a.f;
            i.e(a1, "ourVersion");
            int v = a0.c;
            int v1 = a1.c;
            int v2 = a1.b;
            int v3 = a0.b;
            if(v3 != 0) {
                if(v3 != v2 || v > v1) {
                    e0 = null;
                }
                else {
                label_14:
                    m2.h h0 = new m2.h();
                    b.a(h0);
                    E.s.getClass();
                    e e1 = new e(inputStream0);
                    Object object0 = E.s.a(e1, h0);
                    try {
                        e1.a(0);
                    }
                    catch(r r0) {
                        r0.i = (m2.a)object0;
                        throw r0;
                    }
                    m2.b.b(((m2.a)object0));
                    e0 = (E)(((m2.a)object0));
                }
            }
            else if(v2 != 0 || v != v1) {
                e0 = null;
            }
            else {
                goto label_14;
            }
        }
        catch(Throwable throwable0) {
            B.e(inputStream0, throwable0);
            throw throwable0;
        }
        inputStream0.close();
        if(e0 == null) {
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + a1 + ", actual " + a0 + ". Please update Kotlin");
        }
        return new c(c0, n0, z0, e0, a0);
    }

    public static final O c(O o0, Q q0) {
        if(q0 != null && o0.a() != 1) {
            if(q0.B() == o0.a()) {
                if(o0.c()) {
                    i.d(n.e, "NO_LOCKS");
                    l l0 = new l(o0, 26);
                    return new P(1, new C2.z(n.e, l0));
                }
                return new P(o0.b());
            }
            p2.c c0 = new p2.c(o0);
            I.j.getClass();
            return new P(1, new p2.a(o0, c0, false, I.k));
        }
        return o0;
    }

    public static final N1.n d(f0 f00) {
        switch((f00 == null ? -1 : x.b[f00.ordinal()])) {
            case 1: {
                i.d(o.d, "INTERNAL");
                return o.d;
            }
            case 2: {
                i.d(o.a, "PRIVATE");
                return o.a;
            }
            case 3: {
                i.d(o.b, "PRIVATE_TO_THIS");
                return o.b;
            }
            case 4: {
                i.d(o.c, "PROTECTED");
                return o.c;
            }
            case 5: {
                i.d(o.e, "PUBLIC");
                return o.e;
            }
            case 6: {
                i.d(o.f, "LOCAL");
                return o.f;
            }
            default: {
                i.d(o.a, "PRIVATE");
                return o.a;
            }
        }
    }

    public static String e(Context context0, String s) {
        int v = Build.VERSION.SDK_INT;
        if(v >= 0x1F && y.l(context0, null, s)) {
            return s;
        }
        if(v < 29) {
            if(!y.l(context0, null, "android.permission.ACCESS_FINE_LOCATION")) {
                return y.l(context0, null, "android.permission.ACCESS_COARSE_LOCATION") ? "android.permission.ACCESS_COARSE_LOCATION" : null;
            }
            return "android.permission.ACCESS_FINE_LOCATION";
        }
        return y.l(context0, null, "android.permission.ACCESS_FINE_LOCATION") ? "android.permission.ACCESS_FINE_LOCATION" : null;
    }

    public static int f(d d0, String s) {
        if(d0 != null && Build.VERSION.SDK_INT >= 23) {
            boolean z = d0.getSharedPreferences(s, 0).getBoolean("sp_permission_handler_permission_was_denied_before", false);
            boolean z1 = m.o(d0, s);
            if(z) {
                z1 = !z1;
            }
            if(!z && z1) {
                d0.getSharedPreferences(s, 0).edit().putBoolean("sp_permission_handler_permission_was_denied_before", true).apply();
            }
            return !z || !z1 ? 0 : 4;
        }
        return 0;
    }

    public static boolean g(Method method0, E1.c c0) {
        i.e(c0, "clazz");
        Class class0 = j.m(c0);
        return method0.getReturnType().equals(class0);
    }

    public static final HashSet h(Iterable iterable0) {
        HashSet hashSet0 = new HashSet();
        for(Object object0: iterable0) {
            Set set0 = ((v2.n)object0).e();
            if(set0 == null) {
                return null;
            }
            s.w(set0, hashSet0);
        }
        return hashSet0;
    }

    public static ArrayList i(Context context0, int v) {
        ArrayList arrayList0 = new ArrayList();
        switch(v) {
            case 1: {
                if(y.l(context0, arrayList0, "android.permission.CAMERA")) {
                    arrayList0.add("android.permission.CAMERA");
                    return arrayList0;
                }
                break;
            }
            case 2: {
                if(y.l(context0, arrayList0, "android.permission.READ_CONTACTS")) {
                    arrayList0.add("android.permission.READ_CONTACTS");
                }
                if(y.l(context0, arrayList0, "android.permission.WRITE_CONTACTS")) {
                    arrayList0.add("android.permission.WRITE_CONTACTS");
                }
                if(y.l(context0, arrayList0, "android.permission.GET_ACCOUNTS")) {
                    arrayList0.add("android.permission.GET_ACCOUNTS");
                    return arrayList0;
                }
                break;
            }
            case 3: 
            case 4: 
            case 5: {
                if(v != 4 || Build.VERSION.SDK_INT < 29) {
                    if(y.l(context0, arrayList0, "android.permission.ACCESS_COARSE_LOCATION")) {
                        arrayList0.add("android.permission.ACCESS_COARSE_LOCATION");
                    }
                    if(y.l(context0, arrayList0, "android.permission.ACCESS_FINE_LOCATION")) {
                        arrayList0.add("android.permission.ACCESS_FINE_LOCATION");
                        return arrayList0;
                    }
                }
                else if(y.l(context0, arrayList0, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                    arrayList0.add("android.permission.ACCESS_BACKGROUND_LOCATION");
                    return arrayList0;
                }
                break;
            }
            case 8: {
                if(y.l(context0, arrayList0, "android.permission.READ_PHONE_STATE")) {
                    arrayList0.add("android.permission.READ_PHONE_STATE");
                }
                int v1 = Build.VERSION.SDK_INT;
                if(v1 > 29 && y.l(context0, arrayList0, "android.permission.READ_PHONE_NUMBERS")) {
                    arrayList0.add("android.permission.READ_PHONE_NUMBERS");
                }
                if(y.l(context0, arrayList0, "android.permission.CALL_PHONE")) {
                    arrayList0.add("android.permission.CALL_PHONE");
                }
                if(y.l(context0, arrayList0, "android.permission.READ_CALL_LOG")) {
                    arrayList0.add("android.permission.READ_CALL_LOG");
                }
                if(y.l(context0, arrayList0, "android.permission.WRITE_CALL_LOG")) {
                    arrayList0.add("android.permission.WRITE_CALL_LOG");
                }
                if(y.l(context0, arrayList0, "com.android.voicemail.permission.ADD_VOICEMAIL")) {
                    arrayList0.add("com.android.voicemail.permission.ADD_VOICEMAIL");
                }
                if(y.l(context0, arrayList0, "android.permission.USE_SIP")) {
                    arrayList0.add("android.permission.USE_SIP");
                }
                if(v1 >= 26 && y.l(context0, arrayList0, "android.permission.ANSWER_PHONE_CALLS")) {
                    arrayList0.add("android.permission.ANSWER_PHONE_CALLS");
                    return arrayList0;
                }
                break;
            }
            case 9: {
                if(Build.VERSION.SDK_INT >= 33 && y.l(context0, arrayList0, "android.permission.READ_MEDIA_IMAGES")) {
                    arrayList0.add("android.permission.READ_MEDIA_IMAGES");
                    return arrayList0;
                }
                break;
            }
            case 12: {
                if(y.l(context0, arrayList0, "android.permission.BODY_SENSORS")) {
                    arrayList0.add("android.permission.BODY_SENSORS");
                    return arrayList0;
                }
                break;
            }
            case 13: {
                if(y.l(context0, arrayList0, "android.permission.SEND_SMS")) {
                    arrayList0.add("android.permission.SEND_SMS");
                }
                if(y.l(context0, arrayList0, "android.permission.RECEIVE_SMS")) {
                    arrayList0.add("android.permission.RECEIVE_SMS");
                }
                if(y.l(context0, arrayList0, "android.permission.READ_SMS")) {
                    arrayList0.add("android.permission.READ_SMS");
                }
                if(y.l(context0, arrayList0, "android.permission.RECEIVE_WAP_PUSH")) {
                    arrayList0.add("android.permission.RECEIVE_WAP_PUSH");
                }
                if(y.l(context0, arrayList0, "android.permission.RECEIVE_MMS")) {
                    arrayList0.add("android.permission.RECEIVE_MMS");
                    return arrayList0;
                }
                break;
            }
            case 7: 
            case 14: {
                if(y.l(context0, arrayList0, "android.permission.RECORD_AUDIO")) {
                    arrayList0.add("android.permission.RECORD_AUDIO");
                    return arrayList0;
                }
                break;
            }
            case 15: {
                if(y.l(context0, arrayList0, "android.permission.READ_EXTERNAL_STORAGE")) {
                    arrayList0.add("android.permission.READ_EXTERNAL_STORAGE");
                }
                if((Build.VERSION.SDK_INT < 29 || Build.VERSION.SDK_INT == 29 && Environment.isExternalStorageLegacy()) && y.l(context0, arrayList0, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                    arrayList0.add("android.permission.WRITE_EXTERNAL_STORAGE");
                    return arrayList0;
                }
                break;
            }
            case 16: {
                if(Build.VERSION.SDK_INT >= 23 && y.l(context0, arrayList0, "android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS")) {
                    arrayList0.add("android.permission.REQUEST_IGNORE_BATTERY_OPTIMIZATIONS");
                    return arrayList0;
                }
                break;
            }
            case 17: {
                if(Build.VERSION.SDK_INT >= 33 && y.l(context0, arrayList0, "android.permission.POST_NOTIFICATIONS")) {
                    arrayList0.add("android.permission.POST_NOTIFICATIONS");
                    return arrayList0;
                }
                break;
            }
            case 18: {
                if(Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                if(y.l(context0, arrayList0, "android.permission.ACCESS_MEDIA_LOCATION")) {
                    arrayList0.add("android.permission.ACCESS_MEDIA_LOCATION");
                    return arrayList0;
                }
                break;
            }
            case 19: {
                if(Build.VERSION.SDK_INT < 29) {
                    return null;
                }
                if(y.l(context0, arrayList0, "android.permission.ACTIVITY_RECOGNITION")) {
                    arrayList0.add("android.permission.ACTIVITY_RECOGNITION");
                    return arrayList0;
                }
                break;
            }
            case 6: 
            case 11: 
            case 20: {
                return null;
            }
            case 21: {
                if(y.l(context0, arrayList0, "android.permission.BLUETOOTH")) {
                    arrayList0.add("android.permission.BLUETOOTH");
                    return arrayList0;
                }
                break;
            }
            case 22: {
                if(Build.VERSION.SDK_INT >= 30 && y.l(context0, arrayList0, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    arrayList0.add("android.permission.MANAGE_EXTERNAL_STORAGE");
                    return arrayList0;
                }
                break;
            }
            case 23: {
                if(y.l(context0, arrayList0, "android.permission.SYSTEM_ALERT_WINDOW")) {
                    arrayList0.add("android.permission.SYSTEM_ALERT_WINDOW");
                    return arrayList0;
                }
                break;
            }
            case 24: {
                if(Build.VERSION.SDK_INT >= 23 && y.l(context0, arrayList0, "android.permission.REQUEST_INSTALL_PACKAGES")) {
                    arrayList0.add("android.permission.REQUEST_INSTALL_PACKAGES");
                    return arrayList0;
                }
                break;
            }
            case 27: {
                if(Build.VERSION.SDK_INT >= 23 && y.l(context0, arrayList0, "android.permission.ACCESS_NOTIFICATION_POLICY")) {
                    arrayList0.add("android.permission.ACCESS_NOTIFICATION_POLICY");
                    return arrayList0;
                }
                break;
            }
            case 28: {
                if(Build.VERSION.SDK_INT >= 0x1F) {
                    String s = y.e(context0, "android.permission.BLUETOOTH_SCAN");
                    if(s != null) {
                        arrayList0.add(s);
                        return arrayList0;
                    }
                }
                break;
            }
            case 29: {
                if(Build.VERSION.SDK_INT >= 0x1F) {
                    String s1 = y.e(context0, "android.permission.BLUETOOTH_ADVERTISE");
                    if(s1 != null) {
                        arrayList0.add(s1);
                        return arrayList0;
                    }
                }
                break;
            }
            case 30: {
                if(Build.VERSION.SDK_INT >= 0x1F) {
                    String s2 = y.e(context0, "android.permission.BLUETOOTH_CONNECT");
                    if(s2 != null) {
                        arrayList0.add(s2);
                        return arrayList0;
                    }
                }
                break;
            }
            case 0x1F: {
                if(Build.VERSION.SDK_INT >= 33 && y.l(context0, arrayList0, "android.permission.NEARBY_WIFI_DEVICES")) {
                    arrayList0.add("android.permission.NEARBY_WIFI_DEVICES");
                    return arrayList0;
                }
                break;
            }
            case 0x20: {
                if(Build.VERSION.SDK_INT >= 33 && y.l(context0, arrayList0, "android.permission.READ_MEDIA_VIDEO")) {
                    arrayList0.add("android.permission.READ_MEDIA_VIDEO");
                    return arrayList0;
                }
                break;
            }
            case 33: {
                if(Build.VERSION.SDK_INT >= 33 && y.l(context0, arrayList0, "android.permission.READ_MEDIA_AUDIO")) {
                    arrayList0.add("android.permission.READ_MEDIA_AUDIO");
                    return arrayList0;
                }
                break;
            }
            case 34: {
                if(y.l(context0, arrayList0, "android.permission.SCHEDULE_EXACT_ALARM")) {
                    arrayList0.add("android.permission.SCHEDULE_EXACT_ALARM");
                    return arrayList0;
                }
                break;
            }
            case 35: {
                if(Build.VERSION.SDK_INT >= 33 && y.l(context0, arrayList0, "android.permission.BODY_SENSORS_BACKGROUND")) {
                    arrayList0.add("android.permission.BODY_SENSORS_BACKGROUND");
                    return arrayList0;
                }
                break;
            }
            case 36: {
                if(y.l(context0, arrayList0, "android.permission.WRITE_CALENDAR")) {
                    arrayList0.add("android.permission.WRITE_CALENDAR");
                    return arrayList0;
                }
                break;
            }
            case 0: 
            case 37: {
                if(y.l(context0, arrayList0, "android.permission.WRITE_CALENDAR")) {
                    arrayList0.add("android.permission.WRITE_CALENDAR");
                }
                if(y.l(context0, arrayList0, "android.permission.READ_CALENDAR")) {
                    arrayList0.add("android.permission.READ_CALENDAR");
                    return arrayList0;
                }
                break;
            }
            default: {
                return arrayList0;
            }
        }
        return arrayList0;
    }

    public static final int j(int v, int v1, int v2) {
        if(v2 > 0) {
            if(v >= v1) {
                return v1;
            }
            int v3 = v1 % v2;
            if(v3 < 0) {
                v3 += v2;
            }
            int v4 = v % v2;
            if(v4 < 0) {
                v4 += v2;
            }
            int v5 = (v3 - v4) % v2;
            if(v5 < 0) {
                v5 += v2;
            }
            return v1 - v5;
        }
        if(v2 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        }
        if(v <= v1) {
            return v1;
        }
        int v6 = v % -v2;
        if(v6 < 0) {
            v6 -= v2;
        }
        int v7 = v1 % -v2;
        if(v7 < 0) {
            v7 -= v2;
        }
        int v8 = (v6 - v7) % -v2;
        if(v8 < 0) {
            v8 -= v2;
        }
        return v8 + v1;
    }

    public static Object k(Map map0, Comparable comparable0) {
        i.e(map0, "<this>");
        Object object0 = map0.get(comparable0);
        if(object0 == null && !map0.containsKey(comparable0)) {
            throw new NoSuchElementException("Key " + comparable0 + " is missing in the map.");
        }
        return object0;
    }

    public static boolean l(Context context0, ArrayList arrayList0, String s) {
        try {
            if(arrayList0 != null) {
                for(Object object0: arrayList0) {
                    if(((String)object0).equals(s)) {
                        return true;
                    }
                    if(false) {
                        break;
                    }
                }
            }
            if(context0 == null) {
                Log.d("permissions_handler", "Unable to detect current Activity or App Context.");
                return false;
            }
            PackageManager packageManager0 = context0.getPackageManager();
            PackageInfo packageInfo0 = Build.VERSION.SDK_INT < 33 ? packageManager0.getPackageInfo("kzs.th000.tsdm_client", 0x1000) : packageManager0.getPackageInfo("kzs.th000.tsdm_client", f.f());
            if(packageInfo0 == null) {
                Log.d("permissions_handler", "Unable to get Package info, will not be able to determine permissions to request.");
                return false;
            }
            Iterator iterator1 = new ArrayList(Arrays.asList(packageInfo0.requestedPermissions)).iterator();
            while(true) {
                if(!iterator1.hasNext()) {
                    return false;
                }
                Object object1 = iterator1.next();
                if(((String)object1).equals(s)) {
                    return true;
                }
            }
        }
        catch(Exception exception0) {
        }
        Log.d("permissions_handler", "Unable to check manifest for permission: ", exception0);
        return false;
    }

    public static HashMap m(m1.f[] arr_f) {
        HashMap hashMap0 = new HashMap(y.n(arr_f.length));
        y.r(hashMap0, arr_f);
        return hashMap0;
    }

    public static int n(int v) [...] // Inlined contents

    public static Map o(m1.f f0) {
        i.e(f0, "pair");
        Map map0 = Collections.singletonMap(f0.i, f0.j);
        i.d(map0, "singletonMap(...)");
        return map0;
    }

    public static Map p(m1.f[] arr_f) {
        if(arr_f.length > 0) {
            Map map0 = new LinkedHashMap(y.n(arr_f.length));
            y.r(((HashMap)map0), arr_f);
            return map0;
        }
        return v.i;
    }

    public static final int q(g2.z z0) {
        int v = z0 == null ? -1 : x.a[z0.ordinal()];
        switch(v) {
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            default: {
                return v != 3 && v != 4 ? 1 : 2;
            }
        }
    }

    public static final void r(HashMap hashMap0, m1.f[] arr_f) {
        for(int v = 0; v < arr_f.length; ++v) {
            m1.f f0 = arr_f[v];
            hashMap0.put(f0.i, f0.j);
        }
    }

    public static Integer s(HashSet hashSet0) {
        if(hashSet0.contains(4)) {
            return 4;
        }
        if(hashSet0.contains(2)) {
            return 2;
        }
        if(hashSet0.contains(0)) {
            return 0;
        }
        return hashSet0.contains(3) ? 3 : 1;
    }

    public static Map t(List list0) {
        Map map0 = v.i;
        switch(list0.size()) {
            case 0: {
                return map0;
            }
            case 1: {
                return y.o(((m1.f)list0.get(0)));
            }
            default: {
                Map map1 = new LinkedHashMap(y.n(list0.size()));
                for(Object object0: list0) {
                    map1.put(((m1.f)object0).i, ((m1.f)object0).j);
                }
                return map1;
            }
        }
    }

    public static int u(d d0, String s, int v) {
        return v == -1 ? y.f(d0, s) : 1;
    }

    public static final boolean v(String s, y1.a a0) {
        try {
            boolean z = ((Boolean)a0.d()).booleanValue();
            if(!z && s != null) {
                Log.e("ReflectionGuard", s);
                return false;
            }
            return z;
        }
        catch(ClassNotFoundException unused_ex) {
            if(s == null) {
                s = "";
            }
            Log.e("ReflectionGuard", "ClassNotFound: " + s);
            return false;
        }
        catch(NoSuchMethodException unused_ex) {
            if(s == null) {
                s = "";
            }
            Log.e("ReflectionGuard", "NoSuchMethod: " + s);
            return false;
        }
    }

    public static T w(T t0) {
        if(t0 instanceof t) {
            O[] arr_o = ((t)t0).c;
            i.e(arr_o, "<this>");
            Q[] arr_q = ((t)t0).b;
            i.e(arr_q, "other");
            int v = Math.min(arr_o.length, arr_q.length);
            ArrayList arrayList0 = new ArrayList(v);
            for(int v1 = 0; v1 < v; ++v1) {
                arrayList0.add(new m1.f(arr_o[v1], arr_q[v1]));
            }
            ArrayList arrayList1 = new ArrayList(n1.o.u(arrayList0));
            for(Object object0: arrayList0) {
                arrayList1.add(y.c(((O)((m1.f)object0).i), ((Q)((m1.f)object0).j)));
            }
            return new t(arr_q, ((O[])arrayList1.toArray(new O[0])), true);
        }
        return new S(t0, 1);
    }
}

