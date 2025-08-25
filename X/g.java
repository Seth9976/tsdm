package X;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class g implements Runnable {
    public final int i;
    public final Context j;

    public g(Context context0, int v) {
        this.i = v;
        this.j = context0;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            c c0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
            e.t(this.j, c0, e.a, false);
            return;
        }
        new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new g(this.j, 1));
    }
}

