package c1;

import A2.m;
import F0.l;
import android.util.Log;
import java.nio.ByteBuffer;

public final class a implements e {
    public final int a;
    public final Object b;
    public final Object c;

    public a(Object object0, Object object1, int v) {
        this.a = v;
        this.c = object0;
        this.b = object1;
        super();
    }

    @Override  // c1.e
    public final void a(ByteBuffer byteBuffer0) {
        if(this.a != 0) {
            p p0 = (p)this.c;
            l l0 = (l)this.b;
            if(byteBuffer0 == null) {
                try {
                    l0.getClass();
                    return;
                    try {
                    label_6:
                        l0.b(p0.c.d(byteBuffer0));
                    }
                    catch(i i0) {
                        l0.a(i0.i, i0.getMessage(), i0.j);
                    }
                    return;
                }
                catch(RuntimeException runtimeException0) {
                }
            }
            else {
                goto label_6;
            }
            Log.e(("MethodChannel#" + p0.b), "Failed to handle method call result", runtimeException0);
            return;
        }
        m m0 = (m)this.c;
        try {
            Object object0 = ((c1.l)m0.l).a(byteBuffer0);
            ((c)this.b).c(object0);
        }
        catch(RuntimeException runtimeException1) {
            Log.e(("BasicMessageChannel#" + ((String)m0.k)), "Failed to handle message reply", runtimeException1);
        }
    }
}

