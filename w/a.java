package w;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

public final class a {
    public final IconCompat a;
    public final CharSequence b;
    public final PendingIntent c;
    public boolean d;
    public final Bundle e;
    public ArrayList f;
    public int g;
    public boolean h;
    public boolean i;

    public a(IconCompat iconCompat0, CharSequence charSequence0, PendingIntent pendingIntent0) {
        Bundle bundle0 = new Bundle();
        super();
        this.d = true;
        this.h = true;
        this.a = iconCompat0;
        this.b = h.a(charSequence0);
        this.c = pendingIntent0;
        this.e = bundle0;
        this.f = null;
        this.d = true;
        this.g = 0;
        this.h = true;
        this.i = false;
    }

    public final b a() {
        if(this.i && this.c == null) {
            throw new NullPointerException("Contextual Actions must contain a valid PendingIntent");
        }
        ArrayList arrayList0 = new ArrayList();
        ArrayList arrayList1 = new ArrayList();
        ArrayList arrayList2 = this.f;
        if(arrayList2 != null) {
            for(Object object0: arrayList2) {
                E e0 = (E)object0;
                if(!e0.c && ((e0.b == null || e0.b.length == 0) && !e0.e.isEmpty())) {
                    arrayList0.add(e0);
                }
                else {
                    arrayList1.add(e0);
                }
            }
        }
        E[] arr_e = arrayList0.isEmpty() ? null : ((E[])arrayList0.toArray(new E[arrayList0.size()]));
        if(arrayList1.isEmpty()) {
            return new b(this.a, this.b, this.c, this.e, null, arr_e, this.d, this.g, this.h, this.i);
        }
        E[] arr_e1 = (E[])arrayList1.toArray(new E[arrayList1.size()]);
        return new b(this.a, this.b, this.c, this.e, arr_e1, arr_e, this.d, this.g, this.h, this.i);
    }
}

