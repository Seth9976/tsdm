package G0;

import F0.l;
import H0.c;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;

public final class m implements Runnable {
    public final boolean i;
    public final String j;
    public final l k;
    public final Boolean l;
    public final e m;
    public final c1.m n;
    public final boolean o;
    public final int p;

    public m(boolean z, String s, l l0, Boolean boolean0, e e0, c1.m m0, boolean z1, int v) {
        this.i = z;
        this.j = s;
        this.k = l0;
        this.l = boolean0;
        this.m = e0;
        this.n = m0;
        this.o = z1;
        this.p = v;
    }

    @Override
    public final void run() {
        String s = this.j;
        l l0 = this.k;
        Boolean boolean0 = this.l;
        e e0 = this.m;
        c1.m m0 = this.n;
        boolean z = this.o;
        int v = this.p;
        synchronized(o.n) {
            if(!this.i) {
                File file0 = new File(new File(s).getParent());
                if(!file0.exists() && !file0.mkdirs() && !file0.exists()) {
                    l0.a("sqlite_error", "open_failed " + s, null);
                    return;
                }
            }
            try {
                if(Boolean.TRUE.equals(boolean0)) {
                    d d0 = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
                    e0.i = SQLiteDatabase.openDatabase(e0.b, null, 1, d0);
                }
                else {
                    e0.k();
                }
            }
            catch(Exception exception0) {
                e0.i(exception0, new c(m0, l0));
                return;
            }
            synchronized(o.m) {
                if(z) {
                    o.k.put(s, v);
                }
                o.l.put(v, e0);
            }
            if(e0.d >= 1) {
                Log.d("Sqflite", e0.h() + "opened " + v + " " + s);
            }
        }
        l0.b(o.c(v, false, false));
    }
}

