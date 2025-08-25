package G0;

import F0.l;
import Y0.a;
import Y0.b;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.Log;
import c1.m;
import c1.n;
import c1.p;
import c1.w;
import java.io.File;
import java.util.HashMap;
import java.util.Map.Entry;
import z2.d;

public class o implements b, n {
    public Context i;
    public p j;
    public static final HashMap k;
    public static final HashMap l;
    public static final Object m;
    public static final Object n;
    public static int o;
    public static String p;
    public static int q;
    public static int r;
    public static int s;
    public static h t;

    static {
        o.k = new HashMap();
        o.l = new HashMap();
        o.m = new Object();
        o.n = new Object();
        o.o = 0;
        o.q = 0;
        o.r = 1;
        o.s = 0;
    }

    public static void a(o o0, e e0) {
        o0.getClass();
        try {
            if(e0.d >= 1) {
                Log.d("Sqflite", e0.h() + "closing database ");
            }
            e0.a();
        }
        catch(Exception exception0) {
            Log.e("Sqflite", "error " + exception0 + " while closing database " + o.s);
        }
        synchronized(o.m) {
            if(o.l.isEmpty() && o.t != null) {
                if(e0.d >= 1) {
                    Log.d("Sqflite", e0.h() + "stopping thread");
                }
                o.t.b();
                o.t = null;
            }
        }
    }

    public static e b(m m0, l l0) {
        Integer integer0 = (Integer)m0.a("id");
        int v = (int)integer0;
        e e0 = (e)o.l.get(integer0);
        if(e0 != null) {
            return e0;
        }
        l0.a("sqlite_error", "database_closed " + v, null);
        return null;
    }

    public static HashMap c(int v, boolean z, boolean z1) {
        HashMap hashMap0 = new HashMap();
        hashMap0.put("id", v);
        if(z) {
            hashMap0.put("recovered", Boolean.TRUE);
        }
        if(z1) {
            hashMap0.put("recoveredInTransaction", Boolean.TRUE);
        }
        return hashMap0;
    }

    public final void d(m m0, l l0) {
        Integer integer0 = (Integer)m0.a("id");
        int v = (int)integer0;
        e e0 = o.b(m0, l0);
        if(e0 == null) {
            return;
        }
        if(e0.d >= 1) {
            Log.d("Sqflite", e0.h() + "closing " + v + " " + e0.b);
        }
        String s = e0.b;
        synchronized(o.m) {
            o.l.remove(integer0);
            if(e0.a) {
                o.k.remove(s);
            }
        }
        o.t.a(e0, new D.p(this, e0, l0));
    }

