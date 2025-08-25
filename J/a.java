package j;

import E1.C;
import android.graphics.drawable.Animatable;
import c0.e;

public final class a extends C {
    public final int n;
    public final Animatable o;

    public a(Animatable animatable0, int v) {
        this.n = v;
        super(27);
        this.o = animatable0;
    }

    @Override  // E1.C
    public final void h0() {
        if(this.n != 0) {
            ((e)this.o).start();
            return;
        }
        this.o.start();
    }

    @Override  // E1.C
    public final void i0() {
        if(this.n != 0) {
            ((e)this.o).stop();
            return;
        }
        this.o.stop();
    }
}

