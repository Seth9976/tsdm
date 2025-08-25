package S0;

import B2.m;
import android.util.Log;
import c1.e;
import java.nio.ByteBuffer;

public final class u implements e {
    public final m a;

    public u(m m0) {
        this.a = m0;
    }

    @Override  // c1.e
    public final void a(ByteBuffer byteBuffer0) {
        Boolean boolean0 = Boolean.FALSE;
        if(byteBuffer0 == null) {
            Log.w("KeyEmbedderResponder", "A null reply was received when sending a key event to the framework.");
        }
        else {
            byteBuffer0.rewind();
            if(byteBuffer0.capacity() != 0) {
                boolean0 = Boolean.valueOf(byteBuffer0.get() != 0);
            }
        }
        this.a.c(boolean0.booleanValue());
    }
}

