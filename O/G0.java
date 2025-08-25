package o;

import android.database.DataSetObserver;

public final class g0 extends DataSetObserver {
    public final j0 a;

    public g0(j0 j00) {
        this.a = j00;
        super();
    }

    @Override  // android.database.DataSetObserver
    public final void onChanged() {
        j0 j00 = this.a;
        if(j00.D.isShowing()) {
            j00.c();
        }
    }

    @Override  // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}

