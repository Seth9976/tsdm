package androidx.core.widget;

import B2.a;
import G.c;
import G.e;
import G.g;
import G.j;
import G.k;
import G.l;
import G.r;
import G.x;
import I.b;
import K.f;
import K.h;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build.VERSION;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.FocusFinder;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.EdgeEffect;
import android.widget.FrameLayout.LayoutParams;
import android.widget.FrameLayout;
import android.widget.OverScroller;
import j..util.Objects;
import java.util.ArrayList;
import java.util.Map;

public class NestedScrollView extends FrameLayout implements g {
    public final int[] A;
    public final int[] B;
    public int C;
    public int D;
    public h E;
    public final G.h F;
    public final e G;
    public float H;
    public final c I;
    public static final float J;
    public static final K.e K;
    public static final int[] L;
    public final float i;
    public long j;
    public final Rect k;
    public final OverScroller l;
    public final EdgeEffect m;
    public final EdgeEffect n;
    public int o;
    public boolean p;
    public boolean q;
    public View r;
    public boolean s;
    public VelocityTracker t;
    public boolean u;
    public boolean v;
    public final int w;
    public final int x;
    public final int y;
    public int z;

    static {
        NestedScrollView.J = 2.358202f;
        NestedScrollView.K = new K.e();  // 初始化器: LG/b;-><init>()V
        NestedScrollView.L = new int[]{0x101017A};
    }

