package l0;

import android.graphics.Rect;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import d2.b;
import f0.g;
import i0.c;
import i0.j;
import java.util.ArrayList;
import java.util.List;
import n1.u;
import z1.i;

public final class f {
    public final int a;
    public static final int b;

    public f() {
        b.i(3, "verificationMode");
        super();
        this.a = 3;
    }

    public static boolean a(SidecarDisplayFeature sidecarDisplayFeature0, SidecarDisplayFeature sidecarDisplayFeature1) {
        if(i.a(sidecarDisplayFeature0, sidecarDisplayFeature1)) {
            return true;
        }
        return sidecarDisplayFeature0 != null && sidecarDisplayFeature1 != null && sidecarDisplayFeature0.getType() == sidecarDisplayFeature1.getType() ? i.a(sidecarDisplayFeature0.getRect(), sidecarDisplayFeature1.getRect()) : false;
    }

    public static boolean b(List list0, List list1) {
        if(list0 != list1) {
            if(list0.size() == list1.size()) {
                int v = list0.size();
                for(int v1 = 0; v1 < v; ++v1) {
                    if(!f.a(((SidecarDisplayFeature)list0.get(v1)), ((SidecarDisplayFeature)list1.get(v1)))) {
                        return false;
                    }
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public final j c(SidecarWindowLayoutInfo sidecarWindowLayoutInfo0, SidecarDeviceState sidecarDeviceState0) {
        if(sidecarWindowLayoutInfo0 == null) {
            return new j(u.i);
        }
        SidecarDeviceState sidecarDeviceState1 = new SidecarDeviceState();
        a.d(sidecarDeviceState1, a.b(sidecarDeviceState0));
        return new j(this.d(a.c(sidecarWindowLayoutInfo0), sidecarDeviceState1));
    }

    public final ArrayList d(List list0, SidecarDeviceState sidecarDeviceState0) {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            c c0 = this.e(((SidecarDisplayFeature)object0), sidecarDeviceState0);
            if(c0 != null) {
                arrayList0.add(c0);
            }
        }
        return arrayList0;
    }

    public final c e(SidecarDisplayFeature sidecarDisplayFeature0, SidecarDeviceState sidecarDeviceState0) {
        i0.b b1;
        i0.b b0;
        i.e(sidecarDisplayFeature0, "feature");
        b.i(this.a, "verificationMode");
        SidecarDisplayFeature sidecarDisplayFeature1 = (SidecarDisplayFeature)new g(sidecarDisplayFeature0, this.a, f0.a.a).D("Type must be either TYPE_FOLD or TYPE_HINGE", l0.b.j).D("Feature bounds must not be 0", l0.c.j).D("TYPE_FOLD must have 0 area", d.j).D("Feature be pinned to either left or top", e.j).d();
        if(sidecarDisplayFeature1 != null) {
            switch(sidecarDisplayFeature1.getType()) {
                case 1: {
                    b0 = i0.b.o;
                    break;
                }
                case 2: {
                    b0 = i0.b.p;
                    break;
                }
                default: {
                    return null;
                }
            }
            int v = a.b(sidecarDeviceState0);
            switch(v) {
                case 0: 
                case 1: {
                    break;
                }
                case 2: {
                    b1 = i0.b.n;
                label_15:
                    Rect rect0 = sidecarDisplayFeature0.getRect();
                    i.d(rect0, "feature.rect");
                    return new c(new f0.b(rect0), b0, b1);
                }
                default: {
                    b1 = i0.b.m;
                    if(v != 4) {
                        goto label_15;
                    }
                }
            }
        }
        return null;
    }
}

