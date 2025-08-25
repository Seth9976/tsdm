package k1;

import I1.u;
import L0.a;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import c1.b;
import java.util.ArrayList;
import java.util.Map;
import s3.h;

public final class d implements b {
    public final int i;
    public final u j;

    public d(u u0, int v) {
        this.i = v;
        this.j = u0;
        super();
    }

    @Override  // c1.b
    public final void B(Object object0, a a0) {
        Boolean boolean0;
        switch(this.i) {
            case 0: {
                ArrayList arrayList1 = new ArrayList();
                String s = (String)((ArrayList)object0).get(0);
                try {
                    arrayList1.add(0, this.j.r(s));
                }
                catch(Throwable throwable1) {
                    arrayList1 = h.M(throwable1);
                }
                a0.c(arrayList1);
                return;
            }
            case 1: {
                u u0 = this.j;
                ArrayList arrayList2 = new ArrayList();
                String s1 = (String)((ArrayList)object0).get(0);
                Map map0 = (Map)((ArrayList)object0).get(1);
                try {
                    if(((S0.d)u0.l) == null) {
                        throw new k1.b();
                    }
                    Intent intent1 = new Intent("android.intent.action.VIEW").setData(Uri.parse(s1)).putExtra("com.android.browser.headers", u.x(map0));
                    try {
                        ((S0.d)u0.l).startActivity(intent1);
                    }
                    catch(ActivityNotFoundException unused_ex) {
                        boolean0 = Boolean.FALSE;
                        arrayList2.add(0, boolean0);
                        a0.c(arrayList2);
                        return;
                    }
                    boolean0 = Boolean.TRUE;
                    arrayList2.add(0, boolean0);
                }
                catch(Throwable throwable2) {
                    arrayList2 = h.M(throwable2);
                }
                a0.c(arrayList2);
                return;
            }
            case 2: {
                ArrayList arrayList3 = new ArrayList();
                String s2 = (String)((ArrayList)object0).get(0);
                Boolean boolean1 = (Boolean)((ArrayList)object0).get(1);
                e e0 = (e)((ArrayList)object0).get(2);
                k1.a a1 = (k1.a)((ArrayList)object0).get(3);
                try {
                    arrayList3.add(0, this.j.M(s2, boolean1, e0, a1));
                }
                catch(Throwable throwable3) {
                    arrayList3 = h.M(throwable3);
                }
                a0.c(arrayList3);
                return;
            }
            case 3: {
                ArrayList arrayList4 = new ArrayList();
                try {
                    arrayList4.add(0, this.j.S());
                }
                catch(Throwable throwable4) {
                    arrayList4 = h.M(throwable4);
                }
                a0.c(arrayList4);
                return;
            }
            default: {
                ArrayList arrayList0 = new ArrayList();
                try {
                    this.j.getClass();
                    Intent intent0 = new Intent("close action");
                    ((Context)this.j.j).sendBroadcast(intent0);
                    arrayList0.add(0, null);
                }
                catch(Throwable throwable0) {
                    arrayList0 = h.M(throwable0);
                }
                a0.c(arrayList0);
            }
        }
    }
}

