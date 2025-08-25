package T0;

import android.graphics.ImageDecoder.ImageInfo;
import android.graphics.ImageDecoder.OnHeaderDecodedListener;
import android.graphics.ImageDecoder.Source;
import android.graphics.ImageDecoder;
import io.flutter.embedding.engine.FlutterJNI;

public final class i implements ImageDecoder.OnHeaderDecodedListener {
    public final long a;

    public i(long v) {
        this.a = v;
    }

    @Override  // android.graphics.ImageDecoder$OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder0, ImageDecoder.ImageInfo imageDecoder$ImageInfo0, ImageDecoder.Source imageDecoder$Source0) {
        FlutterJNI.lambda$decodeImage$0(this.a, imageDecoder0, imageDecoder$ImageInfo0, imageDecoder$Source0);
    }
}

