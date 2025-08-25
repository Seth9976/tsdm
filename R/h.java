package R;

import E1.C;
import java.util.ArrayList;
import java.util.List;

public final class h implements Runnable {
    public final ArrayList i;
    public final int j;

    public h(List list0, int v, Throwable throwable0) {
        C.m(list0, "initCallbacks cannot be null");
        this.i = new ArrayList(list0);
        this.j = v;
    }

    @Override
    public final void run() {
        ArrayList arrayList0 = this.i;
        int v = arrayList0.size();
        int v1 = 0;
        if(this.j != 1) {
            while(v1 < v) {
                ((g)arrayList0.get(v1)).a();
                ++v1;
            }
            return;
        }
        while(v1 < v) {
            ((g)arrayList0.get(v1)).b();
            ++v1;
        }
    }
}

