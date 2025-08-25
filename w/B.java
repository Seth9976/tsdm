package w;

import android.app.PendingIntent;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

public final class b {
    public final Bundle a;
    public IconCompat b;
    public final E[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final boolean g;
    public final int h;
    public final CharSequence i;
    public final PendingIntent j;

    public b(IconCompat iconCompat0, CharSequence charSequence0, PendingIntent pendingIntent0, Bundle bundle0, E[] arr_e, E[] arr_e1, boolean z, int v, boolean z1, boolean z2) {
        this.e = true;
        this.b = iconCompat0;
        if(iconCompat0 != null && iconCompat0.h() == 2) {
            this.h = iconCompat0.g();
        }
        this.i = h.a(charSequence0);
        this.j = pendingIntent0;
        if(bundle0 == null) {
            bundle0 = new Bundle();
        }
        this.a = bundle0;
        this.c = arr_e;
        this.d = z;
        this.f = v;
        this.e = z1;
        this.g = z2;
    }

    public final IconCompat a() {
        if(this.b == null) {
            int v = this.h;
            if(v != 0) {
                this.b = IconCompat.e(null, "", v);
            }
        }
        return this.b;
    }
}

