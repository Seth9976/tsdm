package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.appcompat.view.menu.ActionMenuItemView;
import n.h;
import n.i;
import o.B0;
import o.a0;
import o.b0;
import o.g;
import o.j;
import o.k;
import o.l;
import o.m;
import o.n;

public class ActionMenuView extends b0 implements h {
    public j A;
    public B0 B;
    public boolean C;
    public int D;
    public final int E;
    public final int F;
    public n G;
    public i x;
    public Context y;
    public int z;

    public ActionMenuView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.setBaselineAligned(false);
        DisplayMetrics displayMetrics0 = context0.getResources().getDisplayMetrics();
        this.E = (int)(56.0f * displayMetrics0.density);
        this.F = (int)(displayMetrics0.density * 4.0f);
        this.y = context0;
        this.z = 0;
    }

    @Override  // n.h
    public final boolean a(n.j j0) {
        return this.x.p(j0, null, 0);
    }

    @Override  // o.b0
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof l;
    }

    @Override  // o.b0
    public final a0 d() {
        return ActionMenuView.h();
    }

    @Override  // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        return false;
    }

    @Override  // o.b0
    public final a0 e(AttributeSet attributeSet0) {
        return new l(this.getContext(), attributeSet0);  // 初始化器: Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    }

    @Override  // o.b0
    public final a0 f(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return ActionMenuView.i(viewGroup$LayoutParams0);
    }

    @Override  // o.b0
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return ActionMenuView.h();
    }

    @Override  // o.b0
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        return new l(this.getContext(), attributeSet0);  // 初始化器: Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    }

    @Override  // o.b0
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return ActionMenuView.i(viewGroup$LayoutParams0);
    }

    public Menu getMenu() {
        if(this.x == null) {
            Context context0 = this.getContext();
            i i0 = new i(context0);
            this.x = i0;
            i0.e = new m(this);
            j j0 = new j(context0);
            this.A = j0;
            j0.s = true;
            j0.t = true;
            j0.m = new Z.n(16);
            this.x.b(j0, this.y);
            this.A.o = this;
            this.x = this.A.k;
        }
        return this.x;
    }

    public Drawable getOverflowIcon() {
        this.getMenu();
        j j0 = this.A;
        o.i i0 = j0.p;
        if(i0 != null) {
            return i0.getDrawable();
        }
        return j0.r ? j0.q : null;
    }

    public int getPopupTheme() {
        return this.z;
    }

    public int getWindowAnimations() {
        return 0;
    }

    public static l h() {
        l l0 = new l(-2, -2);  // 初始化器: Landroid/widget/LinearLayout$LayoutParams;-><init>(II)V
        l0.a = false;
        l0.gravity = 16;
        return l0;
    }

    public static l i(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        l l0;
        if(viewGroup$LayoutParams0 != null) {
            if(viewGroup$LayoutParams0 instanceof l) {
                l0 = new l(((l)viewGroup$LayoutParams0));  // 初始化器: Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V
                l0.a = ((l)viewGroup$LayoutParams0).a;
            }
            else {
                l0 = new l(viewGroup$LayoutParams0);  // 初始化器: Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V
            }
            if(l0.gravity <= 0) {
                l0.gravity = 16;
            }
            return l0;
        }
        return ActionMenuView.h();
    }

    public final boolean j(int v) {
        boolean z = false;
        if(v == 0) {
            return false;
        }
        View view0 = this.getChildAt(v - 1);
        View view1 = this.getChildAt(v);
        if(v < this.getChildCount() && view0 instanceof k) {
            z = ((k)view0).b();
        }
        return v > 0 && view1 instanceof k ? ((k)view1).c() | z : z;
    }

    @Override  // android.view.View
    public final void onConfigurationChanged(Configuration configuration0) {
        super.onConfigurationChanged(configuration0);
        j j0 = this.A;
        if(j0 != null) {
            j0.g();
            g g0 = this.A.z;
            if(g0 != null && g0.b()) {
                this.A.h();
                this.A.i();
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j j0 = this.A;
        if(j0 != null) {
            j0.h();
            g g0 = j0.A;
            if(g0 != null && g0.b()) {
                g0.i.dismiss();
            }
        }
    }

    @Override  // o.b0
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v15;
        int v14;
        if(!this.C) {
            super.onLayout(z, v, v1, v2, v3);
            return;
        }
        int v4 = this.getChildCount();
        int v5 = (v3 - v1) / 2;
        int v6 = this.getDividerWidth();
        int v7 = v2 - v;
        int v8 = v7 - this.getPaddingRight() - this.getPaddingLeft();
        boolean z1 = this.getLayoutDirection() == 1;
        int v10 = 0;
        int v11 = 0;
        for(int v9 = 0; v9 < v4; ++v9) {
            View view0 = this.getChildAt(v9);
            if(view0.getVisibility() != 8) {
                l l0 = (l)view0.getLayoutParams();
                if(l0.a) {
                    int v12 = view0.getMeasuredWidth();
                    if(this.j(v9)) {
                        v12 += v6;
                    }
                    int v13 = view0.getMeasuredHeight();
                    if(z1) {
                        v14 = this.getPaddingLeft() + l0.leftMargin;
                        v15 = v14 + v12;
                    }
                    else {
                        v15 = this.getWidth() - this.getPaddingRight() - l0.rightMargin;
                        v14 = v15 - v12;
                    }
                    int v16 = v5 - v13 / 2;
                    view0.layout(v14, v16, v15, v13 + v16);
                    v8 -= v12;
                    v10 = 1;
                }
                else {
                    v8 -= view0.getMeasuredWidth() + l0.leftMargin + l0.rightMargin;
                    this.j(v9);
                    ++v11;
                }
            }
        }
        if(v4 == 1 && v10 == 0) {
            View view1 = this.getChildAt(0);
            int v17 = view1.getMeasuredWidth();
            int v18 = view1.getMeasuredHeight();
            int v19 = v7 / 2 - v17 / 2;
            int v20 = v5 - v18 / 2;
            view1.layout(v19, v20, v17 + v19, v18 + v20);
            return;
        }
        int v21 = v11 - (v10 ^ 1);
        int v22 = Math.max(0, (v21 <= 0 ? 0 : v8 / v21));
        if(z1) {
            int v23 = this.getWidth() - this.getPaddingRight();
            for(int v24 = 0; v24 < v4; ++v24) {
                View view2 = this.getChildAt(v24);
                l l1 = (l)view2.getLayoutParams();
                if(view2.getVisibility() != 8 && !l1.a) {
                    int v25 = v23 - l1.rightMargin;
                    int v26 = view2.getMeasuredWidth();
                    int v27 = view2.getMeasuredHeight();
                    int v28 = v5 - v27 / 2;
                    view2.layout(v25 - v26, v28, v25, v27 + v28);
                    v23 = v25 - (v26 + l1.leftMargin + v22);
                }
            }
            return;
        }
        int v29 = this.getPaddingLeft();
        for(int v30 = 0; v30 < v4; ++v30) {
            View view3 = this.getChildAt(v30);
            l l2 = (l)view3.getLayoutParams();
            if(view3.getVisibility() != 8 && !l2.a) {
                int v31 = v29 + l2.leftMargin;
                int v32 = view3.getMeasuredWidth();
                int v33 = view3.getMeasuredHeight();
                int v34 = v5 - v33 / 2;
                view3.layout(v31, v34, v31 + v32, v33 + v34);
                v29 = v32 + l2.rightMargin + v22 + v31;
            }
        }
    }

    @Override  // o.b0
    public final void onMeasure(int v, int v1) {
        int v36;
        int v28;
        int v24;
        int v23;
        boolean z = this.C;
        boolean z1 = View.MeasureSpec.getMode(v) == 0x40000000;
        this.C = z1;
        if(z != z1) {
            this.D = 0;
        }
        int v2 = View.MeasureSpec.getSize(v);
        if(this.C) {
            i i0 = this.x;
            if(i0 != null && v2 != this.D) {
                this.D = v2;
                i0.o(true);
            }
        }
        int v3 = this.getChildCount();
        if(this.C && v3 > 0) {
            int v4 = View.MeasureSpec.getMode(v1);
            int v5 = View.MeasureSpec.getSize(v);
            int v6 = View.MeasureSpec.getSize(v1);
            int v7 = this.getPaddingLeft();
            int v8 = this.getPaddingRight();
            int v9 = this.getPaddingTop();
            int v10 = this.getPaddingBottom() + v9;
            int v11 = ViewGroup.getChildMeasureSpec(v1, v10, -2);
            int v12 = v5 - (v8 + v7);
            int v13 = this.E;
            int v14 = v12 / v13;
            if(v14 == 0) {
                this.setMeasuredDimension(v12, 0);
                return;
            }
            int v15 = v12 % v13 / v14 + v13;
            int v16 = this.getChildCount();
            int v17 = 0;
            int v18 = 0;
            int v19 = 0;
            int v20 = 0;
            boolean z2 = false;
            int v21 = 0;
            long v22 = 0L;
            while(true) {
                v23 = this.F;
                if(v20 >= v16) {
                    break;
                }
                View view0 = this.getChildAt(v20);
                if(view0.getVisibility() == 8) {
                    v24 = v15;
                }
                else {
                    ++v18;
                    if(view0 instanceof ActionMenuItemView) {
                        view0.setPadding(v23, 0, v23, 0);
                    }
                    l l0 = (l)view0.getLayoutParams();
                    l0.f = false;
                    l0.c = 0;
                    l0.b = 0;
                    l0.d = false;
                    l0.leftMargin = 0;
                    l0.rightMargin = 0;
                    l0.e = view0 instanceof ActionMenuItemView && !TextUtils.isEmpty(((ActionMenuItemView)view0).getText());
                    int v25 = l0.a ? 1 : v14;
                    ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
                    v24 = v15;
                    int v26 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(v11) - v10, View.MeasureSpec.getMode(v11));
                    ActionMenuItemView actionMenuItemView0 = view0 instanceof ActionMenuItemView ? ((ActionMenuItemView)view0) : null;
                    boolean z3 = actionMenuItemView0 != null && !TextUtils.isEmpty(actionMenuItemView0.getText());
                    if(v25 <= 0 || z3 && v25 < 2) {
                        v28 = 0;
                    }
                    else {
                        view0.measure(View.MeasureSpec.makeMeasureSpec(v24 * v25, 0x80000000), v26);
                        int v27 = view0.getMeasuredWidth();
                        v28 = v27 / v24;
                        if(v27 % v24 != 0) {
                            ++v28;
                        }
                        if(z3 && v28 < 2) {
                            v28 = 2;
                        }
                    }
                    ((l)viewGroup$LayoutParams0).d = !((l)viewGroup$LayoutParams0).a && z3;
                    ((l)viewGroup$LayoutParams0).b = v28;
                    view0.measure(View.MeasureSpec.makeMeasureSpec(v28 * v24, 0x40000000), v26);
                    v19 = Math.max(v19, v28);
                    if(l0.d) {
                        ++v21;
                    }
                    if(l0.a) {
                        z2 = true;
                    }
                    v14 -= v28;
                    v17 = Math.max(v17, view0.getMeasuredHeight());
                    if(v28 == 1) {
                        v22 |= (long)(1 << v20);
                    }
                }
                ++v20;
                v15 = v24;
            }
            int v29 = v14;
            int v30 = 0;
            while(true) {
                if(v21 <= 0 || v29 <= 0) {
                    goto label_127;
                }
                int v31 = 0x7FFFFFFF;
                long v32 = 0L;
                int v33 = 0;
                for(int v34 = 0; v34 < v16; ++v34) {
                    l l1 = (l)this.getChildAt(v34).getLayoutParams();
                    if(l1.d) {
                        int v35 = l1.b;
                        if(v35 < v31) {
                            v32 = 1L << v34;
                            v31 = v35;
                            v33 = 1;
                        }
                        else if(v35 == v31) {
                            v32 |= 1L << v34;
                            ++v33;
                        }
                    }
                }
                v36 = v17;
                v22 |= v32;
                if(v33 <= v29) {
                    int v37 = v31 + 1;
                    for(int v38 = 0; v38 < v16; ++v38) {
                        View view1 = this.getChildAt(v38);
                        l l2 = (l)view1.getLayoutParams();
                        if((v32 & ((long)(1 << v38))) != 0L) {
                            if(z2 && v18 == 2 && l2.e && v29 == 1) {
                                view1.setPadding(v23 + v15, 0, v23, 0);
                            }
                            ++l2.b;
                            l2.f = true;
                            --v29;
                        }
                        else if(l2.b == v37) {
                            v22 |= (long)(1 << v38);
                        }
                    }
                    v17 = v36;
                    v30 = 1;
                    continue;
                label_127:
                    v36 = v17;
                }
                break;
            }
            boolean z4 = !z2 && v18 == 1;
            if(v29 > 0 && v22 != 0L && (v29 < v18 - 1 || z4 || v19 > 1)) {
                float f = (float)Long.bitCount(v22);
                if(!z4) {
                    if((v22 & 1L) != 0L && !((l)this.getChildAt(0).getLayoutParams()).e) {
                        f -= 0.5f;
                    }
                    if((v22 & ((long)(1 << v16 - 1))) != 0L && !((l)this.getChildAt(v16 - 1).getLayoutParams()).e) {
                        f -= 0.5f;
                    }
                }
                int v39 = f > 0.0f ? ((int)(((float)(v29 * v15)) / f)) : 0;
                int v40 = v30;
                for(int v41 = 0; v41 < v16; ++v41) {
                    if((v22 & ((long)(1 << v41))) != 0L) {
                        View view2 = this.getChildAt(v41);
                        l l3 = (l)view2.getLayoutParams();
                        if(view2 instanceof ActionMenuItemView) {
                            l3.c = v39;
                            l3.f = true;
                            if(v41 == 0 && !l3.e) {
                                l3.leftMargin = -v39 / 2;
                            }
                            v40 = 1;
                        }
                        else if(l3.a) {
                            l3.c = v39;
                            l3.f = true;
                            l3.rightMargin = -v39 / 2;
                            v40 = 1;
                        }
                        else {
                            if(v41 != 0) {
                                l3.leftMargin = v39 / 2;
                            }
                            if(v41 != v16 - 1) {
                                l3.rightMargin = v39 / 2;
                            }
                        }
                    }
                }
                v30 = v40;
            }
            if(v30 != 0) {
                for(int v42 = 0; v42 < v16; ++v42) {
                    View view3 = this.getChildAt(v42);
                    l l4 = (l)view3.getLayoutParams();
                    if(l4.f) {
                        view3.measure(View.MeasureSpec.makeMeasureSpec(l4.b * v15 + l4.c, 0x40000000), v11);
                    }
                }
            }
            this.setMeasuredDimension(v12, (v4 == 0x40000000 ? v6 : v36));
            return;
        }
        for(int v43 = 0; v43 < v3; ++v43) {
            l l5 = (l)this.getChildAt(v43).getLayoutParams();
            l5.rightMargin = 0;
            l5.leftMargin = 0;
        }
        super.onMeasure(v, v1);
    }

    public void setExpandedActionViewsExclusive(boolean z) {
        this.A.x = z;
    }

    public void setOnMenuItemClickListener(n n0) {
        this.G = n0;
    }

    public void setOverflowIcon(Drawable drawable0) {
        this.getMenu();
        j j0 = this.A;
        o.i i0 = j0.p;
        if(i0 != null) {
            i0.setImageDrawable(drawable0);
            return;
        }
        j0.r = true;
        j0.q = drawable0;
    }

    public void setOverflowReserved(boolean z) {
    }

    public void setPopupTheme(int v) {
        if(this.z != v) {
            this.z = v;
            if(v == 0) {
                this.y = this.getContext();
                return;
            }
            this.y = new ContextThemeWrapper(this.getContext(), v);
        }
    }

    public void setPresenter(j j0) {
        this.A = j0;
        j0.o = this;
        this.x = j0.k;
    }
}

