package D;

import android.content.Context;
import j..util.DesugarCollections;
import j..util.Objects;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

public final class h implements Callable {
    public final int i;
    public final String j;
    public final Context k;
    public final int l;
    public final Object m;

    public h(String s, Context context0, Object object0, int v, int v1) {
        this.i = v1;
        this.j = s;
        this.k = context0;
        this.m = object0;
        this.l = v;
        super();
    }

    @Override
    public final Object call() {
        int v = this.l;
        Object object0 = this.m;
        Context context0 = this.k;
        String s = this.j;
        if(this.i != 0) {
            try {
                return k.b(s, context0, ((List)object0), v);
            }
            catch(Throwable unused_ex) {
                return new j(-3);
            }
        }
        ArrayList arrayList0 = new ArrayList(1);
        Object object1 = new Object[]{((g)object0)}[0];
        Objects.requireNonNull(object1);
        arrayList0.add(object1);
        return k.b(s, context0, DesugarCollections.unmodifiableList(arrayList0), v);
    }
}

