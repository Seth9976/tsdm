package w;

import Z1.e;
import android.os.Bundle;

public abstract class v {
    public h a;
    public CharSequence b;
    public CharSequence c;
    public boolean d;

    public v() {
        this.d = false;
    }

    public void a(Bundle bundle0) {
        if(this.d) {
            bundle0.putCharSequence("android.summaryText", this.c);
        }
        CharSequence charSequence0 = this.b;
        if(charSequence0 != null) {
            bundle0.putCharSequence("android.title.big", charSequence0);
        }
        String s = this.c();
        if(s != null) {
            bundle0.putString("androidx.core.app.extra.COMPAT_TEMPLATE", s);
        }
    }

    public abstract void b(e arg1);

    public String c() {
        return null;
    }

    public void d() {
    }

    public void e() {
    }

    public void f() {
    }

    public void g(Bundle bundle0) {
        if(bundle0.containsKey("android.summaryText")) {
            this.c = bundle0.getCharSequence("android.summaryText");
            this.d = true;
        }
        this.b = bundle0.getCharSequence("android.title.big");
    }
}

