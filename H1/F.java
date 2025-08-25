package h1;

import android.media.MediaScannerConnection.OnScanCompletedListener;
import android.net.Uri;
import java.io.File;

public final class f implements MediaScannerConnection.OnScanCompletedListener {
    public final d a;

    public f(d d0) {
        this.a = d0;
    }

    @Override  // android.media.MediaScannerConnection$OnScanCompletedListener
    public final void onScanCompleted(String s, Uri uri0) {
        r r0;
        h h0 = this.a.b;
        if(this.a.a != 0) {
            h0.d(s);
            return;
        }
        synchronized(h0.t) {
            r0 = h0.s == null ? null : ((r)h0.s.j);
        }
        if(r0 != null) {
            String s1 = h0.k.a(s, r0.a, r0.b, r0.c.intValue());
            if(s1 != null && !s1.equals(s)) {
                new File(s).delete();
            }
            h0.d(s1);
            return;
        }
        h0.d(s);
    }
}

