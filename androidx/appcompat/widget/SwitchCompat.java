package androidx.appcompat.widget;

import E1.C;
import G.m;
import G.x;
import I1.u;
import R.j;
import T.h;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff.Mode;
import android.graphics.Rect;
import android.graphics.Region.Op;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.InputFilter;
import android.text.Layout.Alignment;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode.Callback;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import l.a;
import o.Q;
import o.r;
import o.w0;
import o.x0;

public class SwitchCompat extends CompoundButton {
    public boolean A;
    public int B;
    public final int C;
    public float D;
    public float E;
    public final VelocityTracker F;
    public final int G;
    public float H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public boolean P;
    public final TextPaint Q;
    public final ColorStateList R;
    public StaticLayout S;
    public StaticLayout T;
    public final a U;
    public ObjectAnimator V;
    public r W;
    public h a0;
    public final Rect b0;
    public static final w0 c0;
    public static final int[] d0;
    public Drawable i;
    public ColorStateList j;
    public PorterDuff.Mode k;
    public boolean l;
    public boolean m;
    public Drawable n;
    public ColorStateList o;
    public PorterDuff.Mode p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public int u;
    public boolean v;
    public CharSequence w;
    public CharSequence x;
    public CharSequence y;
    public CharSequence z;

    static {
        SwitchCompat.c0 = new w0(Float.class, "thumbPos");  // 初始化器: Landroid/util/Property;-><init>(Ljava/lang/Class;Ljava/lang/String;)V
        SwitchCompat.d0 = new int[]{0x10100A0};
    }

