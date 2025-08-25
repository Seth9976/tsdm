package p3;

import android.os.Handler;

public final class c extends f {
    public final Handler l;

    public c(Handler handler0, int v) {
        super("SingleThreadTaskRunnerImpl", v, 2);
        this.l = handler0;
    }

    @Override  // p3.f
    public final void d() {
        Handler handler0 = this.l;
        if(handler0 == null) {
            return;
        }
        handler0.post(this.e);
    }
}

