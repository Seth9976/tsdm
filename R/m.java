package R;

import b.a;
import java.util.concurrent.ThreadPoolExecutor;

public final class m extends a {
    public final a f;
    public final ThreadPoolExecutor g;

    public m(a a0, ThreadPoolExecutor threadPoolExecutor0) {
        this.f = a0;
        this.g = threadPoolExecutor0;
    }

    @Override  // b.a
    public final void U(Throwable throwable0) {
        try {
            this.f.U(throwable0);
        }
        finally {
            this.g.shutdown();
        }
    }

    @Override  // b.a
    public final void V(A2.m m0) {
        try {
            this.f.V(m0);
        }
        finally {
            this.g.shutdown();
        }
    }
}