    public SwitchCompat(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0, 0x7F030148);  // attr:switchStyle
        Typeface typeface0;
        ColorStateList colorStateList2;
        this.j = null;
        this.k = null;
        this.l = false;
        this.m = false;
        this.o = null;
        this.p = null;
        this.q = false;
        this.r = false;
        this.F = VelocityTracker.obtain();
        boolean z = true;
        this.P = true;
        this.b0 = new Rect();
        x0.a(this, this.getContext());
        TextPaint textPaint0 = new TextPaint(1);
        this.Q = textPaint0;
        textPaint0.density = this.getResources().getDisplayMetrics().density;
        u u0 = u.J(context0, attributeSet0, h.a.q, 0x7F030148);  // attr:switchStyle
        x.c(this, context0, h.a.q, attributeSet0, ((TypedArray)u0.k), 0x7F030148);  // attr:switchStyle
        Drawable drawable0 = u0.A(2);
        this.i = drawable0;
        if(drawable0 != null) {
            drawable0.setCallback(this);
        }
        Drawable drawable1 = u0.A(11);
        this.n = drawable1;
        if(drawable1 != null) {
            drawable1.setCallback(this);
        }
        TypedArray typedArray0 = (TypedArray)u0.k;
        this.setTextOnInternal(typedArray0.getText(0));
        this.setTextOffInternal(typedArray0.getText(1));
        this.A = typedArray0.getBoolean(3, true);
        this.s = typedArray0.getDimensionPixelSize(8, 0);
        this.t = typedArray0.getDimensionPixelSize(5, 0);
        this.u = typedArray0.getDimensionPixelSize(6, 0);
        this.v = typedArray0.getBoolean(4, false);
        ColorStateList colorStateList0 = u0.z(9);
        if(colorStateList0 != null) {
            this.j = colorStateList0;
            this.l = true;
        }
        PorterDuff.Mode porterDuff$Mode0 = Q.c(typedArray0.getInt(10, -1), null);
        if(this.k != porterDuff$Mode0) {
            this.k = porterDuff$Mode0;
            this.m = true;
        }
        if(this.l || this.m) {
            this.a();
        }
        ColorStateList colorStateList1 = u0.z(12);
        if(colorStateList1 != null) {
            this.o = colorStateList1;
            this.q = true;
        }
        PorterDuff.Mode porterDuff$Mode1 = Q.c(typedArray0.getInt(13, -1), null);
        if(this.p != porterDuff$Mode1) {
            this.p = porterDuff$Mode1;
            this.r = true;
        }
        if(this.q || this.r) {
            this.b();
        }
        int v = typedArray0.getResourceId(7, 0);
        if(v != 0) {
            TypedArray typedArray1 = context0.obtainStyledAttributes(v, h.a.r);
            if(typedArray1.hasValue(3)) {
                int v1 = typedArray1.getResourceId(3, 0);
                if(v1 == 0) {
                    colorStateList2 = typedArray1.getColorStateList(3);
                }
                else {
                    colorStateList2 = C.z(context0, v1);
                    if(colorStateList2 == null) {
                        colorStateList2 = typedArray1.getColorStateList(3);
                    }
                }
            }
            else {
                colorStateList2 = typedArray1.getColorStateList(3);
            }
            this.R = colorStateList2 == null ? this.getTextColors() : colorStateList2;
            int v2 = typedArray1.getDimensionPixelSize(0, 0);
            if(v2 != 0 && ((float)v2) != textPaint0.getTextSize()) {
                textPaint0.setTextSize(((float)v2));
                this.requestLayout();
            }
            int v3 = typedArray1.getInt(1, -1);
            int v4 = typedArray1.getInt(2, -1);
            switch(v3) {
                case 1: {
                    typeface0 = Typeface.SANS_SERIF;
                    break;
                }
                case 2: {
                    typeface0 = Typeface.SERIF;
                    break;
                }
                case 3: {
                    typeface0 = Typeface.MONOSPACE;
                    break;
                }
                default: {
                    typeface0 = null;
                }
            }
            float f = 0.0f;
            if(v4 > 0) {
                Typeface typeface1 = typeface0 == null ? Typeface.defaultFromStyle(v4) : Typeface.create(typeface0, v4);
                this.setSwitchTypeface(typeface1);
                int v5 = ~(typeface1 == null ? 0 : typeface1.getStyle()) & v4;
                if((v5 & 1) == 0) {
                    z = false;
                }
                textPaint0.setFakeBoldText(z);
                if((2 & v5) != 0) {
                    f = -0.25f;
                }
                textPaint0.setTextSkewX(f);
            }
            else {
                textPaint0.setFakeBoldText(false);
                textPaint0.setTextSkewX(0.0f);
                this.setSwitchTypeface(typeface0);
            }
            if(typedArray1.getBoolean(14, false)) {
                Context context1 = this.getContext();
                a a0 = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
                a0.a = context1.getResources().getConfiguration().locale;
                this.U = a0;
            }
            else {
                this.U = null;
            }
            this.setTextOnInternal(this.w);
            this.setTextOffInternal(this.y);
            typedArray1.recycle();
        }
        new o.C(this).d(attributeSet0, 0x7F030148);  // attr:switchStyle
        u0.P();
        ViewConfiguration viewConfiguration0 = ViewConfiguration.get(context0);
        this.C = viewConfiguration0.getScaledTouchSlop();
        this.G = viewConfiguration0.getScaledMinimumFlingVelocity();
        this.getEmojiTextViewHelper().a(attributeSet0, 0x7F030148);  // attr:switchStyle
        this.refreshDrawableState();
        this.setChecked(this.isChecked());
    }

    public final void a() {
        Drawable drawable0 = this.i;
        if(drawable0 != null && (this.l || this.m)) {
            Drawable drawable1 = C.k0(drawable0).mutate();
            this.i = drawable1;
            if(this.l) {
                drawable1.setTintList(this.j);
            }
            if(this.m) {
                this.i.setTintMode(this.k);
            }
            if(this.i.isStateful()) {
                this.i.setState(this.getDrawableState());
            }
        }
    }

    public final void b() {
        Drawable drawable0 = this.n;
        if(drawable0 != null && (this.q || this.r)) {
            Drawable drawable1 = C.k0(drawable0).mutate();
            this.n = drawable1;
            if(this.q) {
                drawable1.setTintList(this.o);
            }
            if(this.r) {
                this.n.setTintMode(this.p);
            }
            if(this.n.isStateful()) {
                this.n.setState(this.getDrawableState());
            }
        }
    }

    public final void c() {
        this.setTextOnInternal(this.w);
        this.setTextOffInternal(this.y);
        this.requestLayout();
    }

    public final void d() {
        if(this.a0 == null && ((C)this.W.b.j).R() && j.k != null) {
            j j0 = j.a();
            switch(j0.b()) {
                case 0: 
                case 3: {
                    h h0 = new h(this);
                    this.a0 = h0;
                    j0.f(h0);
                    break;
                }
            }
        }
    }

    @Override  // android.view.View
    public final void draw(Canvas canvas0) {
        int v12;
        int v7;
        int v = this.L;
        int v1 = this.M;
        int v2 = this.N;
        int v3 = this.O;
        int v4 = this.getThumbOffset() + v;
        Rect rect0 = this.i == null ? Q.c : Q.b(this.i);
        Drawable drawable0 = this.n;
        Rect rect1 = this.b0;
        if(drawable0 != null) {
            drawable0.getPadding(rect1);
            int v5 = rect1.left;
            v4 += v5;
            if(rect0 == null) {
                v7 = v1;
                v12 = v3;
            }
            else {
                int v6 = rect0.left;
                if(v6 > v5) {
                    v += v6 - v5;
                }
                v7 = rect0.top <= rect1.top ? v1 : rect0.top - rect1.top + v1;
                int v8 = rect0.right;
                int v9 = rect1.right;
                if(v8 > v9) {
                    v2 -= v8 - v9;
                }
                int v10 = rect0.bottom;
                int v11 = rect1.bottom;
                v12 = v10 > v11 ? v3 - (v10 - v11) : v3;
            }
            this.n.setBounds(v, v7, v2, v12);
        }
        Drawable drawable1 = this.i;
        if(drawable1 != null) {
            drawable1.getPadding(rect1);
            int v13 = v4 - rect1.left;
            int v14 = v4 + this.K + rect1.right;
            this.i.setBounds(v13, v1, v14, v3);
            Drawable drawable2 = this.getBackground();
            if(drawable2 != null) {
                drawable2.setHotspotBounds(v13, v1, v14, v3);
            }
        }
        super.draw(canvas0);
    }

    @Override  // android.widget.CompoundButton
    public final void drawableHotspotChanged(float f, float f1) {
        super.drawableHotspotChanged(f, f1);
        Drawable drawable0 = this.i;
        if(drawable0 != null) {
            drawable0.setHotspot(f, f1);
        }
        Drawable drawable1 = this.n;
        if(drawable1 != null) {
            drawable1.setHotspot(f, f1);
        }
    }

    @Override  // android.widget.CompoundButton
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] arr_v = this.getDrawableState();
        Drawable drawable0 = this.i;
        boolean z = drawable0 == null || !drawable0.isStateful() ? false : drawable0.setState(arr_v);
        Drawable drawable1 = this.n;
        if(drawable1 != null && drawable1.isStateful()) {
            z |= drawable1.setState(arr_v);
        }
        if(z) {
            this.invalidate();
        }
    }

    @Override  // android.widget.CompoundButton
    public int getCompoundPaddingLeft() {
        if(this.getLayoutDirection() == 1) {
            int v = super.getCompoundPaddingLeft() + this.I;
            return TextUtils.isEmpty(this.getText()) ? v : v + this.u;
        }
        return super.getCompoundPaddingLeft();
    }

    @Override  // android.widget.CompoundButton
    public int getCompoundPaddingRight() {
        if(this.getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int v = super.getCompoundPaddingRight() + this.I;
        return TextUtils.isEmpty(this.getText()) ? v : v + this.u;
    }

    @Override  // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return C.j0(super.getCustomSelectionActionModeCallback());
    }

    private r getEmojiTextViewHelper() {
        if(this.W == null) {
            this.W = new r(this);
        }
        return this.W;
    }

    public boolean getShowText() {
        return this.A;
    }

    public boolean getSplitTrack() {
        return this.v;
    }

    public int getSwitchMinWidth() {
        return this.t;
    }

    public int getSwitchPadding() {
        return this.u;
    }

    private boolean getTargetCheckedState() {
        return this.H > 0.5f;
    }

    public CharSequence getTextOff() {
        return this.y;
    }

    public CharSequence getTextOn() {
        return this.w;
    }

    public Drawable getThumbDrawable() {
        return this.i;
    }

    private int getThumbOffset() {
        return this.getLayoutDirection() == 1 ? ((int)((1.0f - this.H) * ((float)this.getThumbScrollRange()) + 0.5f)) : ((int)(this.H * ((float)this.getThumbScrollRange()) + 0.5f));
    }

    public final float getThumbPosition() {
        return this.H;
    }

    private int getThumbScrollRange() {
        Drawable drawable0 = this.n;
        if(drawable0 != null) {
            Rect rect0 = this.b0;
            drawable0.getPadding(rect0);
            Drawable drawable1 = this.i;
            if(drawable1 != null) {
                Rect rect1 = Q.b(drawable1);
                return this.I - this.K - rect0.left - rect0.right - rect1.left - rect1.right;
            }
            return this.I - this.K - rect0.left - rect0.right - Q.c.left - Q.c.right;
        }
        return 0;
    }

    public int getThumbTextPadding() {
        return this.s;
    }

    public ColorStateList getThumbTintList() {
        return this.j;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.k;
    }

    public Drawable getTrackDrawable() {
        return this.n;
    }

    public ColorStateList getTrackTintList() {
        return this.o;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.p;
    }

    @Override  // android.widget.CompoundButton
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable0 = this.i;
        if(drawable0 != null) {
            drawable0.jumpToCurrentState();
        }
        Drawable drawable1 = this.n;
        if(drawable1 != null) {
            drawable1.jumpToCurrentState();
        }
        if(this.V != null && this.V.isStarted()) {
            this.V.end();
            this.V = null;
        }
    }

    @Override  // android.widget.CompoundButton
    public final int[] onCreateDrawableState(int v) {
        int[] arr_v = super.onCreateDrawableState(v + 1);
        if(this.isChecked()) {
            View.mergeDrawableStates(arr_v, SwitchCompat.d0);
        }
        return arr_v;
    }

    @Override  // android.widget.CompoundButton
    public final void onDraw(Canvas canvas0) {
        int v4;
        super.onDraw(canvas0);
        Drawable drawable0 = this.n;
        Rect rect0 = this.b0;
        if(drawable0 == null) {
            rect0.setEmpty();
        }
        else {
            drawable0.getPadding(rect0);
        }
        int v = this.M + rect0.top;
        int v1 = this.O - rect0.bottom;
        Drawable drawable1 = this.i;
        if(drawable0 != null) {
            if(!this.v || drawable1 == null) {
                drawable0.draw(canvas0);
            }
            else {
                Rect rect1 = Q.b(drawable1);
                drawable1.copyBounds(rect0);
                rect0.left += rect1.left;
                rect0.right -= rect1.right;
                int v2 = canvas0.save();
                canvas0.clipRect(rect0, Region.Op.DIFFERENCE);
                drawable0.draw(canvas0);
                canvas0.restoreToCount(v2);
            }
        }
        int v3 = canvas0.save();
        if(drawable1 != null) {
            drawable1.draw(canvas0);
        }
        StaticLayout staticLayout0 = this.getTargetCheckedState() ? this.S : this.T;
        if(staticLayout0 != null) {
            int[] arr_v = this.getDrawableState();
            ColorStateList colorStateList0 = this.R;
            TextPaint textPaint0 = this.Q;
            if(colorStateList0 != null) {
                textPaint0.setColor(colorStateList0.getColorForState(arr_v, 0));
            }
            textPaint0.drawableState = arr_v;
            if(drawable1 == null) {
                v4 = this.getWidth();
            }
            else {
                Rect rect2 = drawable1.getBounds();
                v4 = rect2.left + rect2.right;
            }
            canvas0.translate(((float)(v4 / 2 - staticLayout0.getWidth() / 2)), ((float)((v + v1) / 2 - staticLayout0.getHeight() / 2)));
            staticLayout0.draw(canvas0);
        }
        canvas0.restoreToCount(v3);
    }

    @Override  // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onInitializeAccessibilityEvent(accessibilityEvent0);
        accessibilityEvent0.setClassName("android.widget.Switch");
    }

    @Override  // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo0) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo0);
        accessibilityNodeInfo0.setClassName("android.widget.Switch");
        if(Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence0 = this.isChecked() ? this.w : this.y;
            if(!TextUtils.isEmpty(charSequence0)) {
                CharSequence charSequence1 = accessibilityNodeInfo0.getText();
                if(TextUtils.isEmpty(charSequence1)) {
                    accessibilityNodeInfo0.setText(charSequence0);
                    return;
                }
                StringBuilder stringBuilder0 = new StringBuilder();
                stringBuilder0.append(charSequence1);
                stringBuilder0.append(' ');
                stringBuilder0.append(charSequence0);
                accessibilityNodeInfo0.setText(stringBuilder0);
            }
        }
    }

    @Override  // android.widget.TextView
    public final void onLayout(boolean z, int v, int v1, int v2, int v3) {
        int v9;
        int v8;
        int v7;
        int v6;
        int v5;
        super.onLayout(z, v, v1, v2, v3);
        int v4 = 0;
        if(this.i == null) {
            v5 = 0;
        }
        else {
            Drawable drawable0 = this.n;
            Rect rect0 = this.b0;
            if(drawable0 == null) {
                rect0.setEmpty();
            }
            else {
                drawable0.getPadding(rect0);
            }
            Rect rect1 = Q.b(this.i);
            v5 = Math.max(0, rect1.left - rect0.left);
            v4 = Math.max(0, rect1.right - rect0.right);
        }
        if(this.getLayoutDirection() == 1) {
            v6 = this.getPaddingLeft() + v5;
            v7 = this.I + v6 - v5 - v4;
        }
        else {
            v7 = this.getWidth() - this.getPaddingRight() - v4;
            v6 = v7 - this.I + v5 + v4;
        }
        switch(this.getGravity() & 0x70) {
            case 16: {
                int v10 = this.getPaddingTop();
                int v11 = (this.getHeight() + v10 - this.getPaddingBottom()) / 2 - this.J / 2;
                v9 = this.J + v11;
                v8 = v11;
                break;
            }
            case 80: {
                v9 = this.getHeight() - this.getPaddingBottom();
                v8 = v9 - this.J;
                break;
            }
            default: {
                v8 = this.getPaddingTop();
                v9 = this.J + v8;
            }
        }
        this.L = v6;
        this.M = v8;
        this.O = v9;
        this.N = v7;
    }

    @Override  // android.widget.TextView
    public final void onMeasure(int v, int v1) {
        int v6;
        int v4;
        int v3;
        int v2 = 0;
        if(this.A) {
            TextPaint textPaint0 = this.Q;
            if(this.S == null) {
                this.S = new StaticLayout(this.x, textPaint0, (this.x == null ? 0 : ((int)Math.ceil(Layout.getDesiredWidth(this.x, textPaint0)))), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if(this.T == null) {
                this.T = new StaticLayout(this.z, textPaint0, (this.z == null ? 0 : ((int)Math.ceil(Layout.getDesiredWidth(this.z, textPaint0)))), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable0 = this.i;
        Rect rect0 = this.b0;
        if(drawable0 == null) {
            v3 = 0;
            v4 = 0;
        }
        else {
            drawable0.getPadding(rect0);
            v3 = this.i.getIntrinsicWidth() - rect0.left - rect0.right;
            v4 = this.i.getIntrinsicHeight();
        }
        if(this.A) {
            int v5 = Math.max(this.S.getWidth(), this.T.getWidth());
            v6 = this.s * 2 + v5;
        }
        else {
            v6 = 0;
        }
        this.K = Math.max(v6, v3);
        Drawable drawable1 = this.n;
        if(drawable1 == null) {
            rect0.setEmpty();
        }
        else {
            drawable1.getPadding(rect0);
            v2 = this.n.getIntrinsicHeight();
        }
        int v7 = rect0.left;
        int v8 = rect0.right;
        Drawable drawable2 = this.i;
        if(drawable2 != null) {
            Rect rect1 = Q.b(drawable2);
            v7 = Math.max(v7, rect1.left);
            v8 = Math.max(v8, rect1.right);
        }
        int v9 = Math.max(v2, v4);
        this.I = this.P ? Math.max(this.t, this.K * 2 + v7 + v8) : this.t;
        this.J = v9;
        super.onMeasure(v, v1);
        if(this.getMeasuredHeight() < v9) {
            this.setMeasuredDimension(this.getMeasuredWidthAndState(), v9);
        }
    }

    @Override  // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent0) {
        super.onPopulateAccessibilityEvent(accessibilityEvent0);
        CharSequence charSequence0 = this.isChecked() ? this.w : this.y;
        if(charSequence0 != null) {
            accessibilityEvent0.getText().add(charSequence0);
        }
    }

    @Override  // android.widget.TextView
    public final boolean onTouchEvent(MotionEvent motionEvent0) {
        boolean z2;
        float f4;
        VelocityTracker velocityTracker0 = this.F;
        velocityTracker0.addMovement(motionEvent0);
        int v = motionEvent0.getActionMasked();
        int v1 = this.C;
        if(v == 0) {
            float f9 = motionEvent0.getX();
            float f10 = motionEvent0.getY();
            if(this.isEnabled() && this.i != null) {
                int v3 = this.getThumbOffset();
                this.i.getPadding(this.b0);
                int v4 = this.L + v3 - v1;
                if(f9 > ((float)v4) && f9 < ((float)(this.K + v4 + this.b0.left + this.b0.right + v1)) && f10 > ((float)(this.M - v1)) && f10 < ((float)(this.O + v1))) {
                    this.B = 1;
                    this.D = f9;
                    this.E = f10;
                }
            }
        }
        else {
            float f = 0.0f;
        alab1:
            switch(v) {
                case 2: {
                    switch(this.B) {
                        case 1: {
                            break alab1;
                        }
                        case 2: {
                            goto label_44;
                        }
                    }
                    return super.onTouchEvent(motionEvent0);
                label_44:
                    float f2 = motionEvent0.getX();
                    int v2 = this.getThumbScrollRange();
                    float f3 = f2 - this.D;
                    if(v2 == 0) {
                        f4 = f3 > 0.0f ? 1.0f : -1.0f;
                    }
                    else {
                        f4 = f3 / ((float)v2);
                    }
                    if(this.getLayoutDirection() == 1) {
                        f4 = -f4;
                    }
                    float f5 = this.H;
                    float f6 = f4 + f5;
                    if(f6 >= 0.0f) {
                        f = f6 > 1.0f ? 1.0f : f6;
                    }
                    if(f != f5) {
                        this.D = f2;
                        this.setThumbPosition(f);
                    }
                    return true;
                }
                case 1: 
                case 3: {
                    if(this.B == 2) {
                        this.B = 0;
                        boolean z = motionEvent0.getAction() == 1 && this.isEnabled();
                        boolean z1 = this.isChecked();
                        if(z) {
                            velocityTracker0.computeCurrentVelocity(1000);
                            float f1 = velocityTracker0.getXVelocity();
                            if(Math.abs(f1) <= ((float)this.G)) {
                                z2 = this.getTargetCheckedState();
                            }
                            else if(this.getLayoutDirection() != 1) {
                                z2 = f1 > 0.0f;
                            }
                            else if(f1 < 0.0f) {
                                z2 = true;
                            }
                            else {
                                z2 = false;
                            }
                        }
                        else {
                            z2 = z1;
                        }
                        if(z2 != z1) {
                            this.playSoundEffect(0);
                        }
                        this.setChecked(z2);
                        MotionEvent motionEvent1 = MotionEvent.obtain(motionEvent0);
                        motionEvent1.setAction(3);
                        super.onTouchEvent(motionEvent1);
                        motionEvent1.recycle();
                        super.onTouchEvent(motionEvent0);
                        return true;
                    }
                    this.B = 0;
                    velocityTracker0.clear();
                    return super.onTouchEvent(motionEvent0);
                }
                default: {
                    return super.onTouchEvent(motionEvent0);
                }
            }
            float f7 = motionEvent0.getX();
            float f8 = motionEvent0.getY();
            if(Math.abs(f7 - this.D) > ((float)v1) || Math.abs(f8 - this.E) > ((float)v1)) {
                this.B = 2;
                this.getParent().requestDisallowInterceptTouchEvent(true);
                this.D = f7;
                this.E = f8;
                return true;
            }
        }
        return super.onTouchEvent(motionEvent0);
    }

    @Override  // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        ((C)this.getEmojiTextViewHelper().b.j).a0(z);
    }

    @Override  // android.widget.CompoundButton
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean z1 = this.isChecked();
        Class class0 = CharSequence.class;
        if(!z1) {
            if(Build.VERSION.SDK_INT >= 30) {
                CharSequence charSequence1 = this.y;
                if(charSequence1 == null) {
                    charSequence1 = "OFF";
                }
                new m(0x7F0800C7, class0, 0x40, 30, 1).g(this, charSequence1);  // id:tag_state_description
            }
        }
        else if(Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence0 = this.w;
            if(charSequence0 == null) {
                charSequence0 = "ON";
            }
            new m(0x7F0800C7, class0, 0x40, 30, 1).g(this, charSequence0);  // id:tag_state_description
        }
        float f = 0.0f;
        if(this.getWindowToken() != null && this.isLaidOut()) {
            if(z1) {
                f = 1.0f;
            }
            ObjectAnimator objectAnimator0 = ObjectAnimator.ofFloat(this, SwitchCompat.c0, new float[]{f});
            this.V = objectAnimator0;
            objectAnimator0.setDuration(0xFAL);
            this.V.setAutoCancel(true);
            this.V.start();
            return;
        }
        ObjectAnimator objectAnimator1 = this.V;
        if(objectAnimator1 != null) {
            objectAnimator1.cancel();
        }
        if(z1) {
            f = 1.0f;
        }
        this.setThumbPosition(f);
    }

    @Override  // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback actionMode$Callback0) {
        super.setCustomSelectionActionModeCallback(C.m0(actionMode$Callback0, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        ((C)this.getEmojiTextViewHelper().b.j).b0(z);
        this.setTextOnInternal(this.w);
        this.setTextOffInternal(this.y);
        this.requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.P = z;
        this.invalidate();
    }

    @Override  // android.widget.TextView
    public void setFilters(InputFilter[] arr_inputFilter) {
        super.setFilters(((C)this.getEmojiTextViewHelper().b.j).B(arr_inputFilter));
    }

    public void setShowText(boolean z) {
        if(this.A != z) {
            this.A = z;
            this.requestLayout();
            if(z) {
                this.d();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.v = z;
        this.invalidate();
    }

    public void setSwitchMinWidth(int v) {
        this.t = v;
        this.requestLayout();
    }

    public void setSwitchPadding(int v) {
        this.u = v;
        this.requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface0) {
        TextPaint textPaint0 = this.Q;
        if(textPaint0.getTypeface() != null && !textPaint0.getTypeface().equals(typeface0) || textPaint0.getTypeface() == null && typeface0 != null) {
            textPaint0.setTypeface(typeface0);
            this.requestLayout();
            this.invalidate();
        }
    }

    public void setTextOff(CharSequence charSequence0) {
        this.setTextOffInternal(charSequence0);
        this.requestLayout();
        if(!this.isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence1 = this.y;
            if(charSequence1 == null) {
                charSequence1 = "OFF";
            }
            new m(0x7F0800C7, CharSequence.class, 0x40, 30, 1).g(this, charSequence1);  // id:tag_state_description
        }
    }

    private void setTextOffInternal(CharSequence charSequence0) {
        this.y = charSequence0;
        TransformationMethod transformationMethod0 = ((C)this.getEmojiTextViewHelper().b.j).n0(this.U);
        if(transformationMethod0 != null) {
            charSequence0 = transformationMethod0.getTransformation(charSequence0, this);
        }
        this.z = charSequence0;
        this.T = null;
        if(this.A) {
            this.d();
        }
    }

    public void setTextOn(CharSequence charSequence0) {
        this.setTextOnInternal(charSequence0);
        this.requestLayout();
        if(this.isChecked() && Build.VERSION.SDK_INT >= 30) {
            CharSequence charSequence1 = this.w;
            if(charSequence1 == null) {
                charSequence1 = "ON";
            }
            new m(0x7F0800C7, CharSequence.class, 0x40, 30, 1).g(this, charSequence1);  // id:tag_state_description
        }
    }

    private void setTextOnInternal(CharSequence charSequence0) {
        this.w = charSequence0;
        TransformationMethod transformationMethod0 = ((C)this.getEmojiTextViewHelper().b.j).n0(this.U);
        if(transformationMethod0 != null) {
            charSequence0 = transformationMethod0.getTransformation(charSequence0, this);
        }
        this.x = charSequence0;
        this.S = null;
        if(this.A) {
            this.d();
        }
    }

    public void setThumbDrawable(Drawable drawable0) {
        Drawable drawable1 = this.i;
        if(drawable1 != null) {
            drawable1.setCallback(null);
        }
        this.i = drawable0;
        if(drawable0 != null) {
            drawable0.setCallback(this);
        }
        this.requestLayout();
    }

    public void setThumbPosition(float f) {
        this.H = f;
        this.invalidate();
    }

    public void setThumbResource(int v) {
        this.setThumbDrawable(C.A(this.getContext(), v));
    }

    public void setThumbTextPadding(int v) {
        this.s = v;
        this.requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList0) {
        this.j = colorStateList0;
        this.l = true;
        this.a();
    }

    public void setThumbTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.k = porterDuff$Mode0;
        this.m = true;
        this.a();
    }

    public void setTrackDrawable(Drawable drawable0) {
        Drawable drawable1 = this.n;
        if(drawable1 != null) {
            drawable1.setCallback(null);
        }
        this.n = drawable0;
        if(drawable0 != null) {
            drawable0.setCallback(this);
        }
        this.requestLayout();
    }

    public void setTrackResource(int v) {
        this.setTrackDrawable(C.A(this.getContext(), v));
    }

    public void setTrackTintList(ColorStateList colorStateList0) {
        this.o = colorStateList0;
        this.q = true;
        this.b();
    }

    public void setTrackTintMode(PorterDuff.Mode porterDuff$Mode0) {
        this.p = porterDuff$Mode0;
        this.r = true;
        this.b();
    }

    @Override  // android.widget.CompoundButton
    public final void toggle() {
        this.setChecked(!this.isChecked());
    }

    @Override  // android.widget.CompoundButton
    public final boolean verifyDrawable(Drawable drawable0) {
        return super.verifyDrawable(drawable0) || drawable0 == this.i || drawable0 == this.n;
    }
}

