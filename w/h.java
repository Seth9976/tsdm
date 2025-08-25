package w;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

public final class h {
    public String A;
    public String B;
    public long C;
    public int D;
    public boolean E;
    public Notification F;
    public boolean G;
    public ArrayList H;
    public Context a;
    public ArrayList b;
    public ArrayList c;
    public ArrayList d;
    public CharSequence e;
    public CharSequence f;
    public PendingIntent g;
    public PendingIntent h;
    public IconCompat i;
    public int j;
    public int k;
    public boolean l;
    public boolean m;
    public v n;
    public CharSequence o;
    public int p;
    public int q;
    public boolean r;
    public String s;
    public boolean t;
    public boolean u;
    public boolean v;
    public String w;
    public Bundle x;
    public int y;
    public int z;

    public static CharSequence a(CharSequence charSequence0) {
        if(charSequence0 == null) {
            return null;
        }
        return charSequence0.length() <= 0x1400 ? charSequence0 : charSequence0.subSequence(0, 0x1400);
    }

    public final void b(int v, boolean z) {
        Notification notification0 = this.F;
        if(z) {
            notification0.flags |= v;
            return;
        }
        notification0.flags &= ~v;
    }

    public final void c(v v0) {
        if(this.n != v0) {
            this.n = v0;
            if(v0 != null && v0.a != this) {
                v0.a = this;
                this.c(v0);
            }
        }
    }
}

