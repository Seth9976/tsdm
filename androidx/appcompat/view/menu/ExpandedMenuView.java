package androidx.appcompat.view.menu;

import I1.u;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.AdapterView;
import android.widget.ListView;
import n.h;
import n.j;

public final class ExpandedMenuView extends ListView implements AdapterView.OnItemClickListener, h {
    public static final int[] i;

    static {
        ExpandedMenuView.i = new int[]{0x10100D4, 0x1010129};
    }

    public ExpandedMenuView(Context context0, AttributeSet attributeSet0) {
        super(context0, attributeSet0);
        this.setOnItemClickListener(this);
        u u0 = u.J(context0, attributeSet0, ExpandedMenuView.i, 0x1010074);
        TypedArray typedArray0 = (TypedArray)u0.k;
        if(typedArray0.hasValue(0)) {
            this.setBackgroundDrawable(u0.A(0));
        }
        if(typedArray0.hasValue(1)) {
            this.setDivider(u0.A(1));
        }
        u0.P();
    }

    @Override  // n.h
    public final boolean a(j j0) {
        throw null;
    }

    public int getWindowAnimations() {
        return 0;
    }

    @Override  // android.widget.ListView
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.setChildrenDrawingCacheEnabled(false);
    }

    @Override  // android.widget.AdapterView$OnItemClickListener
    public final void onItemClick(AdapterView adapterView0, View view0, int v, long v1) {
        j j0 = (j)this.getAdapter().getItem(v);
        throw null;
    }
}

