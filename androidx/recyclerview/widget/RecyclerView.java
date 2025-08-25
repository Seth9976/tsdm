package androidx.recyclerview.widget;

import B2.a;
import D.b;
import D.l;
import G.e;
import G.y;
import I1.u;
import Z.A;
import Z.B;
import Z.C;
import Z.D;
import Z.E;
import Z.F;
import Z.G;
import Z.I;
import Z.P;
import Z.c;
import Z.g;
import Z.h;
import Z.j;
import Z.n;
import Z.p;
import Z.q;
import Z.r;
import Z.s;
import Z.t;
import Z.v;
import Z.w;
import Z.x;
import Z.z;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build.VERSION;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View.MeasureSpec;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import z1.i;

public class RecyclerView extends ViewGroup {
    public int A;
    public final AccessibilityManager B;
    public boolean C;
    public boolean D;
    public int E;
    public final int F;
    public s G;
    public EdgeEffect H;
    public EdgeEffect I;
    public EdgeEffect J;
    public EdgeEffect K;
    public t L;
    public int M;
    public int N;
    public VelocityTracker O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public final int U;
    public final int V;
    public final float W;
    public final float a0;
    public boolean b0;
    public final G c0;
    public j d0;
    public final h e0;
    public final E f0;
    public ArrayList g0;
    public final n h0;
    public final B i;
    public I i0;
    public D j;
    public e j0;
    public final u k;
    public final int[] k0;
    public final u l;
    public final int[] l0;
    public final n m;
    public final int[] m0;
    public boolean n;
    public final ArrayList n0;
    public final Rect o;
    public final b o0;
    public final Rect p;
    public static final int[] p0;
    public v q;
    public static final int[] q0;
    public final ArrayList r;
    public static final boolean r0;
    public final ArrayList s;
    public static final Class[] s0;
    public g t;
    public static final p t0;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public boolean y;
    public boolean z;

