package n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.TextView;
import o.n0;
import o.o0;

public final class r extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public int A;
    public boolean B;
    public final Context j;
    public final i k;
    public final g l;
    public final boolean m;
    public final int n;
    public final int o;
    public final o0 p;
    public final c q;
    public final d r;
    public l s;
    public View t;
    public View u;
    public n v;
    public ViewTreeObserver w;
    public boolean x;
    public boolean y;
    public int z;

    public r(int v, Context context0, View view0, i i0, boolean z) {
        this.q = new c(this, 1);
        this.r = new d(this, 1);
        this.A = 0;
        this.j = context0;
        this.k = i0;
        this.m = z;
        this.l = new g(i0, LayoutInflater.from(context0), z, 0x7F0B0013);  // layout:abc_popup_menu_item_layout
        this.o = v;
        Resources resources0 = context0.getResources();
        this.n = Math.max(resources0.getDisplayMetrics().widthPixels / 2, resources0.getDimensionPixelSize(0x7F060017));  // dimen:abc_config_prefDialogWidth
        this.t = view0;
        this.p = new o0(context0, v);  // 初始化器: Lo/j0;-><init>(Landroid/content/Context;I)V
        i0.b(this, context0);
    }

    @Override  // n.o
    public final void a(i i0, boolean z) {
        if(i0 == this.k) {
            this.dismiss();
            n n0 = this.v;
            if(n0 != null) {
                n0.a(i0, z);
            }
        }
    }

    @Override  // n.q
    public final void c() {
        if(this.h()) {
            return;
        }
        if(!this.x) {
            View view0 = this.t;
            if(view0 != null) {
                this.u = view0;
                o0 o00 = this.p;
                o00.D.setOnDismissListener(this);
                o00.u = this;
                o00.C = true;
                o00.D.setFocusable(true);
                View view1 = this.u;
                boolean z = this.w == null;
                ViewTreeObserver viewTreeObserver0 = view1.getViewTreeObserver();
                this.w = viewTreeObserver0;
                if(z) {
                    viewTreeObserver0.addOnGlobalLayoutListener(this.q);
                }
                view1.addOnAttachStateChangeListener(this.r);
                o00.t = view1;
                o00.r = this.A;
                Context context0 = this.j;
                g g0 = this.l;
                if(!this.y) {
                    this.z = k.m(g0, context0, this.n);
                    this.y = true;
                }
                int v = this.z;
                Drawable drawable0 = o00.D.getBackground();
                if(drawable0 == null) {
                    o00.l = v;
                }
                else {
                    drawable0.getPadding(o00.A);
                    o00.l = o00.A.left + o00.A.right + v;
                }
                o00.D.setInputMethodMode(2);
                o00.B = this.i == null ? null : new Rect(this.i);
                o00.c();
                n0 n00 = o00.k;
                n00.setOnKeyListener(this);
                if(this.B) {
                    i i0 = this.k;
                    if(i0.l != null) {
                        FrameLayout frameLayout0 = (FrameLayout)LayoutInflater.from(context0).inflate(0x7F0B0012, n00, false);  // layout:abc_popup_menu_header_item_layout
                        TextView textView0 = (TextView)frameLayout0.findViewById(0x1020016);
                        if(textView0 != null) {
                            textView0.setText(i0.l);
                        }
                        frameLayout0.setEnabled(false);
                        n00.addHeaderView(frameLayout0, null, false);
                    }
                }
                o00.a(g0);
                o00.c();
                return;
            }
        }
        throw new IllegalStateException("StandardMenuPopup cannot be used without an anchor");
    }

    @Override  // n.o
    public final boolean d(s s0) {
        if(s0.hasVisibleItems()) {
            m m0 = new m(this.o, this.j, this.u, s0, this.m);
            n n0 = this.v;
            m0.h = n0;
            k k0 = m0.i;
            if(k0 != null) {
                k0.f(n0);
            }
            boolean z = k.u(s0);
            m0.g = z;
            k k1 = m0.i;
            if(k1 != null) {
                k1.o(z);
            }
            m0.j = this.s;
            this.s = null;
            this.k.c(false);
            int v = this.p.m;
            int v1 = this.p.o ? this.p.n : 0;
            if((Gravity.getAbsoluteGravity(this.A, this.t.getLayoutDirection()) & 7) == 5) {
                v += this.t.getWidth();
            }
            boolean z1 = false;
            if(m0.b()) {
                z1 = true;
            }
            else if(m0.e != null) {
                z1 = true;
                m0.d(v, v1, true, true);
            }
            if(z1) {
                n n1 = this.v;
                if(n1 != null) {
                    n1.c(s0);
                }
                return true;
            }
        }
        return false;
    }

    @Override  // n.q
    public final void dismiss() {
        if(this.h()) {
            this.p.dismiss();
        }
    }

    @Override  // n.o
    public final boolean e() {
        return false;
    }

    @Override  // n.o
    public final void f(n n0) {
        this.v = n0;
    }

    @Override  // n.o
    public final void g() {
        this.y = false;
        g g0 = this.l;
        if(g0 != null) {
            g0.notifyDataSetChanged();
        }
    }

    // 去混淆评级： 低(20)
    @Override  // n.q
    public final boolean h() {
        return !this.x && this.p.D.isShowing();
    }

    @Override  // n.q
    public final ListView i() {
        return this.p.k;
    }

    @Override  // n.k
    public final void l(i i0) {
    }

    @Override  // n.k
    public final void n(View view0) {
        this.t = view0;
    }

    @Override  // n.k
    public final void o(boolean z) {
        this.l.c = z;
    }

    @Override  // android.widget.PopupWindow$OnDismissListener
    public final void onDismiss() {
        this.x = true;
        this.k.c(true);
        ViewTreeObserver viewTreeObserver0 = this.w;
        if(viewTreeObserver0 != null) {
            if(!viewTreeObserver0.isAlive()) {
                this.w = this.u.getViewTreeObserver();
            }
            this.w.removeGlobalOnLayoutListener(this.q);
            this.w = null;
        }
        this.u.removeOnAttachStateChangeListener(this.r);
        l l0 = this.s;
        if(l0 != null) {
            l0.onDismiss();
        }
    }

    @Override  // android.view.View$OnKeyListener
    public final boolean onKey(View view0, int v, KeyEvent keyEvent0) {
        if(keyEvent0.getAction() == 1 && v == 82) {
            this.dismiss();
            return true;
        }
        return false;
    }

    @Override  // n.k
    public final void p(int v) {
        this.A = v;
    }

    @Override  // n.k
    public final void q(int v) {
        this.p.m = v;
    }

    @Override  // n.k
    public final void r(PopupWindow.OnDismissListener popupWindow$OnDismissListener0) {
        this.s = (l)popupWindow$OnDismissListener0;
    }

    @Override  // n.k
    public final void s(boolean z) {
        this.B = z;
    }

    @Override  // n.k
    public final void t(int v) {
        this.p.n = v;
        this.p.o = true;
    }
}

