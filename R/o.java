package R;

import Z.n;
import android.os.Trace;
import m3.i;
import org.chromium.base.ApplicationStatus;

public final class o implements Runnable {
    public final int i;

    public o(int v) {
        this.i = v;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            if(ApplicationStatus.b == null) {
                n n0 = new n(14);
                ApplicationStatus.b = n0;
                if(ApplicationStatus.c == null) {
                    ApplicationStatus.c = new i();
                }
                ApplicationStatus.c.d(n0);
            }
            return;
        }
        try {
            Trace.beginSection("EmojiCompat.EmojiCompatInitializer.run");
            if(j.k != null) {
                j.a().c();
            }
        }
        finally {
            Trace.endSection();
        }
    }
}

