package io.flutter.plugin.platform;

import S0.p;
import android.app.Activity;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceControl;
import b1.e;
import io.flutter.embedding.engine.FlutterJNI;
import io.flutter.view.k;
import java.util.ArrayList;

public final class h implements f {
    public T0.h a;
    public Activity b;
    public p c;
    public FlutterJNI d;
    public e e;
    public final a f;
    public final SparseArray g;
    public final SparseArray h;
    public final ArrayList i;
    public final ArrayList j;
    public Surface k;
    public SurfaceControl l;
    public final e m;

    public h() {
        this.d = null;
        this.k = null;
        this.l = null;
        this.m = new e(this, 23);
        this.f = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.g = new SparseArray();
        this.h = new SparseArray();
        this.i = new ArrayList();
        this.j = new ArrayList();
        if(L0.a.l == null) {
            L0.a.l = new L0.a(13);
        }
    }

    @Override  // io.flutter.plugin.platform.f
    public final void a() {
        this.f.a = null;
    }

    @Override  // io.flutter.plugin.platform.f
    public final void b(k k0) {
        this.f.a = k0;
    }

    @Override  // io.flutter.plugin.platform.f
    public final boolean c(int v) {
        return false;
    }

    @Override  // io.flutter.plugin.platform.f
    public final void d(int v) {
        if(this.g.get(v) != null) {
            throw new ClassCastException();
        }
    }
}

