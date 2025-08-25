package androidx.appcompat.widget;

import B2.a;
import D.b;
import E1.C;
import F0.k;
import G.x;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.os.Parcelable;
import android.text.TextUtils.TruncateAt;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View.MeasureSpec;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.ArrayList;
import m.c;
import n.i;
import n1.m;
import o.B0;
import o.C0;
import o.D0;
import o.E0;
import o.F0;
import o.G0;
import o.G;
import o.H0;
import o.I0;
import o.N;
import o.j;
import o.s;
import o.t0;
import o.u;

public class Toolbar extends ViewGroup {
    public int A;
    public t0 B;
    public int C;
    public int D;
    public final int E;
    public CharSequence F;
    public CharSequence G;
    public ColorStateList H;
    public ColorStateList I;
    public boolean J;
    public boolean K;
    public final ArrayList L;
    public final ArrayList M;
    public final int[] N;
    public final a O;
    public final B0 P;
    public I0 Q;
    public E0 R;
    public boolean S;
    public OnBackInvokedCallback T;
    public OnBackInvokedDispatcher U;
    public boolean V;
    public final b W;
    public ActionMenuView i;
    public G j;
    public G k;
    public s l;
    public u m;
    public final Drawable n;
    public final CharSequence o;
    public s p;
    public View q;
    public Context r;
    public int s;
    public int t;
    public int u;
    public final int v;
    public final int w;
    public int x;
    public int y;
    public int z;

