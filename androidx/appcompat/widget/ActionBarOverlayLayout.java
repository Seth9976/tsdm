package androidx.appcompat.widget;

import G.A;
import G.C;
import G.D;
import G.L;
import G.N;
import G.f;
import G.g;
import G.h;
import G.p;
import G.r;
import G.x;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.Window.Callback;
import android.view.WindowInsets;
import android.widget.OverScroller;
import o.I0;
import o.b;
import o.c;
import o.d;
import o.e;

@SuppressLint({"UnknownNullness"})
public class ActionBarOverlayLayout extends ViewGroup implements f, g {
    public OverScroller A;
    public ViewPropertyAnimator B;
    public final b C;
    public final c D;
    public final c E;
    public final h F;
    public final o.f G;
    public static final int[] H;
    public static final N I;
    public static final Rect J;
    public int i;
    public ContentFrameLayout j;
    public ActionBarContainer k;
    public o.N l;
    public Drawable m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public final Rect s;
    public final Rect t;
    public final Rect u;
    public final Rect v;
    public N w;
    public N x;
    public N y;
    public N z;

    static {
        C c0;
        ActionBarOverlayLayout.H = new int[]{0x7F030003, 0x1010059};  // attr:actionBarSize
        int v = Build.VERSION.SDK_INT;
        if(v >= 30) {
            c0 = new D();
        }
        else if(v >= 29) {
            c0 = new C();
        }
        else {
            c0 = new A();
        }
        c0.d(z.b.a(0, 1, 0, 1));
        ActionBarOverlayLayout.I = c0.b();
        ActionBarOverlayLayout.J = new Rect();
    }

    public ActionBarOverlayLayout(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.s = new Rect();
        this.t = new Rect();
        this.u = new Rect();
        this.v = new Rect();
        new Rect();
        new Rect();
        new Rect();
        new Rect();
        this.w = N.b;
        this.x = N.b;
        this.y = N.b;
        this.z = N.b;
        this.C = new b(this);
        this.D = new c(this, 0);
        this.E = new c(this, 1);
        this.i(context0);
        this.F = new h();
        o.f f0 = new o.f(context0);  // 初始化器: Landroid/view/View;-><init>(Landroid/content/Context;)V
        f0.setWillNotDraw(true);
        this.G = f0;
        this.addView(f0);
    }

    @Override  // G.f
    public final void a(View view0, View view1, int v, int v1) {
        if(v1 == 0) {
            this.onNestedScrollAccepted(view0, view1, v);
        }
    }

    @Override  // G.f
    public final void b(ViewGroup viewGroup0, int v, int v1, int v2, int v3, int v4) {
        if(v4 == 0) {
            this.onNestedScroll(viewGroup0, v, v1, v2, v3);
        }
    }

