package Z;

import O1.b;
import android.view.View;

public final class o extends b {
    public final int j;

    public o(v v0, int v1) {
        this.j = v1;
        super(v0);
    }

    @Override  // O1.b
    public final int K0(View view0) {
        if(this.j != 0) {
            w w0 = (w)view0.getLayoutParams();
            ((v)this.i).getClass();
            return view0.getBottom() + ((w)view0.getLayoutParams()).a.bottom + w0.bottomMargin;
        }
        w w1 = (w)view0.getLayoutParams();
        ((v)this.i).getClass();
        return view0.getRight() + ((w)view0.getLayoutParams()).a.right + w1.rightMargin;
    }

    @Override  // O1.b
    public final int L0(View view0) {
        if(this.j != 0) {
            w w0 = (w)view0.getLayoutParams();
            ((v)this.i).getClass();
            return view0.getTop() - ((w)view0.getLayoutParams()).a.top - w0.topMargin;
        }
        w w1 = (w)view0.getLayoutParams();
        ((v)this.i).getClass();
        return view0.getLeft() - ((w)view0.getLayoutParams()).a.left - w1.leftMargin;
    }

    @Override  // O1.b
    public final int M0() {
        return this.j == 0 ? ((v)this.i).f - ((v)this.i).t() : ((v)this.i).g - ((v)this.i).r();
    }

    @Override  // O1.b
    public final int N0() {
        return this.j == 0 ? ((v)this.i).s() : ((v)this.i).u();
    }

    @Override  // O1.b
    public final int O0() {
        return this.j == 0 ? ((v)this.i).f - ((v)this.i).s() - ((v)this.i).t() : ((v)this.i).g - ((v)this.i).u() - ((v)this.i).r();
    }
}

