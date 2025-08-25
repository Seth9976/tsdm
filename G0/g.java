package G0;

import F0.j;
import android.os.Handler;
import android.os.HandlerThread;

public final class g {
    public final String a;
    public final int b;
    public HandlerThread c;
    public Handler d;
    public j e;
    public f f;

    public g(String s, int v) {
        this.a = s;
        this.b = v;
    }

    public final void a() {
        synchronized(this) {
            HandlerThread handlerThread0 = this.c;
            if(handlerThread0 != null) {
                handlerThread0.quit();
                this.c = null;
                this.d = null;
            }
        }
    }

    public final void b(j j0) {
        synchronized(this) {
            HandlerThread handlerThread0 = new HandlerThread(this.a, this.b);
            this.c = handlerThread0;
            handlerThread0.start();
            this.d = new Handler(this.c.getLooper());
            this.e = j0;
        }
    }
}

