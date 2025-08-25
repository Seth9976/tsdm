package l0;

import E1.C;
import android.content.Context;
import android.text.TextUtils;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarProvider;
import f0.h;
import z1.i;

public abstract class g {
    public static SidecarInterface a(Context context0) {
        i.e(context0, "context");
        return SidecarProvider.getSidecarImpl(context0.getApplicationContext());
    }

    public static h b() {
        try {
            String s = SidecarProvider.getApiVersion();
            return TextUtils.isEmpty(s) ? null : C.U(s);
        }
        catch(NoClassDefFoundError | UnsupportedOperationException unused_ex) {
        }
        return null;
    }
}

