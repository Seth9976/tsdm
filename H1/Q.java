package h1;

import L0.a;
import java.util.ArrayList;

public final class q {
    public final int a;
    public final ArrayList b;
    public final a c;

    public q(ArrayList arrayList0, a a0, int v) {
        this.a = v;
        this.b = arrayList0;
        this.c = a0;
        super();
    }

    public final void a(RuntimeException runtimeException0) {
        switch(this.a) {
            case 0: {
                ArrayList arrayList1 = b.a.o0(runtimeException0);
                this.c.c(arrayList1);
                return;
            }
            case 1: {
                ArrayList arrayList2 = b.a.o0(runtimeException0);
                this.c.c(arrayList2);
                return;
            }
            default: {
                ArrayList arrayList0 = b.a.o0(runtimeException0);
                this.c.c(arrayList0);
            }
        }
    }

    public final void b(ArrayList arrayList0) {
        switch(this.a) {
            case 0: {
                this.b.add(0, arrayList0);
                this.c.c(this.b);
                return;
            }
            case 1: {
                this.b.add(0, arrayList0);
                this.c.c(this.b);
                return;
            }
            default: {
                this.b.add(0, arrayList0);
                this.c.c(this.b);
            }
        }
    }
}