    static {
        RecyclerView.p0 = new int[]{0x1010436};
        RecyclerView.q0 = new int[]{0x10100EB};
        RecyclerView.r0 = true;
        RecyclerView.s0 = new Class[]{Context.class, AttributeSet.class, Integer.TYPE, Integer.TYPE};
        RecyclerView.t0 = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public RecyclerView(Context context0, AttributeSet attributeSet0) {
        Constructor constructor0;
        TypedArray typedArray2;
        boolean z = true;
        super(context0, attributeSet0, 0);
        this.i = new B(this);
        this.m = new n();
        this.o = new Rect();
        this.p = new Rect();
        new RectF();
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.x = 0;
        this.C = false;
        this.D = false;
        this.E = 0;
        this.F = 0;
        this.G = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
        c c0 = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        Object[] arr_object = null;
        c0.a = null;
        c0.b = new ArrayList();
        c0.c = 0xFAL;
        c0.d = 0xFAL;
        c0.e = new ArrayList();
        c0.f = new ArrayList();
        c0.g = new ArrayList();
        c0.h = new ArrayList();
        c0.i = new ArrayList();
        c0.j = new ArrayList();
        c0.k = new ArrayList();
        c0.l = new ArrayList();
        c0.m = new ArrayList();
        c0.n = new ArrayList();
        c0.o = new ArrayList();
        this.L = c0;
        this.M = 0;
        this.N = -1;
        this.W = 1.401298E-45f;
        this.a0 = 1.401298E-45f;
        this.b0 = true;
        this.c0 = new G(this);
        this.e0 = RecyclerView.r0 ? new h() : null;  // 初始化器: Ljava/lang/Object;-><init>()V
        E e0 = new E();  // 初始化器: Ljava/lang/Object;-><init>()V
        e0.a = 0;
        e0.b = false;
        e0.c = false;
        e0.d = false;
        e0.e = false;
        this.f0 = e0;
        n n0 = new n(2);
        this.h0 = n0;
        this.k0 = new int[2];
        this.l0 = new int[2];
        this.m0 = new int[2];
        this.n0 = new ArrayList();
        this.o0 = new b(this, 3);
        if(attributeSet0 == null) {
            this.n = true;
        }
        else {
            TypedArray typedArray0 = context0.obtainStyledAttributes(attributeSet0, RecyclerView.q0, 0, 0);
            this.n = typedArray0.getBoolean(0, true);
            typedArray0.recycle();
        }
        this.setScrollContainer(true);
        this.setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(context0);
        this.T = viewConfiguration0.getScaledTouchSlop();
        int v = Build.VERSION.SDK_INT;
        this.W = v < 26 ? y.a(viewConfiguration0, context0) : A.b.d(viewConfiguration0);
        this.a0 = v < 26 ? y.a(viewConfiguration0, context0) : A.b.e(viewConfiguration0);
        this.U = viewConfiguration0.getScaledMinimumFlingVelocity();
        this.V = viewConfiguration0.getScaledMaximumFlingVelocity();
        this.setWillNotDraw(this.getOverScrollMode() == 2);
        this.L.a = n0;
        this.k = new u(new n(this, 1));
        this.l = new u(new a(this, 24));
        if((v < 26 ? 0 : G.t.a(this)) == 0 && v >= 26) {
            G.t.b(this, 8);
        }
        if(this.getImportantForAccessibility() == 0) {
            this.setImportantForAccessibility(1);
        }
        this.B = (AccessibilityManager)this.getContext().getSystemService("accessibility");
        this.setAccessibilityDelegateCompat(new I(this));
        if(attributeSet0 == null) {
            this.setDescendantFocusability(0x40000);
        }
        else {
            TypedArray typedArray1 = context0.obtainStyledAttributes(attributeSet0, Y.a.a, 0, 0);
            String s = typedArray1.getString(7);
            if(typedArray1.getInt(1, -1) == -1) {
                this.setDescendantFocusability(0x40000);
            }
            if(typedArray1.getBoolean(2, false)) {
                StateListDrawable stateListDrawable0 = (StateListDrawable)typedArray1.getDrawable(5);
                Drawable drawable0 = typedArray1.getDrawable(6);
                StateListDrawable stateListDrawable1 = (StateListDrawable)typedArray1.getDrawable(3);
                Drawable drawable1 = typedArray1.getDrawable(4);
                if(stateListDrawable0 == null || drawable0 == null || stateListDrawable1 == null || drawable1 == null) {
                    throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + this.h());
                }
                Resources resources0 = this.getContext().getResources();
                typedArray2 = typedArray1;
                new g(this, stateListDrawable0, drawable0, stateListDrawable1, drawable1, resources0.getDimensionPixelSize(0x7F06005C), resources0.getDimensionPixelSize(0x7F06005E), resources0.getDimensionPixelOffset(0x7F06005D));  // dimen:fastscroll_default_thickness
            }
            else {
                typedArray2 = typedArray1;
            }
            typedArray2.recycle();
            if(s != null) {
                String s1 = s.trim();
                if(!s1.isEmpty()) {
                    if(s1.charAt(0) == 46) {
                        s1 = "kzs.th000.tsdm_client" + s1;
                    }
                    else if(!s1.contains(".")) {
                        s1 = RecyclerView.class.getPackage().getName() + '.' + s1;
                    }
                    try {
                        Class class0 = (this.isInEditMode() ? this.getClass().getClassLoader() : context0.getClassLoader()).loadClass(s1).asSubclass(v.class);
                        try {
                            constructor0 = class0.getConstructor(RecyclerView.s0);
                            arr_object = new Object[]{context0, attributeSet0, 0, 0};
                        }
                        catch(NoSuchMethodException noSuchMethodException0) {
                            try {
                                constructor0 = class0.getConstructor();
                            }
                            catch(NoSuchMethodException noSuchMethodException1) {
                                noSuchMethodException1.initCause(noSuchMethodException0);
                                throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Error creating LayoutManager " + s1, noSuchMethodException1);
                            }
                        }
                        constructor0.setAccessible(true);
                        this.setLayoutManager(((v)constructor0.newInstance(arr_object)));
                        goto label_132;
                    }
                    catch(ClassNotFoundException classNotFoundException0) {
                    }
                    catch(InvocationTargetException invocationTargetException0) {
                        throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s1, invocationTargetException0);
                    }
                    catch(InstantiationException instantiationException0) {
                        throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Could not instantiate the LayoutManager: " + s1, instantiationException0);
                    }
                    catch(IllegalAccessException illegalAccessException0) {
                        throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Cannot access non-public constructor " + s1, illegalAccessException0);
                    }
                    catch(ClassCastException classCastException0) {
                        throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Class is not a LayoutManager " + s1, classCastException0);
                    }
                    throw new IllegalStateException(attributeSet0.getPositionDescription() + ": Unable to find LayoutManager " + s1, classNotFoundException0);
                }
            }
        label_132:
            TypedArray typedArray3 = context0.obtainStyledAttributes(attributeSet0, RecyclerView.p0, 0, 0);
            z = typedArray3.getBoolean(0, true);
            typedArray3.recycle();
        }
        this.setNestedScrollingEnabled(z);
    }

    @Override  // android.view.ViewGroup
    public final void addFocusables(ArrayList arrayList0, int v, int v1) {
        v v2 = this.q;
        if(v2 != null) {
            v2.getClass();
        }
        super.addFocusables(arrayList0, v, v1);
    }

    public final void b(String s) {
        if(this.E > 0) {
            throw s == null ? new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + this.h()) : new IllegalStateException(s);
        }
        if(this.F > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + this.h()));
        }
    }

    public final void c(int v, int v1) {
        boolean z;
        if(this.H == null || this.H.isFinished() || v <= 0) {
            z = false;
        }
        else {
            this.H.onRelease();
            z = this.H.isFinished();
        }
        if(this.J != null && !this.J.isFinished() && v < 0) {
            this.J.onRelease();
            z |= this.J.isFinished();
        }
        if(this.I != null && !this.I.isFinished() && v1 > 0) {
            this.I.onRelease();
            z |= this.I.isFinished();
        }
        if(this.K != null && !this.K.isFinished() && v1 < 0) {
            this.K.onRelease();
            z |= this.K.isFinished();
        }
        if(z) {
            this.postInvalidateOnAnimation();
        }
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof w && this.q.d(((w)viewGroup$LayoutParams0));
    }

    @Override  // android.view.View
    public final int computeHorizontalScrollExtent() {
        return this.q == null || !this.q.b() ? 0 : this.q.f(this.f0);
    }

    @Override  // android.view.View
    public final int computeHorizontalScrollOffset() {
        if(this.q != null && this.q.b()) {
            this.q.g(this.f0);
        }
        return 0;
    }

    @Override  // android.view.View
    public final int computeHorizontalScrollRange() {
        return this.q == null || !this.q.b() ? 0 : this.q.h(this.f0);
    }

    @Override  // android.view.View
    public final int computeVerticalScrollExtent() {
        return this.q == null || !this.q.c() ? 0 : this.q.i(this.f0);
    }

    @Override  // android.view.View
    public final int computeVerticalScrollOffset() {
        if(this.q != null && this.q.c()) {
            this.q.j(this.f0);
        }
        return 0;
    }

    @Override  // android.view.View
    public final int computeVerticalScrollRange() {
        return this.q == null || !this.q.c() ? 0 : this.q.k(this.f0);
    }

    public final void d() {
        u u0 = this.k;
        if(this.w && !this.C) {
            if(((ArrayList)u0.k).size() > 0) {
                u0.getClass();
                if(((ArrayList)u0.k).size() > 0) {
                    Trace.beginSection("RV FullInvalidate");
                    Log.e("RecyclerView", "No adapter attached; skipping layout");
                    Trace.endSection();
                }
            }
            return;
        }
        Trace.beginSection("RV FullInvalidate");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
    }

    @Override  // android.view.View
    public final boolean dispatchNestedFling(float f, float f1, boolean z) {
        return this.getScrollingChildHelper().a(f, f1, z);
    }

    @Override  // android.view.View
    public final boolean dispatchNestedPreFling(float f, float f1) {
        return this.getScrollingChildHelper().b(f, f1);
    }

    @Override  // android.view.View
    public final boolean dispatchNestedPreScroll(int v, int v1, int[] arr_v, int[] arr_v1) {
        return this.getScrollingChildHelper().c(v, v1, 0, arr_v, arr_v1);
    }

    @Override  // android.view.View
    public final boolean dispatchNestedScroll(int v, int v1, int v2, int v3, int[] arr_v) {
        return this.getScrollingChildHelper().d(v, v1, v2, v3, arr_v, 0, null);
    }

    @Override  // android.view.ViewGroup
    public final void dispatchRestoreInstanceState(SparseArray sparseArray0) {
        this.dispatchThawSelfOnly(sparseArray0);
    }

    @Override  // android.view.ViewGroup
    public final void dispatchSaveInstanceState(SparseArray sparseArray0) {
        this.dispatchFreezeSelfOnly(sparseArray0);
    }

    @Override  // android.view.View
    public final void draw(Canvas canvas0) {
        int v9;
        int v = 1;
        super.draw(canvas0);
        ArrayList arrayList0 = this.r;
        int v1 = arrayList0.size();
        int v2 = 0;
        for(int v3 = 0; v3 < v1; ++v3) {
            g g0 = (g)arrayList0.get(v3);
            if(g0.l != g0.n.getWidth() || g0.m != g0.n.getHeight()) {
                g0.l = g0.n.getWidth();
                g0.m = g0.n.getHeight();
                g0.e(0);
            }
            else if(g0.v != 0) {
                if(g0.o) {
                    int v4 = g0.d;
                    int v5 = g0.l - v4;
                    StateListDrawable stateListDrawable0 = g0.b;
                    stateListDrawable0.setBounds(0, 0, v4, 0);
                    Drawable drawable0 = g0.c;
                    drawable0.setBounds(0, 0, g0.e, g0.m);
                    if(g0.n.getLayoutDirection() == 1) {
                        drawable0.draw(canvas0);
                        canvas0.translate(((float)v4), 0.0f);
                        canvas0.scale(-1.0f, 1.0f);
                        stateListDrawable0.draw(canvas0);
                        canvas0.scale(1.0f, 1.0f);
                        canvas0.translate(((float)(-v4)), 0.0f);
                    }
                    else {
                        canvas0.translate(((float)v5), 0.0f);
                        drawable0.draw(canvas0);
                        canvas0.translate(0.0f, 0.0f);
                        stateListDrawable0.draw(canvas0);
                        canvas0.translate(((float)(-v5)), 0.0f);
                    }
                }
                if(g0.p) {
                    int v6 = g0.m - g0.h;
                    g0.f.setBounds(0, 0, 0, g0.h);
                    g0.g.setBounds(0, 0, g0.l, g0.i);
                    canvas0.translate(0.0f, ((float)v6));
                    g0.g.draw(canvas0);
                    canvas0.translate(0.0f, 0.0f);
                    g0.f.draw(canvas0);
                    canvas0.translate(0.0f, ((float)(-v6)));
                }
            }
        }
        if(this.H == null || this.H.isFinished()) {
            v9 = 0;
        }
        else {
            int v7 = canvas0.save();
            int v8 = this.n ? this.getPaddingBottom() : 0;
            canvas0.rotate(270.0f);
            canvas0.translate(((float)(v8 - this.getHeight())), 0.0f);
            v9 = this.H == null || !this.H.draw(canvas0) ? 0 : 1;
            canvas0.restoreToCount(v7);
        }
        if(this.I != null && !this.I.isFinished()) {
            int v10 = canvas0.save();
            if(this.n) {
                canvas0.translate(((float)this.getPaddingLeft()), ((float)this.getPaddingTop()));
            }
            v9 |= (this.I == null || !this.I.draw(canvas0) ? 0 : 1);
            canvas0.restoreToCount(v10);
        }
        if(this.J != null && !this.J.isFinished()) {
            int v11 = canvas0.save();
            int v12 = this.getWidth();
            int v13 = this.n ? this.getPaddingTop() : 0;
            canvas0.rotate(90.0f);
            canvas0.translate(((float)(-v13)), ((float)(-v12)));
            v9 |= (this.J == null || !this.J.draw(canvas0) ? 0 : 1);
            canvas0.restoreToCount(v11);
        }
        if(this.K != null && !this.K.isFinished()) {
            int v14 = canvas0.save();
            canvas0.rotate(180.0f);
            if(this.n) {
                int v15 = this.getWidth();
                int v16 = this.getPaddingRight();
                int v17 = this.getHeight();
                canvas0.translate(((float)(v16 - v15)), ((float)(this.getPaddingBottom() - v17)));
            }
            else {
                canvas0.translate(((float)(-this.getWidth())), ((float)(-this.getHeight())));
            }
            if(this.K != null && this.K.draw(canvas0)) {
                v2 = 1;
            }
            v9 |= v2;
            canvas0.restoreToCount(v14);
        }
        if(v9 != 0 || this.L == null || arrayList0.size() <= 0 || !this.L.b()) {
            v = v9;
        }
        if(v != 0) {
            this.postInvalidateOnAnimation();
        }
    }

    @Override  // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas0, View view0, long v) {
        return super.drawChild(canvas0, view0, v);
    }

    public final void e(int v, int v1) {
        int v2 = this.getPaddingLeft();
        int v3 = v.e(v, this.getPaddingRight() + v2, this.getMinimumWidth());
        int v4 = this.getPaddingTop();
        this.setMeasuredDimension(v3, v.e(v1, this.getPaddingBottom() + v4, this.getMinimumHeight()));
    }

    public final boolean f(int v, int v1, int v2, int[] arr_v, int[] arr_v1) {
        return this.getScrollingChildHelper().c(v, v1, v2, arr_v, arr_v1);
    }

    @Override  // android.view.ViewGroup
    public final View focusSearch(View view0, int v) {
        int v9;
        this.q.getClass();
        View view1 = FocusFinder.getInstance().findNextFocus(this, view0, v);
        if(view1 != null && !view1.hasFocusable()) {
            if(this.getFocusedChild() == null) {
                return super.focusSearch(view0, v);
            }
            this.o(view1, null);
            return view0;
        }
        if(view1 != null && view1 != this && this.i(view1) != null) {
            if(view0 != null && this.i(view0) != null) {
                int v1 = view0.getWidth();
                int v2 = view0.getHeight();
                Rect rect0 = this.o;
                int v3 = 0;
                rect0.set(0, 0, v1, v2);
                int v4 = view1.getWidth();
                int v5 = view1.getHeight();
                Rect rect1 = this.p;
                rect1.set(0, 0, v4, v5);
                this.offsetDescendantRectToMyCoords(view0, rect0);
                this.offsetDescendantRectToMyCoords(view1, rect1);
                int v6 = this.q.b.getLayoutDirection() == 1 ? -1 : 1;
                int v7 = rect0.left;
                int v8 = rect1.left;
                if(v7 >= v8 && rect0.right > v8 || rect0.right >= rect1.right) {
                    v9 = rect0.right <= rect1.right && v7 < rect1.right || v7 <= v8 ? 0 : -1;
                }
                else {
                    v9 = 1;
                }
                int v10 = rect0.top;
                int v11 = rect1.top;
                if((v10 < v11 || rect0.bottom <= v11) && rect0.bottom < rect1.bottom) {
                    v3 = 1;
                }
                else if((rect0.bottom > rect1.bottom || v10 >= rect1.bottom) && v10 > v11) {
                    v3 = -1;
                }
                switch(v) {
                    case 1: {
                        return v3 >= 0 && (v3 != 0 || v9 * v6 > 0) ? super.focusSearch(view0, 1) : view1;
                    }
                    case 2: {
                        return v3 <= 0 && (v3 != 0 || v9 * v6 < 0) ? super.focusSearch(view0, 2) : view1;
                    }
                    case 17: {
                        return v9 >= 0 ? super.focusSearch(view0, 17) : view1;
                    }
                    case 33: {
                        return v3 >= 0 ? super.focusSearch(view0, 33) : view1;
                    }
                    case 66: {
                        return v9 <= 0 ? super.focusSearch(view0, 66) : view1;
                    }
                    case 130: {
                        return v3 <= 0 ? super.focusSearch(view0, 130) : view1;
                    }
                    default: {
                        throw new IllegalArgumentException("Invalid direction: " + v + this.h());
                    }
                }
            }
            return view1;
        }
        return super.focusSearch(view0, v);
    }

    public final boolean g(int[] arr_v, int v) {
        return this.getScrollingChildHelper().d(0, 0, 0, 0, arr_v, v, null);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        v v0 = this.q;
        if(v0 == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + this.h());
        }
        return v0.l();
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet0) {
        v v0 = this.q;
        if(v0 == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + this.h());
        }
        return v0.m(this.getContext(), attributeSet0);
    }

    @Override  // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        v v0 = this.q;
        if(v0 == null) {
            throw new IllegalStateException("RecyclerView has no LayoutManager" + this.h());
        }
        return v0.n(viewGroup$LayoutParams0);
    }

    public q getAdapter() [...] // Inlined contents

    @Override  // android.view.View
    public int getBaseline() {
        v v0 = this.q;
        if(v0 != null) {
            v0.getClass();
            return -1;
        }
        return super.getBaseline();
    }

    @Override  // android.view.ViewGroup
    public final int getChildDrawingOrder(int v, int v1) {
        return super.getChildDrawingOrder(v, v1);
    }

    @Override  // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.n;
    }

    public I getCompatAccessibilityDelegate() {
        return this.i0;
    }

    public s getEdgeEffectFactory() {
        return this.G;
    }

    public t getItemAnimator() {
        return this.L;
    }

    public int getItemDecorationCount() {
        return this.r.size();
    }

    public v getLayoutManager() {
        return this.q;
    }

    public int getMaxFlingVelocity() {
        return this.V;
    }

    public int getMinFlingVelocity() {
        return this.U;
    }

    // 去混淆评级： 低(20)
    public long getNanoTime() [...] // 潜在的解密器

    public x getOnFlingListener() {
        return null;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.b0;
    }

    public A getRecycledViewPool() {
        B b0 = this.i;
        if(b0.e == null) {
            A a0 = new A();  // 初始化器: Ljava/lang/Object;-><init>()V
            a0.a = new SparseArray();
            a0.b = 0;
            b0.e = a0;
        }
        return b0.e;
    }

    public int getScrollState() {
        return this.M;
    }

    private e getScrollingChildHelper() {
        if(this.j0 == null) {
            this.j0 = new e(this);
        }
        return this.j0;
    }

    public final String h() {
        return " " + super.toString() + ", adapter:null, layout:" + this.q + ", context:" + this.getContext();
    }

    @Override  // android.view.View
    public final boolean hasNestedScrollingParent() {
        return this.getScrollingChildHelper().f(0);
    }

    public final View i(View view0) {
        ViewParent viewParent0;
        for(viewParent0 = view0.getParent(); viewParent0 != null && viewParent0 != this && viewParent0 instanceof View; viewParent0 = view0.getParent()) {
            view0 = (View)viewParent0;
        }
        return viewParent0 == this ? view0 : null;
    }

    @Override  // android.view.View
    public final boolean isAttachedToWindow() {
        return this.u;
    }

    @Override  // android.view.View
    public final boolean isNestedScrollingEnabled() {
        return this.getScrollingChildHelper().d;
    }

    public static void j(View view0) {
        if(view0 == null) {
            return;
        }
        ((w)view0.getLayoutParams()).getClass();
    }

    public final boolean k() {
        return this.getScrollingChildHelper().f(1);
    }

    // 去混淆评级： 低(20)
    public final boolean l() {
        return !this.w || this.C || ((ArrayList)this.k.k).size() > 0;
    }

    public final void m() {
        int v = this.l.D();
        for(int v1 = 0; v1 < v; ++v1) {
            ((w)this.l.C(v1).getLayoutParams()).b = true;
        }
        ArrayList arrayList0 = this.i.b;
        if(arrayList0.size() <= 0) {
            return;
        }
        arrayList0.get(0).getClass();
        throw new ClassCastException();
    }

    public final void n(MotionEvent motionEvent0) {
        int v = motionEvent0.getActionIndex();
        if(motionEvent0.getPointerId(v) == this.N) {
            int v1 = v == 0 ? 1 : 0;
            this.N = motionEvent0.getPointerId(v1);
            float f = motionEvent0.getX(v1);
            this.R = (int)(f + 0.5f);
            this.P = (int)(f + 0.5f);
            float f1 = motionEvent0.getY(v1);
            this.S = (int)(f1 + 0.5f);
            this.Q = (int)(f1 + 0.5f);
        }
    }

    public final void o(View view0, View view1) {
        View view2 = view1 == null ? view0 : view1;
        int v = view2.getWidth();
        int v1 = view2.getHeight();
        Rect rect0 = this.o;
        rect0.set(0, 0, v, v1);
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view2.getLayoutParams();
        if(viewGroup$LayoutParams0 instanceof w && !((w)viewGroup$LayoutParams0).b) {
            rect0.left -= ((w)viewGroup$LayoutParams0).a.left;
            rect0.right += ((w)viewGroup$LayoutParams0).a.right;
            rect0.top -= ((w)viewGroup$LayoutParams0).a.top;
            rect0.bottom += ((w)viewGroup$LayoutParams0).a.bottom;
        }
        if(view1 != null) {
            this.offsetDescendantRectToMyCoords(view1, rect0);
            this.offsetRectIntoDescendantCoords(view0, rect0);
        }
        this.q.G(this, view0, this.o, !this.w, view1 == null);
    }

    @Override  // android.view.ViewGroup
    public final void onAttachedToWindow() {
        float f;
        super.onAttachedToWindow();
        boolean z = false;
        this.E = 0;
        this.u = true;
        if(this.w && !this.isLayoutRequested()) {
            z = true;
        }
        this.w = z;
        v v0 = this.q;
        if(v0 != null) {
            v0.e = true;
        }
        if(RecyclerView.r0) {
            ThreadLocal threadLocal0 = j.m;
            j j0 = (j)threadLocal0.get();
            this.d0 = j0;
            if(j0 == null) {
                j j1 = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
                j1.i = new ArrayList();
                j1.l = new ArrayList();
                this.d0 = j1;
                Display display0 = this.getDisplay();
                if(this.isInEditMode() || display0 == null) {
                    f = 60.0f;
                }
                else {
                    f = display0.getRefreshRate();
                    if(f < 30.0f) {
                        f = 60.0f;
                    }
                }
                j j2 = this.d0;
                j2.k = (long)(1000000000.0f / f);
                threadLocal0.set(j2);
            }
            this.d0.i.add(this);
        }
    }

    @Override  // android.view.ViewGroup
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        t t0 = this.L;
        if(t0 != null) {
            t0.a();
        }
        this.setScrollState(0);
        this.c0.o.removeCallbacks(this.c0);
        this.c0.k.abortAnimation();
        this.u = false;
        v v0 = this.q;
        if(v0 != null) {
            v0.e = false;
            v0.z(this);
        }
        this.n0.clear();
        this.removeCallbacks(this.o0);
        this.m.getClass();
        do {
            l l0 = P.a;
            int v1 = l0.a;
            Object object0 = null;
            if(v1 > 0) {
                Object object1 = ((Object[])l0.b)[v1 - 1];
                i.c(object1, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
                ((Object[])l0.b)[v1 - 1] = null;
                --l0.a;
                object0 = object1;
            }
        }
        while(object0 != null);
        if(RecyclerView.r0) {
            j j0 = this.d0;
            if(j0 != null) {
                j0.i.remove(this);
                this.d0 = null;
            }
        }
    }

    @Override  // android.view.View
    public final void onDraw(Canvas canvas0) {
        super.onDraw(canvas0);
        ArrayList arrayList0 = this.r;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((g)arrayList0.get(v1)).getClass();
        }
    }

    @Override  // android.view.View
    public final boolean onGenericMotionEvent(MotionEvent motionEvent0) {
        float f1;
        float f;
        if(this.q != null && !this.y && motionEvent0.getAction() == 8) {
            if((motionEvent0.getSource() & 2) != 0) {
                f = this.q.c() ? -motionEvent0.getAxisValue(9) : 0.0f;
                f1 = this.q.b() ? motionEvent0.getAxisValue(10) : 0.0f;
            }
            else if((motionEvent0.getSource() & 0x400000) == 0) {
                f = 0.0f;
                f1 = 0.0f;
            }
            else {
                float f2 = motionEvent0.getAxisValue(26);
                if(this.q.c()) {
                    f = -f2;
                    f1 = 0.0f;
                }
                else if(this.q.b()) {
                    f1 = f2;
                    f = 0.0f;
                }
                else {
                    f = 0.0f;
                    f1 = 0.0f;
                }
            }
            if(f != 0.0f || f1 != 0.0f) {
                this.q(((int)(f1 * this.W)), ((int)(f * this.a0)), motionEvent0);
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent0) {
        boolean z2;
        if(!this.y) {
            int v = motionEvent0.getAction();
            if(v == 0 || v == 3) {
                this.t = null;
            }
            ArrayList arrayList0 = this.s;
            int v1 = arrayList0.size();
            for(int v2 = 0; v2 < v1; ++v2) {
                g g0 = (g)arrayList0.get(v2);
                if(g0.c(motionEvent0) && v != 3) {
                    this.t = g0;
                    this.p();
                    this.setScrollState(0);
                    return true;
                }
            }
            v v3 = this.q;
            if(v3 != null) {
                boolean z = v3.b();
                boolean z1 = this.q.c();
                if(this.O == null) {
                    this.O = VelocityTracker.obtain();
                }
                this.O.addMovement(motionEvent0);
                int v4 = motionEvent0.getActionMasked();
                int v5 = motionEvent0.getActionIndex();
                switch(v4) {
                    case 0: {
                        if(this.z) {
                            this.z = false;
                        }
                        this.N = motionEvent0.getPointerId(0);
                        float f = motionEvent0.getX();
                        this.R = (int)(f + 0.5f);
                        this.P = (int)(f + 0.5f);
                        float f1 = motionEvent0.getY();
                        this.S = (int)(f1 + 0.5f);
                        this.Q = (int)(f1 + 0.5f);
                        if(this.M == 2) {
                            this.getParent().requestDisallowInterceptTouchEvent(true);
                            this.setScrollState(1);
                        }
                        this.m0[1] = 0;
                        this.m0[0] = 0;
                        if(z1) {
                            z |= 2;
                        }
                        this.getScrollingChildHelper().g(((int)z), 0);
                        return this.M == 1;
                    }
                    case 1: {
                        this.O.clear();
                        this.s(0);
                        return this.M == 1;
                    }
                    case 2: {
                        int v6 = motionEvent0.findPointerIndex(this.N);
                        if(v6 < 0) {
                            Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.N + " not found. Did any MotionEvents get skipped?");
                            return false;
                        }
                        float f2 = motionEvent0.getX(v6);
                        float f3 = motionEvent0.getY(v6);
                        if(this.M != 1) {
                            int v7 = ((int)(f3 + 0.5f)) - this.Q;
                            if(!z || Math.abs(((int)(f2 + 0.5f)) - this.P) <= this.T) {
                                z2 = false;
                            }
                            else {
                                this.R = (int)(f2 + 0.5f);
                                z2 = true;
                            }
                            if(z1 && Math.abs(v7) > this.T) {
                                this.S = (int)(f3 + 0.5f);
                                z2 = true;
                            }
                            if(z2) {
                                this.setScrollState(1);
                                return this.M == 1;
                            }
                        }
                        return this.M == 1;
                    }
                    case 3: {
                        this.p();
                        this.setScrollState(0);
                        return this.M == 1;
                    }
                    case 5: {
                        this.N = motionEvent0.getPointerId(v5);
                        float f4 = motionEvent0.getX(v5);
                        this.R = (int)(f4 + 0.5f);
                        this.P = (int)(f4 + 0.5f);
                        float f5 = motionEvent0.getY(v5);
                        this.S = (int)(f5 + 0.5f);
                        this.Q = (int)(f5 + 0.5f);
                        return this.M == 1;
                    }
                    case 6: {
                        this.n(motionEvent0);
                        return this.M == 1;
                    }
                    default: {
                        return this.M == 1;
                    }
                }
            }
        }
        return false;
    }

    @Override  // android.view.ViewGroup
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        Trace.beginSection("RV OnLayout");
        Log.e("RecyclerView", "No adapter attached; skipping layout");
        Trace.endSection();
        this.w = true;
    }

    @Override  // android.view.View
    public final void onMeasure(int v, int v1) {
        v v2 = this.q;
        if(v2 == null) {
            this.e(v, v1);
            return;
        }
        if(v2.y()) {
            View.MeasureSpec.getMode(v);
            View.MeasureSpec.getMode(v1);
            this.q.b.e(v, v1);
            return;
        }
        if(this.v) {
            this.q.b.e(v, v1);
            return;
        }
        E e0 = this.f0;
        if(e0.e) {
            this.setMeasuredDimension(this.getMeasuredWidth(), this.getMeasuredHeight());
            return;
        }
        e0.getClass();
        ++this.x;
        this.q.b.e(v, v1);
        if(this.x < 1) {
            this.x = 1;
        }
        --this.x;
        e0.c = false;
    }

    @Override  // android.view.ViewGroup
    public final boolean onRequestFocusInDescendants(int v, Rect rect0) {
        return this.E <= 0 ? super.onRequestFocusInDescendants(v, rect0) : false;
    }

    @Override  // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable0) {
        if(!(parcelable0 instanceof D)) {
            super.onRestoreInstanceState(parcelable0);
            return;
        }
        this.j = (D)parcelable0;
        super.onRestoreInstanceState(((D)parcelable0).a);
        v v0 = this.q;
        if(v0 != null) {
            Parcelable parcelable1 = this.j.c;
            if(parcelable1 != null) {
                v0.B(parcelable1);
            }
        }
    }

    @Override  // android.view.View
    public final Parcelable onSaveInstanceState() {
        Parcelable parcelable0 = new D(super.onSaveInstanceState());  // 初始化器: LL/c;-><init>(Landroid/os/Parcelable;)V
        D d0 = this.j;
        if(d0 != null) {
            parcelable0.c = d0.c;
            return parcelable0;
        }
        v v0 = this.q;
        if(v0 != null) {
            parcelable0.c = v0.C();
            return parcelable0;
        }
        parcelable0.c = null;
        return parcelable0;
    }

    @Override  // android.view.View
    public final void onSizeChanged(int v, int v1, int v2, int v3) {
        super.onSizeChanged(v, v1, v2, v3);
        if(v == v2 && v1 == v3) {
            return;
        }
        this.K = null;
        this.I = null;
        this.J = null;
        this.H = null;
    }

    @Override  // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z8;
        int v = 0;
        if(!this.y && !this.z) {
            int v1 = motionEvent0.getAction();
            g g0 = this.t;
            if(g0 != null) {
                if(v1 == 0) {
                    this.t = null;
                    goto label_65;
                }
                if(g0.q != 0) {
                    switch(motionEvent0.getAction()) {
                        case 0: {
                            boolean z = g0.b(motionEvent0.getX(), motionEvent0.getY());
                            boolean z1 = g0.a(motionEvent0.getX(), motionEvent0.getY());
                            if(z || z1) {
                                if(z1) {
                                    g0.r = 1;
                                    g0.k = (float)(((int)motionEvent0.getX()));
                                }
                                else if(z) {
                                    g0.r = 2;
                                    g0.j = (float)(((int)motionEvent0.getY()));
                                }
                                g0.e(2);
                            }
                            break;
                        }
                        case 1: {
                            if(g0.q == 2) {
                                g0.j = 0.0f;
                                g0.k = 0.0f;
                                g0.e(1);
                                g0.r = 0;
                            }
                            else {
                            label_29:
                                if(motionEvent0.getAction() == 2 && g0.q == 2) {
                                    g0.f();
                                    int v2 = g0.a;
                                    if(g0.r == 1) {
                                        float f = motionEvent0.getX();
                                        int[] arr_v = g0.t;
                                        arr_v[0] = v2;
                                        int v3 = g0.l - v2;
                                        arr_v[1] = v3;
                                        float f1 = Math.max(v2, Math.min(v3, f));
                                        if(Math.abs(0.0f - f1) >= 2.0f) {
                                            float f2 = g0.k;
                                            int v4 = g0.n.computeHorizontalScrollRange();
                                            g0.n.computeHorizontalScrollOffset();
                                            int v5 = g.d(f2, f1, arr_v, v4, 0, g0.l);
                                            if(v5 != 0) {
                                                g0.n.scrollBy(v5, 0);
                                            }
                                            g0.k = f1;
                                        }
                                    }
                                    if(g0.r == 2) {
                                        float f3 = motionEvent0.getY();
                                        int[] arr_v1 = g0.s;
                                        arr_v1[0] = v2;
                                        int v6 = g0.m - v2;
                                        arr_v1[1] = v6;
                                        float f4 = Math.max(v2, Math.min(v6, f3));
                                        if(Math.abs(0.0f - f4) >= 2.0f) {
                                            float f5 = g0.j;
                                            int v7 = g0.n.computeVerticalScrollRange();
                                            g0.n.computeVerticalScrollOffset();
                                            int v8 = g.d(f5, f4, arr_v1, v7, 0, g0.m);
                                            if(v8 != 0) {
                                                g0.n.scrollBy(0, v8);
                                            }
                                            g0.j = f4;
                                        }
                                    }
                                }
                            }
                            break;
                        }
                        default: {
                            goto label_29;
                        }
                    }
                }
                if(v1 != 1 && v1 != 3) {
                    this.p();
                    this.setScrollState(0);
                    return true;
                }
                this.t = null;
                this.p();
                this.setScrollState(0);
                return true;
            }
        label_65:
            if(v1 != 0) {
                ArrayList arrayList0 = this.s;
                int v9 = arrayList0.size();
                for(int v10 = 0; v10 < v9; ++v10) {
                    g g1 = (g)arrayList0.get(v10);
                    if(g1.c(motionEvent0)) {
                        this.t = g1;
                        this.p();
                        this.setScrollState(0);
                        return true;
                    }
                }
            }
            v v11 = this.q;
            if(v11 != null) {
                boolean z2 = v11.b();
                boolean z3 = this.q.c();
                if(this.O == null) {
                    this.O = VelocityTracker.obtain();
                }
                MotionEvent motionEvent1 = MotionEvent.obtain(motionEvent0);
                int v12 = motionEvent0.getActionMasked();
                int v13 = motionEvent0.getActionIndex();
                int[] arr_v2 = this.m0;
                if(v12 == 0) {
                    arr_v2[1] = 0;
                    arr_v2[0] = 0;
                }
                motionEvent1.offsetLocation(((float)arr_v2[0]), ((float)arr_v2[1]));
                if(v12 == 0) {
                    this.N = motionEvent0.getPointerId(0);
                    float f12 = motionEvent0.getX();
                    this.R = (int)(f12 + 0.5f);
                    this.P = (int)(f12 + 0.5f);
                    float f13 = motionEvent0.getY();
                    this.S = (int)(f13 + 0.5f);
                    this.Q = (int)(f13 + 0.5f);
                    if(z3) {
                        z2 |= 2;
                    }
                    this.getScrollingChildHelper().g(((int)z2), 0);
                    this.O.addMovement(motionEvent1);
                }
                else {
                    switch(v12) {
                        case 1: {
                            this.O.addMovement(motionEvent1);
                            int v14 = this.V;
                            this.O.computeCurrentVelocity(1000, ((float)v14));
                            float f6 = z2 ? -this.O.getXVelocity(this.N) : 0.0f;
                            float f7 = z3 ? -this.O.getYVelocity(this.N) : 0.0f;
                            if(f6 == 0.0f && f7 == 0.0f) {
                                this.setScrollState(0);
                            }
                            else {
                                int v15 = (int)f6;
                                int v16 = (int)f7;
                                v v17 = this.q;
                                if(v17 == null) {
                                    Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
                                    this.setScrollState(0);
                                }
                                else if(this.y) {
                                    this.setScrollState(0);
                                }
                                else {
                                    boolean z4 = v17.b();
                                    boolean z5 = this.q.c();
                                    int v18 = this.U;
                                    if(!z4 || Math.abs(v15) < v18) {
                                        v15 = 0;
                                    }
                                    if(!z5 || Math.abs(v16) < v18) {
                                        v16 = 0;
                                    }
                                    if(v15 == 0 && v16 == 0 || this.dispatchNestedPreFling(((float)v15), ((float)v16))) {
                                        this.setScrollState(0);
                                    }
                                    else {
                                        boolean z6 = z4 || z5;
                                        this.dispatchNestedFling(((float)v15), ((float)v16), z6);
                                        if(z6) {
                                            if(z5) {
                                                z4 |= 2;
                                            }
                                            this.getScrollingChildHelper().g(((int)z4), 1);
                                            this.c0.o.setScrollState(2);
                                            this.c0.j = 0;
                                            this.c0.i = 0;
                                            this.c0.k.fling(0, 0, Math.max(-v14, Math.min(v15, v14)), Math.max(-v14, Math.min(v16, v14)), 0x80000000, 0x7FFFFFFF, 0x80000000, 0x7FFFFFFF);
                                            this.c0.a();
                                        }
                                        else {
                                            this.setScrollState(0);
                                        }
                                    }
                                }
                            }
                            this.p();
                            break;
                        }
                        case 2: {
                            int v19 = motionEvent0.findPointerIndex(this.N);
                            if(v19 < 0) {
                                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.N + " not found. Did any MotionEvents get skipped?");
                                return false;
                            }
                            float f8 = motionEvent0.getX(v19);
                            float f9 = motionEvent0.getY(v19);
                            int v20 = this.R - ((int)(f8 + 0.5f));
                            int v21 = this.S - ((int)(f9 + 0.5f));
                            boolean z7 = this.f(v20, v21, 0, this.l0, this.k0);
                            int[] arr_v3 = this.k0;
                            if(z7) {
                                v20 -= this.l0[0];
                                v21 -= this.l0[1];
                                motionEvent1.offsetLocation(((float)arr_v3[0]), ((float)arr_v3[1]));
                                arr_v2[0] += arr_v3[0];
                                arr_v2[1] += arr_v3[1];
                            }
                            if(this.M != 1) {
                                if(z2) {
                                    int v22 = this.T;
                                    if(Math.abs(v20) > v22) {
                                        v20 = v20 <= 0 ? v20 + v22 : v20 - v22;
                                        z8 = true;
                                    }
                                    else {
                                        z8 = false;
                                    }
                                }
                                else {
                                    z8 = false;
                                }
                                if(z3) {
                                    int v23 = this.T;
                                    if(Math.abs(v21) > v23) {
                                        v21 = v21 <= 0 ? v21 + v23 : v21 - v23;
                                        z8 = true;
                                    }
                                }
                                if(z8) {
                                    this.setScrollState(1);
                                }
                            }
                            if(this.M == 1) {
                                this.R = ((int)(f8 + 0.5f)) - arr_v3[0];
                                this.S = ((int)(f9 + 0.5f)) - arr_v3[1];
                                if(z3) {
                                    v = v21;
                                }
                                this.q((z2 ? v20 : 0), v, motionEvent1);
                                j j0 = this.d0;
                                if(j0 != null && (v20 != 0 || v21 != 0)) {
                                    j0.a(this, v20, v21);
                                }
                            }
                            this.O.addMovement(motionEvent1);
                            break;
                        }
                        case 3: {
                            this.p();
                            this.setScrollState(0);
                            this.O.addMovement(motionEvent1);
                            break;
                        }
                        case 5: {
                            this.N = motionEvent0.getPointerId(v13);
                            float f10 = motionEvent0.getX(v13);
                            this.R = (int)(f10 + 0.5f);
                            this.P = (int)(f10 + 0.5f);
                            float f11 = motionEvent0.getY(v13);
                            this.S = (int)(f11 + 0.5f);
                            this.Q = (int)(f11 + 0.5f);
                            this.O.addMovement(motionEvent1);
                            break;
                        }
                        case 6: {
                            this.n(motionEvent0);
                            this.O.addMovement(motionEvent1);
                            break;
                        }
                        default: {
                            this.O.addMovement(motionEvent1);
                        }
                    }
                }
                motionEvent1.recycle();
                return true;
            }
        }
        return false;
    }

    public final void p() {
        VelocityTracker velocityTracker0 = this.O;
        if(velocityTracker0 != null) {
            velocityTracker0.clear();
        }
        boolean z = false;
        this.s(0);
        EdgeEffect edgeEffect0 = this.H;
        if(edgeEffect0 != null) {
            edgeEffect0.onRelease();
            z = this.H.isFinished();
        }
        EdgeEffect edgeEffect1 = this.I;
        if(edgeEffect1 != null) {
            edgeEffect1.onRelease();
            z |= this.I.isFinished();
        }
        EdgeEffect edgeEffect2 = this.J;
        if(edgeEffect2 != null) {
            edgeEffect2.onRelease();
            z |= this.J.isFinished();
        }
        EdgeEffect edgeEffect3 = this.K;
        if(edgeEffect3 != null) {
            edgeEffect3.onRelease();
            z |= this.K.isFinished();
        }
        if(z) {
            this.postInvalidateOnAnimation();
        }
    }

    public final void q(int v, int v1, MotionEvent motionEvent0) {
        this.d();
        if(!this.r.isEmpty()) {
            this.invalidate();
        }
        int[] arr_v = this.k0;
        if(this.g(arr_v, 0)) {
            int v2 = this.R;
            int v3 = arr_v[0];
            this.R = v2 - v3;
            int v4 = this.S;
            int v5 = arr_v[1];
            this.S = v4 - v5;
            if(motionEvent0 != null) {
                motionEvent0.offsetLocation(((float)v3), ((float)v5));
            }
            this.m0[0] += arr_v[0];
            this.m0[1] += arr_v[1];
        }
        else if(this.getOverScrollMode() != 2) {
            if(motionEvent0 != null && (motionEvent0.getSource() & 0x2002) != 0x2002) {
                motionEvent0.getX();
                motionEvent0.getY();
            }
            this.c(v, v1);
        }
        if(!this.awakenScrollBars()) {
            this.invalidate();
        }
    }

    public final void r(int v, int v1) {
        v v2 = this.q;
        if(v2 == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if(!this.y) {
            int v3 = v2.b() ? v : 0;
            int v4 = this.q.c() ? v1 : 0;
            if(v3 != 0 || v4 != 0) {
                G g0 = this.c0;
                g0.getClass();
                int v5 = Math.abs(v3);
                int v6 = Math.abs(v4);
                boolean z = v5 > v6;
                RecyclerView recyclerView0 = g0.o;
                int v7 = z ? recyclerView0.getWidth() : recyclerView0.getHeight();
                float f = ((float)Math.sin((Math.min(1.0f, ((float)(((int)Math.sqrt(v4 * v4 + v3 * v3)))) * 1.0f / ((float)v7)) - 0.5f) * 0.471239f)) * ((float)(v7 / 2)) + ((float)(v7 / 2));
                if(!z) {
                    v5 = v6;
                }
                int v8 = Math.min(((int)((((float)v5) / ((float)v7) + 1.0f) * 300.0f)), 2000);
                p p0 = RecyclerView.t0;
                if(g0.l != p0) {
                    g0.l = p0;
                    g0.k = new OverScroller(recyclerView0.getContext(), p0);
                }
                recyclerView0.setScrollState(2);
                g0.j = 0;
                g0.i = 0;
                g0.k.startScroll(0, 0, v3, v4, v8);
                if(Build.VERSION.SDK_INT < 23) {
                    g0.k.computeScrollOffset();
                }
                g0.a();
            }
        }
    }

    @Override  // android.view.ViewGroup
    public final void removeDetachedView(View view0, boolean z) {
        RecyclerView.j(view0);
        view0.clearAnimation();
        RecyclerView.j(view0);
        super.removeDetachedView(view0, z);
    }

    @Override  // android.view.ViewGroup
    public final void requestChildFocus(View view0, View view1) {
        this.q.getClass();
        if(this.E <= 0 && view1 != null) {
            this.o(view0, view1);
        }
        super.requestChildFocus(view0, view1);
    }

    @Override  // android.view.ViewGroup
    public final boolean requestChildRectangleOnScreen(View view0, Rect rect0, boolean z) {
        return this.q.G(this, view0, rect0, z, false);
    }

    @Override  // android.view.ViewGroup
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        ArrayList arrayList0 = this.s;
        int v = arrayList0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            ((g)arrayList0.get(v1)).getClass();
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override  // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if(this.x == 0 && !this.y) {
            super.requestLayout();
        }
    }

    public final void s(int v) {
        this.getScrollingChildHelper().h(v);
    }

    @Override  // android.view.View
    public final void scrollBy(int v, int v1) {
        v v2 = this.q;
        if(v2 == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if(!this.y) {
            boolean z = v2.b();
            boolean z1 = this.q.c();
            if(z || z1) {
                if(!z) {
                    v = 0;
                }
                if(!z1) {
                    v1 = 0;
                }
                this.q(v, v1, null);
            }
        }
    }

    @Override  // android.view.View
    public final void scrollTo(int v, int v1) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override  // android.view.View
    public final void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent0) {
        int v = 0;
        if(this.E > 0) {
            int v1 = accessibilityEvent0 == null ? 0 : accessibilityEvent0.getContentChangeTypes();
            if(v1 != 0) {
                v = v1;
            }
            this.A |= v;
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent0);
    }

    public void setAccessibilityDelegateCompat(I i0) {
        this.i0 = i0;
        G.x.d(this, i0);
    }

    public void setAdapter(q q0) {
        this.setLayoutFrozen(false);
        t t0 = this.L;
        if(t0 != null) {
            t0.a();
        }
        v v1 = this.q;
        B b0 = this.i;
        if(v1 != null) {
            v1.E();
            this.q.F(b0);
        }
        b0.a.clear();
        b0.a();
        this.k.Q(((ArrayList)this.k.k));
        this.k.Q(((ArrayList)this.k.l));
        b0.a.clear();
        b0.a();
        if(b0.e == null) {
            A a0 = new A();  // 初始化器: Ljava/lang/Object;-><init>()V
            a0.a = new SparseArray();
            a0.b = 0;
            b0.e = a0;
        }
        A a1 = b0.e;
        if(a1.b == 0) {
            SparseArray sparseArray0 = a1.a;
            if(sparseArray0.size() > 0) {
                ((z)sparseArray0.valueAt(0)).getClass();
                throw null;
            }
        }
        this.f0.b = true;
        this.D = this.D;
        this.C = true;
        int v2 = this.l.D();
        for(int v3 = 0; v3 < v2; ++v3) {
            RecyclerView.j(this.l.C(v3));
        }
        this.m();
        ArrayList arrayList0 = b0.b;
        int v4 = arrayList0.size();
        for(int v = 0; v < v4; ++v) {
            if(arrayList0.get(v) != null) {
                throw new ClassCastException();
            }
        }
        b0.a();
        this.requestLayout();
    }

    public void setChildDrawingOrderCallback(r r0) {
        if(r0 == null) {
            return;
        }
        this.setChildrenDrawingOrderEnabled(false);
    }

    @Override  // android.view.ViewGroup
    public void setClipToPadding(boolean z) {
        if(z != this.n) {
            this.K = null;
            this.I = null;
            this.J = null;
            this.H = null;
        }
        this.n = z;
        super.setClipToPadding(z);
        if(this.w) {
            this.requestLayout();
        }
    }

    public void setEdgeEffectFactory(s s0) {
        s0.getClass();
        this.G = s0;
        this.K = null;
        this.I = null;
        this.J = null;
        this.H = null;
    }

    public void setHasFixedSize(boolean z) {
        this.v = z;
    }

    public void setItemAnimator(t t0) {
        t t1 = this.L;
        if(t1 != null) {
            t1.a();
            this.L.a = null;
        }
        this.L = t0;
        if(t0 != null) {
            t0.a = this.h0;
        }
    }

    public void setItemViewCacheSize(int v) {
        this.i.c = v;
        this.i.c();
    }

    public void setLayoutFrozen(boolean z) {
        if(z != this.y) {
            this.b("Do not setLayoutFrozen in layout or scroll");
            if(!z) {
                this.y = false;
                return;
            }
            long v = SystemClock.uptimeMillis();
            this.onTouchEvent(MotionEvent.obtain(v, v, 3, 0.0f, 0.0f, 0));
            this.y = true;
            this.z = true;
            this.setScrollState(0);
            this.c0.o.removeCallbacks(this.c0);
            this.c0.k.abortAnimation();
        }
    }

    public void setLayoutManager(v v0) {
        a a0;
        if(v0 == this.q) {
            return;
        }
        this.setScrollState(0);
        this.c0.o.removeCallbacks(this.c0);
        this.c0.k.abortAnimation();
        B b0 = this.i;
        if(this.q == null) {
            b0.a.clear();
            b0.a();
        }
        else {
            t t0 = this.L;
            if(t0 != null) {
                t0.a();
            }
            this.q.E();
            this.q.F(b0);
            b0.a.clear();
            b0.a();
            if(this.u) {
                this.q.e = false;
                this.q.z(this);
            }
            this.q.I(null);
            this.q = null;
        }
        u u0 = this.l;
        ((Z.b)u0.k).c();
        ArrayList arrayList0 = (ArrayList)u0.l;
        for(int v2 = arrayList0.size() - 1; true; --v2) {
            a0 = (a)u0.j;
            if(v2 < 0) {
                break;
            }
            RecyclerView.j(((View)arrayList0.get(v2)));
            arrayList0.remove(v2);
        }
        RecyclerView recyclerView0 = (RecyclerView)a0.j;
        int v3 = recyclerView0.getChildCount();
        for(int v1 = 0; v1 < v3; ++v1) {
            View view0 = recyclerView0.getChildAt(v1);
            RecyclerView.j(view0);
            view0.clearAnimation();
        }
        recyclerView0.removeAllViews();
        this.q = v0;
        if(v0 != null) {
            if(v0.b != null) {
                throw new IllegalArgumentException("LayoutManager " + v0 + " is already attached to a RecyclerView:" + v0.b.h());
            }
            v0.I(this);
            if(this.u) {
                this.q.e = true;
            }
        }
        b0.c();
        this.requestLayout();
    }

    @Override  // android.view.View
    public void setNestedScrollingEnabled(boolean z) {
        e e0 = this.getScrollingChildHelper();
        if(e0.d) {
            G.r.i(e0.c);
        }
        e0.d = z;
    }

    public void setOnFlingListener(x x0) {
    }

    @Deprecated
    public void setOnScrollListener(Z.y y0) {
    }

    public void setPreserveFocusAfterLayout(boolean z) {
        this.b0 = z;
    }

    public void setRecycledViewPool(A a0) {
        B b0 = this.i;
        A a1 = b0.e;
        if(a1 != null) {
            --a1.b;
        }
        b0.e = a0;
    }

    public void setRecyclerListener(C c0) {
    }

    public void setScrollState(int v) {
        if(v != this.M) {
            this.M = v;
            if(v != 2) {
                this.c0.o.removeCallbacks(this.c0);
                this.c0.k.abortAnimation();
            }
            v v1 = this.q;
            if(v1 != null) {
                v1.D(v);
            }
            ArrayList arrayList0 = this.g0;
            if(arrayList0 != null) {
                for(int v2 = arrayList0.size() - 1; v2 >= 0; --v2) {
                    ((Z.y)this.g0.get(v2)).getClass();
                }
            }
        }
    }

    public void setScrollingTouchSlop(int v) {
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(this.getContext());
        switch(v) {
            case 0: {
                break;
            }
            case 1: {
                this.T = viewConfiguration0.getScaledPagingTouchSlop();
                return;
            }
            default: {
                Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + v + "; using default value");
                break;
            }
        }
        this.T = viewConfiguration0.getScaledTouchSlop();
    }

    public void setViewCacheExtension(F f0) {
        this.i.getClass();
    }

    @Override  // android.view.View
    public final boolean startNestedScroll(int v) {
        return this.getScrollingChildHelper().g(v, 0);
    }

    @Override  // android.view.View
    public final void stopNestedScroll() {
        this.getScrollingChildHelper().h(0);
    }
}

