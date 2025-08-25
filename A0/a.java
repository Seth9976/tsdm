package a0;

import O2.p;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Trace;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

public final class a {
    public final HashMap a;
    public final HashSet b;
    public final Context c;
    public static volatile a d;
    public static final Object e;

    static {
        a.e = new Object();
    }

    public a(Context context0) {
        this.c = context0.getApplicationContext();
        this.b = new HashSet();
        this.a = new HashMap();
    }

    public final void a(Bundle bundle0) {
        if(bundle0 == null) {
            return;
        }
        else {
            try {
                HashSet hashSet0 = new HashSet();
                Iterator iterator0 = bundle0.keySet().iterator();
                while(true) {
                    boolean z = iterator0.hasNext();
                    HashSet hashSet1 = this.b;
                    if(!z) {
                        break;
                    }
                    Object object0 = iterator0.next();
                    String s = (String)object0;
                    if("androidx.startup".equals(bundle0.getString(s, null))) {
                        Class class0 = Class.forName(s);
                        if(b.class.isAssignableFrom(class0)) {
                            hashSet1.add(class0);
                        }
                    }
                }
                for(Object object1: hashSet1) {
                    this.b(((Class)object1), hashSet0);
                }
                return;
            }
            catch(ClassNotFoundException classNotFoundException0) {
            }
        }
        throw new p(classNotFoundException0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
    }

    public final Object b(Class class0, HashSet hashSet0) {
        Object object1;
        boolean z;
        if(Build.VERSION.SDK_INT >= 29) {
            z = b0.a.c();
        }
        else {
            try {
                Class class1 = Trace.class;
                if(b.a.c == null) {
                    b.a.b = class1.getField("TRACE_TAG_APP").getLong(null);
                    b.a.c = class1.getMethod("isTagEnabled", Long.TYPE);
                }
                z = ((Boolean)b.a.c.invoke(null, b.a.b)).booleanValue();
                goto label_12;
            }
            catch(Exception exception0) {
            }
            b.a.M("isTagEnabled", exception0);
            z = false;
        }
    label_12:
        try {
            if(z) {
                Trace.beginSection(b.a.l0(class0.getSimpleName()));
            }
            if(!hashSet0.contains(class0)) {
                HashMap hashMap0 = this.a;
                if(hashMap0.containsKey(class0)) {
                    object1 = hashMap0.get(class0);
                }
                else {
                    hashSet0.add(class0);
                    try {
                        b b0 = (b)class0.getDeclaredConstructor().newInstance();
                        List list0 = b0.a();
                        if(!list0.isEmpty()) {
                            for(Object object0: list0) {
                                Class class2 = (Class)object0;
                                if(!hashMap0.containsKey(class2)) {
                                    this.b(class2, hashSet0);
                                }
                            }
                        }
                        object1 = b0.b(this.c);
                        hashSet0.remove(class0);
                        hashMap0.put(class0, object1);
                        return object1;
                    }
                    catch(Throwable throwable0) {
                    }
                    throw new p(throwable0);  // 初始化器: Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V
                }
                return object1;
            }
        }
        finally {
            Trace.endSection();
        }
        throw new IllegalStateException("Cannot initialize " + class0.getName() + ". Cycle detected.");
    }

    public static a c(Context context0) {
        if(a.d == null) {
            Object object0 = a.e;
            synchronized(object0) {
                if(a.d == null) {
                    a.d = new a(context0);
                }
            }
        }
        return a.d;
    }
}