    @Override  // G.f
    public final void c(View view0, int v) {
        if(v == 0) {
            this.onStopNestedScroll(view0);
        }
    }

    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof e;
    }

    @Override  // G.f
    public final void d(int v, int v1, int[] arr_v, int v2) {
    }

    @Override  // android.view.View
    public final void draw(Canvas canvas0) {
        int v;
        super.draw(canvas0);
        if(this.m != null) {
            if(this.k.getVisibility() == 0) {
                float f = (float)this.k.getBottom();
                v = (int)(this.k.getTranslationY() + f + 0.5f);
            }
            else {
                v = 0;
            }
            this.m.setBounds(0, v, this.getWidth(), this.m.getIntrinsicHeight() + v);
            this.m.draw(canvas0);
        }
    }

    @Override  // G.g
    public final void e(ViewGroup viewGroup0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
        this.b(viewGroup0, v, v1, v2, v3, v4);
    }

    @Override  // G.f
    public final boolean f(View view0, View view1, int v, int v1) {
        return v1 == 0 && this.onStartNestedScroll(view0, view1, v);
    }

    @Override  // android.view.View
    public final boolean fitSystemWindows(Rect rect0) {
        return super.fitSystemWindows(rect0);
    }

    public static boolean g(View view0, Rect rect0, boolean z) {
        boolean z1;
        e e0 = (e)view0.getLayoutParams();
        int v = rect0.left;
        if(e0.leftMargin == v) {
            z1 = false;
        }
        else {
            e0.leftMargin = v;
            z1 = true;
        }
        int v1 = rect0.top;
        if(e0.topMargin != v1) {
            e0.topMargin = v1;
            z1 = true;
        }
        int v2 = rect0.right;
        if(e0.rightMargin != v2) {
            e0.rightMargin = v2;
            z1 = true;
        }
        if(z) {
            int v3 = rect0.bottom;
            if(e0.bottomMargin != v3) {
                e0.bottomMargin = v3;
                return true;
            }
        }
        return z1;
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new e(-1, -1);  // 初始化器: Landroid/view/ViewGroup$MarginLayoutParams;-><init>(II)V
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new e(this.getContext(), attributeSet0);  // 初始化器: Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return new e(viewGroup$LayoutParams0);  // 初始化器: Landroid/view/ViewGroup$MarginLayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V
    }

    public int getActionBarHideOffset() {
        return this.k == null ? 0 : -((int)this.k.getTranslationY());
    }

    @Override  // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.F.c | this.F.b;
    }

    public CharSequence getTitle() {
        this.j();
        return ((I0)this.l).a.getTitle();
    }

    public final void h() {
        this.removeCallbacks(this.D);
        this.removeCallbacks(this.E);
        ViewPropertyAnimator viewPropertyAnimator0 = this.B;
        if(viewPropertyAnimator0 != null) {
            viewPropertyAnimator0.cancel();
        }
    }

    public final void i(Context context0) {
        TypedArray typedArray0 = this.getContext().getTheme().obtainStyledAttributes(ActionBarOverlayLayout.H);
        boolean z = false;
        this.i = typedArray0.getDimensionPixelSize(0, 0);
        Drawable drawable0 = typedArray0.getDrawable(1);
        this.m = drawable0;
        if(drawable0 == null) {
            z = true;
        }
        this.setWillNotDraw(z);
        typedArray0.recycle();
        this.A = new OverScroller(context0);
    }

    public final void j() {
        o.N n0;
        if(this.j == null) {
            this.j = (ContentFrameLayout)this.findViewById(0x7F080029);  // id:action_bar_activity_content
            this.k = (ActionBarContainer)this.findViewById(0x7F08002A);  // id:action_bar_container
            View view0 = this.findViewById(0x7F080028);  // id:action_bar
            if(view0 instanceof o.N) {
                n0 = (o.N)view0;
            }
            else if(view0 instanceof Toolbar) {
                n0 = ((Toolbar)view0).getWrapper();
            }
            else {
                throw new IllegalStateException("Can\'t make a decor toolbar out of " + view0.getClass().getSimpleName());
            }
            this.l = n0;
        }
    }

    @Override  // android.view.View
    public final WindowInsets onApplyWindowInsets(WindowInsets windowInsets0) {
        this.j();
        N n0 = N.c(windowInsets0, this);
        L l0 = n0.a;
        z.b b0 = l0.j();
        z.b b1 = l0.j();
        z.b b2 = l0.j();
        z.b b3 = l0.j();
        Rect rect0 = new Rect(b0.a, b1.b, b2.c, b3.d);
        boolean z = ActionBarOverlayLayout.g(this.k, rect0, false);
        Rect rect1 = this.s;
        r.b(this, n0, rect1);
        N n1 = l0.l(rect1.left, rect1.top, rect1.right, rect1.bottom);
        this.w = n1;
        boolean z1 = true;
        if(!this.x.equals(n1)) {
            this.x = this.w;
            z = true;
        }
        Rect rect2 = this.t;
        if(rect2.equals(rect1)) {
            z1 = z;
        }
        else {
            rect2.set(rect1);
        }
        if(z1) {
            this.requestLayout();
        }
        return l0.a().a.c().a.b().b();
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        this.i(this.getContext());
        p.b(this);
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.h();
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v4 = this.getChildCount();
        int v5 = this.getPaddingLeft();
        int v6 = this.getPaddingTop();
        for(int v7 = 0; v7 < v4; ++v7) {
            View view0 = this.getChildAt(v7);
            if(view0.getVisibility() != 8) {
                e e0 = (e)view0.getLayoutParams();
                int v8 = view0.getMeasuredWidth();
                int v9 = view0.getMeasuredHeight();
                int v10 = e0.leftMargin + v5;
                int v11 = e0.topMargin + v6;
                view0.layout(v10, v11, v8 + v10, v9 + v11);
            }
        }
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        C c0;
        int v5;
        this.j();
        this.measureChildWithMargins(this.k, v, 0, v1, 0);
        e e0 = (e)this.k.getLayoutParams();
        int v2 = Math.max(0, this.k.getMeasuredWidth() + e0.leftMargin + e0.rightMargin);
        int v3 = Math.max(0, this.k.getMeasuredHeight() + e0.topMargin + e0.bottomMargin);
        int v4 = View.combineMeasuredStates(0, this.k.getMeasuredState());
        boolean z = (this.getWindowSystemUiVisibility() & 0x100) != 0;
        if(z) {
            v5 = this.i;
        }
        else {
            v5 = this.k.getVisibility() == 8 ? 0 : this.k.getMeasuredHeight();
        }
        Rect rect0 = this.u;
        rect0.set(this.s);
        this.y = this.w;
        if(this.n || z) {
        label_21:
            z.b b0 = this.y.a.j();
            z.b b1 = this.y.a.j();
            z.b b2 = this.y.a.j();
            z.b b3 = this.y.a.j();
            z.b b4 = z.b.a(b0.a, b1.b + v5, b2.c, b3.d);
            N n0 = this.y;
            int v6 = Build.VERSION.SDK_INT;
            if(v6 >= 30) {
                c0 = new D(n0);
            }
            else if(v6 >= 29) {
                c0 = new C(n0);
            }
            else {
                c0 = new A(n0);
            }
            c0.d(b4);
            this.y = c0.b();
        }
        else {
            r.b(this.G, ActionBarOverlayLayout.I, this.v);
            if(!this.v.equals(ActionBarOverlayLayout.J)) {
                rect0.top += v5;
                rect0.bottom = rect0.bottom;
                this.y = this.y.a.l(0, v5, 0, 0);
                goto label_37;
            }
            goto label_21;
        }
    label_37:
        ActionBarOverlayLayout.g(this.j, rect0, true);
        if(!this.z.equals(this.y)) {
            this.z = this.y;
            ContentFrameLayout contentFrameLayout0 = this.j;
            WindowInsets windowInsets0 = this.y.b();
            if(windowInsets0 != null) {
                WindowInsets windowInsets1 = p.a(contentFrameLayout0, windowInsets0);
                if(!windowInsets1.equals(windowInsets0)) {
                    N.c(windowInsets1, contentFrameLayout0);
                }
            }
        }
        this.measureChildWithMargins(this.j, v, 0, v1, 0);
        e e1 = (e)this.j.getLayoutParams();
        int v7 = Math.max(v2, this.j.getMeasuredWidth() + e1.leftMargin + e1.rightMargin);
        int v8 = Math.max(v3, this.j.getMeasuredHeight() + e1.topMargin + e1.bottomMargin);
        int v9 = View.combineMeasuredStates(v4, this.j.getMeasuredState());
        int v10 = this.getPaddingLeft();
        int v11 = this.getPaddingRight();
        int v12 = this.getPaddingTop();
        int v13 = Math.max(this.getPaddingBottom() + v12 + v8, this.getSuggestedMinimumHeight());
        this.setMeasuredDimension(View.resolveSizeAndState(Math.max(v11 + v10 + v7, this.getSuggestedMinimumWidth()), v, v9), View.resolveSizeAndState(v13, v1, v9 << 16));
    }

    @Override  // android.view.ViewGroup
    public final boolean onNestedFling(View view0, float f, float f1, boolean z) {
        if(this.p && z) {
            this.A.fling(0, 0, 0, ((int)f1), 0, 0, 0x80000000, 0x7FFFFFFF);
            if(this.A.getFinalY() > this.k.getHeight()) {
                this.h();
                this.E.run();
            }
            else {
                this.h();
                this.D.run();
            }
            this.q = true;
            return true;
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public final boolean onNestedPreFling(View view0, float f, float f1) {
        return false;
    }

    @Override  // android.view.ViewGroup
    public final void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
    }

    @Override  // android.view.ViewGroup
    public final void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
        int v4 = this.r + v1;
        this.r = v4;
        this.setActionBarHideOffset(v4);
    }

    @Override  // android.view.ViewGroup
    public final void onNestedScrollAccepted(View view0, View view1, int v) {
        this.F.b = v;
        this.r = this.getActionBarHideOffset();
        this.h();
    }

    @Override  // android.view.ViewGroup
    public final boolean onStartNestedScroll(View view0, View view1, int v) {
        return (v & 2) == 0 || this.k.getVisibility() != 0 ? false : this.p;
    }

    @Override  // android.view.ViewGroup
    public final void onStopNestedScroll(View view0) {
        if(this.p && !this.q) {
            if(this.r <= this.k.getHeight()) {
                this.h();
                this.postDelayed(this.D, 600L);
                return;
            }
            this.h();
            this.postDelayed(this.E, 600L);
        }
    }

    @Override  // android.view.View
    public final void onWindowSystemUiVisibilityChanged(int v) {
        super.onWindowSystemUiVisibilityChanged(v);
        this.j();
    }

    @Override  // android.view.View
    public final void onWindowVisibilityChanged(int v) {
        super.onWindowVisibilityChanged(v);
    }

    public void setActionBarHideOffset(int v) {
        this.h();
        int v1 = Math.max(0, Math.min(v, this.k.getHeight()));
        this.k.setTranslationY(((float)(-v1)));
    }

    public void setActionBarVisibilityCallback(d d0) {
        if(this.getWindowToken() != null) {
            throw null;
        }
    }

    public void setHasNonEmbeddedTabs(boolean z) {
        this.o = z;
    }

    public void setHideOnContentScrollEnabled(boolean z) {
        if(z != this.p) {
            this.p = z;
            if(!z) {
                this.h();
                this.setActionBarHideOffset(0);
            }
        }
    }

    public void setIcon(int v) {
        this.j();
        I0 i00 = (I0)this.l;
        i00.d = v == 0 ? null : E1.C.A(i00.a.getContext(), v);
        i00.c();
    }

    public void setIcon(Drawable drawable0) {
        this.j();
        ((I0)this.l).d = drawable0;
        ((I0)this.l).c();
    }

    public void setLogo(int v) {
        this.j();
        I0 i00 = (I0)this.l;
        i00.e = v == 0 ? null : E1.C.A(i00.a.getContext(), v);
        i00.c();
    }

    public void setOverlayMode(boolean z) {
        this.n = z;
    }

    public void setShowingForActionMode(boolean z) {
    }

    public void setUiOptions(int v) {
    }

    public void setWindowCallback(Window.Callback window$Callback0) {
        this.j();
        ((I0)this.l).k = window$Callback0;
    }

    public void setWindowTitle(CharSequence charSequence0) {
        this.j();
        I0 i00 = (I0)this.l;
        if(!i00.g) {
            i00.h = charSequence0;
            if((i00.b & 8) != 0) {
                Toolbar toolbar0 = i00.a;
                toolbar0.setTitle(charSequence0);
                if(i00.g) {
                    x.e(toolbar0.getRootView(), charSequence0);
                }
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }
}

