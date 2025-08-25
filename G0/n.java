package G0;

import F0.l;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import n.e;
import n.f;
import n.i;
import n.j;

public final class n implements Runnable {
    public final int i;
    public final Object j;
    public final Object k;
    public final Object l;
    public final Object m;

    public n(Object object0, Object object1, Object object2, Object object3, int v) {
        this.i = v;
        this.m = object0;
        this.j = object1;
        this.k = object2;
        this.l = object3;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            e e0 = (e)this.j;
            if(e0 != null) {
                ((f)((b1.e)this.m).j).H = true;
                e0.b.c(false);
                ((f)((b1.e)this.m).j).H = false;
            }
            j j0 = (j)this.k;
            if(j0.isEnabled() && j0.hasSubMenu()) {
                ((i)this.l).p(j0, null, 4);
            }
            return;
        }
        synchronized(o.n) {
            G0.e e1 = (G0.e)this.j;
            if(e1 != null) {
                o.a(((o)this.m), e1);
            }
            try {
                SQLiteDatabase.deleteDatabase(new File(((String)this.k)));
            }
            catch(Exception exception0) {
                Log.e("Sqflite", "error " + exception0 + " while closing database " + o.s);
            }
        }
        ((l)this.l).b(null);
    }
}