    public final void e(m m0, l l0) {
        e e0;
        String s = (String)m0.a("path");
        synchronized(o.m) {
            HashMap hashMap0 = o.k;
            Integer integer0 = (Integer)hashMap0.get(s);
            if(integer0 == null) {
                e0 = null;
            }
            else {
                HashMap hashMap1 = o.l;
                e0 = (e)hashMap1.get(integer0);
                if(e0 == null || !e0.i.isOpen()) {
                    e0 = null;
                }
                else {
                    hashMap1.remove(integer0);
                    hashMap0.remove(s);
                }
            }
        }
        G0.n n0 = new G0.n(this, e0, s, l0, 0);
        h h0 = o.t;
        if(h0 != null) {
            h0.a(e0, n0);
            return;
        }
        n0.run();
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(a a0) {
        this.i = a0.a;
        d d0 = a0.b.A();
        p p0 = new p(a0.b, "com.tekartik.sqflite", w.a, d0);
        this.j = p0;
        p0.b(this);
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(a a0) {
        this.i = null;
        this.j.b(null);
        this.j = null;
    }

    @Override  // c1.n
    public final void onMethodCall(m m0, c1.o o0) {
        int v1;
        j j0;
        m0.a.getClass();
        boolean z = false;
        switch(m0.a) {
            case "androidSetLocale": {
                e e6 = o.b(m0, ((l)o0));
                if(e6 != null) {
                    o.t.a(e6, new G0.l(m0, e6, ((l)o0)));
                    return;
                }
                break;
            }
            case "batch": {
                e e7 = o.b(m0, ((l)o0));
                if(e7 != null) {
                    o.t.a(e7, new G0.l(e7, m0, ((l)o0)));
                    return;
                }
                break;
            }
            case "closeDatabase": {
                this.d(m0, ((l)o0));
                return;
            }
            case "databaseExists": {
                String s2 = (String)m0.a("path");
                try {
                    z = new File(s2).exists();
                }
                catch(Exception unused_ex) {
                }
                ((l)o0).b(Boolean.valueOf(z));
                return;
            }
            case "debug": {
                String s1 = (String)m0.a("cmd");
                HashMap hashMap0 = new HashMap();
                if("get".equals(s1)) {
                    HashMap hashMap1 = o.l;
                    if(!hashMap1.isEmpty()) {
                        HashMap hashMap2 = new HashMap();
                        for(Object object5: hashMap1.entrySet()) {
                            e e2 = (e)((Map.Entry)object5).getValue();
                            HashMap hashMap3 = new HashMap();
                            hashMap3.put("path", e2.b);
                            hashMap3.put("singleInstance", Boolean.valueOf(e2.a));
                            int v5 = e2.d;
                            if(v5 > 0) {
                                hashMap3.put("logLevel", v5);
                            }
                            hashMap2.put(((Integer)((Map.Entry)object5).getKey()).toString(), hashMap3);
                        }
                        hashMap0.put("databases", hashMap2);
                    }
                }
                ((l)o0).b(hashMap0);
                return;
            }
            case "debugMode": {
                o.o = Boolean.TRUE.equals(m0.b) ? 1 : 0;
                ((l)o0).b(null);
                return;
            }
            case "deleteDatabase": {
                this.e(m0, ((l)o0));
                return;
            }
            case "execute": {
                e e3 = o.b(m0, ((l)o0));
                if(e3 != null) {
                    o.t.a(e3, new G0.l(m0, ((l)o0), e3, 4));
                    return;
                }
                break;
            }
            case "getDatabasesPath": {
                if(o.p == null) {
                    o.p = this.i.getDatabasePath("tekartik_sqflite.db").getParent();
                }
                ((l)o0).b(o.p);
                return;
            }
            case "getPlatformVersion": {
                ((l)o0).b("Android " + Build.VERSION.RELEASE);
                return;
            }
            case "insert": {
                e e4 = o.b(m0, ((l)o0));
                if(e4 != null) {
                    o.t.a(e4, new G0.l(m0, ((l)o0), e4, 1));
                    return;
                }
                break;
            }
            case "openDatabase": {
                String s = (String)m0.a("path");
                Boolean boolean0 = (Boolean)m0.a("readOnly");
                boolean z1 = s == null || s.equals(":memory:");
                Object object2 = m0.a("singleInstance");
                boolean z2 = !Boolean.FALSE.equals(object2) && !z1;
                if(z2) {
                    synchronized(o.m) {
                        Integer integer1 = (Integer)o.k.get(s);
                        if(integer1 != null) {
                            e e0 = (e)o.l.get(integer1);
                            if(e0 != null && e0.i.isOpen()) {
                                ((l)o0).b(o.c(((int)integer1), true, e0.j()));
                                return;
                            }
                        }
                    }
                }
                Object object4 = o.m;
                synchronized(object4) {
                    v1 = o.s + 1;
                    o.s = v1;
                }
                e e1 = new e(this.i, s, v1, z2, 0);
                synchronized(object4) {
                    if(o.t == null) {
                        int v3 = o.r;
                        int v4 = o.q;
                        if(v3 == 1) {
                            j0 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
                            j0.a = v4;
                        }
                        else {
                            j0 = new i(v3, v4);
                        }
                        o.t = j0;
                        j0.start();
                        if(e1.d >= 1) {
                            Log.d("Sqflite", e1.h() + "starting worker pool with priority " + o.q);
                        }
                    }
                    e1.h = o.t;
                    if(e1.d >= 1) {
                        Log.d("Sqflite", e1.h() + "opened " + v1 + " " + s);
                    }
                    o.t.a(e1, new G0.m(z1, s, ((l)o0), boolean0, e1, m0, z2, v1));
                }
                return;
            }
            case "options": {
                Object object0 = m0.a("androidThreadPriority");
                if(object0 != null) {
                    o.q = (int)(((Integer)object0));
                }
                Object object1 = m0.a("androidThreadCount");
                if(object1 != null && !object1.equals(o.r)) {
                    o.r = (int)(((Integer)object1));
                    h h0 = o.t;
                    if(h0 != null) {
                        h0.b();
                        o.t = null;
                    }
                }
                Integer integer0 = (Integer)m0.a("logLevel");
                if(integer0 != null) {
                    o.o = (int)integer0;
                }
                ((l)o0).b(null);
                return;
            }
            case "query": {
                e e8 = o.b(m0, ((l)o0));
                if(e8 != null) {
                    o.t.a(e8, new G0.l(m0, ((l)o0), e8, 2));
                    return;
                }
                break;
            }
            case "queryCursorNext": {
                e e9 = o.b(m0, ((l)o0));
                if(e9 != null) {
                    o.t.a(e9, new G0.l(m0, ((l)o0), e9, 0));
                    return;
                }
                break;
            }
            case "update": {
                e e5 = o.b(m0, ((l)o0));
                if(e5 != null) {
                    o.t.a(e5, new G0.l(m0, ((l)o0), e5, 5));
                    return;
                }
                break;
            }
            default: {
                ((l)o0).c();
            }
        }
    }
}

