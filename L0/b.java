package l0;

import androidx.window.sidecar.SidecarDisplayFeature;
import z1.i;
import z1.k;

public final class b extends k implements y1.b {
    public static final b j;

    static {
        b.j = new b(1);  // 初始化器: Lz1/k;-><init>(I)V
    }

    public final Boolean a(SidecarDisplayFeature sidecarDisplayFeature0) {
        i.e(sidecarDisplayFeature0, "$this$require");
        boolean z = true;
        switch(sidecarDisplayFeature0.getType()) {
            case 1: 
            case 2: {
                break;
            }
            default: {
                z = false;
            }
        }
        return Boolean.valueOf(z);
    }

    @Override  // y1.b
    public final Object l(Object object0) {
        return this.a(((SidecarDisplayFeature)object0));
    }
}

