package m3;

import J.N;
import java.util.ArrayList;

public final class m implements Runnable {
    public final long i;
    public final ArrayList j;

    public m(long v, ArrayList arrayList0) {
        this.i = v;
        this.j = arrayList0;
    }

    @Override
    public final void run() {
        N.Ml5G_GLY(this.i, this.j);
    }
}

