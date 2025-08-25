package s3;

import j..util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import q3.a;
import q3.b;

public final class f implements a {
    public volatile boolean i;
    public final ConcurrentHashMap j;
    public final LinkedBlockingQueue k;

    public f() {
        this.i = false;
        this.j = new ConcurrentHashMap();
        this.k = new LinkedBlockingQueue();
    }

    @Override  // q3.a
    public final b b(String s) {
        synchronized(this) {
            b b0 = (e)this.j.get(s);
            if(b0 == null) {
                b0 = new e(s, this.k, this.i);
                this.j.put(s, b0);
            }
            return b0;
        }
    }
}

