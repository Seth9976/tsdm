package o;

import D.a;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import b1.e;
import java.util.ArrayList;
import n.i;
import n.k;
import n.n;
import n.o;
import n.p;
import n.s;

public final class j implements o {
    public g A;
    public a B;
    public h C;
    public final e D;
    public final Context i;
    public Context j;
    public i k;
    public final LayoutInflater l;
    public n m;
    public final int n;
    public ActionMenuView o;
    public o.i p;
    public Drawable q;
    public boolean r;
    public boolean s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public final SparseBooleanArray y;
    public g z;

    public j(Context context0) {
        this.i = context0;
        this.l = LayoutInflater.from(context0);
        this.n = 0x7F0B0002;  // layout:abc_action_menu_item_layout
        this.y = new SparseBooleanArray();
        this.D = new e(this, 29);
    }

    @Override  // n.o
    public final void a(i i0, boolean z) {
        this.h();
        g g0 = this.A;
        if(g0 != null && g0.b()) {
            g0.i.dismiss();
        }
        n n0 = this.m;
        if(n0 != null) {
            n0.a(i0, z);
        }
    }

    @Override  // n.o
    public final void b(Context context0, i i0) {
        this.j = context0;
        LayoutInflater.from(context0);
        this.k = i0;
        Resources resources0 = context0.getResources();
        if(!this.t) {
            this.s = true;
        }
        int v = 2;
        this.u = context0.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration0 = context0.getResources().getConfiguration();
        int v1 = configuration0.screenWidthDp;
        int v2 = configuration0.screenHeightDp;
        if(configuration0.smallestScreenWidthDp > 600 || v1 > 600 || v1 > 960 && v2 > 720 || v1 > 720 && v2 > 960) {
            v = 5;
        }
        else if(v1 >= 500 || v1 > 640 && v2 > 480 || v1 > 480 && v2 > 640) {
            v = 4;
        }
        else if(v1 >= 360) {
            v = 3;
        }
        this.w = v;
        int v3 = this.u;
        if(this.s) {
            if(this.p == null) {
                o.i i1 = new o.i(this, this.i);
                this.p = i1;
                if(this.r) {
                    i1.setImageDrawable(this.q);
                    this.q = null;
                    this.r = false;
                }
                this.p.measure(0, 0);
            }
            v3 -= this.p.getMeasuredWidth();
        }
        else {
            this.p = null;
        }
        this.v = v3;
        resources0.getDisplayMetrics();
    }

    public final View c(n.j j0, View view0, ActionMenuView actionMenuView0) {
        View view1 = j0.z == null ? null : j0.z;
        int v = 8;
        if(view1 == null || (j0.y & 8) != 0 && j0.z != null) {
            p p0 = view0 instanceof p ? ((p)view0) : ((p)this.l.inflate(this.n, actionMenuView0, false));
            p0.a(j0);
            ((ActionMenuItemView)p0).setItemInvoker(this.o);
            if(this.C == null) {
                this.C = new h(this);
            }
            ((ActionMenuItemView)p0).setPopupCallback(this.C);
            view1 = (View)p0;
        }
        if(!j0.B) {
            v = 0;
        }
        view1.setVisibility(v);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view1.getLayoutParams();
        actionMenuView0.getClass();
        if(!(viewGroup$LayoutParams0 instanceof l)) {
            view1.setLayoutParams(ActionMenuView.i(viewGroup$LayoutParams0));
        }
        return view1;
    }

