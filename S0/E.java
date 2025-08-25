package S0;

import android.os.Build.VERSION;
import io.flutter.embedding.engine.renderer.k;
import java.util.Iterator;

public final class e implements k {
    public final int a;
    public final Object b;

    public e(Object object0, int v) {
        this.a = v;
        this.b = object0;
        super();
    }

    @Override  // io.flutter.embedding.engine.renderer.k
    public final void a() {
    alab1:
        switch(this.a) {
            case 0: {
                ((g)this.b).a.getClass();
                ((g)this.b).g = false;
                return;
            label_5:
                ((p)this.b).o = false;
                Iterator iterator0 = ((p)this.b).n.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        break alab1;
                    }
                    Object object0 = iterator0.next();
                    ((k)object0).a();
                }
            }
            case 1: {
                break;
            }
            default: {
                goto label_5;
            }
        }
    }

    @Override  // io.flutter.embedding.engine.renderer.k
    public final void b() {
        switch(this.a) {
            case 0: {
                g g0 = (g)this.b;
                d d0 = g0.a;
                if(Build.VERSION.SDK_INT >= 29) {
                    d0.reportFullyDrawn();
                }
                else {
                    d0.getClass();
                }
                g0.g = true;
                g0.h = true;
                return;
            }
            case 1: {
                ((j)this.b).setAlpha(1.0f);
                io.flutter.embedding.engine.renderer.j j0 = ((j)this.b).k;
                if(j0 != null) {
                    j0.a.removeIsDisplayingFlutterUiListener(this);
                }
                return;
            }
            default: {
                ((p)this.b).o = true;
                for(Object object0: ((p)this.b).n) {
                    ((k)object0).b();
                }
            }
        }
    }

    private final void c() {
    }
}

