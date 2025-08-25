package io.flutter.plugin.platform;

import S0.p;
import T0.c;
import T0.h;
import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import b1.e;
import io.flutter.embedding.engine.renderer.j;
import io.flutter.embedding.engine.renderer.l;
import io.flutter.view.k;
import java.util.HashMap;
import java.util.HashSet;

public final class i implements f {
    public final h a;
    public Activity b;
    public p c;
    public j d;
    public io.flutter.plugin.editing.j e;
    public e f;
    public final a g;
    public final HashMap h;
    public final HashMap i;
    public final SparseArray j;
    public final SparseArray k;
    public final SparseArray l;
    public final SparseArray m;
    public int n;
    public boolean o;
    public boolean p;
    public final HashSet q;
    public final HashSet r;
    public final L0.a s;
    public final e t;

    public i() {
        this.n = 0;
        this.o = false;
        this.p = true;
        this.t = new e(this, 22);
        this.a = new h(2);
        this.h = new HashMap();
        this.g = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
        this.i = new HashMap();
        this.l = new SparseArray();
        this.q = new HashSet();
        this.r = new HashSet();
        this.m = new SparseArray();
        this.j = new SparseArray();
        this.k = new SparseArray();
        if(L0.a.l == null) {
            L0.a.l = new L0.a(13);
        }
        this.s = L0.a.l;
    }

    @Override  // io.flutter.plugin.platform.f
    public final void a() {
        this.g.a = null;
    }

    @Override  // io.flutter.plugin.platform.f
    public final void b(k k0) {
        this.g.a = k0;
    }

    @Override  // io.flutter.plugin.platform.f
    public final boolean c(int v) {
        return this.h.containsKey(v);
    }

    @Override  // io.flutter.plugin.platform.f
    public final void d(int v) {
        if(this.c(v)) {
            ((o)this.h.get(v)).getClass();
            return;
        }
        if(this.j.get(v) != null) {
            throw new ClassCastException();
        }
    }

    public final void e() {
        for(int v = 0; true; ++v) {
            SparseArray sparseArray0 = this.l;
            if(v >= sparseArray0.size()) {
                break;
            }
            b b0 = (b)sparseArray0.valueAt(v);
            b0.c();
            b0.i.close();
        }
    }

    public final void f(boolean z) {
        for(int v = 0; true; ++v) {
            SparseArray sparseArray0 = this.l;
            if(v >= sparseArray0.size()) {
                break;
            }
            int v1 = sparseArray0.keyAt(v);
            b b0 = (b)sparseArray0.valueAt(v);
            if(this.q.contains(v1)) {
                c c0 = this.c.p;
                if(c0 != null) {
                    b0.a(c0.b);
                }
                z &= b0.e();
            }
            else {
                if(!this.o) {
                    b0.c();
                }
                b0.setVisibility(8);
                this.c.removeView(b0);
            }
        }
        for(int v2 = 0; true; ++v2) {
            SparseArray sparseArray1 = this.k;
            if(v2 >= sparseArray1.size()) {
                break;
            }
            int v3 = sparseArray1.keyAt(v2);
            View view0 = (View)sparseArray1.get(v3);
            if(!this.r.contains(v3) || !z && this.p) {
                view0.setVisibility(8);
            }
            else {
                view0.setVisibility(0);
            }
        }
    }

    public final void g() {
        if(this.p && !this.o) {
            p p0 = this.c;
            ((l)p0.l).b();
            S0.h h0 = p0.k;
            if(h0 == null) {
                S0.h h1 = new S0.h(p0.getContext(), p0.getWidth(), p0.getHeight(), 1);
                p0.k = h1;
                p0.addView(h1);
            }
            else {
                h0.g(p0.getWidth(), p0.getHeight());
            }
            p0.m = p0.l;
            S0.h h2 = p0.k;
            p0.l = h2;
            c c0 = p0.p;
            if(c0 != null) {
                h2.a(c0.b);
            }
            this.o = true;
        }
    }

    public final int h(double f) {
        return (int)Math.round(f * ((double)this.b.getResources().getDisplayMetrics().density));
    }
}