    @Override  // n.o
    public final boolean d(s s0) {
        boolean z;
        if(s0.hasVisibleItems()) {
            s s1 = s0;
            i i0;
            while((i0 = s1.v) != this.k) {
                s1 = (s)i0;
            }
            ActionMenuView actionMenuView0 = this.o;
            View view0 = null;
            if(actionMenuView0 != null) {
                int v = actionMenuView0.getChildCount();
                for(int v1 = 0; v1 < v; ++v1) {
                    View view1 = actionMenuView0.getChildAt(v1);
                    if(view1 instanceof p && ((p)view1).getItemData() == s1.w) {
                        view0 = view1;
                        break;
                    }
                }
            }
            if(view0 != null) {
                s0.w.getClass();
                int v2 = s0.f.size();
                for(int v3 = 0; true; ++v3) {
                    z = false;
                    if(v3 >= v2) {
                        break;
                    }
                    MenuItem menuItem0 = s0.getItem(v3);
                    if(menuItem0.isVisible() && menuItem0.getIcon() != null) {
                        z = true;
                        break;
                    }
                }
                g g0 = new g(this, this.j, s0, view0);
                this.A = g0;
                g0.g = z;
                k k0 = g0.i;
                if(k0 != null) {
                    k0.o(z);
                }
                g g1 = this.A;
                if(!g1.b()) {
                    if(g1.e == null) {
                        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
                    }
                    g1.d(0, 0, false, false);
                }
                n n0 = this.m;
                if(n0 != null) {
                    n0.c(s0);
                }
                return true;
            }
        }
        return false;
    }

    @Override  // n.o
    public final boolean e() {
        int v;
        ArrayList arrayList0;
        i i0 = this.k;
        if(i0 == null) {
            arrayList0 = null;
            v = 0;
        }
        else {
            arrayList0 = i0.k();
            v = arrayList0.size();
        }
        int v1 = this.w;
        int v2 = this.v;
        ActionMenuView actionMenuView0 = this.o;
        boolean z = false;
        int v4 = 0;
        int v5 = 0;
        for(int v3 = 0; v3 < v; ++v3) {
            n.j j0 = (n.j)arrayList0.get(v3);
            int v6 = j0.y;
            if((v6 & 2) == 2) {
                ++v4;
            }
            else if((v6 & 1) == 1) {
                ++v5;
            }
            else {
                z = true;
            }
            if(this.x && j0.B) {
                v1 = 0;
            }
        }
        if(this.s && (z || v5 + v4 > v1)) {
            --v1;
        }
        int v7 = v1 - v4;
        SparseBooleanArray sparseBooleanArray0 = this.y;
        sparseBooleanArray0.clear();
        int v9 = 0;
        for(int v8 = 0; v8 < v; ++v8) {
            n.j j1 = (n.j)arrayList0.get(v8);
            int v10 = j1.y;
            int v11 = j1.b;
            if((v10 & 2) == 2) {
                View view0 = this.c(j1, null, actionMenuView0);
                view0.measure(0, 0);
                int v12 = view0.getMeasuredWidth();
                v2 -= v12;
                if(v9 == 0) {
                    v9 = v12;
                }
                if(v11 != 0) {
                    sparseBooleanArray0.put(v11, true);
                }
                j1.d(true);
            }
            else if((v10 & 1) == 1) {
                boolean z1 = sparseBooleanArray0.get(v11);
                int v13 = v7 <= 0 && !z1 || v2 <= 0 ? 0 : 1;
                if(v13 != 0) {
                    View view1 = this.c(j1, null, actionMenuView0);
                    view1.measure(0, 0);
                    int v14 = view1.getMeasuredWidth();
                    v2 -= v14;
                    if(v9 == 0) {
                        v9 = v14;
                    }
                    v13 &= (v2 + v9 <= 0 ? 0 : 1);
                }
                if(v13 != 0 && v11 != 0) {
                    sparseBooleanArray0.put(v11, true);
                }
                else if(z1) {
                    sparseBooleanArray0.put(v11, false);
                    for(int v15 = 0; v15 < v8; ++v15) {
                        n.j j2 = (n.j)arrayList0.get(v15);
                        if(j2.b == v11) {
                            if((j2.x & 0x20) == 0x20) {
                                ++v7;
                            }
                            j2.d(false);
                        }
                    }
                }
                if(v13 != 0) {
                    --v7;
                }
                j1.d(((boolean)v13));
            }
            else {
                j1.d(false);
            }
        }
        return true;
    }

    @Override  // n.o
    public final void f(n n0) {
        throw null;
    }

