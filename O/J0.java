package o;

import E1.C;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Handler;
import android.util.Log;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import h.a;
import java.lang.reflect.Method;
import n.k;
import n.q;
import s3.h;

public abstract class j0 implements q {
    public final Rect A;
    public Rect B;
    public boolean C;
    public final v D;
    public static final Method E;
    public static final Method F;
    public static final Method G;
    public final Context i;
    public ListAdapter j;
    public n0 k;
    public int l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public g0 s;
    public View t;
    public k u;
    public final f0 v;
    public final i0 w;
    public final h0 x;
    public final f0 y;
    public final Handler z;

    static {
        Class class0 = Boolean.TYPE;
        Class class1 = PopupWindow.class;
        if(Build.VERSION.SDK_INT <= 28) {
            try {
                j0.E = class1.getDeclaredMethod("setClipToScreenEnabled", class0);
            }
            catch(NoSuchMethodException unused_ex) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                j0.G = class1.getDeclaredMethod("setEpicenterBounds", Rect.class);
            }
            catch(NoSuchMethodException unused_ex) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
        if(Build.VERSION.SDK_INT <= 23) {
            try {
                j0.F = class1.getDeclaredMethod("getMaxAvailableHeight", View.class, Integer.TYPE, class0);
            }
            catch(NoSuchMethodException unused_ex) {
                Log.i("ListPopupWindow", "Could not find method getMaxAvailableHeight(View, int, boolean) on PopupWindow. Oh well.");
            }
        }
    }

    public j0(Context context0, int v) {
        Drawable drawable0;
        this.l = -2;
        this.r = 0;
        this.v = new f0(this, 1);
        this.w = new i0(this);
        this.x = new h0(this);
        this.y = new f0(this, 0);
        this.A = new Rect();
        this.i = context0;
        this.z = new Handler(context0.getMainLooper());
        TypedArray typedArray0 = context0.obtainStyledAttributes(null, a.k, v, 0);
        this.m = typedArray0.getDimensionPixelOffset(0, 0);
        int v1 = typedArray0.getDimensionPixelOffset(1, 0);
        this.n = v1;
        if(v1 != 0) {
            this.o = true;
        }
        typedArray0.recycle();
        v v2 = new v(context0, null, v, 0);  // 初始化器: Landroid/widget/PopupWindow;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
        TypedArray typedArray1 = context0.obtainStyledAttributes(null, a.o, v, 0);
        if(typedArray1.hasValue(2)) {
            h.G(v2, typedArray1.getBoolean(2, false));
        }
        if(typedArray1.hasValue(0)) {
            int v3 = typedArray1.getResourceId(0, 0);
            drawable0 = v3 == 0 ? typedArray1.getDrawable(0) : C.A(context0, v3);
        }
        else {
            drawable0 = typedArray1.getDrawable(0);
        }
        v2.setBackgroundDrawable(drawable0);
        typedArray1.recycle();
        this.D = v2;
        v2.setInputMethodMode(1);
    }

    public final void a(ListAdapter listAdapter0) {
        g0 g00 = this.s;
        if(g00 == null) {
            this.s = new g0(this);
        }
        else {
            ListAdapter listAdapter1 = this.j;
            if(listAdapter1 != null) {
                listAdapter1.unregisterDataSetObserver(g00);
            }
        }
        this.j = listAdapter0;
        if(listAdapter0 != null) {
            listAdapter0.registerDataSetObserver(this.s);
        }
        n0 n00 = this.k;
        if(n00 != null) {
            n00.setAdapter(this.j);
        }
    }

