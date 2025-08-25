package F0;

import G0.e;
import G0.f;
import G0.g;
import G0.i;
import O0.a;
import Z0.b;
import android.graphics.Typeface;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.HashSet;
import o.M0;
import org.apache.tika.embedder.ExternalEmbedder;
import org.apache.tika.parser.external.ExternalParser;
import org.apache.tika.pipes.async.AsyncProcessor;
import org.apache.tika.pipes.pipesiterator.TotalCounter;

public final class j implements Runnable {
    public final int i;
    public final Object j;
    public final Object k;

    public j(Object object0, Object object1, int v) {
        this.i = v;
        this.j = object0;
        this.k = object1;
        super();
    }

    @Override
    public final void run() {
        switch(this.i) {
            case 0: {
                ((l)((l)this.j).b).b(this.k);
                return;
            }
            case 1: {
                ((g)this.j).getClass();
                ((f)this.k).b.run();
                ((g)this.j).f = (f)this.k;
                ((g)this.j).e.run();
                return;
            }
            case 2: {
                Integer integer0 = null;
                i i0 = (i)this.j;
                g g0 = (g)this.k;
                synchronized(i0) {
                    HashSet hashSet0 = new HashSet(((HashSet)i0.e));
                    ((HashSet)i0.f).remove(g0);
                    ((HashSet)i0.e).add(g0);
                    if((g0.f == null || (g0.f.a == null || !((e)g0.f.a.j).j())) && (g0.f == null ? null : g0.f.a()) != null) {
                        HashMap hashMap0 = (HashMap)i0.g;
                        f f0 = g0.f;
                        if(f0 != null) {
                            integer0 = f0.a();
                        }
                        hashMap0.remove(integer0);
                    }
                    i0.d(g0);
                    for(Object object0: hashSet0) {
                        i0.d(((g)object0));
                    }
                }
                return;
            }
            case 3: {
                ((HashSet)((M0)(((b)this.j))).l).remove(((a)this.k));
                return;
            }
            case 4: {
                ExternalEmbedder.lambda$multiThreadedStreamCopy$0(((InputStream)this.j), ((OutputStream)this.k));
                return;
            }
            case 5: {
                ExternalParser.lambda$sendInput$1(((Process)this.j), ((InputStream)this.k));
                return;
            }
            case 6: {
                ((AsyncProcessor)this.j).lambda$startCounter$1(((TotalCounter)this.k));
                return;
            }
            default: {
                ((m2.f)this.j).l(((Typeface)this.k));
            }
        }
    }
}