    @Override  // n.o
    public final void g() {
        int v3;
        ActionMenuView actionMenuView0 = this.o;
        ArrayList arrayList0 = null;
        int v = 0;
        if(actionMenuView0 != null) {
            i i0 = this.k;
            if(i0 == null) {
                v3 = 0;
            }
            else {
                i0.i();
                ArrayList arrayList1 = this.k.k();
                int v1 = arrayList1.size();
                v3 = 0;
                for(int v2 = 0; v2 < v1; ++v2) {
                    n.j j0 = (n.j)arrayList1.get(v2);
                    if((j0.x & 0x20) == 0x20) {
                        View view0 = actionMenuView0.getChildAt(v3);
                        n.j j1 = view0 instanceof p ? ((p)view0).getItemData() : null;
                        View view1 = this.c(j0, view0, actionMenuView0);
                        if(j0 != j1) {
                            view1.setPressed(false);
                            view1.jumpDrawablesToCurrentState();
                        }
                        if(view1 != view0) {
                            ViewGroup viewGroup0 = (ViewGroup)view1.getParent();
                            if(viewGroup0 != null) {
                                viewGroup0.removeView(view1);
                            }
                            this.o.addView(view1, v3);
                        }
                        ++v3;
                    }
                }
            }
            while(v3 < actionMenuView0.getChildCount()) {
                if(actionMenuView0.getChildAt(v3) == this.p) {
                    ++v3;
                }
                else {
                    actionMenuView0.removeViewAt(v3);
                }
            }
        }
        this.o.requestLayout();
        i i1 = this.k;
        if(i1 != null) {
            i1.i();
            ArrayList arrayList2 = i1.i;
            int v4 = arrayList2.size();
            for(int v5 = 0; v5 < v4; ++v5) {
                ((n.j)arrayList2.get(v5)).getClass();
            }
        }
        i i2 = this.k;
        if(i2 != null) {
            i2.i();
            arrayList0 = i2.j;
        }
        if(this.s && arrayList0 != null) {
            int v6 = arrayList0.size();
            if(v6 == 1) {
                v = !((n.j)arrayList0.get(0)).B;
            }
            else if(v6 > 0) {
                v = 1;
            }
        }
        if(v == 0) {
            o.i i4 = this.p;
            if(i4 != null) {
                ViewParent viewParent0 = i4.getParent();
                ActionMenuView actionMenuView2 = this.o;
                if(viewParent0 == actionMenuView2) {
                    actionMenuView2.removeView(this.p);
                }
            }
        }
        else {
            if(this.p == null) {
                this.p = new o.i(this, this.i);
            }
            ViewGroup viewGroup1 = (ViewGroup)this.p.getParent();
            if(viewGroup1 != this.o) {
                if(viewGroup1 != null) {
                    viewGroup1.removeView(this.p);
                }
                ActionMenuView actionMenuView1 = this.o;
                o.i i3 = this.p;
                actionMenuView1.getClass();
                l l0 = ActionMenuView.h();
                l0.a = true;
                actionMenuView1.addView(i3, l0);
            }
        }
    }

    public final boolean h() {
        a a0 = this.B;
        if(a0 != null) {
            ActionMenuView actionMenuView0 = this.o;
            if(actionMenuView0 != null) {
                actionMenuView0.removeCallbacks(a0);
                this.B = null;
                return true;
            }
        }
        g g0 = this.z;
        if(g0 != null) {
            if(g0.b()) {
                g0.i.dismiss();
            }
            return true;
        }
        return false;
    }

    public final boolean i() {
        if(this.s && (this.z == null || !this.z.b())) {
            i i0 = this.k;
            if(i0 != null && this.o != null && this.B == null) {
                i0.i();
                if(!i0.j.isEmpty()) {
                    a a0 = new a(this, new g(this, this.j, this.k, this.p), 3, false);
                    this.B = a0;
                    this.o.post(a0);
                    return true;
                }
            }
        }
        return false;
    }

    @Override  // n.o
    public final boolean j(n.j j0) {
        return false;
    }

    @Override  // n.o
    public final boolean k(n.j j0) {
        return false;
    }
}

