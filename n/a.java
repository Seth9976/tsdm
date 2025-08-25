package n;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View.OnAttachStateChangeListener;
import android.view.View.OnTouchListener;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.appcompat.view.menu.ActionMenuItemView;
import o.X;
import o.Z;
import o.g;
import o.h;
import o.i;
import o.j;

public final class a implements View.OnAttachStateChangeListener, View.OnTouchListener {
    public final float i;
    public final int j;
    public final int k;
    public final View l;
    public Z m;
    public Z n;
    public boolean o;
    public int p;
    public final int[] q;
    public final int r;
    public final View s;

    public a(View view0) {
        this.q = new int[2];
        this.l = view0;
        view0.setLongClickable(true);
        view0.addOnAttachStateChangeListener(this);
        this.i = (float)ViewConfiguration.get(view0.getContext()).getScaledTouchSlop();
        this.j = 100;
        this.k = (ViewConfiguration.getLongPressTimeout() + 100) / 2;
    }

    public a(ActionMenuItemView actionMenuItemView0) {
        this.r = 0;
        this.s = actionMenuItemView0;
        this(actionMenuItemView0);
    }

    public a(i i0, i i1) {
        this.r = 1;
        this.s = i0;
        this(i1);
    }

    public final void a() {
        Z z0 = this.n;
        View view0 = this.l;
        if(z0 != null) {
            view0.removeCallbacks(z0);
        }
        Z z1 = this.m;
        if(z1 != null) {
            view0.removeCallbacks(z1);
        }
    }

    public final k b() {
        if(this.r != 0) {
            g g0 = ((i)this.s).l.z;
            return g0 == null ? null : g0.a();
        }
        b b0 = ((ActionMenuItemView)this.s).u;
        if(b0 != null) {
            g g1 = ((h)b0).a.A;
            return g1 == null ? null : g1.a();
        }
        return null;
    }

    public final boolean c() {
        if(this.r != 0) {
            ((i)this.s).l.i();
            return true;
        }
        n.h h0 = ((ActionMenuItemView)this.s).s;
        if(h0 != null && h0.a(((ActionMenuItemView)this.s).p)) {
            k k0 = this.b();
            return k0 != null && k0.h();
        }
        return false;
    }

    @Override  // android.view.View$OnTouchListener
    public final boolean onTouch(View view0, MotionEvent motionEvent0) {
        boolean z3;
        boolean z2;
        boolean z4;
        boolean z = this.o;
        View view1 = this.l;
        if(z) {
            k k0 = this.b();
            if(k0 == null || !k0.h()) {
            label_21:
                if(this.r == 1) {
                    j j0 = ((i)this.s).l;
                    if(j0.B == null) {
                        j0.h();
                        z4 = true;
                    }
                    else {
                        z4 = false;
                    }
                }
                else {
                    k k1 = this.b();
                    if(k1 != null && k1.h()) {
                        k1.dismiss();
                    }
                    z4 = true;
                }
                z3 = z4 ? false : true;
            }
            else {
                X x0 = (X)k0.i();
                if(x0 != null && x0.isShown()) {
                    MotionEvent motionEvent1 = MotionEvent.obtainNoHistory(motionEvent0);
                    view1.getLocationOnScreen(this.q);
                    motionEvent1.offsetLocation(((float)this.q[0]), ((float)this.q[1]));
                    x0.getLocationOnScreen(this.q);
                    motionEvent1.offsetLocation(((float)(-this.q[0])), ((float)(-this.q[1])));
                    boolean z1 = x0.b(this.p, motionEvent1);
                    motionEvent1.recycle();
                    switch(motionEvent0.getActionMasked()) {
                        case 1: 
                        case 3: {
                            z2 = false;
                            break;
                        }
                        default: {
                            z2 = true;
                        }
                    }
                    if(z1 && z2) {
                        z3 = true;
                        this.o = z3;
                        return z3 || z;
                    }
                }
                goto label_21;
            }
        }
        else {
            if(view1.isEnabled()) {
                switch(motionEvent0.getActionMasked()) {
                    case 0: {
                        this.p = motionEvent0.getPointerId(0);
                        if(this.m == null) {
                            this.m = new Z(this, 0);
                        }
                        view1.postDelayed(this.m, ((long)this.j));
                        if(this.n == null) {
                            this.n = new Z(this, 1);
                        }
                        view1.postDelayed(this.n, ((long)this.k));
                        z3 = false;
                        break;
                    }
                    case 2: {
                        int v = motionEvent0.findPointerIndex(this.p);
                        if(v >= 0) {
                            float f = motionEvent0.getX(v);
                            float f1 = motionEvent0.getY(v);
                            if(f >= -this.i && f1 >= -this.i && f < ((float)(view1.getRight() - view1.getLeft())) + this.i && f1 < ((float)(view1.getBottom() - view1.getTop())) + this.i) {
                                z3 = false;
                            }
                            else {
                                this.a();
                                view1.getParent().requestDisallowInterceptTouchEvent(true);
                                z3 = this.c();
                            }
                        }
                        else {
                            z3 = false;
                        }
                        break;
                    }
                    case 1: 
                    case 3: {
                        this.a();
                        z3 = false;
                        break;
                    }
                    default: {
                        z3 = false;
                    }
                }
            }
            else {
                z3 = false;
            }
            if(z3) {
                long v1 = SystemClock.uptimeMillis();
                MotionEvent motionEvent2 = MotionEvent.obtain(v1, v1, 3, 0.0f, 0.0f, 0);
                view1.onTouchEvent(motionEvent2);
                motionEvent2.recycle();
            }
        }
        this.o = z3;
        return z3 || z;
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view0) {
    }

    @Override  // android.view.View$OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view0) {
        this.o = false;
        this.p = -1;
        Z z0 = this.m;
        if(z0 != null) {
            this.l.removeCallbacks(z0);
        }
    }
}

