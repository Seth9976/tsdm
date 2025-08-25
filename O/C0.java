package o;

import android.view.View;
import android.widget.AdapterView.OnItemSelectedListener;
import android.widget.AdapterView;

public final class c0 implements AdapterView.OnItemSelectedListener {
    public final j0 i;

    public c0(j0 j00) {
        this.i = j00;
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView0, View view0, int v, long v1) {
        if(v != -1) {
            n0 n00 = this.i.k;
            if(n00 != null) {
                n00.setListSelectionHidden(false);
            }
        }
    }

    @Override  // android.widget.AdapterView$OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView0) {
    }
}

