package D;

import C2.b0;
import S0.B;
import java.util.ArrayList;
import java.util.Collections;

public final class l {
    public int a;
    public final Object b;

    public l() {
        this.a = 1;
        this.b = Collections.singletonList(null);
    }

    public l(int v) {
        if(v <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.b = new Object[v];
    }

    public l(int v, B[] arr_b) {
        this.a = v;
        this.b = arr_b;
    }

    public l(b0 b00, int v) {
        this.b = b00;
        this.a = v;
    }

    public l(ArrayList arrayList0) {
        this.a = 0;
        this.b = arrayList0;
    }
}

