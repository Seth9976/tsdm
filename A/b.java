package a;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import z1.i;

public final class b extends Handler {
    public final d a;

    public b(d d0, Looper looper0) {
        this.a = d0;
        super(looper0);
    }

    @Override  // android.os.Handler
    public final void handleMessage(Message message0) {
        i.e(message0, "msg");
        super.handleMessage(message0);
        if(message0.what == 1) {
            this.a.e.l(this.a.a);
        }
    }
}

