package n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

public final class s extends i implements SubMenu {
    public final i v;
    public final j w;

    public s(Context context0, i i0, j j0) {
        super(context0);
        this.v = i0;
        this.w = j0;
    }

    @Override  // n.i
    public final boolean d(j j0) {
        return this.v.d(j0);
    }

    @Override  // n.i
    public final boolean e(i i0, MenuItem menuItem0) {
        super.e(i0, menuItem0);
        return this.v.e(i0, menuItem0);
    }

    @Override  // n.i
    public final boolean f(j j0) {
        return this.v.f(j0);
    }

    @Override  // android.view.SubMenu
    public final MenuItem getItem() {
        return this.w;
    }

    @Override  // n.i
    public final i j() {
        return this.v.j();
    }

    @Override  // n.i
    public final boolean l() {
        return this.v.l();
    }

    @Override  // n.i
    public final boolean m() {
        return this.v.m();
    }

    @Override  // n.i
    public final boolean n() {
        return this.v.n();
    }

    @Override  // n.i, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.v.setGroupDividerEnabled(z);
    }

    @Override  // android.view.SubMenu
    public final SubMenu setHeaderIcon(int v) {
        this.q(0, null, v, null);
        return this;
    }

    @Override  // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable0) {
        this.q(0, null, 0, null);
        return this;
    }

    @Override  // android.view.SubMenu
    public final SubMenu setHeaderTitle(int v) {
        this.q(v, null, 0, null);
        return this;
    }

    @Override  // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence0) {
        this.q(0, charSequence0, 0, null);
        return this;
    }

    @Override  // android.view.SubMenu
    public final SubMenu setHeaderView(View view0) {
        this.q(0, null, 0, view0);
        return this;
    }

    @Override  // android.view.SubMenu
    public final SubMenu setIcon(int v) {
        this.w.setIcon(v);
        return this;
    }

    @Override  // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable0) {
        this.w.setIcon(drawable0);
        return this;
    }

    @Override  // n.i, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.v.setQwertyMode(z);
    }
}

