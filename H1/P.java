package h1;

import G.J;
import L0.a;
import S0.d;
import android.content.Intent;
import android.os.Build.VERSION;
import android.provider.MediaStore;
import c1.b;
import f.c;
import f.g;
import java.util.ArrayList;
import n1.m;
import o.M0;

public final class p implements b {
    public final int i;
    public final j j;

    public p(j j0, int v) {
        this.i = v;
        this.j = j0;
        super();
    }

    @Override  // c1.b
    public final void B(Object object0, a a0) {
        Intent intent3;
        Intent intent2;
        Intent intent1;
        Intent intent0;
        switch(this.i) {
            case 0: {
                ArrayList arrayList1 = new ArrayList();
                v v0 = (v)((ArrayList)object0).get(0);
                r r0 = (r)((ArrayList)object0).get(1);
                o o0 = (o)((ArrayList)object0).get(2);
                q q0 = new q(arrayList1, a0, 0);
                M0 m00 = this.j.j;
                h h0 = m00 == null || ((d)m00.k) == null ? null : ((h)m00.l);
                if(h0 == null) {
                    q0.a(new n("no_activity", "image_picker plugin requires a foreground activity."));
                    return;
                }
                u u0 = v0.b;
                if(u0 != null) {
                    h0.q = u0.ordinal() == 1 ? 2 : 1;
                }
                f.d d0 = f.d.a;
                f.b b0 = f.b.a;
                c c0 = c.a;
                d d1 = h0.j;
                if(o0.a.booleanValue()) {
                    int v1 = android.support.v4.media.session.a.F(o0);
                    boolean z = o0.b.booleanValue();
                    if(!h0.k(r0, null, q0)) {
                        h.a(q0);
                        return;
                    }
                    if(z) {
                        f.a a1 = new f.a(v1);
                        int v2 = Build.VERSION.SDK_INT;
                        int v3 = v2 < 33 && (v2 < 30 || J.C() < 2) ? 0x7FFFFFFF : MediaStore.getPickImagesMaxLimit();
                        G0.j j0 = new G0.j();  // 初始化器: Ljava/lang/Object;-><init>()V
                        j0.b = c0;
                        if(v2 >= 33 || v2 >= 30 && J.C() >= 2) {
                            MediaStore.getPickImagesMaxLimit();
                        }
                        j0.b = d0;
                        j0.a = v3;
                        j0.c = b0;
                        intent0 = a1.W(d1, j0);
                    }
                    else {
                        intent0 = new Intent("android.intent.action.GET_CONTENT");
                        intent0.setType("image/*");
                        intent0.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
                    }
                    d1.startActivityForResult(intent0, 0x92A);
                    return;
                }
                switch(v0.a.ordinal()) {
                    case 0: {
                        if(!h0.k(r0, null, q0)) {
                            h.a(q0);
                            return;
                        }
                        if(h0.j()) {
                            e e0 = h0.m;
                            if(m.a(e0.a, "android.permission.CAMERA") != 0) {
                                m.m(e0.a, new String[]{"android.permission.CAMERA"}, 0x929);
                                return;
                            }
                        }
                        h0.h();
                        return;
                    }
                    case 1: {
                        boolean z1 = o0.b.booleanValue();
                        if(!h0.k(r0, null, q0)) {
                            h.a(q0);
                            return;
                        }
                        if(z1) {
                            g g0 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
                            int v4 = Build.VERSION.SDK_INT;
                            int v5 = v4 < 33 && (v4 < 30 || J.C() < 2) ? 0x7FFFFFFF : MediaStore.getPickImagesMaxLimit();
                            G0.j j1 = new G0.j();  // 初始化器: Ljava/lang/Object;-><init>()V
                            j1.b = c0;
                            if(v4 >= 33 || v4 >= 30 && J.C() >= 2) {
                                MediaStore.getPickImagesMaxLimit();
                            }
                            j1.b = d0;
                            j1.a = v5;
                            j1.c = b0;
                            intent1 = g0.W(d1, j1);
                        }
                        else {
                            intent1 = new Intent("android.intent.action.GET_CONTENT");
                            intent1.setType("image/*");
                        }
                        d1.startActivityForResult(intent1, 0x926);
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
            case 1: {
                ArrayList arrayList2 = new ArrayList();
                v v6 = (v)((ArrayList)object0).get(0);
                x x0 = (x)((ArrayList)object0).get(1);
                o o1 = (o)((ArrayList)object0).get(2);
                q q1 = new q(arrayList2, a0, 1);
                M0 m01 = this.j.j;
                h h1 = m01 == null || ((d)m01.k) == null ? null : ((h)m01.l);
                if(h1 == null) {
                    q1.a(new n("no_activity", "image_picker plugin requires a foreground activity."));
                    return;
                }
                u u1 = v6.b;
                if(u1 != null) {
                    h1.q = u1.ordinal() == 1 ? 2 : 1;
                }
                if(o1.a.booleanValue()) {
                    q1.a(new RuntimeException("Multi-video selection is not implemented"));
                    return;
                }
                switch(v6.a.ordinal()) {
                    case 0: {
                        if(!h1.k(null, x0, q1)) {
                            h.a(q1);
                            return;
                        }
                        if(h1.j()) {
                            e e1 = h1.m;
                            if(m.a(e1.a, "android.permission.CAMERA") != 0) {
                                m.m(e1.a, new String[]{"android.permission.CAMERA"}, 0x933);
                                return;
                            }
                        }
                        h1.i();
                        return;
                    }
                    case 1: {
                        boolean z2 = o1.b.booleanValue();
                        if(!h1.k(null, x0, q1)) {
                            h.a(q1);
                            return;
                        }
                        d d2 = h1.j;
                        if(z2) {
                            g g1 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
                            int v7 = Build.VERSION.SDK_INT;
                            int v8 = v7 < 33 && (v7 < 30 || J.C() < 2) ? 0x7FFFFFFF : MediaStore.getPickImagesMaxLimit();
                            f.b b1 = f.b.a;
                            f.e e2 = f.e.a;
                            G0.j j2 = new G0.j();  // 初始化器: Ljava/lang/Object;-><init>()V
                            j2.b = c.a;
                            if(v7 >= 33 || v7 >= 30 && J.C() >= 2) {
                                MediaStore.getPickImagesMaxLimit();
                            }
                            j2.b = e2;
                            j2.a = v8;
                            j2.c = b1;
                            intent2 = g1.W(d2, j2);
                        }
                        else {
                            intent2 = new Intent("android.intent.action.GET_CONTENT");
                            intent2.setType("video/*");
                        }
                        d2.startActivityForResult(intent2, 0x930);
                        return;
                    }
                    default: {
                        return;
                    }
                }
            }
            case 2: {
                ArrayList arrayList3 = new ArrayList();
                s s0 = (s)((ArrayList)object0).get(0);
                o o2 = (o)((ArrayList)object0).get(1);
                q q2 = new q(arrayList3, a0, 2);
                M0 m02 = this.j.j;
                h h2 = m02 == null || ((d)m02.k) == null ? null : ((h)m02.l);
                if(h2 == null) {
                    q2.a(new n("no_activity", "image_picker plugin requires a foreground activity."));
                    return;
                }
                if(!h2.k(s0.a, null, q2)) {
                    h.a(q2);
                    return;
                }
                d d3 = h2.j;
                if(o2.b.booleanValue()) {
                    f.b b2 = f.b.a;
                    c c1 = c.a;
                    int v9 = 0x7FFFFFFF;
                    if(o2.a.booleanValue()) {
                        f.a a2 = new f.a(android.support.v4.media.session.a.F(o2));
                        int v10 = Build.VERSION.SDK_INT;
                        if(v10 >= 33 || v10 >= 30 && J.C() >= 2) {
                            v9 = MediaStore.getPickImagesMaxLimit();
                        }
                        G0.j j3 = new G0.j();  // 初始化器: Ljava/lang/Object;-><init>()V
                        j3.b = c1;
                        if(v10 >= 33 || v10 >= 30 && J.C() >= 2) {
                            MediaStore.getPickImagesMaxLimit();
                        }
                        j3.b = c1;
                        j3.a = v9;
                        j3.c = b2;
                        intent3 = a2.W(d3, j3);
                    }
                    else {
                        g g2 = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
                        int v11 = Build.VERSION.SDK_INT;
                        if(v11 >= 33 || v11 >= 30 && J.C() >= 2) {
                            v9 = MediaStore.getPickImagesMaxLimit();
                        }
                        G0.j j4 = new G0.j();  // 初始化器: Ljava/lang/Object;-><init>()V
                        j4.b = c1;
                        if(v11 >= 33 || v11 >= 30 && J.C() >= 2) {
                            MediaStore.getPickImagesMaxLimit();
                        }
                        j4.b = c1;
                        j4.a = v9;
                        j4.c = b2;
                        intent3 = g2.W(d3, j4);
                    }
                }
                else {
                    intent3 = new Intent("android.intent.action.GET_CONTENT");
                    intent3.setType("*/*");
                    intent3.putExtra("CONTENT_TYPE", new String[]{"video/*", "image/*"});
                    intent3.putExtra("android.intent.extra.ALLOW_MULTIPLE", o2.a);
                }
                d3.startActivityForResult(intent3, 0x92B);
                return;
            }
            default: {
                ArrayList arrayList0 = new ArrayList();
                try {
                    arrayList0.add(0, this.j.a());
                }
                catch(Throwable throwable0) {
                    arrayList0 = b.a.o0(throwable0);
                }
                a0.c(arrayList0);
            }
        }
    }
}

