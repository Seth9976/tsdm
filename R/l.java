package R;

import b.a;
import java.io.InputStream;
import java.util.concurrent.ThreadPoolExecutor;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.external.ExternalParser;

public final class l implements Runnable {
    public final int i;
    public final Object j;
    public final Object k;
    public final Object l;

    public l(Object object0, Object object1, Object object2, int v) {
        this.i = v;
        this.j = object0;
        this.k = object1;
        this.l = object2;
        super();
    }

    @Override
    public final void run() {
        if(this.i != 0) {
            ((ExternalParser)this.j).lambda$extractMetadata$2(((InputStream)this.k), ((Metadata)this.l));
            return;
        }
        n n0 = (n)this.j;
        a a0 = (a)this.k;
        ThreadPoolExecutor threadPoolExecutor0 = (ThreadPoolExecutor)this.l;
        n0.getClass();
        try {
            t t0 = android.support.v4.media.session.a.h(n0.a);
            if(t0 == null) {
                throw new RuntimeException("EmojiCompat font provider not available on this device.");
            }
            synchronized(((s)t0.a).d) {
                ((s)t0.a).f = threadPoolExecutor0;
            }
            m m0 = new m(a0, threadPoolExecutor0);
            t0.a.a(m0);
        }
        catch(Throwable throwable0) {
            a0.U(throwable0);
            threadPoolExecutor0.shutdown();
        }
    }
}