    public NestedScrollView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0x7F0300EB);  // attr:nestedScrollViewStyle
        this.k = new Rect();
        this.p = true;
        this.q = false;
        this.r = null;
        this.s = false;
        this.v = true;
        this.z = -1;
        this.A = new int[2];
        this.B = new int[2];
        a a0 = new a(this, 7);
        this.I = new c(this.getContext(), a0);
        int v = Build.VERSION.SDK_INT;
        this.m = v < 0x1F ? new EdgeEffect(context0) : K.c.a(context0, attributeSet0);
        this.n = v < 0x1F ? new EdgeEffect(context0) : K.c.a(context0, attributeSet0);
        this.i = context0.getResources().getDisplayMetrics().density * 51890.199219f;
        this.l = new OverScroller(this.getContext());
        this.setFocusable(true);
        this.setDescendantFocusability(0x40000);
        this.setWillNotDraw(false);
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(this.getContext());
        this.w = viewConfiguration0.getScaledTouchSlop();
        this.x = viewConfiguration0.getScaledMinimumFlingVelocity();
        this.y = viewConfiguration0.getScaledMaximumFlingVelocity();
        TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, NestedScrollView.L, 0x7F0300EB, 0);  // attr:nestedScrollViewStyle
        this.setFillViewport(typedArray0.getBoolean(0, false));
        typedArray0.recycle();
        this.F = new G.h();
        this.G = new e(this);
        this.setNestedScrollingEnabled(true);
        x.d(this, NestedScrollView.K);
    }

    @Override  // G.f
    public final void a(View view0, View view1, int v, int v1) {
        G.h h0 = this.F;
        if(v1 == 1) {
            h0.c = v;
        }
        else {
            h0.b = v;
        }
        this.u(2, v1);
    }

    @Override  // android.view.ViewGroup
    public final void addView(View view0) {
        if(this.getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view0);
    }

    @Override  // android.view.ViewGroup
    public final void addView(View view0, int v) {
        if(this.getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view0, v);
    }

    @Override  // android.view.ViewGroup
    public final void addView(View view0, int v, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(this.getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view0, v, viewGroup$LayoutParams0);
    }

    @Override  // android.view.ViewGroup
    public final void addView(View view0, ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        if(this.getChildCount() > 0) {
            throw new IllegalStateException("ScrollView can host only one direct child");
        }
        super.addView(view0, viewGroup$LayoutParams0);
    }

    @Override  // G.f
    public final void b(ViewGroup viewGroup0, int v, int v1, int v2, int v3, int v4) {
        this.m(v3, v4, null);
    }

    @Override  // G.f
    public final void c(View view0, int v) {
        G.h h0 = this.F;
        if(v == 1) {
            h0.c = 0;
        }
        else {
            h0.b = 0;
        }
        this.w(v);
    }

    @Override  // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override  // android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override  // android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    @Override  // android.view.View
    public final void computeScroll() {
        int v3;
        if(this.l.isFinished()) {
            return;
        }
        this.l.computeScrollOffset();
        int v = this.l.getCurrY();
        int v1 = v - this.D;
        int v2 = this.getHeight();
        EdgeEffect edgeEffect0 = this.n;
        EdgeEffect edgeEffect1 = this.m;
        if(v1 > 0 && b.a.x(edgeEffect1) != 0.0f) {
            v3 = Math.round(b.a.W(edgeEffect1, ((float)(-v1)) * 4.0f / ((float)v2), 0.5f) * (((float)(-v2)) / 4.0f));
            if(v3 != v1) {
                edgeEffect1.finish();
            }
            v1 -= v3;
        }
        else if(v1 < 0 && b.a.x(edgeEffect0) != 0.0f) {
            v3 = Math.round(b.a.W(edgeEffect0, ((float)v1) * 4.0f / ((float)v2), 0.5f) * (((float)v2) / 4.0f));
            if(v3 != v1) {
                edgeEffect0.finish();
            }
            v1 -= v3;
        }
        this.D = v;
        this.B[1] = 0;
        this.G.c(0, v1, 1, this.B, null);
        int[] arr_v = this.B;
        int v4 = v1 - arr_v[1];
        int v5 = this.getScrollRange();
        if(C.a.c()) {
            b.a(this, Math.abs(this.l.getCurrVelocity()));
        }
        if(v4 != 0) {
            int v6 = this.getScrollY();
            this.o(v4, this.getScrollX(), v6, v5);
            int v7 = this.getScrollY() - v6;
            int v8 = v4 - v7;
            arr_v[1] = 0;
            this.G.d(0, v7, 0, v8, this.A, 1, arr_v);
            v4 = v8 - arr_v[1];
        }
        if(v4 != 0) {
            int v9 = this.getOverScrollMode();
            if(v9 == 0 || v9 == 1 && v5 > 0) {
                if(v4 >= 0) {
                    if(edgeEffect0.isFinished()) {
                        edgeEffect0.onAbsorb(((int)this.l.getCurrVelocity()));
                    }
                }
                else if(edgeEffect1.isFinished()) {
                    edgeEffect1.onAbsorb(((int)this.l.getCurrVelocity()));
                }
            }
            this.l.abortAnimation();
            this.w(1);
        }
        if(!this.l.isFinished()) {
            this.postInvalidateOnAnimation();
            return;
        }
        this.w(1);
    }

    @Override  // android.view.View
    public final int computeVerticalScrollExtent() {
        return super.computeVerticalScrollExtent();
    }

    @Override  // android.view.View
    public final int computeVerticalScrollOffset() {
        return Math.max(0, super.computeVerticalScrollOffset());
    }

    @Override  // android.view.View
    public final int computeVerticalScrollRange() {
        int v = this.getChildCount();
        int v1 = this.getHeight() - this.getPaddingBottom() - this.getPaddingTop();
        if(v == 0) {
            return v1;
        }
        View view0 = this.getChildAt(0);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        int v2 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin;
        int v3 = this.getScrollY();
        int v4 = Math.max(0, v2 - v1);
        if(v3 < 0) {
            return v2 - v3;
        }
        return v3 <= v4 ? v2 : v3 - v4 + v2;
    }

    @Override  // G.f
    public final void d(int v, int v1, int[] arr_v, int v2) {
        this.G.c(v, v1, v2, arr_v, null);
    }

    @Override  // android.view.ViewGroup
    public final boolean dispatchKeyEvent(KeyEvent keyEvent0) {
        if(!super.dispatchKeyEvent(keyEvent0)) {
            this.k.setEmpty();
            int v = 130;
            if(this.getChildCount() > 0) {
                View view0 = this.getChildAt(0);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
                if(view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin <= this.getHeight() - this.getPaddingTop() - this.getPaddingBottom()) {
                    goto label_22;
                }
                else if(keyEvent0.getAction() == 0) {
                    switch(keyEvent0.getKeyCode()) {
                        case 19: {
                            return keyEvent0.isAltPressed() ? this.j(33) : this.g(33);
                        }
                        case 20: {
                            return keyEvent0.isAltPressed() ? this.j(130) : this.g(130);
                        }
                        case 62: {
                            if(keyEvent0.isShiftPressed()) {
                                v = 33;
                            }
                            this.p(v);
                            return false;
                        }
                        case 92: {
                            return this.j(33);
                        }
                        case 93: {
                            return this.j(130);
                        }
                        case 0x7A: {
                            this.p(33);
                            return false;
                        }
                        case 0x7B: {
                            this.p(130);
                            return false;
                        }
                        default: {
                            return false;
                        }
                    }
                }
            }
            else {
            label_22:
                if(this.isFocused() && keyEvent0.getKeyCode() != 4) {
                    View view1 = this.findFocus();
                    if(view1 == this) {
                        view1 = null;
                    }
                    View view2 = FocusFinder.getInstance().findNextFocus(this, view1, 130);
                    return view2 != null && view2 != this && view2.requestFocus(130);
                }
            }
            return false;
        }
        return true;
    }

    @Override  // android.view.View
    public final boolean dispatchNestedFling(float f, float f1, boolean z) {
        return this.G.a(f, f1, z);
    }

    @Override  // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f1) {
        return this.G.b(f, f1);
    }

    @Override  // android.view.View
    public final boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
        return this.G.c(v, v1, 0, arr_v, arr_v1);
    }

    @Override  // android.view.View
    public final boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
        return this.G.d(v, v1, v2, v3, arr_v, 0, null);
    }

    @Override  // android.view.View
    public final void draw(Canvas canvas0) {
        int v7;
        super.draw(canvas0);
        int v = this.getScrollY();
        EdgeEffect edgeEffect0 = this.m;
        int v1 = 0;
        if(!edgeEffect0.isFinished()) {
            int v2 = canvas0.save();
            int v3 = this.getWidth();
            int v4 = this.getHeight();
            int v5 = Math.min(0, v);
            if(this.getClipToPadding()) {
                int v6 = this.getPaddingLeft();
                v3 -= this.getPaddingRight() + v6;
                v7 = this.getPaddingLeft();
            }
            else {
                v7 = 0;
            }
            if(this.getClipToPadding()) {
                int v8 = this.getPaddingTop();
                v4 -= this.getPaddingBottom() + v8;
                v5 += this.getPaddingTop();
            }
            canvas0.translate(((float)v7), ((float)v5));
            edgeEffect0.setSize(v3, v4);
            if(edgeEffect0.draw(canvas0)) {
                this.postInvalidateOnAnimation();
            }
            canvas0.restoreToCount(v2);
        }
        EdgeEffect edgeEffect1 = this.n;
        if(!edgeEffect1.isFinished()) {
            int v9 = canvas0.save();
            int v10 = this.getWidth();
            int v11 = this.getHeight();
            int v12 = Math.max(this.getScrollRange(), v) + v11;
            if(this.getClipToPadding()) {
                int v13 = this.getPaddingLeft();
                v10 -= this.getPaddingRight() + v13;
                v1 = this.getPaddingLeft();
            }
            if(this.getClipToPadding()) {
                int v14 = this.getPaddingTop();
                v11 -= this.getPaddingBottom() + v14;
                v12 -= this.getPaddingBottom();
            }
            canvas0.translate(((float)(v1 - v10)), ((float)v12));
            canvas0.rotate(180.0f, ((float)v10), 0.0f);
            edgeEffect1.setSize(v10, v11);
            if(edgeEffect1.draw(canvas0)) {
                this.postInvalidateOnAnimation();
            }
            canvas0.restoreToCount(v9);
        }
    }

    @Override  // G.g
    public final void e(ViewGroup viewGroup0, int v, int v1, int v2, int v3, int v4, int[] arr_v) {
        this.m(v3, v4, arr_v);
    }

    @Override  // G.f
    public final boolean f(View view0, View view1, int v, int v1) {
        return (v & 2) != 0;
    }

    public final boolean g(int v) {
        View view0 = this.findFocus();
        if(view0 == this) {
            view0 = null;
        }
        View view1 = FocusFinder.getInstance().findNextFocus(this, view0, v);
        int v1 = this.getMaxScrollAmount();
        if(view1 == null || !this.l(view1, v1, this.getHeight())) {
            if(v == 33 && this.getScrollY() < v1) {
                v1 = this.getScrollY();
            }
            else if(v == 130 && this.getChildCount() > 0) {
                View view2 = this.getChildAt(0);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view2.getLayoutParams();
                int v2 = view2.getBottom() + frameLayout$LayoutParams0.bottomMargin;
                int v3 = this.getScrollY();
                v1 = Math.min(v2 - (this.getHeight() + v3 - this.getPaddingBottom()), v1);
            }
            if(v1 == 0) {
                return false;
            }
            if(v != 130) {
                v1 = -v1;
            }
            this.r(v1, 0, 1, true);
        }
        else {
            view1.getDrawingRect(this.k);
            this.offsetDescendantRectToMyCoords(view1, this.k);
            this.r(this.h(this.k), 0, 1, true);
            view1.requestFocus(v);
        }
        if(view0 != null && view0.isFocused() && !this.l(view0, 0, this.getHeight())) {
            int v4 = this.getDescendantFocusability();
            this.setDescendantFocusability(0x20000);
            this.requestFocus();
            this.setDescendantFocusability(v4);
        }
        return true;
    }

    @Override  // android.view.View
    public float getBottomFadingEdgeStrength() {
        if(this.getChildCount() == 0) {
            return 0.0f;
        }
        View view0 = this.getChildAt(0);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        int v = this.getVerticalFadingEdgeLength();
        int v1 = this.getHeight();
        int v2 = this.getPaddingBottom();
        int v3 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin - this.getScrollY() - (v1 - v2);
        return v3 >= v ? 1.0f : ((float)v3) / ((float)v);
    }

    public int getMaxScrollAmount() {
        return (int)(((float)this.getHeight()) * 0.5f);
    }

    @Override  // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.F.c | this.F.b;
    }

    public int getScrollRange() {
        if(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            return Math.max(0, view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin - (this.getHeight() - this.getPaddingTop() - this.getPaddingBottom()));
        }
        return 0;
    }

    @Override  // android.view.View
    public float getTopFadingEdgeStrength() {
        if(this.getChildCount() == 0) {
            return 0.0f;
        }
        int v = this.getVerticalFadingEdgeLength();
        int v1 = this.getScrollY();
        return v1 >= v ? 1.0f : ((float)v1) / ((float)v);
    }

    public float getVerticalScrollFactorCompat() {
        if(this.H == 0.0f) {
            TypedValue typedValue0 = new TypedValue();
            Context context0 = this.getContext();
            if(!context0.getTheme().resolveAttribute(0x101004D, typedValue0, true)) {
                throw new IllegalStateException("Expected theme to define listPreferredItemHeight.");
            }
            this.H = typedValue0.getDimension(context0.getResources().getDisplayMetrics());
            return this.H;
        }
        return this.H;
    }

    public final int h(Rect rect0) {
        if(this.getChildCount() == 0) {
            return 0;
        }
        int v = this.getHeight();
        int v1 = this.getScrollY();
        int v2 = v1 + v;
        int v3 = this.getVerticalFadingEdgeLength();
        if(rect0.top > 0) {
            v1 += v3;
        }
        View view0 = this.getChildAt(0);
        FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
        int v4 = rect0.bottom >= view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin ? v2 : v2 - v3;
        int v5 = rect0.bottom;
        if(v5 > v4 && rect0.top > v1) {
            return rect0.height() <= v ? Math.min(rect0.bottom - v4, view0.getBottom() + frameLayout$LayoutParams0.bottomMargin - v2) : Math.min(rect0.top - v1, view0.getBottom() + frameLayout$LayoutParams0.bottomMargin - v2);
        }
        if(rect0.top < v1 && v5 < v4) {
            return rect0.height() <= v ? Math.max(-(v1 - rect0.top), -this.getScrollY()) : Math.max(-(v4 - rect0.bottom), -this.getScrollY());
        }
        return 0;
    }

    @Override  // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.G.f(0);
    }

    public final void i(int v) {
        if(this.getChildCount() > 0) {
            int v1 = this.getScrollX();
            int v2 = this.getScrollY();
            this.l.fling(v1, v2, 0, v, 0, 0, 0x80000000, 0x7FFFFFFF, 0, 0);
            this.u(2, 1);
            this.D = this.getScrollY();
            this.postInvalidateOnAnimation();
            if(C.a.c()) {
                b.a(this, Math.abs(this.l.getCurrVelocity()));
            }
        }
    }

    @Override  // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.G.d;
    }

    public final boolean j(int v) {
        int v1 = this.getHeight();
        Rect rect0 = this.k;
        rect0.top = 0;
        rect0.bottom = v1;
        if(v == 130) {
            int v2 = this.getChildCount();
            if(v2 > 0) {
                View view0 = this.getChildAt(v2 - 1);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
                int v3 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin;
                int v4 = this.getPaddingBottom() + v3;
                rect0.bottom = v4;
                rect0.top = v4 - v1;
            }
        }
        return this.q(v, rect0.top, rect0.bottom);
    }

    public static boolean k(View view0, NestedScrollView nestedScrollView0) {
        if(view0 != nestedScrollView0) {
            ViewParent viewParent0 = view0.getParent();
            return viewParent0 instanceof ViewGroup && NestedScrollView.k(((View)viewParent0), nestedScrollView0);
        }
        return true;
    }

    public final boolean l(View view0, int v, int v1) {
        view0.getDrawingRect(this.k);
        this.offsetDescendantRectToMyCoords(view0, this.k);
        return this.k.bottom + v >= this.getScrollY() && this.k.top - v <= this.getScrollY() + v1;
    }

    public final void m(int v, int v1, int[] arr_v) {
        int v2 = this.getScrollY();
        this.scrollBy(0, v);
        int v3 = this.getScrollY() - v2;
        if(arr_v != null) {
            arr_v[1] += v3;
        }
        this.G.d(0, v3, 0, v - v3, null, v1, arr_v);
    }

    @Override  // android.view.ViewGroup
    public final void measureChild(View view0, int v, int v1) {
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.getLayoutParams();
        int v2 = this.getPaddingLeft();
        view0.measure(ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v2, viewGroup$LayoutParams0.width), 0);
    }

    @Override  // android.view.ViewGroup
    public final void measureChildWithMargins(View view0, int v, int v1, int v2, int v3) {
        ViewGroup.MarginLayoutParams viewGroup$MarginLayoutParams0 = (ViewGroup.MarginLayoutParams)view0.getLayoutParams();
        int v4 = this.getPaddingLeft();
        view0.measure(ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v4 + viewGroup$MarginLayoutParams0.leftMargin + viewGroup$MarginLayoutParams0.rightMargin + v1, viewGroup$MarginLayoutParams0.width), View.MeasureSpec.makeMeasureSpec(viewGroup$MarginLayoutParams0.topMargin + viewGroup$MarginLayoutParams0.bottomMargin, 0));
    }

    public final void n(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionIndex();
        if(motionEvent0.getPointerId(v) == this.z) {
            int v1 = v == 0 ? 1 : 0;
            this.o = (int)motionEvent0.getY(v1);
            this.z = motionEvent0.getPointerId(v1);
            VelocityTracker velocityTracker0 = this.t;
            if(velocityTracker0 != null) {
                velocityTracker0.clear();
            }
        }
    }

    public final boolean o(int v, int v1, int v2, int v3) {
        boolean z1;
        int v6;
        boolean z;
        int v5;
        this.getOverScrollMode();
        super.computeHorizontalScrollRange();
        super.computeHorizontalScrollExtent();
        this.computeVerticalScrollRange();
        super.computeVerticalScrollExtent();
        int v4 = v2 + v;
        if(v1 > 0) {
            z = true;
            v5 = 0;
        }
        else if(v1 >= 0) {
            v5 = v1;
            z = false;
        }
        else {
            z = true;
            v5 = 0;
        }
        if(v4 > v3) {
            v6 = v3;
            z1 = true;
        }
        else if(v4 < 0) {
            z1 = true;
            v6 = 0;
        }
        else {
            v6 = v4;
            z1 = false;
        }
        if(z1 && !this.G.f(1)) {
            int v7 = this.getScrollRange();
            this.l.springBack(v5, v6, 0, 0, 0, v7);
        }
        super.scrollTo(v5, v6);
        return z || z1;
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.q = false;
    }

    @Override  // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent0) {
        float f9;
        float f5;
        VelocityTracker velocityTracker3;
        float f3;
        float f1;
        VelocityTracker velocityTracker2;
        long v19;
        boolean z;
        int v11;
        int v7;
        int v1;
        float f;
        int v;
        if(motionEvent0.getAction() == 8 && !this.s) {
            if((motionEvent0.getSource() & 2) == 2) {
                v = 9;
                f = motionEvent0.getAxisValue(9);
                v1 = (int)motionEvent0.getX();
            }
            else if((motionEvent0.getSource() & 0x400000) == 0x400000) {
                f = motionEvent0.getAxisValue(26);
                v1 = this.getWidth() / 2;
                v = 26;
            }
            else {
                v = 0;
                v1 = 0;
                f = 0.0f;
            }
            if(f != 0.0f) {
                this.r(-((int)(this.getVerticalScrollFactorCompat() * f)), v1, 1, (motionEvent0.getSource() & 0x2002) == 0x2002);
                if(v != 0) {
                    c c0 = this.I;
                    c0.getClass();
                    int v2 = motionEvent0.getSource();
                    int v3 = motionEvent0.getDeviceId();
                    int[] arr_v = c0.h;
                    if(c0.f != v2 || c0.g != v3 || c0.e != v) {
                        Context context0 = c0.a;
                        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(context0);
                        int v4 = motionEvent0.getDeviceId();
                        int v5 = motionEvent0.getSource();
                        int v6 = Build.VERSION.SDK_INT;
                        if(v6 >= 34) {
                            v7 = j.f(viewConfiguration0, v4, v, v5);
                        }
                        else {
                            InputDevice inputDevice0 = InputDevice.getDevice(v4);
                            if(inputDevice0 == null || inputDevice0.getMotionRange(v, v5) == null) {
                                v7 = 0x7FFFFFFF;
                            }
                            else {
                                Resources resources0 = context0.getResources();
                                int v8 = v5 != 0x400000 || v != 26 ? -1 : resources0.getIdentifier("config_viewMinRotaryEncoderFlingVelocity", "dimen", "android");
                                Objects.requireNonNull(viewConfiguration0);
                                switch(v8) {
                                    case -1: {
                                        v7 = viewConfiguration0.getScaledMinimumFlingVelocity();
                                        break;
                                    }
                                    case 0: {
                                        v7 = 0x7FFFFFFF;
                                        break;
                                    }
                                    default: {
                                        v7 = resources0.getDimensionPixelSize(v8);
                                        if(v7 < 0) {
                                            v7 = 0x7FFFFFFF;
                                        }
                                    }
                                }
                            }
                        }
                        arr_v[0] = v7;
                        int v9 = motionEvent0.getDeviceId();
                        int v10 = motionEvent0.getSource();
                        if(v6 >= 34) {
                            v11 = j.e(viewConfiguration0, v9, v, v10);
                        }
                        else {
                            InputDevice inputDevice1 = InputDevice.getDevice(v9);
                            if(inputDevice1 == null || inputDevice1.getMotionRange(v, v10) == null) {
                                v11 = 0x80000000;
                            }
                            else {
                                Resources resources1 = context0.getResources();
                                int v12 = v10 != 0x400000 || v != 26 ? -1 : resources1.getIdentifier("config_viewMaxRotaryEncoderFlingVelocity", "dimen", "android");
                                Objects.requireNonNull(viewConfiguration0);
                                switch(v12) {
                                    case -1: {
                                        v11 = viewConfiguration0.getScaledMaximumFlingVelocity();
                                        break;
                                    }
                                    case 0: {
                                        v11 = 0x80000000;
                                        break;
                                    }
                                    default: {
                                        v11 = resources1.getDimensionPixelSize(v12);
                                        if(v11 < 0) {
                                            v11 = 0x80000000;
                                        }
                                    }
                                }
                            }
                        }
                        arr_v[1] = v11;
                        c0.f = v2;
                        c0.g = v3;
                        c0.e = v;
                        z = true;
                    }
                    else {
                        z = false;
                    }
                    if(arr_v[0] == 0x7FFFFFFF) {
                        VelocityTracker velocityTracker0 = c0.c;
                        if(velocityTracker0 != null) {
                            velocityTracker0.recycle();
                            c0.c = null;
                            return true;
                        }
                    }
                    else {
                        if(c0.c == null) {
                            c0.c = VelocityTracker.obtain();
                        }
                        VelocityTracker velocityTracker1 = c0.c;
                        velocityTracker1.addMovement(motionEvent0);
                        if(Build.VERSION.SDK_INT < 34 && motionEvent0.getSource() == 0x400000) {
                            Map map0 = k.a;
                            if(!map0.containsKey(velocityTracker1)) {
                                map0.put(velocityTracker1, new l());
                            }
                            l l0 = (l)map0.get(velocityTracker1);
                            l0.getClass();
                            long v13 = motionEvent0.getEventTime();
                            long[] arr_v1 = l0.b;
                            if(l0.d != 0 && v13 - arr_v1[l0.e] > 40L) {
                                l0.d = 0;
                                l0.c = 0.0f;
                            }
                            int v14 = (l0.e + 1) % 20;
                            l0.e = v14;
                            int v15 = l0.d;
                            if(v15 != 20) {
                                l0.d = v15 + 1;
                            }
                            l0.a[v14] = motionEvent0.getAxisValue(26);
                            arr_v1[l0.e] = v13;
                        }
                        velocityTracker1.computeCurrentVelocity(1000, 3.402823E+38f);
                        l l1 = (l)k.a.get(velocityTracker1);
                        if(l1 == null) {
                            velocityTracker2 = velocityTracker1;
                        }
                        else {
                            int v16 = l1.d;
                            if(v16 >= 2) {
                                int v17 = (l1.e + 20 - (v16 - 1)) % 20;
                                long[] arr_v2 = l1.b;
                                long v18 = arr_v2[l1.e];
                                while(true) {
                                    v19 = arr_v2[v17];
                                    if(v18 - v19 <= 100L) {
                                        break;
                                    }
                                    --l1.d;
                                    v17 = (v17 + 1) % 20;
                                }
                                int v20 = l1.d;
                                if(v20 >= 2) {
                                    float[] arr_f = l1.a;
                                    if(v20 == 2) {
                                        int v21 = (v17 + 1) % 20;
                                        long v22 = arr_v2[v21];
                                        if(v19 == v22) {
                                            velocityTracker2 = velocityTracker1;
                                            f1 = 0.0f;
                                        }
                                        else {
                                            velocityTracker2 = velocityTracker1;
                                            f1 = arr_f[v21] / ((float)(v22 - v19));
                                        }
                                    }
                                    else {
                                        float f2 = 0.0f;
                                        int v23 = 0;
                                        int v24 = 0;
                                        while(true) {
                                            f3 = 1.0f;
                                            if(v23 >= l1.d - 1) {
                                                break;
                                            }
                                            int v25 = v23 + v17;
                                            long v26 = arr_v2[v25 % 20];
                                            int v27 = (v25 + 1) % 20;
                                            if(arr_v2[v27] == v26) {
                                                velocityTracker3 = velocityTracker1;
                                            }
                                            else {
                                                ++v24;
                                                if(f2 < 0.0f) {
                                                    f3 = -1.0f;
                                                }
                                                velocityTracker3 = velocityTracker1;
                                                float f4 = arr_f[v27] / ((float)(arr_v2[v27] - v26));
                                                f2 = v24 == 1 ? (Math.abs(f4) * (f4 - f3 * ((float)Math.sqrt(Math.abs(f2) * 2.0f))) + f2) * 0.5f : Math.abs(f4) * (f4 - f3 * ((float)Math.sqrt(Math.abs(f2) * 2.0f))) + f2;
                                            }
                                            ++v23;
                                            velocityTracker1 = velocityTracker3;
                                        }
                                        velocityTracker2 = velocityTracker1;
                                        if(f2 < 0.0f) {
                                            f3 = -1.0f;
                                        }
                                        f1 = ((float)Math.sqrt(Math.abs(f2) * 2.0f)) * f3;
                                    }
                                }
                                else {
                                    velocityTracker2 = velocityTracker1;
                                    f1 = 0.0f;
                                }
                            }
                            else {
                                velocityTracker2 = velocityTracker1;
                                f1 = 0.0f;
                            }
                            l1.c = f1 * 1000.0f;
                            if(f1 * 1000.0f < -3.402823E+38f) {
                                l1.c = -3.402823E+38f;
                            }
                            else if(l1.c > 3.402823E+38f) {
                                l1.c = 3.402823E+38f;
                            }
                        }
                        if(Build.VERSION.SDK_INT >= 34) {
                            f5 = j.b(velocityTracker2, v);
                        }
                        else {
                            l l2 = (l)k.a.get(velocityTracker2);
                            f5 = l2 == null || v != 26 ? 0.0f : l2.c;
                        }
                        NestedScrollView nestedScrollView0 = (NestedScrollView)c0.b.j;
                        float f6 = f5 * -nestedScrollView0.getVerticalScrollFactorCompat();
                        float f7 = Math.signum(f6);
                        if(z || f7 != Math.signum(c0.d) && f7 != 0.0f) {
                            nestedScrollView0.l.abortAnimation();
                        }
                        if(Math.abs(f6) >= ((float)arr_v[0])) {
                            float f8 = Math.max(-arr_v[1], Math.min(f6, arr_v[1]));
                            if(f8 == 0.0f) {
                                f9 = 0.0f;
                            }
                            else {
                                nestedScrollView0.l.abortAnimation();
                                nestedScrollView0.i(((int)f8));
                                f9 = f8;
                            }
                            c0.d = f9;
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        int v = motionEvent0.getAction();
        boolean z = true;
        if(v == 2 && this.s) {
            return true;
        }
        if((v & 0xFF) == 0) {
            int v7 = (int)motionEvent0.getY();
            int v8 = (int)motionEvent0.getX();
            if(this.getChildCount() > 0) {
                int v9 = this.getScrollY();
                View view0 = this.getChildAt(0);
                if(v7 >= view0.getTop() - v9 && v7 < view0.getBottom() - v9 && v8 >= view0.getLeft() && v8 < view0.getRight()) {
                    this.o = v7;
                    this.z = motionEvent0.getPointerId(0);
                    VelocityTracker velocityTracker1 = this.t;
                    if(velocityTracker1 == null) {
                        this.t = VelocityTracker.obtain();
                    }
                    else {
                        velocityTracker1.clear();
                    }
                    this.t.addMovement(motionEvent0);
                    this.l.computeScrollOffset();
                    if(!this.v(motionEvent0) && this.l.isFinished()) {
                        z = false;
                    }
                    this.s = z;
                    this.u(2, 0);
                    return this.s;
                }
            }
            if(!this.v(motionEvent0) && this.l.isFinished()) {
                z = false;
            }
            this.s = z;
            VelocityTracker velocityTracker2 = this.t;
            if(velocityTracker2 != null) {
                velocityTracker2.recycle();
                this.t = null;
            }
        }
        else {
            switch(v & 0xFF) {
                case 1: {
                    goto label_8;
                }
                case 2: {
                    goto label_23;
                }
            }
            switch(v & 0xFF) {
                case 3: {
                label_8:
                    this.s = false;
                    this.z = -1;
                    VelocityTracker velocityTracker0 = this.t;
                    if(velocityTracker0 != null) {
                        velocityTracker0.recycle();
                        this.t = null;
                    }
                    int v1 = this.getScrollX();
                    int v2 = this.getScrollY();
                    int v3 = this.getScrollRange();
                    if(this.l.springBack(v1, v2, 0, 0, 0, v3)) {
                        this.postInvalidateOnAnimation();
                    }
                    this.w(0);
                    return this.s;
                }
                case 6: {
                    this.n(motionEvent0);
                    return this.s;
                }
                default: {
                    return this.s;
                }
            }
        label_23:
            int v4 = this.z;
            if(v4 != -1) {
                int v5 = motionEvent0.findPointerIndex(v4);
                if(v5 == -1) {
                    Log.e("NestedScrollView", "Invalid pointerId=" + v4 + " in onInterceptTouchEvent");
                    return this.s;
                }
                int v6 = (int)motionEvent0.getY(v5);
                if(Math.abs(v6 - this.o) > this.w && (2 & this.getNestedScrollAxes()) == 0) {
                    this.s = true;
                    this.o = v6;
                    if(this.t == null) {
                        this.t = VelocityTracker.obtain();
                    }
                    this.t.addMovement(motionEvent0);
                    this.C = 0;
                    ViewParent viewParent0 = this.getParent();
                    if(viewParent0 != null) {
                        viewParent0.requestDisallowInterceptTouchEvent(true);
                        return this.s;
                    }
                }
            }
        }
        return this.s;
    }

    @Override  // android.widget.FrameLayout
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v6;
        super.onLayout(z, v, v1, v2, v3);
        int v4 = 0;
        this.p = false;
        if(this.r != null && NestedScrollView.k(this.r, this)) {
            View view0 = this.r;
            view0.getDrawingRect(this.k);
            this.offsetDescendantRectToMyCoords(view0, this.k);
            int v5 = this.h(this.k);
            if(v5 != 0) {
                this.scrollBy(0, v5);
            }
        }
        this.r = null;
        if(!this.q) {
            if(this.E != null) {
                this.scrollTo(this.getScrollX(), this.E.a);
                this.E = null;
            }
            if(this.getChildCount() > 0) {
                View view1 = this.getChildAt(0);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view1.getLayoutParams();
                v6 = view1.getMeasuredHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin;
            }
            else {
                v6 = 0;
            }
            int v7 = v3 - v1 - this.getPaddingTop() - this.getPaddingBottom();
            int v8 = this.getScrollY();
            if(v7 < v6 && v8 >= 0) {
                v4 = v7 + v8 <= v6 ? v8 : v6 - v7;
            }
            if(v4 != v8) {
                this.scrollTo(this.getScrollX(), v4);
            }
        }
        this.scrollTo(this.getScrollX(), this.getScrollY());
        this.q = true;
    }

    @Override  // android.widget.FrameLayout
    public final void onMeasure(int v, int v1) {
        super.onMeasure(v, v1);
        if(this.u && View.MeasureSpec.getMode(v1) != 0 && this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            int v2 = view0.getMeasuredHeight();
            int v3 = this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom() - frameLayout$LayoutParams0.topMargin - frameLayout$LayoutParams0.bottomMargin;
            if(v2 < v3) {
                int v4 = this.getPaddingLeft();
                view0.measure(ViewGroup.getChildMeasureSpec(v, this.getPaddingRight() + v4 + frameLayout$LayoutParams0.leftMargin + frameLayout$LayoutParams0.rightMargin, frameLayout$LayoutParams0.width), View.MeasureSpec.makeMeasureSpec(v3, 0x40000000));
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final boolean onNestedFling(View view0, float f, float f1, boolean z) {
        if(!z) {
            this.dispatchNestedFling(0.0f, f1, true);
            this.i(((int)f1));
            return true;
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public final boolean onNestedPreFling(View view0, float f, float f1) {
        return this.G.b(f, f1);
    }

    @Override  // android.view.ViewGroup
    public final void onNestedPreScroll(View view0, int v, int v1, int[] arr_v) {
        this.G.c(v, v1, 0, arr_v, null);
    }

    @Override  // android.view.ViewGroup
    public final void onNestedScroll(View view0, int v, int v1, int v2, int v3) {
        this.m(v3, 0, null);
    }

    @Override  // android.view.ViewGroup
    public final void onNestedScrollAccepted(View view0, View view1, int v) {
        this.a(view0, view1, v, 0);
    }

    @Override  // android.view.View
    public final void onOverScrolled(int v, int v1, boolean z, boolean z1) {
        super.scrollTo(v, v1);
    }

    @Override  // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int v, Rect rect0) {
        switch(v) {
            case 1: {
                v = 33;
                break;
            }
            case 2: {
                v = 130;
            }
        }
        View view0 = rect0 == null ? FocusFinder.getInstance().findNextFocus(this, null, v) : FocusFinder.getInstance().findNextFocusFromRect(this, rect0, v);
        return view0 != null && this.l(view0, 0, this.getHeight()) ? view0.requestFocus(v, rect0) : false;
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof h)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        super.onRestoreInstanceState(((h)parcelable0).getSuperState());
        this.E = (h)parcelable0;
        this.requestLayout();
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new h(super.onSaveInstanceState());  // 初始化器: Landroid/view/View$BaseSavedState;-><init>(Landroid/os/Parcelable;)V
        parcelable0.a = this.getScrollY();
        return parcelable0;
    }

    @Override  // android.view.View
    public final void onScrollChanged(int v, int v1, int v2, int v3) {
        super.onScrollChanged(v, v1, v2, v3);
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        View view0 = this.findFocus();
        if(view0 != null && this != view0 && this.l(view0, 0, v3)) {
            view0.getDrawingRect(this.k);
            this.offsetDescendantRectToMyCoords(view0, this.k);
            int v4 = this.h(this.k);
            if(v4 != 0) {
                if(this.v) {
                    this.t(0, v4, false);
                    return;
                }
                this.scrollBy(0, v4);
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final boolean onStartNestedScroll(View view0, View view1, int v) {
        return this.f(view0, view1, v, 0);
    }

    @Override  // android.view.ViewGroup
    public final void onStopNestedScroll(View view0) {
        this.c(view0, 0);
    }

    @Override  // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        if(this.t == null) {
            this.t = VelocityTracker.obtain();
        }
        int v = motionEvent0.getActionMasked();
        if(v == 0) {
            this.C = 0;
        }
        MotionEvent motionEvent1 = MotionEvent.obtain(motionEvent0);
        float f = 0.0f;
        motionEvent1.offsetLocation(0.0f, ((float)this.C));
        if(v == 0) {
            if(this.getChildCount() == 0) {
                return false;
            }
            if(this.s) {
                ViewParent viewParent1 = this.getParent();
                if(viewParent1 != null) {
                    viewParent1.requestDisallowInterceptTouchEvent(true);
                }
            }
            if(!this.l.isFinished()) {
                this.l.abortAnimation();
                this.w(1);
            }
            int v15 = (int)motionEvent0.getY();
            int v16 = motionEvent0.getPointerId(0);
            this.o = v15;
            this.z = v16;
            this.u(2, 0);
        }
        else {
            EdgeEffect edgeEffect0 = this.n;
            EdgeEffect edgeEffect1 = this.m;
            switch(v) {
                case 1: {
                    VelocityTracker velocityTracker0 = this.t;
                    velocityTracker0.computeCurrentVelocity(1000, ((float)this.y));
                    int v1 = (int)velocityTracker0.getYVelocity(this.z);
                    if(Math.abs(v1) < this.x) {
                        int v2 = this.getScrollX();
                        int v3 = this.getScrollY();
                        int v4 = this.getScrollRange();
                        if(this.l.springBack(v2, v3, 0, 0, 0, v4)) {
                            this.postInvalidateOnAnimation();
                        }
                    }
                    else if(b.a.x(edgeEffect1) == 0.0f) {
                        if(b.a.x(edgeEffect0) == 0.0f) {
                            if(!this.G.b(0.0f, ((float)(-v1)))) {
                                this.dispatchNestedFling(0.0f, ((float)(-v1)), true);
                                this.i(-v1);
                            }
                        }
                        else if(this.s(edgeEffect0, -v1)) {
                            edgeEffect0.onAbsorb(-v1);
                        }
                        else {
                            this.i(-v1);
                        }
                    }
                    else if(this.s(edgeEffect1, v1)) {
                        edgeEffect1.onAbsorb(v1);
                    }
                    else {
                        this.i(-v1);
                    }
                    this.z = -1;
                    this.s = false;
                    VelocityTracker velocityTracker1 = this.t;
                    if(velocityTracker1 != null) {
                        velocityTracker1.recycle();
                        this.t = null;
                    }
                    this.w(0);
                    this.m.onRelease();
                    this.n.onRelease();
                    break;
                }
                case 2: {
                    int v5 = motionEvent0.findPointerIndex(this.z);
                    if(v5 == -1) {
                        Log.e("NestedScrollView", "Invalid pointerId=" + this.z + " in onTouchEvent");
                    }
                    else {
                        int v6 = (int)motionEvent0.getY(v5);
                        int v7 = this.o - v6;
                        float f1 = motionEvent0.getX(v5) / ((float)this.getWidth());
                        float f2 = ((float)v7) / ((float)this.getHeight());
                        if(b.a.x(edgeEffect1) != 0.0f) {
                            float f3 = b.a.W(edgeEffect1, -f2, f1);
                            if(b.a.x(edgeEffect1) == 0.0f) {
                                edgeEffect1.onRelease();
                            }
                            f = -f3;
                        }
                        else if(b.a.x(edgeEffect0) != 0.0f) {
                            float f4 = b.a.W(edgeEffect0, f2, 1.0f - f1);
                            if(b.a.x(edgeEffect0) == 0.0f) {
                                edgeEffect0.onRelease();
                            }
                            f = f4;
                        }
                        int v8 = Math.round(f * ((float)this.getHeight()));
                        if(v8 != 0) {
                            this.invalidate();
                        }
                        int v9 = v7 - v8;
                        if(!this.s && Math.abs(v9) > this.w) {
                            ViewParent viewParent0 = this.getParent();
                            if(viewParent0 != null) {
                                viewParent0.requestDisallowInterceptTouchEvent(true);
                            }
                            this.s = true;
                            v9 = v9 <= 0 ? v9 + this.w : v9 - this.w;
                        }
                        if(this.s) {
                            int v10 = this.r(v9, ((int)motionEvent0.getX(v5)), 0, false);
                            this.o = v6 - v10;
                            this.C += v10;
                        }
                    }
                    break;
                }
                case 3: {
                    if(this.s && this.getChildCount() > 0) {
                        int v11 = this.getScrollX();
                        int v12 = this.getScrollY();
                        int v13 = this.getScrollRange();
                        if(this.l.springBack(v11, v12, 0, 0, 0, v13)) {
                            this.postInvalidateOnAnimation();
                        }
                    }
                    this.z = -1;
                    this.s = false;
                    VelocityTracker velocityTracker2 = this.t;
                    if(velocityTracker2 != null) {
                        velocityTracker2.recycle();
                        this.t = null;
                    }
                    this.w(0);
                    this.m.onRelease();
                    this.n.onRelease();
                    break;
                }
                case 5: {
                    int v14 = motionEvent0.getActionIndex();
                    this.o = (int)motionEvent0.getY(v14);
                    this.z = motionEvent0.getPointerId(v14);
                    break;
                }
                case 6: {
                    this.n(motionEvent0);
                    this.o = (int)motionEvent0.getY(motionEvent0.findPointerIndex(this.z));
                }
            }
        }
        VelocityTracker velocityTracker3 = this.t;
        if(velocityTracker3 != null) {
            velocityTracker3.addMovement(motionEvent1);
        }
        motionEvent1.recycle();
        return true;
    }

    public final void p(int v) {
        int v1 = this.getHeight();
        Rect rect0 = this.k;
        if(v == 130) {
            rect0.top = this.getScrollY() + v1;
            int v2 = this.getChildCount();
            if(v2 > 0) {
                View view0 = this.getChildAt(v2 - 1);
                FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
                int v3 = view0.getBottom() + frameLayout$LayoutParams0.bottomMargin;
                int v4 = this.getPaddingBottom() + v3;
                if(rect0.top + v1 > v4) {
                    rect0.top = v4 - v1;
                }
            }
        }
        else {
            int v5 = this.getScrollY() - v1;
            rect0.top = v5;
            if(v5 < 0) {
                rect0.top = 0;
            }
        }
        int v6 = v1 + rect0.top;
        rect0.bottom = v6;
        this.q(v, rect0.top, v6);
    }

    public final boolean q(int v, int v1, int v2) {
        boolean z1;
        int v3 = this.getHeight();
        int v4 = this.getScrollY();
        int v5 = v3 + v4;
        ArrayList arrayList0 = this.getFocusables(2);
        int v6 = arrayList0.size();
        View view0 = null;
        int v8 = 0;
        for(int v7 = 0; v7 < v6; ++v7) {
            View view1 = (View)arrayList0.get(v7);
            int v9 = view1.getTop();
            int v10 = view1.getBottom();
            if(v1 < v10 && v9 < v2) {
                int v11 = v1 >= v9 || v10 >= v2 ? 0 : 1;
                if(view0 == null) {
                    view0 = view1;
                    v8 = v11;
                }
                else {
                    boolean z = v == 33 && v9 < view0.getTop() || v != 33 && v10 > view0.getBottom();
                    if(v8 == 0) {
                        if(v11 != 0) {
                            view0 = view1;
                            v8 = 1;
                        }
                        else if(z) {
                            view0 = view1;
                        }
                    }
                    else if(v11 != 0 && z) {
                        view0 = view1;
                    }
                }
            }
        }
        if(view0 == null) {
            view0 = this;
        }
        if(v1 < v4 || v2 > v5) {
            this.r((v == 33 ? v2 - v5 : v1 - v4), 0, 1, true);
            z1 = true;
        }
        else {
            z1 = false;
        }
        if(view0 != this.findFocus()) {
            view0.requestFocus(v);
        }
        return z1;
    }

    public final int r(int v, int v1, int v2, boolean z) {
        int v13;
        int v4;
        int v3;
        if(v2 == 1) {
            this.u(2, 1);
        }
        boolean z1 = this.G.c(0, v, v2, this.B, this.A);
        int[] arr_v = this.B;
        int[] arr_v1 = this.A;
        if(z1) {
            v3 = v - arr_v[1];
            v4 = arr_v1[1];
        }
        else {
            v3 = v;
            v4 = 0;
        }
        int v5 = this.getScrollY();
        int v6 = this.getScrollRange();
        int v7 = this.getOverScrollMode();
        boolean z2 = (v7 == 0 || v7 == 1 && this.getScrollRange() > 0) && !z;
        int v8 = !this.o(v3, 0, v5, v6) || this.G.f(v2) ? 0 : 1;
        int v9 = this.getScrollY();
        arr_v[1] = 0;
        this.G.d(0, v9 - v5, 0, v3 - (v9 - v5), this.A, v2, arr_v);
        int v10 = v4 + arr_v1[1];
        int v11 = v3 - arr_v[1];
        int v12 = v5 + v11;
        EdgeEffect edgeEffect0 = this.n;
        EdgeEffect edgeEffect1 = this.m;
        if(v12 >= 0) {
            if(v12 > v6 && z2) {
                b.a.W(edgeEffect0, ((float)v11) / ((float)this.getHeight()), 1.0f - ((float)v1) / ((float)this.getWidth()));
                if(!edgeEffect1.isFinished()) {
                    edgeEffect1.onRelease();
                }
            }
        }
        else if(z2) {
            b.a.W(edgeEffect1, ((float)(-v11)) / ((float)this.getHeight()), ((float)v1) / ((float)this.getWidth()));
            if(!edgeEffect0.isFinished()) {
                edgeEffect0.onRelease();
            }
        }
        if(!edgeEffect1.isFinished() || !edgeEffect0.isFinished()) {
            this.postInvalidateOnAnimation();
            v13 = 0;
        }
        else {
            v13 = v8;
        }
        if(v13 != 0 && v2 == 0) {
            VelocityTracker velocityTracker0 = this.t;
            if(velocityTracker0 != null) {
                velocityTracker0.clear();
            }
        }
        if(v2 == 1) {
            this.w(1);
            edgeEffect1.onRelease();
            edgeEffect0.onRelease();
        }
        return v10;
    }

    @Override  // android.view.ViewGroup
    public final void requestChildFocus(View view0, View view1) {
        if(this.p) {
            this.r = view1;
        }
        else {
            view1.getDrawingRect(this.k);
            this.offsetDescendantRectToMyCoords(view1, this.k);
            int v = this.h(this.k);
            if(v != 0) {
                this.scrollBy(0, v);
            }
        }
        super.requestChildFocus(view0, view1);
    }

    @Override  // android.view.ViewGroup
    public final boolean requestChildRectangleOnScreen(View view0, Rect rect0, boolean z) {
        rect0.offset(view0.getLeft() - view0.getScrollX(), view0.getTop() - view0.getScrollY());
        int v = this.h(rect0);
        if(v != 0) {
            if(z) {
                this.scrollBy(0, v);
                return true;
            }
            this.t(0, v, false);
        }
        return v != 0;
    }

    @Override  // android.view.ViewGroup
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if(z) {
            VelocityTracker velocityTracker0 = this.t;
            if(velocityTracker0 != null) {
                velocityTracker0.recycle();
                this.t = null;
            }
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override  // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.p = true;
        super.requestLayout();
    }

    public final boolean s(EdgeEffect edgeEffect0, int v) {
        if(v > 0) {
            return true;
        }
        float f = b.a.x(edgeEffect0) * ((float)this.getHeight());
        return ((float)(Math.exp(((double)NestedScrollView.J) / (((double)NestedScrollView.J) - 1.0) * Math.log(((float)Math.abs(-v)) * 0.35f / (this.i * 0.015f))) * ((double)(this.i * 0.015f)))) < f;
    }

    @Override  // android.view.View
    public final void scrollTo(int v, int v1) {
        if(this.getChildCount() > 0) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            int v2 = this.getWidth() - this.getPaddingLeft() - this.getPaddingRight();
            int v3 = view0.getWidth() + frameLayout$LayoutParams0.leftMargin + frameLayout$LayoutParams0.rightMargin;
            int v4 = this.getHeight() - this.getPaddingTop() - this.getPaddingBottom();
            int v5 = view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin;
            if(v2 >= v3 || v < 0) {
                v = 0;
            }
            else if(v2 + v > v3) {
                v = v3 - v2;
            }
            if(v4 >= v5 || v1 < 0) {
                v1 = 0;
            }
            else if(v4 + v1 > v5) {
                v1 = v5 - v4;
            }
            if(v != this.getScrollX() || v1 != this.getScrollY()) {
                super.scrollTo(v, v1);
            }
        }
    }

    public void setFillViewport(boolean z) {
        if(z != this.u) {
            this.u = z;
            this.requestLayout();
        }
    }

    @Override  // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        e e0 = this.G;
        if(e0.d) {
            r.i(e0.c);
        }
        e0.d = z;
    }

    public void setOnScrollChangeListener(f f0) {
    }

    public void setSmoothScrollingEnabled(boolean z) {
        this.v = z;
    }

    @Override  // android.widget.FrameLayout
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override  // android.view.View
    public final boolean startNestedScroll(int v) {
        return this.G.g(v, 0);
    }

    @Override  // android.view.View
    public final void stopNestedScroll() {
        this.w(0);
    }

    public final void t(int v, int v1, boolean z) {
        if(this.getChildCount() == 0) {
            return;
        }
        if(AnimationUtils.currentAnimationTimeMillis() - this.j > 0xFAL) {
            View view0 = this.getChildAt(0);
            FrameLayout.LayoutParams frameLayout$LayoutParams0 = (FrameLayout.LayoutParams)view0.getLayoutParams();
            int v2 = view0.getHeight() + frameLayout$LayoutParams0.topMargin + frameLayout$LayoutParams0.bottomMargin;
            int v3 = this.getHeight();
            int v4 = this.getPaddingTop();
            int v5 = this.getPaddingBottom();
            int v6 = this.getScrollY();
            int v7 = this.getScrollX();
            this.l.startScroll(v7, v6, 0, Math.max(0, Math.min(v1 + v6, Math.max(0, v2 - (v3 - v4 - v5)))) - v6, 0xFA);
            if(z) {
                this.u(2, 1);
            }
            else {
                this.w(1);
            }
            this.D = this.getScrollY();
            this.postInvalidateOnAnimation();
        }
        else {
            if(!this.l.isFinished()) {
                this.l.abortAnimation();
                this.w(1);
            }
            this.scrollBy(v, v1);
        }
        this.j = AnimationUtils.currentAnimationTimeMillis();
    }

    public final void u(int v, int v1) {
        this.G.g(2, v1);
    }

    public final boolean v(MotionEvent motionEvent0) {
        boolean z;
        EdgeEffect edgeEffect0 = this.m;
        if(b.a.x(edgeEffect0) == 0.0f) {
            z = false;
        }
        else {
            b.a.W(edgeEffect0, 0.0f, motionEvent0.getX() / ((float)this.getWidth()));
            z = true;
        }
        EdgeEffect edgeEffect1 = this.n;
        if(b.a.x(edgeEffect1) != 0.0f) {
            b.a.W(edgeEffect1, 0.0f, 1.0f - motionEvent0.getX() / ((float)this.getWidth()));
            return true;
        }
        return z;
    }

    public final void w(int v) {
        this.G.h(v);
    }
}