    @Override  // n.q
    public final void c() {
        int v10;
        int v7;
        int v4;
        int v2;
        v v0 = this.D;
        Context context0 = this.i;
        if(this.k == null) {
            n0 n00 = new n0(context0, !this.C);
            n00.setHoverListener(((o0)this));
            this.k = n00;
            n00.setAdapter(this.j);
            this.k.setOnItemClickListener(this.u);
            this.k.setFocusable(true);
            this.k.setFocusableInTouchMode(true);
            this.k.setOnItemSelectedListener(new c0(this));
            this.k.setOnScrollListener(this.x);
            v0.setContentView(this.k);
        }
        else {
            ViewGroup viewGroup0 = (ViewGroup)v0.getContentView();
        }
        Drawable drawable0 = v0.getBackground();
        Rect rect0 = this.A;
        if(drawable0 == null) {
            rect0.setEmpty();
            v2 = 0;
        }
        else {
            drawable0.getPadding(rect0);
            int v1 = rect0.top;
            v2 = rect0.bottom + v1;
            if(!this.o) {
                this.n = -v1;
            }
        }
        boolean z = v0.getInputMethodMode() == 2;
        View view0 = this.t;
        int v3 = this.n;
        if(Build.VERSION.SDK_INT <= 23) {
            Method method0 = j0.F;
            if(method0 == null) {
                v4 = v0.getMaxAvailableHeight(view0, v3);
            }
            else {
                try {
                    v4 = (int)(((Integer)method0.invoke(v0, view0, v3, Boolean.valueOf(z))));
                }
                catch(Exception unused_ex) {
                    Log.i("ListPopupWindow", "Could not call getMaxAvailableHeightMethod(View, int, boolean) on PopupWindow. Using the public version.");
                    v4 = v0.getMaxAvailableHeight(view0, v3);
                }
            }
        }
        else {
            v4 = d0.a(v0, view0, v3, z);
        }
        int v5 = this.l;
        int v6 = -1;
        switch(v5) {
            case -2: {
                v7 = View.MeasureSpec.makeMeasureSpec(context0.getResources().getDisplayMetrics().widthPixels - (rect0.left + rect0.right), 0x80000000);
                break;
            }
            case -1: {
                v7 = View.MeasureSpec.makeMeasureSpec(context0.getResources().getDisplayMetrics().widthPixels - (rect0.left + rect0.right), 0x40000000);
                break;
            }
            default: {
                v7 = View.MeasureSpec.makeMeasureSpec(v5, 0x40000000);
            }
        }
        int v8 = this.k.a(v7, v4);
        if(v8 > 0) {
            int v9 = this.k.getPaddingTop();
            v10 = this.k.getPaddingBottom() + v9 + v2;
        }
        else {
            v10 = 0;
        }
        int v11 = v8 + v10;
        this.D.getInputMethodMode();
        if(Build.VERSION.SDK_INT >= 23) {
            A.a.u(v0);
        }
        else {
            if(!h.d) {
                try {
                    Method method1 = PopupWindow.class.getDeclaredMethod("setWindowLayoutType", Integer.TYPE);
                    h.c = method1;
                    method1.setAccessible(true);
                }
                catch(Exception unused_ex) {
                }
                h.d = true;
            }
            Method method2 = h.c;
            if(method2 != null) {
                try {
                    method2.invoke(v0, 1002);
                }
                catch(Exception unused_ex) {
                }
            }
        }
        if(!v0.isShowing()) {
            int v15 = this.l;
            if(v15 == -1) {
                v15 = -1;
            }
            else if(v15 == -2) {
                v15 = this.t.getWidth();
            }
            v0.setWidth(v15);
            v0.setHeight(v11);
            if(Build.VERSION.SDK_INT <= 28) {
                Method method3 = j0.E;
                if(method3 != null) {
                    try {
                        method3.invoke(v0, Boolean.TRUE);
                    }
                    catch(Exception unused_ex) {
                        Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                    }
                }
            }
            else {
                e0.b(v0, true);
            }
            v0.setOutsideTouchable(true);
            v0.setTouchInterceptor(this.w);
            if(this.q) {
                h.G(v0, this.p);
            }
            if(Build.VERSION.SDK_INT <= 28) {
                Method method4 = j0.G;
                if(method4 != null) {
                    try {
                        method4.invoke(v0, this.B);
                    }
                    catch(Exception exception0) {
                        Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", exception0);
                    }
                }
            }
            else {
                e0.a(v0, this.B);
            }
            v0.showAsDropDown(this.t, this.m, this.n, this.r);
            this.k.setSelection(-1);
            if(!this.C || this.k.isInTouchMode()) {
                n0 n01 = this.k;
                if(n01 != null) {
                    n01.setListSelectionHidden(true);
                    n01.requestLayout();
                }
            }
            if(!this.C) {
                this.z.post(this.y);
            }
        }
        else if(this.t.isAttachedToWindow()) {
            int v12 = this.l;
            if(v12 == -1) {
                v12 = -1;
            }
            else if(v12 == -2) {
                v12 = this.t.getWidth();
            }
            v0.setOutsideTouchable(true);
            View view1 = this.t;
            int v13 = this.m;
            int v14 = this.n;
            if(v11 >= 0) {
                v6 = v11;
            }
            v0.update(view1, v13, v14, (v12 >= 0 ? v12 : -1), v6);
        }
    }

    @Override  // n.q
    public final void dismiss() {
        this.D.dismiss();
        this.D.setContentView(null);
        this.k = null;
        this.z.removeCallbacks(this.v);
    }

    @Override  // n.q
    public final boolean h() {
        return this.D.isShowing();
    }

    @Override  // n.q
    public final ListView i() {
        return this.k;
    }
}

