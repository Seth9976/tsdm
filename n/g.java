package n;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

public final class g extends BaseAdapter {
    public final i a;
    public int b;
    public boolean c;
    public final boolean d;
    public final LayoutInflater e;
    public final int f;

    public g(i i0, LayoutInflater layoutInflater0, boolean z, int v) {
        this.b = -1;
        this.d = z;
        this.e = layoutInflater0;
        this.a = i0;
        this.f = v;
        this.a();
    }

    public final void a() {
        i i0 = this.a;
        j j0 = i0.s;
        if(j0 != null) {
            i0.i();
            ArrayList arrayList0 = i0.j;
            int v = arrayList0.size();
            for(int v1 = 0; v1 < v; ++v1) {
                if(((j)arrayList0.get(v1)) == j0) {
                    this.b = v1;
                    return;
                }
            }
        }
        this.b = -1;
    }

    public final j b(int v) {
        ArrayList arrayList0;
        i i0 = this.a;
        if(this.d) {
            i0.i();
            arrayList0 = i0.j;
        }
        else {
            arrayList0 = i0.k();
        }
        if(this.b >= 0 && v >= this.b) {
            ++v;
        }
        return (j)arrayList0.get(v);
    }

    @Override  // android.widget.Adapter
    public final int getCount() {
        i i0 = this.a;
        if(this.d) {
            i0.i();
            return this.b >= 0 ? i0.j.size() - 1 : i0.j.size();
        }
        ArrayList arrayList0 = i0.k();
        return this.b >= 0 ? arrayList0.size() - 1 : arrayList0.size();
    }

    @Override  // android.widget.Adapter
    public final Object getItem(int v) {
        return this.b(v);
    }

    @Override  // android.widget.Adapter
    public final long getItemId(int v) {
        return (long)v;
    }

    @Override  // android.widget.Adapter
    public final View getView(int v, View view0, ViewGroup viewGroup0) {
        boolean z = false;
        if(view0 == null) {
            view0 = this.e.inflate(this.f, viewGroup0, false);
        }
        int v1 = this.b(v).b;
        int v2 = v - 1 < 0 ? v1 : this.b(v - 1).b;
        if(this.a.l() && v1 != v2) {
            z = true;
        }
        ((ListMenuItemView)view0).setGroupDividerEnabled(z);
        if(this.c) {
            ((ListMenuItemView)view0).setForceShowIcon(true);
        }
        ((p)view0).a(this.b(v));
        return view0;
    }

    @Override  // android.widget.BaseAdapter
    public final void notifyDataSetChanged() {
        this.a();
        super.notifyDataSetChanged();
    }
}

