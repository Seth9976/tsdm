package h1;

import L0.a;
import android.media.MediaScannerConnection;
import android.net.Uri;
import c1.p;
import java.util.Arrays;
import java.util.List;

public final class c implements Runnable {
    public final int i;
    public final Object j;
    public final int k;

    public c(int v, int v1, Object object0) {
        this.i = v1;
        this.j = object0;
        this.k = v;
        super();
    }

    @Override
    public final void run() {
        String s = "";
        Object object0 = this.j;
        int v = this.k;
        switch(this.i) {
            case 0: {
                if(v == -1) {
                    Uri uri0 = ((h)object0).r;
                    if(uri0 == null) {
                        uri0 = Uri.parse(((h)object0).l.a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                    }
                    d d0 = new d(((h)object0), 0);
                    e e1 = ((h)object0).n;
                    e1.getClass();
                    if(uri0 != null) {
                        s = uri0.getPath();
                    }
                    f f0 = new f(d0);
                    MediaScannerConnection.scanFile(e1.a, new String[]{s}, null, f0);
                    return;
                }
                ((h)object0).d(null);
                return;
            }
            case 1: {
                if(v == -1) {
                    Uri uri1 = ((h)object0).r;
                    if(uri1 == null) {
                        uri1 = Uri.parse(((h)object0).l.a.getSharedPreferences("flutter_image_picker_shared_preference", 0).getString("flutter_image_picker_pending_image_uri", ""));
                    }
                    d d1 = new d(((h)object0), 1);
                    e e2 = ((h)object0).n;
                    e2.getClass();
                    if(uri1 != null) {
                        s = uri1.getPath();
                    }
                    f f1 = new f(d1);
                    MediaScannerConnection.scanFile(e2.a, new String[]{s}, null, f1);
                    return;
                }
                ((h)object0).d(null);
                return;
            }
            default: {
                Z1.e e0 = ((io.flutter.plugin.platform.c)object0).b;
                if((v & 4) == 0) {
                    ((a)e0.c).getClass();
                    List list0 = Arrays.asList(new Boolean[]{Boolean.TRUE});
                    ((p)((a)e0.c).j).a("SystemChrome.systemUIChange", list0, null);
                    return;
                }
                ((a)e0.c).getClass();
                List list1 = Arrays.asList(new Boolean[]{Boolean.FALSE});
                ((p)((a)e0.c).j).a("SystemChrome.systemUIChange", list1, null);
            }
        }
    }
}

