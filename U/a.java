package u;

import java.util.concurrent.CancellationException;

public final class a {
    public final CancellationException a;
    public static final a b;
    public static final a c;

    static {
        if(g.l) {
            a.c = null;
            a.b = null;
            return;
        }
        a.c = new a(false, null);
        a.b = new a(true, null);
    }

    public a(boolean z, CancellationException cancellationException0) {
        this.a = cancellationException0;
    }
}

