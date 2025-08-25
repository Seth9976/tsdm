package S0;

import io.flutter.embedding.engine.renderer.j;
import io.flutter.embedding.engine.renderer.k;

public final class o implements k {
    public final j a;
    public final F0.k b;
    public final p c;

    public o(p p0, j j0, F0.k k0) {
        this.c = p0;
        this.a = j0;
        this.b = k0;
    }

    @Override  // io.flutter.embedding.engine.renderer.k
    public final void a() {
    }

    @Override  // io.flutter.embedding.engine.renderer.k
    public final void b() {
        this.a.a.removeIsDisplayingFlutterUiListener(this);
        this.b.run();
        p p0 = this.c;
        if(!(p0.l instanceof h)) {
            h h0 = p0.k;
            if(h0 != null) {
                h0.c();
                h h1 = p0.k;
                if(h1 != null) {
                    h1.i.close();
                    p0.removeView(p0.k);
                    p0.k = null;
                }
            }
        }
    }
}

