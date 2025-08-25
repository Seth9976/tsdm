package U0;

import c1.e;
import io.flutter.embedding.engine.FlutterJNI;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

public final class g implements e {
    public final FlutterJNI a;
    public final int b;
    public final AtomicBoolean c;

    public g(FlutterJNI flutterJNI0, int v) {
        this.c = new AtomicBoolean(false);
        this.a = flutterJNI0;
        this.b = v;
    }

    @Override  // c1.e
    public final void a(ByteBuffer byteBuffer0) {
        if(this.c.getAndSet(true)) {
            throw new IllegalStateException("Reply already submitted");
        }
        int v = this.b;
        FlutterJNI flutterJNI0 = this.a;
        if(byteBuffer0 == null) {
            flutterJNI0.invokePlatformMessageEmptyResponseCallback(v);
            return;
        }
        flutterJNI0.invokePlatformMessageResponseCallback(v, byteBuffer0, byteBuffer0.position());
    }
}

