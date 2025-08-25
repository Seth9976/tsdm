package h1;

import X.a;
import android.content.Intent;
import java.io.Serializable;
import java.util.ArrayList;

public final class b implements Runnable {
    public final int i;
    public final Object j;
    public final int k;
    public final Object l;

    public b(int v, int v1, Object object0, Object object1) {
        this.i = v1;
        this.j = object0;
        this.k = v;
        this.l = object1;
        super();
    }

    @Override
    public final void run() {
        switch(this.i) {
            case 0: {
                h h0 = (h)this.j;
                h0.getClass();
                if(this.k == -1) {
                    Intent intent0 = (Intent)this.l;
                    if(intent0 != null) {
                        ArrayList arrayList0 = h0.e(intent0, false);
                        if(arrayList0 == null) {
                            h0.b("no_valid_image_uri", "Cannot find the selected image.");
                            return;
                        }
                        h0.g(arrayList0);
                        return;
                    }
                }
                h0.d(null);
                return;
            }
            case 1: {
                h h1 = (h)this.j;
                h1.getClass();
                if(this.k == -1) {
                    Intent intent1 = (Intent)this.l;
                    if(intent1 != null) {
                        ArrayList arrayList1 = h1.e(intent1, false);
                        if(arrayList1 == null) {
                            h1.b("missing_valid_image_uri", "Cannot find at least one of the selected images.");
                            return;
                        }
                        h1.g(arrayList1);
                        return;
                    }
                }
                h1.d(null);
                return;
            }
            case 2: {
                h h2 = (h)this.j;
                h2.getClass();
                if(this.k == -1) {
                    Intent intent2 = (Intent)this.l;
                    if(intent2 != null) {
                        ArrayList arrayList2 = h2.e(intent2, true);
                        if(arrayList2 == null) {
                            h2.b("no_valid_media_uri", "Cannot find the selected media.");
                            return;
                        }
                        h2.g(arrayList2);
                        return;
                    }
                }
                h2.d(null);
                return;
            }
            case 3: {
                h h3 = (h)this.j;
                h3.getClass();
                if(this.k == -1) {
                    Intent intent3 = (Intent)this.l;
                    if(intent3 != null) {
                        ArrayList arrayList3 = h3.e(intent3, false);
                        if(arrayList3 != null && arrayList3.size() >= 1) {
                            h3.d(((g)arrayList3.get(0)).a);
                            return;
                        }
                        h3.b("no_valid_video_uri", "Cannot find the selected video.");
                        return;
                    }
                }
                h3.d(null);
                return;
            }
            default: {
                ((a)this.j).b.i(this.k, ((Serializable)this.l));
            }
        }
    }
}

