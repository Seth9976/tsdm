package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import n.g;
import n.i;
import n.j;

public final class n0 extends X {
    public final int u;
    public final int v;
    public k0 w;
    public j x;

    public n0(Context context0, boolean z) {
        super(context0, z);
        if(1 == context0.getResources().getConfiguration().getLayoutDirection()) {
            this.u = 21;
            this.v = 22;
            return;
        }
        this.u = 22;
        this.v = 21;
    }

    @Override  // o.X
    public final boolean onHoverEvent(MotionEvent motionEvent0) {
        j j0;
        g g0;
        int v;
        if(this.w != null) {
            ListAdapter listAdapter0 = this.getAdapter();
            if(listAdapter0 instanceof HeaderViewListAdapter) {
                v = ((HeaderViewListAdapter)listAdapter0).getHeadersCount();
                g0 = (g)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter();
            }
            else {
                g0 = (g)listAdapter0;
                v = 0;
            }
            if(motionEvent0.getAction() == 10) {
                j0 = null;
            }
            else {
                int v1 = this.pointToPosition(((int)motionEvent0.getX()), ((int)motionEvent0.getY()));
                if(v1 == -1) {
                    j0 = null;
                }
                else {
                    int v2 = v1 - v;
                    j0 = v2 < 0 || v2 >= g0.getCount() ? null : g0.b(v2);
                }
            }
            j j1 = this.x;
            if(j1 != j0) {
                i i0 = g0.a;
                if(j1 != null) {
                    this.w.f(i0, j1);
                }
                this.x = j0;
                if(j0 != null) {
                    this.w.e(i0, j0);
                }
            }
        }
        return super.onHoverEvent(motionEvent0);
    }

    @Override  // android.widget.ListView
    public final boolean onKeyDown(int v, KeyEvent keyEvent0) {
        ListMenuItemView listMenuItemView0 = (ListMenuItemView)this.getSelectedView();
        if(listMenuItemView0 != null && v == this.u) {
            if(listMenuItemView0.isEnabled() && listMenuItemView0.getItemData().hasSubMenu()) {
                this.performItemClick(listMenuItemView0, this.getSelectedItemPosition(), this.getSelectedItemId());
            }
            return true;
        }
        if(listMenuItemView0 != null && v == this.v) {
            this.setSelection(-1);
            ListAdapter listAdapter0 = this.getAdapter();
            (listAdapter0 instanceof HeaderViewListAdapter ? ((g)((HeaderViewListAdapter)listAdapter0).getWrappedAdapter()) : ((g)listAdapter0)).a.c(false);
            return true;
        }
        return super.onKeyDown(v, keyEvent0);
    }

    public void setHoverListener(k0 k00) {
        this.w = k00;
    }

    @Override  // o.X
    public void setSelector(Drawable drawable0) {
        super.setSelector(drawable0);
    }
}

