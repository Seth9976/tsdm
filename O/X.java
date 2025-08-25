package o;

import android.graphics.Typeface;
import android.widget.TextView;

public final class x implements Runnable {
    public final TextView i;
    public final Typeface j;
    public final int k;

    public x(TextView textView0, Typeface typeface0, int v) {
        this.i = textView0;
        this.j = typeface0;
        this.k = v;
    }

    @Override
    public final void run() {
        this.i.setTypeface(this.j, this.k);
    }
}

