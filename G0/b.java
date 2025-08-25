package G0;

import H0.c;
import android.util.Log;
import java.util.HashMap;

public final class b implements Runnable {
    public final int i;
    public final e j;
    public final c k;

    public b(e e0, c c0, int v) {
        this.i = v;
        this.j = e0;
        this.k = c0;
        super();
    }

    @Override
    public final void run() {
        switch(this.i) {
            case 0: {
                e e1 = this.j;
                c c1 = this.k;
                Integer integer0 = (Integer)c1.o.a("cursorId");
                int v1 = (int)integer0;
                Object object1 = c1.o.a("cancel");
                boolean z1 = Boolean.TRUE.equals(object1);
                if(a.a(e1.d)) {
                    Log.d("Sqflite", e1.h() + "cursor " + v1 + (z1 ? " cancel" : " next"));
                }
                HashMap hashMap1 = e1.g;
                if(z1) {
                    k k0 = (k)hashMap1.get(integer0);
                    if(k0 != null) {
                        e1.b(k0);
                    }
                    c1.d(null);
                    return;
                }
                k k1 = (k)hashMap1.get(integer0);
                boolean z2 = false;
                try {
                    if(k1 == null) {
                        throw new IllegalStateException("Cursor " + v1 + " not found");
                    }
                    HashMap hashMap2 = e.c(k1.c, k1.b);
                    if(!k1.c.isLast() && !k1.c.isAfterLast()) {
                        z2 = true;
                        hashMap2.put("cursorId", integer0);
                    }
                    c1.d(hashMap2);
                    if(!z2) {
                        goto label_48;
                    }
                    return;
                }
                catch(Exception exception0) {
                    goto label_54;
                }
                catch(Throwable throwable0) {
                    goto label_52;
                }
            label_48:
                e1.b(k1);
                return;
                try {
                    while(true) {
                        try {
                        label_52:
                            break;
                        }
                        catch(Exception exception0) {
                        }
                    label_54:
                        e1.i(exception0, c1);
                        if(k1 == null) {
                            return;
                        }
                        e1.b(k1);
                        return;
                    }
                }
                catch(Throwable throwable0) {
                }
                if(!z2 && k1 != null) {
                    e1.b(k1);
                }
                throw throwable0;
            }
            case 1: {
                this.j.e(this.k);
                return;
            }
            case 2: {
                this.j.f(this.k);
                return;
            }
            case 3: {
                this.j.d(this.k);
                return;
            }
            default: {
                e e0 = this.j;
                c c0 = this.k;
                Object object0 = c0.y("inTransaction");
                Boolean boolean0 = object0 instanceof Boolean ? ((Boolean)object0) : null;
                boolean z = Boolean.TRUE.equals(boolean0) && c0.N() && ((Integer)c0.y("transactionId")) == null;
                if(z) {
                    int v = e0.k + 1;
                    e0.k = v;
                    e0.l = v;
                }
                if(e0.g(c0)) {
                    if(z) {
                        HashMap hashMap0 = new HashMap();
                        hashMap0.put("transactionId", e0.l);
                        c0.d(hashMap0);
                        return;
                    }
                    if(Boolean.FALSE.equals(boolean0)) {
                        e0.l = null;
                    }
                    c0.d(null);
                }
                else if(z) {
                    e0.l = null;
                }
            }
        }
    }
}

