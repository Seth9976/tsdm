package R;

import android.content.Context;
import b.a;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public final class n implements i {
    public final Context a;

    public n(Context context0, int v) {
        if(v != 1) {
            super();
            this.a = context0.getApplicationContext();
            return;
        }
        super();
        this.a = context0;
    }

    @Override  // R.i
    public void a(a a0) {
        R.a a1 = new R.a("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor0 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), a1);
        threadPoolExecutor0.allowCoreThreadTimeOut(true);
        threadPoolExecutor0.execute(new l(this, a0, threadPoolExecutor0, 0));
    }
}

