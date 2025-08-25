package w;

import Z1.e;
import android.app.Notification.BigTextStyle;
import android.app.Notification.Builder;
import android.app.Notification.InboxStyle;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collections;

public final class f extends v {
    public final int e;
    public Object f;

    public f(int v) {
        this.e = v;
        if(v != 1) {
            super();
            return;
        }
        super();
        this.f = new ArrayList();
    }

    @Override  // w.v
    public final void b(e e0) {
        if(this.e != 0) {
            Notification.InboxStyle notification$InboxStyle0 = new Notification.InboxStyle(((Notification.Builder)e0.c)).setBigContentTitle(this.b);
            if(this.d) {
                notification$InboxStyle0.setSummaryText(this.c);
            }
            for(Object object0: ((ArrayList)this.f)) {
                notification$InboxStyle0.addLine(((CharSequence)object0));
            }
            return;
        }
        Notification.BigTextStyle notification$BigTextStyle0 = new Notification.BigTextStyle(((Notification.Builder)e0.c)).setBigContentTitle(this.b).bigText(((CharSequence)this.f));
        if(this.d) {
            notification$BigTextStyle0.setSummaryText(this.c);
        }
    }

    @Override  // w.v
    public final String c() {
        return this.e == 0 ? "androidx.core.app.NotificationCompat$BigTextStyle" : "androidx.core.app.NotificationCompat$InboxStyle";
    }

    @Override  // w.v
    public final void g(Bundle bundle0) {
        if(this.e != 0) {
            super.g(bundle0);
            ArrayList arrayList0 = (ArrayList)this.f;
            arrayList0.clear();
            if(bundle0.containsKey("android.textLines")) {
                Collections.addAll(arrayList0, bundle0.getCharSequenceArray("android.textLines"));
            }
            return;
        }
        super.g(bundle0);
        this.f = bundle0.getCharSequence("android.bigText");
    }
}