    public Toolbar(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0x7F03016E);  // attr:toolbarStyle
        this.E = 0x800013;
        this.L = new ArrayList();
        this.M = new ArrayList();
        this.N = new int[2];
        this.O = new a(3);
        new ArrayList();
        this.P = new B0(this);
        this.W = new b(this, 8);
        I1.u u0 = I1.u.J(this.getContext(), attributeSet0, h.a.s, 0x7F03016E);  // attr:toolbarStyle
        x.c(this, context0, h.a.s, attributeSet0, ((TypedArray)u0.k), 0x7F03016E);  // attr:toolbarStyle
        TypedArray typedArray0 = (TypedArray)u0.k;
        this.t = typedArray0.getResourceId(28, 0);
        this.u = typedArray0.getResourceId(19, 0);
        this.E = typedArray0.getInteger(0, 0x800013);
        this.v = typedArray0.getInteger(2, 0x30);
        int v = typedArray0.getDimensionPixelOffset(22, 0);
        if(typedArray0.hasValue(27)) {
            v = typedArray0.getDimensionPixelOffset(27, v);
        }
        this.A = v;
        this.z = v;
        this.y = v;
        this.x = v;
        int v1 = typedArray0.getDimensionPixelOffset(25, -1);
        if(v1 >= 0) {
            this.x = v1;
        }
        int v2 = typedArray0.getDimensionPixelOffset(24, -1);
        if(v2 >= 0) {
            this.y = v2;
        }
        int v3 = typedArray0.getDimensionPixelOffset(26, -1);
        if(v3 >= 0) {
            this.z = v3;
        }
        int v4 = typedArray0.getDimensionPixelOffset(23, -1);
        if(v4 >= 0) {
            this.A = v4;
        }
        this.w = typedArray0.getDimensionPixelSize(13, -1);
        int v5 = typedArray0.getDimensionPixelOffset(9, 0x80000000);
        int v6 = typedArray0.getDimensionPixelOffset(5, 0x80000000);
        int v7 = typedArray0.getDimensionPixelSize(7, 0);
        int v8 = typedArray0.getDimensionPixelSize(8, 0);
        this.d();
        t0 t00 = this.B;
        t00.h = false;
        if(v7 != 0x80000000) {
            t00.e = v7;
            t00.a = v7;
        }
        if(v8 != 0x80000000) {
            t00.f = v8;
            t00.b = v8;
        }
        if(v5 != 0x80000000 || v6 != 0x80000000) {
            t00.a(v5, v6);
        }
        this.C = typedArray0.getDimensionPixelOffset(10, 0x80000000);
        this.D = typedArray0.getDimensionPixelOffset(6, 0x80000000);
        this.n = u0.A(4);
        this.o = typedArray0.getText(3);
        CharSequence charSequence0 = typedArray0.getText(21);
        if(!TextUtils.isEmpty(charSequence0)) {
            this.setTitle(charSequence0);
        }
        CharSequence charSequence1 = typedArray0.getText(18);
        if(!TextUtils.isEmpty(charSequence1)) {
            this.setSubtitle(charSequence1);
        }
        this.r = this.getContext();
        this.setPopupTheme(typedArray0.getResourceId(17, 0));
        Drawable drawable0 = u0.A(16);
        if(drawable0 != null) {
            this.setNavigationIcon(drawable0);
        }
        CharSequence charSequence2 = typedArray0.getText(15);
        if(!TextUtils.isEmpty(charSequence2)) {
            this.setNavigationContentDescription(charSequence2);
        }
        Drawable drawable1 = u0.A(11);
        if(drawable1 != null) {
            this.setLogo(drawable1);
        }
        CharSequence charSequence3 = typedArray0.getText(12);
        if(!TextUtils.isEmpty(charSequence3)) {
            this.setLogoDescription(charSequence3);
        }
        if(typedArray0.hasValue(29)) {
            this.setTitleTextColor(u0.z(29));
        }
        if(typedArray0.hasValue(20)) {
            this.setSubtitleTextColor(u0.z(20));
        }
        if(typedArray0.hasValue(14)) {
            int v9 = typedArray0.getResourceId(14, 0);
            this.getMenuInflater().inflate(v9, this.getMenu());
        }
        u0.P();
    }

    public final void a(ArrayList arrayList0, int v) {
        boolean z = this.getLayoutDirection() == 1;
        int v2 = this.getChildCount();
        int v3 = Gravity.getAbsoluteGravity(v, this.getLayoutDirection());
        arrayList0.clear();
        if(z) {
            for(int v4 = v2 - 1; v4 >= 0; --v4) {
                View view0 = this.getChildAt(v4);
                F0 f00 = (F0)view0.getLayoutParams();
                if(f00.b == 0 && this.q(view0)) {
                    int v5 = f00.a;
                    int v6 = this.getLayoutDirection();
                    int v7 = Gravity.getAbsoluteGravity(v5, v6) & 7;
                    if(v7 != 1 && v7 != 3 && v7 != 5) {
                        v7 = v6 == 1 ? 5 : 3;
                    }
                    if(v7 == v3) {
                        arrayList0.add(view0);
                    }
                }
            }
            return;
        }
        for(int v1 = 0; v1 < v2; ++v1) {
            View view1 = this.getChildAt(v1);
            F0 f01 = (F0)view1.getLayoutParams();
            if(f01.b == 0 && this.q(view1)) {
                int v8 = f01.a;
                int v9 = this.getLayoutDirection();
                int v10 = Gravity.getAbsoluteGravity(v8, v9) & 7;
                if(v10 != 1 && v10 != 3 && v10 != 5) {
                    v10 = v9 == 1 ? 5 : 3;
                }
                if(v10 == v3) {
                    arrayList0.add(view1);
                }
            }
        }
    }

    public final void b(View view0, boolean z) {
        F0 f00;
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        if(viewGroup$LayoutParams0 == null) {
            f00 = Toolbar.g();
        }
        else {
            f00 = this.checkLayoutParams(viewGroup$LayoutParams0) ? ((F0)viewGroup$LayoutParams0) : Toolbar.h(viewGroup$LayoutParams0);
        }
        f00.b = 1;
        if(z && this.q != null) {
            view0.setLayoutParams(f00);
            this.M.add(view0);
            return;
        }
        this.addView(view0, f00);
    }

    public final void c() {
        if(this.p == null) {
            s s0 = new s(this.getContext());
            this.p = s0;
            s0.setImageDrawable(this.n);
            this.p.setContentDescription(this.o);
            F0 f00 = Toolbar.g();
            f00.a = this.v & 0x70 | 0x800003;
            f00.b = 2;
            this.p.setLayoutParams(f00);
            this.p.setOnClickListener(new C0(this));
        }
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return super.checkLayoutParams(viewGroup$LayoutParams0) && viewGroup$LayoutParams0 instanceof F0;
    }

    public final void d() {
        if(this.B == null) {
            t0 t00 = new t0();  // 初始化器: Ljava/lang/Object;-><init>()V
            t00.a = 0;
            t00.b = 0;
            t00.c = 0x80000000;
            t00.d = 0x80000000;
            t00.e = 0;
            t00.f = 0;
            t00.g = false;
            t00.h = false;
            this.B = t00;
        }
    }

    public final void e() {
        if(this.i == null) {
            ActionMenuView actionMenuView0 = new ActionMenuView(this.getContext(), null);
            this.i = actionMenuView0;
            actionMenuView0.setPopupTheme(this.s);
            this.i.setOnMenuItemClickListener(this.P);
            ActionMenuView actionMenuView1 = this.i;
            B0 b00 = new B0(this);
            actionMenuView1.getClass();
            actionMenuView1.B = b00;
            F0 f00 = Toolbar.g();
            f00.a = this.v & 0x70 | 0x800005;
            this.i.setLayoutParams(f00);
            this.b(this.i, false);
        }
        ActionMenuView actionMenuView2 = this.i;
        if(actionMenuView2.x == null) {
            i i0 = (i)actionMenuView2.getMenu();
            if(this.R == null) {
                this.R = new E0(this);
            }
            this.i.setExpandedActionViewsExclusive(true);
            i0.b(this.R, this.r);
            this.r();
        }
    }

    public final void f() {
        if(this.l == null) {
            this.l = new s(this.getContext());
            F0 f00 = Toolbar.g();
            f00.a = this.v & 0x70 | 0x800003;
            this.l.setLayoutParams(f00);
        }
    }

    public static F0 g() {
        F0 f00 = new F0(-2, -2);  // 初始化器: Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V
        f00.b = 0;
        f00.a = 0x800013;
        return f00;
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return Toolbar.g();
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        Context context0 = this.getContext();
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = new F0(context0, attributeSet0);  // 初始化器: Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
        viewGroup$LayoutParams0.a = 0;
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, h.a.b);
        viewGroup$LayoutParams0.a = typedArray0.getInt(0, 0);
        typedArray0.recycle();
        viewGroup$LayoutParams0.b = 0;
        return viewGroup$LayoutParams0;
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return Toolbar.h(viewGroup$LayoutParams0);
    }

    public CharSequence getCollapseContentDescription() {
        return this.p == null ? null : this.p.getContentDescription();
    }

    public Drawable getCollapseIcon() {
        return this.p == null ? null : this.p.getDrawable();
    }

    public int getContentInsetEnd() {
        t0 t00 = this.B;
        if(t00 != null) {
            return t00.g ? t00.a : t00.b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        return this.D == 0x80000000 ? this.getContentInsetEnd() : this.D;
    }

    public int getContentInsetLeft() {
        return this.B == null ? 0 : this.B.a;
    }

    public int getContentInsetRight() {
        return this.B == null ? 0 : this.B.b;
    }

    public int getContentInsetStart() {
        t0 t00 = this.B;
        if(t00 != null) {
            return t00.g ? t00.b : t00.a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        return this.C == 0x80000000 ? this.getContentInsetStart() : this.C;
    }

    public int getCurrentContentInsetEnd() {
        return this.i == null || (this.i.x == null || !this.i.x.hasVisibleItems()) ? this.getContentInsetEnd() : Math.max(this.getContentInsetEnd(), Math.max(this.D, 0));
    }

    public int getCurrentContentInsetLeft() {
        return this.getLayoutDirection() == 1 ? this.getCurrentContentInsetEnd() : this.getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        return this.getLayoutDirection() == 1 ? this.getCurrentContentInsetStart() : this.getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return this.getNavigationIcon() == null ? this.getContentInsetStart() : Math.max(this.getContentInsetStart(), Math.max(this.C, 0));
    }

    private ArrayList getCurrentMenuItems() {
        ArrayList arrayList0 = new ArrayList();
        Menu menu0 = this.getMenu();
        for(int v = 0; v < menu0.size(); ++v) {
            arrayList0.add(menu0.getItem(v));
        }
        return arrayList0;
    }

    public Drawable getLogo() {
        return this.m == null ? null : this.m.getDrawable();
    }

    public CharSequence getLogoDescription() {
        return this.m == null ? null : this.m.getContentDescription();
    }

    public Menu getMenu() {
        this.e();
        return this.i.getMenu();
    }

    private MenuInflater getMenuInflater() {
        return new c(this.getContext());
    }

    public View getNavButtonView() {
        return this.l;
    }

    public CharSequence getNavigationContentDescription() {
        return this.l == null ? null : this.l.getContentDescription();
    }

    public Drawable getNavigationIcon() {
        return this.l == null ? null : this.l.getDrawable();
    }

    public j getOuterActionMenuPresenter() {
        return null;
    }

    public Drawable getOverflowIcon() {
        this.e();
        return this.i.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.r;
    }

    public int getPopupTheme() {
        return this.s;
    }

    public CharSequence getSubtitle() {
        return this.G;
    }

    public final TextView getSubtitleTextView() {
        return this.k;
    }

    public CharSequence getTitle() {
        return this.F;
    }

    public int getTitleMarginBottom() {
        return this.A;
    }

    public int getTitleMarginEnd() {
        return this.y;
    }

    public int getTitleMarginStart() {
        return this.x;
    }

    public int getTitleMarginTop() {
        return this.z;
    }

    public final TextView getTitleTextView() {
        return this.j;
    }

    public N getWrapper() {
        if(this.Q == null) {
            I0 i00 = new I0();  // 初始化器: Ljava/lang/Object;-><init>()V
            i00.l = 0;
            i00.a = this;
            i00.h = this.getTitle();
            i00.i = this.getSubtitle();
            i00.g = i00.h != null;
            i00.f = this.getNavigationIcon();
            String s = null;
            I1.u u0 = I1.u.J(this.getContext(), null, h.a.a, 0x7F030005);  // attr:actionBarStyle
            i00.m = u0.A(15);
            TypedArray typedArray0 = (TypedArray)u0.k;
            CharSequence charSequence0 = typedArray0.getText(27);
            if(!TextUtils.isEmpty(charSequence0)) {
                i00.g = true;
                i00.h = charSequence0;
                if((i00.b & 8) != 0) {
                    Toolbar toolbar0 = i00.a;
                    toolbar0.setTitle(charSequence0);
                    if(i00.g) {
                        x.e(toolbar0.getRootView(), charSequence0);
                    }
                }
            }
            CharSequence charSequence1 = typedArray0.getText(25);
            if(!TextUtils.isEmpty(charSequence1)) {
                i00.i = charSequence1;
                if((i00.b & 8) != 0) {
                    this.setSubtitle(charSequence1);
                }
            }
            Drawable drawable0 = u0.A(20);
            if(drawable0 != null) {
                i00.e = drawable0;
                i00.c();
            }
            Drawable drawable1 = u0.A(17);
            if(drawable1 != null) {
                i00.d = drawable1;
                i00.c();
            }
            if(i00.f == null) {
                Drawable drawable2 = i00.m;
                if(drawable2 != null) {
                    i00.f = drawable2;
                    Toolbar toolbar1 = i00.a;
                    if((i00.b & 4) == 0) {
                        toolbar1.setNavigationIcon(null);
                    }
                    else {
                        toolbar1.setNavigationIcon(drawable2);
                    }
                }
            }
            i00.a(typedArray0.getInt(10, 0));
            int v = typedArray0.getResourceId(9, 0);
            if(v != 0) {
                View view0 = LayoutInflater.from(this.getContext()).inflate(v, this, false);
                View view1 = i00.c;
                if(view1 != null && (i00.b & 16) != 0) {
                    this.removeView(view1);
                }
                i00.c = view0;
                if(view0 != null && (i00.b & 16) != 0) {
                    this.addView(view0);
                }
                i00.a(i00.b | 16);
            }
            int v1 = typedArray0.getLayoutDimension(13, 0);
            if(v1 > 0) {
                ViewGroup.LayoutParams viewGroup$LayoutParams0 = this.getLayoutParams();
                viewGroup$LayoutParams0.height = v1;
                this.setLayoutParams(viewGroup$LayoutParams0);
            }
            int v2 = typedArray0.getDimensionPixelOffset(7, -1);
            int v3 = typedArray0.getDimensionPixelOffset(3, -1);
            if(v2 >= 0 || v3 >= 0) {
                this.d();
                this.B.a(Math.max(v2, 0), Math.max(v3, 0));
            }
            int v4 = typedArray0.getResourceId(28, 0);
            if(v4 != 0) {
                Context context0 = this.getContext();
                this.t = v4;
                G g0 = this.j;
                if(g0 != null) {
                    g0.setTextAppearance(context0, v4);
                }
            }
            int v5 = typedArray0.getResourceId(26, 0);
            if(v5 != 0) {
                Context context1 = this.getContext();
                this.u = v5;
                G g1 = this.k;
                if(g1 != null) {
                    g1.setTextAppearance(context1, v5);
                }
            }
            int v6 = typedArray0.getResourceId(22, 0);
            if(v6 != 0) {
                this.setPopupTheme(v6);
            }
            u0.P();
            if(0x7F0E0001 != i00.l) {  // string:abc_action_bar_up_description "Navigate up"
                i00.l = 0x7F0E0001;  // string:abc_action_bar_up_description "Navigate up"
                if(TextUtils.isEmpty(this.getNavigationContentDescription())) {
                    int v7 = i00.l;
                    if(v7 != 0) {
                        s = this.getContext().getString(v7);
                    }
                    i00.j = s;
                    i00.b();
                }
            }
            i00.j = this.getNavigationContentDescription();
            this.setNavigationOnClickListener(new C0(i00));
            this.Q = i00;
        }
        return this.Q;
    }

    public static F0 h(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(viewGroup$LayoutParams0 instanceof F0) {
            F0 f00 = new F0(((F0)viewGroup$LayoutParams0));
            f00.b = ((F0)viewGroup$LayoutParams0).b;
            return f00;
        }
        if(viewGroup$LayoutParams0 instanceof F0) {
            F0 f01 = new F0(((F0)viewGroup$LayoutParams0));
            f01.b = 0;
            return f01;
        }
        if(viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams) {
            F0 f02 = new F0(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0));
            f02.b = 0;
            f02.leftMargin = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).leftMargin;
            f02.topMargin = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).topMargin;
            f02.rightMargin = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).rightMargin;
            f02.bottomMargin = ((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0).bottomMargin;
            return f02;
        }
        F0 f03 = new F0(viewGroup$LayoutParams0);
        f03.b = 0;
        return f03;
    }

    public final int i(View view0, int v) {
        F0 f00 = (F0)view0.getLayoutParams();
        int v1 = view0.getMeasuredHeight();
        int v2 = v <= 0 ? 0 : (v1 - v) / 2;
        int v3 = f00.a & 0x70;
        switch((v3 == 16 || v3 == 0x30 || v3 == 80 ? f00.a & 0x70 : this.E & 0x70)) {
            case 0x30: {
                return this.getPaddingTop() - v2;
            }
            case 80: {
                return this.getHeight() - this.getPaddingBottom() - v1 - f00.bottomMargin - v2;
            }
            default: {
                int v4 = this.getPaddingTop();
                int v5 = this.getPaddingBottom();
                int v6 = this.getHeight();
                int v7 = (v6 - v4 - v5 - v1) / 2;
                int v8 = f00.topMargin;
                if(v7 < v8) {
                    return v4 + v8;
                }
                int v9 = v6 - v5 - v1 - v7 - v4;
                int v10 = f00.bottomMargin;
                if(v9 < v10) {
                    v7 = Math.max(0, v7 - (v10 - v9));
                }
                return v4 + v7;
            }
        }
    }

    public static int j(View view0) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v = viewGroup$MarginLayoutParams0.getMarginStart();
        return viewGroup$MarginLayoutParams0.getMarginEnd() + v;
    }

    public static int k(View view0) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        return viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin;
    }

    public final boolean l(View view0) {
        return view0.getParent() == this || this.M.contains(view0);
    }

    public final int m(View view0, int v, int v1, int[] arr_v) {
        F0 f00 = (F0)view0.getLayoutParams();
        int v2 = f00.leftMargin - arr_v[0];
        int v3 = Math.max(0, v2) + v;
        arr_v[0] = Math.max(0, -v2);
        int v4 = this.i(view0, v1);
        int v5 = view0.getMeasuredWidth();
        view0.layout(v3, v4, v3 + v5, view0.getMeasuredHeight() + v4);
        return v5 + f00.rightMargin + v3;
    }

    public final int n(View view0, int v, int v1, int[] arr_v) {
        F0 f00 = (F0)view0.getLayoutParams();
        int v2 = f00.rightMargin - arr_v[1];
        int v3 = v - Math.max(0, v2);
        arr_v[1] = Math.max(0, -v2);
        int v4 = this.i(view0, v1);
        int v5 = view0.getMeasuredWidth();
        view0.layout(v3 - v5, v4, v3, view0.getMeasuredHeight() + v4);
        return v3 - (v5 + f00.leftMargin);
    }

    public final int o(View view0, int v, int v1, int v2, int v3, int[] arr_v) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = viewGroup$MarginLayoutParams0.leftMargin - arr_v[0];
        int v5 = viewGroup$MarginLayoutParams0.rightMargin - arr_v[1];
        int v6 = Math.max(0, v5) + Math.max(0, v4);
        arr_v[0] = Math.max(0, -v4);
        arr_v[1] = Math.max(0, -v5);
        int v7 = this.getPaddingLeft();
        int v8 = ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v7 + v6 + v1, viewGroup$MarginLayoutParams0.width);
        int v9 = this.getPaddingTop();
        view0.measure(v8, ViewGroup.getChildMeasureSpec(v2, this.getPaddingBottom() + v9 + viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin + v3, viewGroup$MarginLayoutParams0.height));
        return view0.getMeasuredWidth() + v6;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.r();
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.removeCallbacks(this.W);
        this.r();
    }

    @Override  // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 9) {
            this.K = false;
        }
        if(!this.K && (v == 9 && !super.onHoverEvent(motionEvent0))) {
            this.K = true;
        }
        if(v != 3 && v != 10) {
            return true;
        }
        this.K = false;
        return true;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v35;
        int v31;
        int v43;
        int v39;
        int v27;
        int v21;
        int v15;
        int v14;
        int v4 = this.getLayoutDirection() == 1 ? 1 : 0;
        int v5 = this.getWidth();
        int v6 = this.getHeight();
        int v7 = this.getPaddingLeft();
        int v8 = this.getPaddingRight();
        int v9 = this.getPaddingTop();
        int v10 = this.getPaddingBottom();
        int v11 = v5 - v8;
        int[] arr_v = this.N;
        arr_v[1] = 0;
        arr_v[0] = 0;
        int v12 = this.getMinimumHeight();
        int v13 = v12 < 0 ? 0 : Math.min(v12, v3 - v1);
        if(!this.q(this.l)) {
            v15 = v7;
            v14 = v11;
        }
        else if(v4 != 0) {
            v14 = this.n(this.l, v11, v13, arr_v);
            v15 = v7;
        }
        else {
            v15 = this.m(this.l, v7, v13, arr_v);
            v14 = v11;
        }
        if(this.q(this.p)) {
            if(v4 == 0) {
                v15 = this.m(this.p, v15, v13, arr_v);
            }
            else {
                v14 = this.n(this.p, v14, v13, arr_v);
            }
        }
        if(this.q(this.i)) {
            if(v4 == 0) {
                v14 = this.n(this.i, v14, v13, arr_v);
            }
            else {
                v15 = this.m(this.i, v15, v13, arr_v);
            }
        }
        int v16 = this.getCurrentContentInsetLeft();
        int v17 = this.getCurrentContentInsetRight();
        arr_v[0] = Math.max(0, v16 - v15);
        arr_v[1] = Math.max(0, v17 - (v11 - v14));
        int v18 = Math.max(v15, v16);
        int v19 = Math.min(v14, v11 - v17);
        if(this.q(this.q)) {
            if(v4 == 0) {
                v18 = this.m(this.q, v18, v13, arr_v);
            }
            else {
                v19 = this.n(this.q, v19, v13, arr_v);
            }
        }
        if(this.q(this.m)) {
            if(v4 == 0) {
                v18 = this.m(this.m, v18, v13, arr_v);
            }
            else {
                v19 = this.n(this.m, v19, v13, arr_v);
            }
        }
        boolean z1 = this.q(this.j);
        boolean z2 = this.q(this.k);
        if(z1) {
            F0 f00 = (F0)this.j.getLayoutParams();
            int v20 = f00.topMargin;
            v21 = this.j.getMeasuredHeight() + v20 + f00.bottomMargin;
        }
        else {
            v21 = 0;
        }
        if(z2) {
            F0 f01 = (F0)this.k.getLayoutParams();
            int v22 = f01.topMargin;
            v21 = this.k.getMeasuredHeight() + v22 + f01.bottomMargin + v21;
        }
        if(z1 || z2) {
            G g0 = z2 ? this.k : this.j;
            F0 f02 = (F0)(z1 ? this.j : this.k).getLayoutParams();
            F0 f03 = (F0)g0.getLayoutParams();
            boolean z3 = z1 && this.j.getMeasuredWidth() > 0 || z2 && this.k.getMeasuredWidth() > 0;
            switch(this.E & 0x70) {
                case 0x30: {
                    v27 = this.getPaddingTop() + f02.topMargin + this.z;
                    break;
                }
                case 80: {
                    v27 = v6 - v10 - f03.bottomMargin - this.A - v21;
                    break;
                }
                default: {
                    int v23 = (v6 - v9 - v10 - v21) / 2;
                    int v24 = f02.topMargin + this.z;
                    if(v23 < v24) {
                        v23 = v24;
                    }
                    else {
                        int v25 = v6 - v10 - v21 - v23 - v9;
                        int v26 = this.A;
                        if(v25 < f02.bottomMargin + v26) {
                            v23 = Math.max(0, v23 - (f03.bottomMargin + v26 - v25));
                        }
                    }
                    v27 = v9 + v23;
                }
            }
            if(v4 == 0) {
                int v36 = (z3 ? this.x : 0) - arr_v[0];
                v18 = Math.max(0, v36) + v18;
                arr_v[0] = Math.max(0, -v36);
                if(z1) {
                    F0 f05 = (F0)this.j.getLayoutParams();
                    int v37 = this.j.getMeasuredWidth() + v18;
                    int v38 = this.j.getMeasuredHeight() + v27;
                    this.j.layout(v18, v27, v37, v38);
                    v39 = v37 + this.y;
                    v27 = v38 + f05.bottomMargin;
                }
                else {
                    v39 = v18;
                }
                if(z2) {
                    int v40 = v27 + ((F0)this.k.getLayoutParams()).topMargin;
                    int v41 = this.k.getMeasuredWidth() + v18;
                    int v42 = this.k.getMeasuredHeight();
                    this.k.layout(v18, v40, v41, v42 + v40);
                    v43 = v41 + this.y;
                }
                else {
                    v43 = v18;
                }
                if(z3) {
                    v18 = Math.max(v39, v43);
                }
            }
            else {
                int v28 = (z3 ? this.x : 0) - arr_v[1];
                v19 -= Math.max(0, v28);
                arr_v[1] = Math.max(0, -v28);
                if(z1) {
                    F0 f04 = (F0)this.j.getLayoutParams();
                    int v29 = v19 - this.j.getMeasuredWidth();
                    int v30 = this.j.getMeasuredHeight() + v27;
                    this.j.layout(v29, v27, v19, v30);
                    v31 = v29 - this.y;
                    v27 = v30 + f04.bottomMargin;
                }
                else {
                    v31 = v19;
                }
                if(z2) {
                    int v32 = v27 + ((F0)this.k.getLayoutParams()).topMargin;
                    int v33 = this.k.getMeasuredWidth();
                    int v34 = this.k.getMeasuredHeight();
                    this.k.layout(v19 - v33, v32, v19, v34 + v32);
                    v35 = v19 - this.y;
                }
                else {
                    v35 = v19;
                }
                if(z3) {
                    v19 = Math.min(v31, v35);
                }
            }
        }
        ArrayList arrayList0 = this.L;
        this.a(arrayList0, 3);
        int v44 = arrayList0.size();
        int v45 = v18;
        for(int v46 = 0; v46 < v44; ++v46) {
            v45 = this.m(((View)arrayList0.get(v46)), v45, v13, arr_v);
        }
        this.a(arrayList0, 5);
        int v47 = arrayList0.size();
        for(int v48 = 0; v48 < v47; ++v48) {
            v19 = this.n(((View)arrayList0.get(v48)), v19, v13, arr_v);
        }
        this.a(arrayList0, 1);
        int v49 = arr_v[0];
        int v50 = arrayList0.size();
        int v51 = arr_v[1];
        int v52 = v49;
        int v54 = 0;
        for(int v53 = 0; v53 < v50; ++v53) {
            View view0 = (View)arrayList0.get(v53);
            F0 f06 = (F0)view0.getLayoutParams();
            int v55 = f06.leftMargin - v52;
            int v56 = f06.rightMargin - v51;
            v54 += view0.getMeasuredWidth() + Math.max(0, v55) + Math.max(0, v56);
            v51 = Math.max(0, -v56);
            v52 = Math.max(0, -v55);
        }
        int v58 = (v5 - v7 - v8) / 2 + v7 - v54 / 2;
        int v59 = v54 + v58;
        if(v58 >= v45) {
            v45 = v59 <= v19 ? v58 : v58 - (v59 - v19);
        }
        int v60 = arrayList0.size();
        for(int v57 = 0; v57 < v60; ++v57) {
            v45 = this.m(((View)arrayList0.get(v57)), v45, v13, arr_v);
        }
        arrayList0.clear();
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        int v32;
        int v31;
        int v30;
        int v15;
        int v9;
        int v8;
        int v6;
        int v4;
        int v3;
        int v2 = 0;
        if(this.getLayoutDirection() == 1) {
            v3 = 1;
            v4 = 0;
        }
        else {
            v3 = 0;
            v4 = 1;
        }
        if(this.q(this.l)) {
            this.p(this.l, v, 0, v1, this.w);
            int v5 = this.l.getMeasuredWidth();
            v6 = Toolbar.j(this.l) + v5;
            int v7 = this.l.getMeasuredHeight();
            v8 = Math.max(0, Toolbar.k(this.l) + v7);
            v9 = View.combineMeasuredStates(0, this.l.getMeasuredState());
        }
        else {
            v6 = 0;
            v8 = 0;
            v9 = 0;
        }
        if(this.q(this.p)) {
            this.p(this.p, v, 0, v1, this.w);
            int v10 = this.p.getMeasuredWidth();
            v6 = Toolbar.j(this.p) + v10;
            int v11 = this.p.getMeasuredHeight();
            v8 = Math.max(v8, Toolbar.k(this.p) + v11);
            v9 = View.combineMeasuredStates(v9, this.p.getMeasuredState());
        }
        int v12 = this.getCurrentContentInsetStart();
        int v13 = Math.max(v12, v6);
        int[] arr_v = this.N;
        arr_v[v3] = Math.max(0, v12 - v6);
        if(this.q(this.i)) {
            this.p(this.i, v, v13, v1, this.w);
            int v14 = this.i.getMeasuredWidth();
            v15 = Toolbar.j(this.i) + v14;
            int v16 = this.i.getMeasuredHeight();
            v8 = Math.max(v8, Toolbar.k(this.i) + v16);
            v9 = View.combineMeasuredStates(v9, this.i.getMeasuredState());
        }
        else {
            v15 = 0;
        }
        int v17 = this.getCurrentContentInsetEnd();
        int v18 = v13 + Math.max(v17, v15);
        arr_v[v4] = Math.max(0, v17 - v15);
        if(this.q(this.q)) {
            v18 += this.o(this.q, v, v18, v1, 0, arr_v);
            int v19 = this.q.getMeasuredHeight();
            v8 = Math.max(v8, Toolbar.k(this.q) + v19);
            v9 = View.combineMeasuredStates(v9, this.q.getMeasuredState());
        }
        if(this.q(this.m)) {
            v18 += this.o(this.m, v, v18, v1, 0, arr_v);
            int v20 = this.m.getMeasuredHeight();
            v8 = Math.max(v8, Toolbar.k(this.m) + v20);
            v9 = View.combineMeasuredStates(v9, this.m.getMeasuredState());
        }
        int v21 = this.getChildCount();
        for(int v22 = 0; v22 < v21; ++v22) {
            View view0 = this.getChildAt(v22);
            if(((F0)view0.getLayoutParams()).b == 0 && this.q(view0)) {
                v18 += this.o(view0, v, v18, v1, 0, arr_v);
                int v23 = view0.getMeasuredHeight();
                int v24 = Math.max(v8, Toolbar.k(view0) + v23);
                v9 = View.combineMeasuredStates(v9, view0.getMeasuredState());
                v8 = v24;
            }
        }
        int v25 = this.z + this.A;
        int v26 = this.x + this.y;
        if(this.q(this.j)) {
            this.o(this.j, v, v18 + v26, v1, v25, arr_v);
            int v27 = this.j.getMeasuredWidth();
            int v28 = Toolbar.j(this.j);
            int v29 = this.j.getMeasuredHeight();
            v30 = Toolbar.k(this.j) + v29;
            v31 = View.combineMeasuredStates(v9, this.j.getMeasuredState());
            v32 = v28 + v27;
        }
        else {
            v31 = v9;
            v32 = 0;
            v30 = 0;
        }
        if(this.q(this.k)) {
            v32 = Math.max(v32, this.o(this.k, v, v18 + v26, v1, v25 + v30, arr_v));
            int v33 = this.k.getMeasuredHeight();
            v30 += Toolbar.k(this.k) + v33;
            v31 = View.combineMeasuredStates(v31, this.k.getMeasuredState());
        }
        int v34 = this.getPaddingLeft();
        int v35 = this.getPaddingRight();
        int v36 = this.getPaddingTop();
        int v37 = this.getPaddingBottom();
        int v38 = View.resolveSizeAndState(Math.max(v35 + v34 + (v18 + v32), this.getSuggestedMinimumWidth()), v, 0xFF000000 & v31);
        int v39 = View.resolveSizeAndState(Math.max(v37 + v36 + Math.max(v8, v30), this.getSuggestedMinimumHeight()), v1, v31 << 16);
        if(this.S) {
            int v40 = this.getChildCount();
            for(int v41 = 0; v41 < v40; ++v41) {
                View view1 = this.getChildAt(v41);
                if(this.q(view1) && view1.getMeasuredWidth() > 0 && view1.getMeasuredHeight() > 0) {
                    v2 = v39;
                    this.setMeasuredDimension(v38, v2);
                    return;
                }
            }
        }
        else {
            v2 = v39;
        }
        this.setMeasuredDimension(v38, v2);
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof H0)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((H0)parcelable0).a);
        i i0 = this.i == null ? null : this.i.x;
        int v = ((H0)parcelable0).c;
        if(v != 0 && this.R != null && i0 != null) {
            MenuItem menuItem0 = i0.findItem(v);
            if(menuItem0 != null) {
                menuItem0.expandActionView();
            }
        }
        if(((H0)parcelable0).d) {
            this.removeCallbacks(this.W);
            this.post(this.W);
        }
    }

    @Override  // android.view.View
    public final void onRtlPropertiesChanged(int v) {
        super.onRtlPropertiesChanged(v);
        this.d();
        t0 t00 = this.B;
        if(v == 1 == t00.g) {
            return;
        }
        t00.g = v == 1;
        if(t00.h) {
            if(v == 1) {
                t00.a = t00.d == 0x80000000 ? t00.e : t00.d;
                t00.b = t00.c == 0x80000000 ? t00.f : t00.c;
                return;
            }
            t00.a = t00.c == 0x80000000 ? t00.e : t00.c;
            t00.b = t00.d == 0x80000000 ? t00.f : t00.d;
            return;
        }
        t00.a = t00.e;
        t00.b = t00.f;
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new H0(super.onSaveInstanceState());  // 初始化器: LL/c;-><init>(Landroid/os/Parcelable;)V
        E0 e00 = this.R;
        if(e00 != null) {
            n.j j0 = e00.j;
            if(j0 != null) {
                parcelable0.c = j0.a;
            }
        }
        parcelable0.d = this.i != null && (this.i.A != null && (this.i.A.z != null && this.i.A.z.b()));
        return parcelable0;
    }

    @Override  // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.J = false;
        }
        if(!this.J && (v == 0 && !super.onTouchEvent(motionEvent0))) {
            this.J = true;
        }
        if(v != 1 && v != 3) {
            return true;
        }
        this.J = false;
        return true;
    }

    public final void p(View view0, int v, int v1, int v2, int v3) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = this.getPaddingLeft();
        int v5 = ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v4 + viewGroup$MarginLayoutParams0.leftMargin + viewGroup$MarginLayoutParams0.rightMargin + v1, viewGroup$MarginLayoutParams0.width);
        int v6 = this.getPaddingTop();
        int v7 = ViewGroup.getChildMeasureSpec(v2, this.getPaddingBottom() + v6 + viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin, viewGroup$MarginLayoutParams0.height);
        int v8 = View.MeasureSpec.getMode(v7);
        if(v8 != 0x40000000 && v3 >= 0) {
            if(v8 != 0) {
                v3 = Math.min(View.MeasureSpec.getSize(v7), v3);
            }
            v7 = View.MeasureSpec.makeMeasureSpec(v3, 0x40000000);
        }
        view0.measure(v5, v7);
    }

    public final boolean q(View view0) {
        return view0 != null && view0.getParent() == this && view0.getVisibility() != 8;
    }

    public final void r() {
        if(Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher0 = D0.a(this);
            boolean z = this.R != null && this.R.j != null && onBackInvokedDispatcher0 != null && this.isAttachedToWindow() && this.V;
            if(z && this.U == null) {
                if(this.T == null) {
                    this.T = D0.b(new k(this, 6));
                }
                D0.c(onBackInvokedDispatcher0, this.T);
                this.U = onBackInvokedDispatcher0;
                return;
            }
            if(!z) {
                OnBackInvokedDispatcher onBackInvokedDispatcher1 = this.U;
                if(onBackInvokedDispatcher1 != null) {
                    D0.d(onBackInvokedDispatcher1, this.T);
                    this.U = null;
                }
            }
        }
    }

    public void setBackInvokedCallbackEnabled(boolean z) {
        if(this.V != z) {
            this.V = z;
            this.r();
        }
    }

    public void setCollapseContentDescription(int v) {
        this.setCollapseContentDescription((v == 0 ? null : this.getContext().getText(v)));
    }

    public void setCollapseContentDescription(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            this.c();
        }
        s s0 = this.p;
        if(s0 != null) {
            s0.setContentDescription(charSequence0);
        }
    }

    public void setCollapseIcon(int v) {
        this.setCollapseIcon(C.A(this.getContext(), v));
    }

    public void setCollapseIcon(Drawable drawable0) {
        if(drawable0 != null) {
            this.c();
            this.p.setImageDrawable(drawable0);
            return;
        }
        s s0 = this.p;
        if(s0 != null) {
            s0.setImageDrawable(this.n);
        }
    }

    public void setCollapsible(boolean z) {
        this.S = z;
        this.requestLayout();
    }

    public void setContentInsetEndWithActions(int v) {
        if(v < 0) {
            v = 0x80000000;
        }
        if(v != this.D) {
            this.D = v;
            if(this.getNavigationIcon() != null) {
                this.requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int v) {
        if(v < 0) {
            v = 0x80000000;
        }
        if(v != this.C) {
            this.C = v;
            if(this.getNavigationIcon() != null) {
                this.requestLayout();
            }
        }
    }

    public void setLogo(int v) {
        this.setLogo(C.A(this.getContext(), v));
    }

    public void setLogo(Drawable drawable0) {
        if(drawable0 != null) {
            if(this.m == null) {
                this.m = new u(this.getContext(), 0);
            }
            if(!this.l(this.m)) {
                this.b(this.m, true);
            }
        }
        else if(this.m != null && this.l(this.m)) {
            this.removeView(this.m);
            this.M.remove(this.m);
        }
        u u0 = this.m;
        if(u0 != null) {
            u0.setImageDrawable(drawable0);
        }
    }

    public void setLogoDescription(int v) {
        this.setLogoDescription(this.getContext().getText(v));
    }

    public void setLogoDescription(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0) && this.m == null) {
            this.m = new u(this.getContext(), 0);
        }
        u u0 = this.m;
        if(u0 != null) {
            u0.setContentDescription(charSequence0);
        }
    }

    public void setNavigationContentDescription(int v) {
        this.setNavigationContentDescription((v == 0 ? null : this.getContext().getText(v)));
    }

    public void setNavigationContentDescription(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            this.f();
        }
        s s0 = this.l;
        if(s0 != null) {
            s0.setContentDescription(charSequence0);
            m.n(this.l, charSequence0);
        }
    }

    public void setNavigationIcon(int v) {
        this.setNavigationIcon(C.A(this.getContext(), v));
    }

    public void setNavigationIcon(Drawable drawable0) {
        if(drawable0 != null) {
            this.f();
            if(!this.l(this.l)) {
                this.b(this.l, true);
            }
        }
        else if(this.l != null && this.l(this.l)) {
            this.removeView(this.l);
            this.M.remove(this.l);
        }
        s s0 = this.l;
        if(s0 != null) {
            s0.setImageDrawable(drawable0);
        }
    }

    public void setNavigationOnClickListener(View.OnClickListener view$OnClickListener0) {
        this.f();
        this.l.setOnClickListener(view$OnClickListener0);
    }

    public void setOnMenuItemClickListener(G0 g00) {
    }

    public void setOverflowIcon(Drawable drawable0) {
        this.e();
        this.i.setOverflowIcon(drawable0);
    }

    public void setPopupTheme(int v) {
        if(this.s != v) {
            this.s = v;
            if(v == 0) {
                this.r = this.getContext();
                return;
            }
            this.r = new ContextThemeWrapper(this.getContext(), v);
        }
    }

    public void setSubtitle(int v) {
        this.setSubtitle(this.getContext().getText(v));
    }

    public void setSubtitle(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            if(this.k == null) {
                Context context0 = this.getContext();
                G g0 = new G(context0, null);
                this.k = g0;
                g0.setSingleLine();
                this.k.setEllipsize(TextUtils.TruncateAt.END);
                int v = this.u;
                if(v != 0) {
                    this.k.setTextAppearance(context0, v);
                }
                ColorStateList colorStateList0 = this.I;
                if(colorStateList0 != null) {
                    this.k.setTextColor(colorStateList0);
                }
            }
            if(!this.l(this.k)) {
                this.b(this.k, true);
            }
        }
        else if(this.k != null && this.l(this.k)) {
            this.removeView(this.k);
            this.M.remove(this.k);
        }
        G g1 = this.k;
        if(g1 != null) {
            g1.setText(charSequence0);
        }
        this.G = charSequence0;
    }

    public void setSubtitleTextColor(int v) {
        this.setSubtitleTextColor(ColorStateList.valueOf(v));
    }

    public void setSubtitleTextColor(ColorStateList colorStateList0) {
        this.I = colorStateList0;
        G g0 = this.k;
        if(g0 != null) {
            g0.setTextColor(colorStateList0);
        }
    }

    public void setTitle(int v) {
        this.setTitle(this.getContext().getText(v));
    }

    public void setTitle(CharSequence charSequence0) {
        if(!TextUtils.isEmpty(charSequence0)) {
            if(this.j == null) {
                Context context0 = this.getContext();
                G g0 = new G(context0, null);
                this.j = g0;
                g0.setSingleLine();
                this.j.setEllipsize(TextUtils.TruncateAt.END);
                int v = this.t;
                if(v != 0) {
                    this.j.setTextAppearance(context0, v);
                }
                ColorStateList colorStateList0 = this.H;
                if(colorStateList0 != null) {
                    this.j.setTextColor(colorStateList0);
                }
            }
            if(!this.l(this.j)) {
                this.b(this.j, true);
            }
        }
        else if(this.j != null && this.l(this.j)) {
            this.removeView(this.j);
            this.M.remove(this.j);
        }
        G g1 = this.j;
        if(g1 != null) {
            g1.setText(charSequence0);
        }
        this.F = charSequence0;
    }

    public void setTitleMarginBottom(int v) {
        this.A = v;
        this.requestLayout();
    }

    public void setTitleMarginEnd(int v) {
        this.y = v;
        this.requestLayout();
    }

    public void setTitleMarginStart(int v) {
        this.x = v;
        this.requestLayout();
    }

    public void setTitleMarginTop(int v) {
        this.z = v;
        this.requestLayout();
    }

    public void setTitleTextColor(int v) {
        this.setTitleTextColor(ColorStateList.valueOf(v));
    }

    public void setTitleTextColor(ColorStateList colorStateList0) {
        this.H = colorStateList0;
        G g0 = this.j;
        if(g0 != null) {
            g0.setTextColor(colorStateList0);
        }
    }
}

