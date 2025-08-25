package o;

import android.widget.AbsListView.OnScrollListener;
import android.widget.AbsListView;

public final class h0 implements AbsListView.OnScrollListener {
    public final j0 a;

    public h0(j0 j00) {
        this.a = j00;
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public final void onScroll(AbsListView absListView0, int v, int v1, int v2) {
    }

    @Override  // android.widget.AbsListView$OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView0, int v) {
        if(v == 1) {
            j0 j00 = this.a;
            if(j00.D.getInputMethodMode() == 2) {
                return;
            }
            if(j00.D.getContentView() != null) {
                j00.z.removeCallbacks(j00.v);
                j00.v.run();
            }
        }
    }
}

