package T;

import R.g;
import android.widget.EditText;
import androidx.appcompat.widget.SwitchCompat;
import java.lang.ref.WeakReference;
import o.o;

public final class h extends g {
    public final int a;
    public final WeakReference b;

    public h(SwitchCompat switchCompat0) {
        this.a = 1;
        super();
        this.b = new WeakReference(switchCompat0);
    }

    public h(o o0) {
        this.a = 0;
        super();
        this.b = new WeakReference(o0);
    }

    @Override  // R.g
    public void a() {
        if(this.a != 1) {
            return;
        }
        SwitchCompat switchCompat0 = (SwitchCompat)this.b.get();
        if(switchCompat0 != null) {
            switchCompat0.c();
        }
    }

    @Override  // R.g
    public final void b() {
        if(this.a != 0) {
            SwitchCompat switchCompat0 = (SwitchCompat)this.b.get();
            if(switchCompat0 != null) {
                switchCompat0.c();
            }
            return;
        }
        i.a(((EditText)this.b.get()), 1);
    }
}

