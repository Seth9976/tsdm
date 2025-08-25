package p3;

import F0.k;
import J.N;
import android.util.Pair;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import org.chromium.base.task.PostTask;

public class f implements d {
    public final int a;
    public final String b;
    public final int c;
    public volatile long d;
    public final k e;
    public final Object f;
    public boolean g;
    public LinkedList h;
    public ArrayList i;
    public static final ReferenceQueue j;
    public static final HashSet k;

    static {
        f.j = new ReferenceQueue();
        f.k = new HashSet();
    }

    public f(String s, int v, int v1) {
        this.e = new k(this, 9);
        this.f = new Object();
        this.a = v;
        this.b = s + ".PreNativeTask.run";
        this.c = v1;
    }

    public static void a() {
        e e0;
        while((e0 = (e)f.j.poll()) != null) {
            N.MERCiIV8(e0.a);
            synchronized(f.k) {
                f.k.remove(e0);
            }
        }
    }

    public final void b() {
        long v = N.M5_IQXaH(this.c, this.a);
        synchronized(this.f) {
            LinkedList linkedList0 = this.h;
            if(linkedList0 != null) {
                for(Object object1: linkedList0) {
                    N.MGnQU$47(v, ((Runnable)object1), 0L, ((Runnable)object1).getClass().getName());
                }
                this.h = null;
            }
            ArrayList arrayList0 = this.i;
            if(arrayList0 != null) {
                for(Object object2: arrayList0) {
                    N.MGnQU$47(v, ((Runnable)((Pair)object2).first), ((long)(((Long)((Pair)object2).second))), ((Pair)object2).getClass().getName());
                }
                this.i = null;
            }
            this.d = v;
        }
        synchronized(f.k) {
            f.k.add(new e(this));
        }
        f.a();
    }

    public final void c() {
        if(this.g) {
            return;
        }
        this.g = true;
        synchronized(PostTask.a) {
            ArrayList arrayList0 = PostTask.b;
            if(arrayList0 == null) {
                this.b();
                return;
            }
            arrayList0.add(this);
        }
        this.h = new LinkedList();
        this.i = new ArrayList();
    }

    public void d() {
        PostTask.d.execute(this.e);
    }
}

