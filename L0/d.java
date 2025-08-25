package l0;

import androidx.window.sidecar.SidecarDisplayFeature;
import y1.b;
import z1.i;
import z1.k;

public final class d extends k implements b {
    public static final d j;

    static {
        d.j = new d(1);  // 初始化器: Lz1/k;-><init>(I)V
    }

    public final Boolean a(SidecarDisplayFeature sidecarDisplayFeature0) {
        i.e(sidecarDisplayFeature0, "$this$require");
        return Boolean.valueOf(sidecarDisplayFeature0.getType() != 1 || sidecarDisplayFeature0.getRect().width() == 0 || sidecarDisplayFeature0.getRect().height() == 0);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        return this.a(((SidecarDisplayFeature)object0));
    }
}

