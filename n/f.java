package n;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Handler;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View.OnKeyListener;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow.OnDismissListener;
import android.widget.TextView;
import b1.e;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import o.l0;
import o.m0;
import o.n0;
import o.o0;
import o.v;

public final class f extends k implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public int A;
    public int B;
    public boolean C;
    public boolean D;
    public n E;
    public ViewTreeObserver F;
    public l G;
    public boolean H;
    public final Context j;
    public final int k;
    public final int l;
    public final boolean m;
    public final Handler n;
    public final ArrayList o;
    public final ArrayList p;
    public final c q;
    public final d r;
    public final e s;
    public int t;
    public int u;
    public View v;
    public View w;
    public int x;
    public boolean y;
    public boolean z;

    public f(Context context0, View view0, int v, boolean z) {
        this.o = new ArrayList();
        this.p = new ArrayList();
        this.q = new c(this, 0);
        this.r = new d(this, 0);
        this.s = new e(this, 27);
        int v1 = 0;
        this.t = 0;
        this.u = 0;
        this.j = context0;
        this.v = view0;
        this.l = v;
        this.m = z;
        this.C = false;
        if(view0.getLayoutDirection() != 1) {
            v1 = 1;
        }
        this.x = v1;
        Resources resources0 = context0.getResources();
        this.k = Math.max(resources0.getDisplayMetrics().widthPixels / 2, resources0.getDimensionPixelSize(0x7F060017));  // dimen:abc_config_prefDialogWidth
        this.n = new Handler();
    }

    @Override  // n.o
    public final void a(i i0, boolean z) {
        ArrayList arrayList0 = this.p;
        int v = arrayList0.size();
        int v1;
        for(v1 = 0; true; ++v1) {
            if(v1 >= v) {
                v1 = -1;
                break;
            }
            if(i0 == ((n.e)arrayList0.get(v1)).b) {
                break;
            }
        }
        if(v1 >= 0) {
            if(v1 + 1 < arrayList0.size()) {
                ((n.e)arrayList0.get(v1 + 1)).b.c(false);
            }
            n.e e0 = (n.e)arrayList0.remove(v1);
            CopyOnWriteArrayList copyOnWriteArrayList0 = e0.b.r;
            for(Object object0: copyOnWriteArrayList0) {
                WeakReference weakReference0 = (WeakReference)object0;
                o o0 = (o)weakReference0.get();
                if(o0 == null || o0 == this) {
                    copyOnWriteArrayList0.remove(weakReference0);
                }
            }
            o0 o00 = e0.a;
            if(this.H) {
                if(Build.VERSION.SDK_INT >= 23) {
                    l0.b(o00.D, null);
                }
                o00.D.setAnimationStyle(0);
            }
            o00.dismiss();
            int v2 = arrayList0.size();
            if(v2 > 0) {
                this.x = ((n.e)arrayList0.get(v2 - 1)).c;
            }
            else {
                this.x = this.v.getLayoutDirection() == 1 ? 0 : 1;
            }
            if(v2 == 0) {
                this.dismiss();
                n n0 = this.E;
                if(n0 != null) {
                    n0.a(i0, true);
                }
                ViewTreeObserver viewTreeObserver0 = this.F;
                if(viewTreeObserver0 != null) {
                    if(viewTreeObserver0.isAlive()) {
                        this.F.removeGlobalOnLayoutListener(this.q);
                    }
                    this.F = null;
                }
                this.w.removeOnAttachStateChangeListener(this.r);
                this.G.onDismiss();
                return;
            }
            if(z) {
                ((n.e)arrayList0.get(0)).b.c(false);
            }
        }
    }

    @Override  // n.q
    public final void c() {
        if(!this.h()) {
            ArrayList arrayList0 = this.o;
            for(Object object0: arrayList0) {
                this.v(((i)object0));
            }
            arrayList0.clear();
            View view0 = this.v;
            this.w = view0;
            if(view0 != null) {
                boolean z = this.F == null;
                ViewTreeObserver viewTreeObserver0 = view0.getViewTreeObserver();
                this.F = viewTreeObserver0;
                if(z) {
                    viewTreeObserver0.addOnGlobalLayoutListener(this.q);
                }
                this.w.addOnAttachStateChangeListener(this.r);
            }
        }
    }

    @Override  // n.o
    public final boolean d(s s0) {
        for(Object object0: this.p) {
            n.e e0 = (n.e)object0;
            if(s0 == e0.b) {
                e0.a.k.requestFocus();
                return true;
            }
            if(false) {
                break;
            }
        }
        if(s0.hasVisibleItems()) {
            this.l(s0);
            n n0 = this.E;
            if(n0 != null) {
                n0.c(s0);
            }
            return true;
        }
        return false;
    }

    @Override  // n.q
    public final void dismiss() {
        ArrayList arrayList0 = this.p;
        int v = arrayList0.size();
        if(v > 0) {
            n.e[] arr_e = (n.e[])arrayList0.toArray(new n.e[v]);
            for(int v1 = v - 1; v1 >= 0; --v1) {
                n.e e0 = arr_e[v1];
                if(e0.a.D.isShowing()) {
                    e0.a.dismiss();
                }
            }
        }
    }

    @Override  // n.o
    public final boolean e() {
        return false;
    }

    @Override  // n.o
    public final void f(n n0) {
        this.E = n0;
    }

    @Override  // n.o
    public final void g() {
        for(Object object0: this.p) {
            ListAdapter listAdapter0 = ((n.e)object0).a.k.getAdapter();
            (listAdapter0 instanceof HeaderViewListAdapter ? ((g)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter()) : ((g)listAdapter0)).notifyDataSetChanged();
        }
    }

    @Override  // n.q
    public final boolean h() {
        return this.p.size() > 0 && ((n.e)this.p.get(0)).a.D.isShowing();
    }

    @Override  // n.q
    public final ListView i() {
        ArrayList arrayList0 = this.p;
        return arrayList0.isEmpty() ? null : ((n.e)arrayList0.get(arrayList0.size() - 1)).a.k;
    }

    @Override  // n.k
    public final void l(i i0) {
        i0.b(this, this.j);
        if(this.h()) {
            this.v(i0);
            return;
        }
        this.o.add(i0);
    }

    @Override  // n.k
    public final void n(View view0) {
        if(this.v != view0) {
            this.v = view0;
            this.u = Gravity.getAbsoluteGravity(this.t, view0.getLayoutDirection());
        }
    }

    @Override  // n.k
    public final void o(boolean z) {
        this.C = z;
    }

    @Override  // android.widget.PopupWindow$OnDismissListener
    public final void onDismiss() {
        n.e e0;
        ArrayList arrayList0 = this.p;
        int v = arrayList0.size();
        for(int v1 = 0; true; ++v1) {
            e0 = null;
            if(v1 >= v) {
                break;
            }
            n.e e1 = (n.e)arrayList0.get(v1);
            if(!e1.a.D.isShowing()) {
                e0 = e1;
                break;
            }
        }
        if(e0 != null) {
            e0.b.c(false);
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
        if(this.t != v) {
            this.t = v;
            this.u = Gravity.getAbsoluteGravity(v, this.v.getLayoutDirection());
        }
    }

    @Override  // n.k
    public final void q(int v) {
        this.y = true;
        this.A = v;
    }

    @Override  // n.k
    public final void r(PopupWindow.OnDismissListener popupWindow$OnDismissListener0) {
        this.G = (l)popupWindow$OnDismissListener0;
    }

    @Override  // n.k
    public final void s(boolean z) {
        this.D = z;
    }

    @Override  // n.k
    public final void t(int v) {
        this.z = true;
        this.B = v;
    }

    public final void v(i i0) {
        int v15;
        int v12;
        int v11;
        int v10;
        g g1;
        int v4;
        View view0;
        n.e e0;
        Context context0 = this.j;
        LayoutInflater layoutInflater0 = LayoutInflater.from(context0);
        g g0 = new g(i0, layoutInflater0, this.m, 0x7F0B000B);  // layout:abc_cascading_menu_item_layout
        if(!this.h() && this.C) {
            g0.c = true;
        }
        else if(this.h()) {
            g0.c = k.u(i0);
        }
        int v = k.m(g0, context0, this.k);
        o0 o00 = new o0(context0, this.l);  // 初始化器: Lo/j0;-><init>(Landroid/content/Context;I)V
        v v1 = o00.D;
        o00.H = this.s;
        o00.u = this;
        v1.setOnDismissListener(this);
        o00.t = this.v;
        o00.r = this.u;
        o00.C = true;
        v1.setFocusable(true);
        v1.setInputMethodMode(2);
        o00.a(g0);
        Drawable drawable0 = v1.getBackground();
        if(drawable0 == null) {
            o00.l = v;
        }
        else {
            drawable0.getPadding(o00.A);
            o00.l = o00.A.left + o00.A.right + v;
        }
        o00.r = this.u;
        ArrayList arrayList0 = this.p;
        if(arrayList0.size() > 0) {
            e0 = (n.e)arrayList0.get(arrayList0.size() - 1);
            i i1 = e0.b;
            int v2 = i1.f.size();
            for(int v3 = 0; true; ++v3) {
                MenuItem menuItem0 = null;
                if(v3 >= v2) {
                    break;
                }
                MenuItem menuItem1 = i1.getItem(v3);
                if(menuItem1.hasSubMenu() && i0 == menuItem1.getSubMenu()) {
                    menuItem0 = menuItem1;
                    break;
                }
            }
            if(menuItem0 == null) {
                view0 = null;
            }
            else {
                n0 n00 = e0.a.k;
                ListAdapter listAdapter0 = n00.getAdapter();
                if(listAdapter0 instanceof HeaderViewListAdapter) {
                    v4 = ((HeaderViewListAdapter)listAdapter0).getHeadersCount();
                    g1 = (g)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter();
                }
                else {
                    g1 = (g)listAdapter0;
                    v4 = 0;
                }
                int v5 = g1.getCount();
                int v6;
                for(v6 = 0; true; ++v6) {
                    if(v6 >= v5) {
                        v6 = -1;
                        break;
                    }
                    if(menuItem0 == g1.b(v6)) {
                        break;
                    }
                }
                if(v6 == -1) {
                    view0 = null;
                }
                else {
                    int v7 = v6 + v4 - n00.getFirstVisiblePosition();
                    view0 = v7 < 0 || v7 >= n00.getChildCount() ? null : n00.getChildAt(v7);
                }
            }
        }
        else {
            view0 = null;
            e0 = null;
        }
        if(view0 == null) {
            if(this.y) {
                o00.m = this.A;
            }
            if(this.z) {
                o00.n = this.B;
                o00.o = true;
            }
            o00.B = this.i == null ? null : new Rect(this.i);
        }
        else {
            if(Build.VERSION.SDK_INT <= 28) {
                Method method0 = o0.I;
                if(method0 != null) {
                    try {
                        method0.invoke(v1, Boolean.FALSE);
                    }
                    catch(Exception unused_ex) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            }
            else {
                m0.a(v1, false);
            }
            int v8 = Build.VERSION.SDK_INT;
            if(v8 >= 23) {
                l0.a(v1, null);
            }
            n0 n01 = ((n.e)arrayList0.get(arrayList0.size() - 1)).a.k;
            int[] arr_v = new int[2];
            n01.getLocationOnScreen(arr_v);
            Rect rect0 = new Rect();
            this.w.getWindowVisibleDisplayFrame(rect0);
            if(this.x == 1) {
                int v9 = arr_v[0];
                v10 = n01.getWidth() + v9 + v <= rect0.right ? 1 : 0;
            }
            else {
                v10 = arr_v[0] - v >= 0 ? 0 : 1;
            }
            this.x = v10;
            if(v8 >= 26) {
                o00.t = view0;
                v11 = 0;
                v12 = 0;
            }
            else {
                int[] arr_v1 = new int[2];
                this.v.getLocationOnScreen(arr_v1);
                int[] arr_v2 = new int[2];
                view0.getLocationOnScreen(arr_v2);
                if((this.u & 7) == 5) {
                    int v13 = arr_v1[0];
                    arr_v1[0] = this.v.getWidth() + v13;
                    int v14 = arr_v2[0];
                    arr_v2[0] = view0.getWidth() + v14;
                }
                v11 = arr_v2[1] - arr_v1[1];
                v12 = arr_v2[0] - arr_v1[0];
            }
            if((this.u & 5) != 5) {
                v15 = v10 == 1 ? v12 - v : v12 + view0.getWidth();
            }
            else if(v10 == 1) {
                v15 = v12 + v;
            }
            else {
                v15 = v12 - view0.getWidth();
            }
            o00.m = v15;
            o00.q = true;
            o00.p = true;
            o00.n = v11;
            o00.o = true;
        }
        arrayList0.add(new n.e(o00, i0, this.x));
        o00.c();
        n0 n02 = o00.k;
        n02.setOnKeyListener(this);
        if(e0 == null && this.D && i0.l != null) {
            FrameLayout frameLayout0 = (FrameLayout)layoutInflater0.inflate(0x7F0B0012, n02, false);  // layout:abc_popup_menu_header_item_layout
            TextView textView0 = (TextView)frameLayout0.findViewById(0x1020016);
            frameLayout0.setEnabled(false);
            textView0.setText(i0.l);
            n02.addHeaderView(frameLayout0, null, false);
            o00.c();
        }
    }
}

