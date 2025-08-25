package o0;

import S0.d;
import Y0.b;
import Z.n;
import c1.p;
import java.util.HashSet;
import o.M0;

public final class a implements b, Z0.a {
    public c i;
    public p j;
    public Z0.b k;

    @Override  // Z0.a
    public final void onAttachedToActivity(Z0.b b0) {
        d d0 = (d)((M0)b0).j;
        c c0 = this.i;
        if(c0 != null) {
            c0.k = d0;
        }
        this.k = b0;
        ((M0)b0).a(c0);
        ((HashSet)((M0)this.k).l).add(this.i);
    }

    @Override  // Y0.b
    public final void onAttachedToEngine(Y0.a a0) {
        this.i = new c(a0.a);
        p p0 = new p(a0.b, "flutter.baseflow.com/permissions/methods");
        this.j = p0;
        n n0 = new n(17);
        c c0 = this.i;
        n n1 = new n(18);
        p0.b(new e2.c(a0.a, n0, c0, n1));
    }

    @Override  // Z0.a
    public final void onDetachedFromActivity() {
        c c0 = this.i;
        if(c0 != null) {
            c0.k = null;
        }
        Z0.b b0 = this.k;
        if(b0 != null) {
            ((HashSet)((M0)b0).m).remove(c0);
            ((HashSet)((M0)this.k).l).remove(this.i);
        }
        this.k = null;
    }

    @Override  // Z0.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.onDetachedFromActivity();
    }

    @Override  // Y0.b
    public final void onDetachedFromEngine(Y0.a a0) {
        this.j.b(null);
        this.j = null;
    }

    @Override  // Z0.a
    public final void onReattachedToActivityForConfigChanges(Z0.b b0) {
        this.onAttachedToActivity(b0);
    }
}

