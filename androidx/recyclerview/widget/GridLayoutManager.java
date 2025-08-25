package androidx.recyclerview.widget;

import B2.a;
import C2.X;
import Z.B;
import Z.E;
import Z.k;
import Z.v;
import Z.w;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;

public class GridLayoutManager extends LinearLayoutManager {
    public final int p;
    public final a q;

    public GridLayoutManager(Context context0, AttributeSet attributeSet0, int v, int v1) {
        super(context0, attributeSet0, v, v1);
        this.p = -1;
        new SparseIntArray();
        new SparseIntArray();
        a a0 = new a(23);
        this.q = a0;
        new Rect();
        int v2 = v.w(context0, attributeSet0, v, v1).c;
        if(v2 == this.p) {
            return;
        }
        if(v2 < 1) {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + v2);
        }
        this.p = v2;
        ((SparseIntArray)a0.j).clear();
        this.H();
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public final void Q(boolean z) {
        if(z) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.Q(false);
    }

    public final int R(B b0, E e0, int v) {
        a a0 = this.q;
        if(!e0.c) {
            a0.getClass();
            return a.W(v, this.p);
        }
        RecyclerView recyclerView0 = b0.f;
        E e1 = recyclerView0.f0;
        if(v >= 0 && v < e1.a()) {
            int v1 = e1.c ? recyclerView0.k.y(v, 0) : v;
            if(v1 == -1) {
                Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + v);
                return 0;
            }
            a0.getClass();
            return a.W(v1, this.p);
        }
        StringBuilder stringBuilder0 = X.j("invalid position ", v, ". State item count is ");
        stringBuilder0.append(e1.a());
        stringBuilder0.append(recyclerView0.h());
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    @Override  // Z.v
    public final boolean d(w w0) {
        return w0 instanceof k;
    }

    @Override  // androidx.recyclerview.widget.LinearLayoutManager
    public final w l() {
        return this.h == 0 ? new k(-2, -1) : new k(-1, -2);  // 初始化器: LZ/w;-><init>(II)V / 初始化器: LZ/w;-><init>(II)V
    }

    @Override  // Z.v
    public final w m(Context context0, AttributeSet attributeSet0) {
        return new k(context0, attributeSet0);  // 初始化器: LZ/w;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    }

    // 去混淆评级： 低(20)
    @Override  // Z.v
    public final w n(ViewGroup.LayoutParams viewGroup$LayoutParams0) {
        return viewGroup$LayoutParams0 instanceof ViewGroup.MarginLayoutParams ? new k(((ViewGroup.MarginLayoutParams)viewGroup$LayoutParams0)) : new k(viewGroup$LayoutParams0);  // 初始化器: LZ/w;-><init>(Landroid/view/ViewGroup$MarginLayoutParams;)V / 初始化器: LZ/w;-><init>(Landroid/view/ViewGroup$LayoutParams;)V
    }

    @Override  // Z.v
    public final int q(B b0, E e0) {
        if(this.h == 1) {
            return this.p;
        }
        return e0.a() >= 1 ? this.R(b0, e0, e0.a() - 1) + 1 : 0;
    }

    @Override  // Z.v
    public final int x(B b0, E e0) {
        if(this.h == 0) {
            return this.p;
        }
        return e0.a() >= 1 ? this.R(b0, e0, e0.a() - 1) + 1 : 0;
    }
}

